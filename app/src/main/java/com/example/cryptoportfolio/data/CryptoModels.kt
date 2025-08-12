package com.example.cryptoportfolio.data

import androidx.compose.ui.graphics.Color

data class CryptoAsset(
    val symbol: String,        // e.g., "BTC", "ETH"
    val name: String,          // e.g., "Bitcoin", "Ethereum"
    val amountHeld: Double,    // Amount of this asset held
    val priceUsd: Double,      // Current price in USD
    val priceInr: Double,      // Current price in INR
    val changePercent24h: Double, // 24h price change percentage
    val iconColor: Color       // Color for the asset icon
) {
    /**
     * Calculate total value in USD
     */
    val totalValueUsd: Double
        get() = amountHeld * priceUsd

    /**
     * Calculate total value in INR
     */
    val totalValueInr: Double
        get() = amountHeld * priceInr
}

/**
 * Represents a transaction in the portfolio
 */
data class Transaction(
    val id: String,
    val type: TransactionType,
    val currency: String,      // Asset symbol (BTC, ETH, etc.)
    val amount: Double,        // Transaction amount
    val timestamp: Long,       // Transaction timestamp in milliseconds
    val status: TransactionStatus = TransactionStatus.COMPLETED
)

/**
 * Types of transactions supported
 */
enum class TransactionType {
    RECEIVE,    // Received crypto
    SEND,       // Sent crypto
    EXCHANGE    // Exchange between different cryptos
}

/**
 * Status of a transaction
 */
enum class TransactionStatus {
    COMPLETED,
    PENDING,
    FAILED
}

/**
 * Portfolio overview data
 */
data class PortfolioData(
    val totalValueInr: Double,
    val totalValueUsd: Double,
    val change24h: Double,          // Absolute change in last 24h
    val changePercent24h: Double,   // Percentage change in last 24h
    val chartData: List<ChartPoint>
)

/**
 * Data point for portfolio value chart
 */
data class ChartPoint(
    val timestamp: Long,
    val value: Double
)

/**
 * Utility functions for transaction formatting
 */
object TransactionUtils {
    /**
     * Format transaction date from timestamp
     */
    fun formatTransactionDate(timestamp: Long): String {
        val now = System.currentTimeMillis()
        val diff = now - timestamp

        return when {
            diff < 3600000 -> "${diff / 60000}m ago"  // Less than 1 hour
            diff < 86400000 -> "${diff / 3600000}h ago" // Less than 1 day
            diff < 604800000 -> "${diff / 86400000}d ago" // Less than 1 week
            else -> {
                val date = java.util.Date(timestamp)
                java.text.SimpleDateFormat("MMM dd", java.util.Locale.getDefault()).format(date)
            }
        }
    }

    /**
     * Format transaction amount with proper sign
     */
    fun formatTransactionAmount(transaction: Transaction): String {
        val sign = when (transaction.type) {
            TransactionType.RECEIVE -> "+"
            TransactionType.SEND -> "-"
            TransactionType.EXCHANGE -> "±"
        }
        return "$sign${transaction.amount}"
    }

    /**
     * Get transaction amount color based on type
     */
    fun getTransactionAmountColor(type: TransactionType): Color {
        return when (type) {
            TransactionType.RECEIVE -> Color(0xFF00C853) // Green
            TransactionType.SEND -> Color(0xFFFF1744)    // Red
            TransactionType.EXCHANGE -> Color(0xFFFF9800) // Orange
        }
    }
}

/**
 * Asset utility functions
 */
object AssetUtils {
    /**
     * Get asset symbol for display (Unicode or text)
     */
    fun getAssetSymbol(symbol: String): String {
        return when (symbol.uppercase()) {
            "BTC" -> "₿"
            "ETH" -> "Ξ"
            "LTC" -> "Ł"
            "SHIB" -> "🐕"
            "ADA" -> "₳"
            "DOT" -> "●"
            "LINK" -> "🔗"
            "XRP" -> "◊"
            "SOL" -> "◎"
            "MATIC" -> "◈"
            else -> symbol.take(2).uppercase()
        }
    }

    /**
     * Get asset color based on symbol
     */
    fun getAssetColor(symbol: String): Color {
        return when (symbol.uppercase()) {
            "BTC" -> Color(0xFFF7931A)  // Bitcoin Orange
            "ETH" -> Color(0xFF627EEA)  // Ethereum Blue
            "LTC" -> Color(0xFFBFBFBF)  // Litecoin Silver
            "SHIB" -> Color(0xFFFFA409) // Shiba Orange
            else -> Color(0xFF888888)   // Default Gray
        }
    }
}

/**
 * Constants for the app
 */
object CryptoConstants {
    const val USD_TO_INR_RATE = 84.12 // Approximate conversion rate

    val SUPPORTED_TIME_FRAMES = listOf("1D", "1W", "1M", "3M", "1Y", "ALL")

    const val TRANSACTION_DATE_FORMAT = "MMM dd, yyyy HH:mm"
    const val CHART_DATE_FORMAT = "HH:mm"
}