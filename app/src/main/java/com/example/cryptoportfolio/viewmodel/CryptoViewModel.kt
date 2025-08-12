
package com.example.cryptoportfolio.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.cryptoportfolio.data.*
import kotlin.random.Random

class CryptoViewModel : ViewModel() {

    private val _portfolioData = MutableLiveData<PortfolioData>()
    val portfolioData: LiveData<PortfolioData> = _portfolioData

    private val _assets = MutableLiveData<List<CryptoAsset>>()
    val assets: LiveData<List<CryptoAsset>> = _assets

    private val _transactions = MutableLiveData<List<Transaction>>()
    val transactions: LiveData<List<Transaction>> = _transactions

    private val _selectedTimeFrame = MutableLiveData("1D")
    val selectedTimeFrame: LiveData<String> = _selectedTimeFrame

    private val _isLoading = MutableLiveData(false)
    val isLoading: LiveData<Boolean> = _isLoading

    init {
        loadMockData()
    }

    private fun loadMockData() {
        _isLoading.value = true


        val mockAssets = listOf(
            CryptoAsset(
                symbol = "BTC",
                name = "Bitcoin",
                amountHeld = 0.015,
                priceUsd = 65_420.18,
                priceInr = 5_460_006.44,
                changePercent24h = 2.34,
                iconColor = AssetUtils.getAssetColor("BTC")
            ),
            CryptoAsset(
                symbol = "ETH",
                name = "Ethereum",
                amountHeld = 0.5,
                priceUsd = 3_142.60,
                priceInr = 262_108.07,
                changePercent24h = -1.23,
                iconColor = AssetUtils.getAssetColor("ETH")
            ),
            CryptoAsset(
                symbol = "LTC",
                name = "Litecoin",
                amountHeld = 2.0,
                priceUsd = 89.45,
                priceInr = 7_462.73,
                changePercent24h = 5.67,
                iconColor = AssetUtils.getAssetColor("LTC")
            ),
            CryptoAsset(
                symbol = "SHIB",
                name = "Shiba Inu",
                amountHeld = 1_000_000.0,
                priceUsd = 0.000018,
                priceInr = 0.0015,
                changePercent24h = 12.45,
                iconColor = AssetUtils.getAssetColor("SHIB")
            )
        )
        _assets.value = mockAssets


        val totalValueUsd = mockAssets.sumOf { it.totalValueUsd }
        val totalValueInr = mockAssets.sumOf { it.totalValueInr }

        _portfolioData.value = PortfolioData(
            totalValueInr = totalValueInr,
            totalValueUsd = totalValueUsd,
            change24h = 1_545.0,
            changePercent24h = 4.69,
            chartData = generateMockChartData()
        )

        _transactions.value = generateMockTransactions()
        _isLoading.value = false
    }

    private fun generateMockChartData(): List<ChartPoint> {
        val baseValue = _portfolioData.value?.totalValueInr ?: 155_000.0
        val dataPoints = when (_selectedTimeFrame.value) {
            "1D" -> 24   // Hourly data for 1 day
            "1W" -> 7    // Daily data for 1 week
            "1M" -> 30   // Daily data for 1 month
            "3M" -> 90   // Daily data for 3 months
            "1Y" -> 365  // Daily data for 1 year
            else -> 24
        }

        val timeInterval = when (_selectedTimeFrame.value) {
            "1D" -> 3_600_000L    // 1 hour
            "1W" -> 86_400_000L   // 1 day
            "1M" -> 86_400_000L   // 1 day
            "3M" -> 86_400_000L   // 1 day
            "1Y" -> 86_400_000L   // 1 day
            else -> 3_600_000L
        }

        return (0 until dataPoints).map { i ->
            ChartPoint(
                timestamp = System.currentTimeMillis() - (dataPoints - i) * timeInterval,
                value = baseValue + (Random.nextDouble() - 0.5) * baseValue * 0.1
            )
        }.sortedBy { it.timestamp }
    }

