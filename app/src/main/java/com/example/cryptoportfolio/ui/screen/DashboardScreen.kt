package com.example.cryptoportfolio.ui.screen

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cryptoportfolio.R
import com.example.cryptoportfolio.data.*
import com.example.cryptoportfolio.viewmodel.CryptoViewModel
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.*
import kotlin.math.roundToInt

@Composable
fun PortfolioDashboardScreen(
    viewModel: CryptoViewModel,
    onNavigateToExchange: () -> Unit = {},
    onNavigateToAssets: () -> Unit = {},
    onNavigateToTransactions: () -> Unit = {}
) {
    val portfolioData by viewModel.portfolioData.observeAsState()
    val assets by viewModel.assets.observeAsState(emptyList())
    val transactions by viewModel.transactions.observeAsState(emptyList())
    val selectedTimeFrame by viewModel.selectedTimeFrame.observeAsState("1D")
    val isLoading by viewModel.isLoading.observeAsState(false)

    val geistMono = FontFamily(
        Font(R.font.leniamonodemoregular, weight = FontWeight.Normal)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0A0A0A))
    ) {
        if (isLoading) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(
                    color = Color(0xFF4A4AFF),
                    modifier = Modifier.size(48.dp)
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                item {
                    Spacer(modifier = Modifier.height(8.dp))
                }

                item {
                    PortfolioValueCard(
                        portfolioData = portfolioData,
                        selectedTimeFrame = selectedTimeFrame,
                        fontFamily = geistMono
                    )
                }

                item {
                    PortfolioChartCard(
                        portfolioData = portfolioData,
                        selectedTimeFrame = selectedTimeFrame,
                        onTimeFrameSelected = { viewModel.updateTimeFrame(it) }
                    )
                }

                item {
                    AssetsList(
                        assets = assets,
                        onViewAllClick = onNavigateToAssets
                    )
                }

                item {
                    com.example.cryptoportfolio.ui.components.RecentTransactions(
                        transactions = transactions,
                        modifier = Modifier.fillMaxWidth(),
                        showAll = false
                    )
                }

                item {
                    Spacer(modifier = Modifier.height(100.dp))
                }
            }
        }
    }
}

@Composable
fun PortfolioValueCard(
    portfolioData: PortfolioData?,
    selectedTimeFrame: String,
    fontFamily: FontFamily
) {
    var selectedCurrency by remember { mutableStateOf("currency") } // "currency" or "bitcoin"

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        shape = RoundedCornerShape(24.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFF0A0A0A),
                            Color(0xFF4A4AFF),
                        )
                    )
                )
                .clip(RoundedCornerShape(24.dp))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        start = 24.dp,
                        end = 24.dp,
                        top = 24.dp,
                        bottom = 32.dp
                    )
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Menu,
                            contentDescription = "Menu",
                            tint = Color.White,
                            modifier = Modifier.size(24.dp)
                        )

                        Icon(
                            imageVector = Icons.Default.Notifications,
                            contentDescription = "Notifications",
                            tint = Color.White,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Portfolio Value",
                            color = Color.White.copy(alpha = 0.9f),
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Normal,
                            fontFamily = fontFamily
                        )
                        Icon(
                            imageVector = Icons.Default.KeyboardArrowRight,
                            contentDescription = "Arrow",
                            tint = Color.White.copy(alpha = 0.9f),
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    Row(
                        modifier = Modifier
                            .background(
                                Color.Black.copy(alpha = 0.4f),
                                RoundedCornerShape(24.dp)
                            )
                            .padding(4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .background(
                                    if (selectedCurrency == "currency")
                                        Color.Blue.copy(alpha = 0.8f)
                                    else
                                        Color.Transparent,
                                    RoundedCornerShape(20.dp)
                                )
                                .clickable { selectedCurrency = "currency" },
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.AttachMoney,
                                contentDescription = "Currency",
                                tint = if (selectedCurrency == "currency")
                                    Color.White
                                else
                                    Color.White.copy(alpha = 0.6f),
                                modifier = Modifier.size(18.dp)
                            )
                        }

                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .background(
                                    if (selectedCurrency == "bitcoin")
                                        Color.Blue.copy(alpha = 0.8f)
                                    else
                                        Color.Transparent,
                                    RoundedCornerShape(20.dp)
                                )
                                .clickable { selectedCurrency = "bitcoin" },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "₿",
                                color = if (selectedCurrency == "bitcoin")
                                    Color.White
                                else
                                    Color.White.copy(alpha = 0.6f),
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))

                val displayValue = if (selectedCurrency == "currency") {
                    "₹${formatCurrency(portfolioData?.totalValueInr ?: 157342.05)}"
                } else {
                    "${String.format("%.6f", (portfolioData?.totalValueUsd ?: 1876.32) / 65420.18)} BTC"
                }

                Text(
                    text = displayValue,
                    color = Color.White,
                    fontSize = 40.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = (-1.5).sp,
                    lineHeight = 52.sp
                )

                portfolioData?.let { data ->
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = if (data.changePercent24h >= 0)
                                Icons.Default.TrendingUp else Icons.Default.TrendingDown,
                            contentDescription = null,
                            tint = if (data.changePercent24h >= 0)
                                Color(0xFF00C853) else Color(0xFFFF1744),
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "${if (data.changePercent24h >= 0) "+" else ""}${String.format("%.2f", data.changePercent24h)}% (${formatCurrency(data.change24h)})",
                            color = if (data.changePercent24h >= 0)
                                Color(0xFF00C853) else Color(0xFFFF1744),
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ActionButtonsRow(
    onExchangeClick: () -> Unit,
    onBuyClick: () -> Unit,
    onSendClick: () -> Unit,
    onReceiveClick: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        ActionButton(
            icon = Icons.Default.ArrowUpward,
            label = "Send",
            onClick = onSendClick
        )
        ActionButton(
            icon = Icons.Default.Add,
            label = "Buy",
            onClick = onBuyClick,
            isPrimary = true
        )
        ActionButton(
            icon = Icons.Default.ArrowDownward,
            label = "Receive",
            onClick = onReceiveClick
        )
        ActionButton(
            icon = Icons.Default.SwapHoriz,
            label = "Exchange",
            onClick = onExchangeClick
        )
    }
}