    private fun generateMockTransactions(): List<Transaction> {
        val currentTime = System.currentTimeMillis()
        return listOf(
            Transaction(
                id = "1",
                type = TransactionType.RECEIVE,
                currency = "BTC",
                amount = 0.005,
                timestamp = currentTime - 3_600_000L, // 1 hour ago
                status = TransactionStatus.COMPLETED
            ),
            Transaction(
                id = "2",
                type = TransactionType.SEND,
                currency = "ETH",
                amount = 0.2,
                timestamp = currentTime - 7_200_000L, // 2 hours ago
                status = TransactionStatus.COMPLETED
            ),
            Transaction(
                id = "3",
                type = TransactionType.EXCHANGE,
                currency = "LTC",
                amount = 1.5,
                timestamp = currentTime - 14_400_000L, // 4 hours ago
                status = TransactionStatus.COMPLETED
            ),
            Transaction(
                id = "4",
                type = TransactionType.RECEIVE,
                currency = "SHIB",
                amount = 50_000.0,
                timestamp = currentTime - 21_600_000L, // 6 hours ago
                status = TransactionStatus.PENDING
            ),
            Transaction(
                id = "5",
                type = TransactionType.SEND,
                currency = "BTC",
                amount = 0.01,
                timestamp = currentTime - 86_400_000L, // 1 day ago
                status = TransactionStatus.COMPLETED
            )
        ).sortedByDescending { it.timestamp } // Most recent first
    }

    /**
     * Update the selected time frame and refresh chart data
     */
    fun updateTimeFrame(timeFrame: String) {
        if (timeFrame in CryptoConstants.SUPPORTED_TIME_FRAMES) {
            _selectedTimeFrame.value = timeFrame
            _portfolioData.value = _portfolioData.value?.copy(
                chartData = generateMockChartData()
            )
        }
    }

    /**
     * Add a new transaction to the list
     */
    fun addTransaction(transaction: Transaction) {
        val currentTransactions = _transactions.value.orEmpty()
        _transactions.value = (currentTransactions + transaction)
            .sortedByDescending { it.timestamp }

        // Update portfolio data if needed
        refreshPortfolioData()
    }

    /**
     * Add a new asset to the portfolio
     */
    fun addAsset(asset: CryptoAsset) {
        val currentAssets = _assets.value.orEmpty()
        if (currentAssets.none { it.symbol.equals(asset.symbol, ignoreCase = true) }) {
            _assets.value = currentAssets + asset
            refreshPortfolioData()
        }
    }

    /**
     * Update an existing asset's amount
     */
    fun updateAssetAmount(symbol: String, newAmount: Double) {
        val currentAssets = _assets.value.orEmpty()
        _assets.value = currentAssets.map { asset ->
            if (asset.symbol.equals(symbol, ignoreCase = true)) {
                asset.copy(amountHeld = newAmount)
            } else {
                asset
            }
        }
        refreshPortfolioData()
    }

    /**
     * Remove an asset from the portfolio
     */
    fun removeAsset(symbol: String) {
        val currentAssets = _assets.value.orEmpty()
        _assets.value = currentAssets.filterNot {
            it.symbol.equals(symbol, ignoreCase = true)
        }
        refreshPortfolioData()
    }

    /**
     * Refresh portfolio totals based on current assets
     */
    private fun refreshPortfolioData() {
        val assets = _assets.value.orEmpty()
        val totalValueUsd = assets.sumOf { it.totalValueUsd }
        val totalValueInr = assets.sumOf { it.totalValueInr }

        _portfolioData.value = _portfolioData.value?.copy(
            totalValueUsd = totalValueUsd,
            totalValueInr = totalValueInr,
            chartData = generateMockChartData()
        )
    }

    /**
     * Get transactions for a specific asset
     */
    fun getTransactionsForAsset(symbol: String): List<Transaction> {
        return _transactions.value.orEmpty()
            .filter { it.currency.equals(symbol, ignoreCase = true) }
    }

    /**
     * Get portfolio allocation data
     */
    fun getPortfolioAllocation(): List<Pair<String, Double>> {
        val assets = _assets.value.orEmpty()
        val totalValue = assets.sumOf { it.totalValueUsd }

        return if (totalValue > 0) {
            assets.map { asset ->
                asset.symbol to (asset.totalValueUsd / totalValue * 100)
            }.sortedByDescending { it.second }
        } else {
            emptyList()
        }
    }

    fun createPortfolio(name: String) {

    }
}