@Composable
fun ActionButton(
    icon: ImageVector,
    label: String,
    onClick: () -> Unit,
    isPrimary: Boolean = false
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable { onClick() }
    ) {
        Card(
            modifier = Modifier.size(56.dp),
            colors = CardDefaults.cardColors(
                containerColor = if (isPrimary) Color(0xFF4A4AFF) else Color(0xFF2A2A2A)
            ),
            shape = CircleShape,
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = label,
                    tint = Color.White,
                    modifier = Modifier.size(24.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = label,
            color = Color.White,
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
fun TimeFrameSelector(
    selectedTimeFrame: String,
    onTimeFrameSelected: (String) -> Unit
) {
    val timeFrames = CryptoConstants.SUPPORTED_TIME_FRAMES

    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.padding(bottom = 16.dp)
    ) {
        items(timeFrames) { timeFrame ->
            val isSelected = timeFrame == selectedTimeFrame

            Text(
                text = timeFrame,
                color = if (isSelected) Color.White else Color.White.copy(alpha = 0.6f),
                fontSize = 14.sp,
                fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
                modifier = Modifier
                    .clickable { onTimeFrameSelected(timeFrame) }
                    .background(
                        if (isSelected) Color.White.copy(alpha = 0.2f) else Color.Transparent,
                        RoundedCornerShape(20.dp)
                    )
                    .padding(horizontal = 16.dp, vertical = 8.dp)
            )
        }
    }
}

@Composable
fun PortfolioChartCard(
    portfolioData: PortfolioData?,
    selectedTimeFrame: String,
    onTimeFrameSelected: (String) -> Unit
) {
    val chartData = remember(portfolioData, selectedTimeFrame) {
        portfolioData?.chartData?.let { data ->
            data.takeLast(24).mapIndexed { index, point ->
                ChartPoint(
                    date = SimpleDateFormat("MMM dd", Locale.getDefault()).format(Date(point.timestamp)),
                    value = point.value.toFloat(),
                    barHeight = (index % 4 + 1) * 0.2f
                )
            }
        } ?: generateSampleChartData()
    }

    var selectedPointIndex by remember { mutableStateOf(chartData.size - 1) }
    val selectedPoint = chartData.getOrNull(selectedPointIndex) ?: chartData.last()

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(320.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1A1A1A)),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
        ) {
            TimeFrameSelector(
                selectedTimeFrame = selectedTimeFrame,
                onTimeFrameSelected = onTimeFrameSelected
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column {
                    Text(
                        text = selectedPoint.date,
                        color = Color.Gray,
                        fontSize = 12.sp
                    )
                    Text(
                        text = "₹${formatCurrency(selectedPoint.value.toDouble())}",
                        color = Color.White,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }

                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .background(Color(0xFF00FF88), CircleShape)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                Canvas(
                    modifier = Modifier
                        .fillMaxSize()
                        .pointerInput(Unit) {
                            detectTapGestures { offset ->
                                val width = size.width.toFloat()
                                val pointSpacing = width / (chartData.size - 1)
                                val clickedIndex = (offset.x / pointSpacing).roundToInt()
                                    .coerceIn(0, chartData.size - 1)
                                selectedPointIndex = clickedIndex
                            }
                        }

                ) {
                    val width = size.width
                    val height = size.height

                    if (chartData.isNotEmpty()) {
                        val minValue = chartData.minOf { it.value }
                        val maxValue = chartData.maxOf { it.value }
                        val valueRange = maxValue - minValue

                        val barWidth = width / chartData.size * 0.6f
                        val barSpacing = width / (chartData.size - 1)

                        chartData.forEachIndexed { index, point ->
                            val x = index * barSpacing
                            val barHeight = point.barHeight * height * 0.6f

                            drawRect(
                                color = Color(0xFF404040).copy(alpha = 0.3f),
                                topLeft = Offset(x - barWidth / 2, height - barHeight),
                                size = Size(barWidth, barHeight)
                            )
                        }

                        val linePoints = chartData.mapIndexed { index, point ->
                            val x = (index.toFloat() / (chartData.size - 1)) * width
                            val normalizedValue = if (valueRange > 0) (point.value - minValue) / valueRange else 0.5f
                            val y = height - (normalizedValue * height * 0.7f) - (height * 0.15f)
                            Offset(x, y)
                        }

                        val path = Path()
                        if (linePoints.isNotEmpty()) {
                            path.moveTo(linePoints[0].x, linePoints[0].y)

                            for (i in 1 until linePoints.size) {
                                val prev = linePoints[i - 1]
                                val current = linePoints[i]
                                val controlPoint1 = Offset(
                                    prev.x + (current.x - prev.x) * 0.3f,
                                    prev.y
                                )
                                val controlPoint2 = Offset(
                                    current.x - (current.x - prev.x) * 0.3f,
                                    current.y
                                )
                                path.cubicTo(
                                    controlPoint1.x, controlPoint1.y,
                                    controlPoint2.x, controlPoint2.y,
                                    current.x, current.y
                                )
                            }
                        }

                        drawPath(
                            path = path,
                            color = Color(0xFF00FF88),
                            style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round)
                        )

                        linePoints.forEachIndexed { index, point ->
                            val isSelected = index == selectedPointIndex
                            val outerRadius = if (isSelected) 10.dp.toPx() else 6.dp.toPx()
                            val innerRadius = if (isSelected) 4.dp.toPx() else 3.dp.toPx()

                            drawCircle(
                                color = Color.White,
                                radius = outerRadius,
                                center = point
                            )
                            drawCircle(
                                color = Color(0xFF00FF88),
                                radius = innerRadius,
                                center = point
                            )
                        }

                        if (selectedPointIndex < linePoints.size) {
                            val selectedPointOffset = linePoints[selectedPointIndex]
                            drawLine(
                                color = Color.White.copy(alpha = 0.3f),
                                start = Offset(selectedPointOffset.x, 0f),
                                end = Offset(selectedPointOffset.x, height),
                                strokeWidth = 1.dp.toPx()
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun AssetsList(
    assets: List<CryptoAsset>,
    onViewAllClick: () -> Unit = {}
) {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Top Assets",
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold
            )


        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            val displayAssets = assets.take(2).ifEmpty {
                listOf(
                    CryptoAsset("BTC", "Bitcoin", 0.015, 65420.18, 5460006.44, 3.2, Color(0xFFF7931A)),
                    CryptoAsset("ETH", "Ethereum", 0.5, 3142.60, 262108.07, 8.1, Color(0xFF627EEA))
                )
            }

            displayAssets.forEach { asset ->
                AssetSummaryCard(
                    asset = asset,
                    modifier = Modifier.width(200.dp)
                )
            }
        }
    }
}

@Composable
fun AssetSummaryCard(
    asset: CryptoAsset,
    modifier: Modifier = Modifier
) {
    val isPositive = asset.changePercent24h >= 0

    Card(
        modifier = modifier.height(140.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1A1A1A)),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .background(asset.iconColor, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    val symbol = when (asset.symbol) {
                        "BTC" -> "₿"
                        "ETH" -> "Ξ"
                        "LTC" -> "Ł"
                        else -> asset.symbol.first().toString()
                    }
                    Text(
                        text = symbol,
                        color = Color.White,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Text(
                    text = asset.symbol,
                    color = Color.Gray,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium
                )
            }

            Column {
                Text(
                    text = asset.name,
                    color = Color.White,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    maxLines = 1
                )

                Spacer(modifier = Modifier.height(4.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Bottom
                ) {
                    Text(
                        text = "₹${formatCurrency(asset.totalValueInr)}",
                        color = Color.White,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold
                    )

                    Text(
                        text = "${if (isPositive) "+" else ""}${String.format("%.1f", asset.changePercent24h)}%",
                        color = if (isPositive) Color(0xFF00C853) else Color(0xFFFF1744),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

data class ChartPoint(
    val date: String,
    val value: Float,
    val barHeight: Float
)

fun formatCurrency(amount: Double): String {
    return NumberFormat.getNumberInstance(Locale("en", "IN")).format(amount)
}

fun generateSampleChartData(): List<ChartPoint> {
    return listOf(
        ChartPoint("Mar 18", 125000f, 0.6f),
        ChartPoint("Mar 19", 135000f, 0.8f),
        ChartPoint("Mar 20", 128000f, 0.4f),
        ChartPoint("Mar 21", 140000f, 0.7f),
        ChartPoint("Mar 22", 132000f, 0.5f),
        ChartPoint("Mar 23", 138000f, 0.6f),
        ChartPoint("Mar 24", 142340f, 0.9f),
        ChartPoint("Mar 25", 145000f, 0.3f)
    )
}