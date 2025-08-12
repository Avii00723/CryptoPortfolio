package com.example.cryptoportfolio.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.graphicsLayer


@Composable
fun CryptoExchangeApp() {
    var currentScreen by remember { mutableStateOf("main") }

    when (currentScreen) {
        "main" -> MainExchangeScreen(
            onNavigateToExchange = { currentScreen = "exchange" }
        )
        "exchange" -> ExchangeScreen(
            onNavigateBack = { currentScreen = "main" }
        )
    }
}

@Composable
fun MainExchangeScreen(
    onNavigateToExchange: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0A0A0A))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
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

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            LayerEffectCard(onNavigateToExchange)

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                ActionButton(icon = Icons.Default.ArrowUpward)
                ActionButton(icon = Icons.Default.Add)
                ActionButton(icon = Icons.Default.ArrowDownward)
            }

            Column(
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Transactions",
                        color = Color.Gray,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Medium
                    )
                    Text(
                        text = "Last 4 days",
                        color = Color.Gray,
                        fontSize = 14.sp
                    )
                }

                TransactionItem(
                    type = "Receive",
                    date = "20 March",
                    currency = "BTC",
                    amount = "+0.002126",
                    icon = Icons.Default.ArrowDownward
                )

                TransactionItem(
                    type = "Sent",
                    date = "19 March",
                    currency = "ETH",
                    amount = "+0.003126",
                    icon = Icons.Default.ArrowUpward
                )

                TransactionItem(
                    type = "Send",
                    date = "18 March",
                    currency = "LTC",
                    amount = "+0.02126",
                    icon = Icons.Default.ArrowUpward
                )
            }

            Spacer(modifier = Modifier.weight(1f))


        }
    }
}
@Composable
fun LayerEffectCard(
    onNavigateToExchange: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onNavigateToExchange() },
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(0.85f)
                .height(200.dp)
        ) {
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .offset(y = 16.dp)
                    .background(
                        color = Color(0xFF1E1B4B),
                        shape = RoundedCornerShape(24.dp)
                    )
            )

            Box(
                modifier = Modifier
                    .matchParentSize()
                    .offset(y = 8.dp)
                    .background(
                        color = Color(0xFF312E81),
                        shape = RoundedCornerShape(24.dp)
                    )
            )

            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(
                        brush = Brush.linearGradient(
                            colors = listOf(
                                Color(0xFF4A4AFF),
                                Color(0xFF3B82F6)
                            )
                        ),
                        shape = RoundedCornerShape(24.dp)
                    )
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .background(
                                Color.White.copy(alpha = 0.2f),
                                RoundedCornerShape(20.dp)
                            )
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                    ) {
                        Text(
                            text = "INR",
                            color = Color.White,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }

                    Text(
                        text = "1,57,342.05",
                        color = Color.White,
                        fontSize = 36.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "₹1,342",
                            color = Color.White.copy(alpha = 0.8f),
                            fontSize = 14.sp
                        )
                        Text(
                            text = "+4.6%",
                            color = Color(0xFF10B981),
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
fun ActionButton(icon: ImageVector) {
    Box(
        modifier = Modifier
            .size(64.dp)
            .background(Color(0xFF1A1A1A), CircleShape)
            .clickable { },
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = Color.White,
            modifier = Modifier.size(24.dp)
        )
    }
}

@Composable
fun TransactionItem(
    type: String,
    date: String,
    currency: String,
    amount: String,
    icon: ImageVector
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1A1A1A))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .background(Color(0xFF2A2A2A), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(16.dp)
                    )
                }

                Column {
                    Text(
                        text = type,
                        color = Color.White,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium
                    )
                    Text(
                        text = date,
                        color = Color.Gray,
                        fontSize = 14.sp
                    )
                }
            }

            Column(
                horizontalAlignment = Alignment.End
            ) {
                Text(
                    text = currency,
                    color = Color.White,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = amount,
                    color = Color.White,
                    fontSize = 14.sp
                )
            }
        }
    }
}

@Composable
fun BottomNavItem(
    icon: ImageVector,
    label: String,
    isSelected: Boolean
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        if (isSelected) {
            Box(
                modifier = Modifier
                    .background(Color(0xFF4A4AFF), CircleShape)
                    .padding(12.dp)
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = label,
                    tint = Color.White,
                    modifier = Modifier.size(20.dp)
                )
            }
        } else {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = Color.Gray,
                modifier = Modifier.size(20.dp)
            )
        }

        Text(
            text = label,
            color = if (isSelected) Color.White else Color.Gray,
            fontSize = 12.sp
        )
    }
}
@Composable
fun ExchangeScreen(
    onNavigateBack: () -> Unit = {}
) {
    var fromAmount by remember { mutableStateOf("2.640") }
    var fromCurrency by remember { mutableStateOf("ETH") }
    var toCurrency by remember { mutableStateOf("INR") }
    var toAmount by remember { mutableStateOf("4,65,006.44") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0A0A0A))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onNavigateBack) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Back",
                    tint = Color.White,
                    modifier = Modifier.size(24.dp)
                )
            }

            Text(
                text = "Exchange",
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold
            )

            Text(
                text = "Send",
                color = Color.White,
                fontSize = 16.sp,
                modifier = Modifier.clickable { /* Handle send */ }
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            CurrencyBalanceCard(
                currency = fromCurrency,
                balance = fromAmount,
                balanceLabel = "Balance",
                totalBalance = "10,254",
                isFrom = true,
                onAmountChange = { fromAmount = it }
            )

            ExchangeControlsCard(
                onSwapCurrencies = {
                    val tempCurrency = fromCurrency
                    val tempAmount = fromAmount
                    fromCurrency = toCurrency
                    fromAmount = toAmount
                    toCurrency = tempCurrency
                    toAmount = tempAmount
                }
            )

            CurrencyBalanceCard(
                currency = toCurrency,
                balance = toAmount,
                balanceLabel = "Balance",
                totalBalance = "4,35,804",
                isFrom = false
            )

            Button(
                onClick = { /* Handle exchange */ },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4A4AFF)),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text(
                    text = "Exchange",
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }

            ExchangeDetailsCard()

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}


@Composable
fun CurrencyBalanceCard(
    currency: String,
    balance: String,
    balanceLabel: String,
    totalBalance: String,
    isFrom: Boolean,
    onAmountChange: (String) -> Unit = {}
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1A1A1A))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .background(
                                if (currency == "ETH") Color(0xFF627EEA) else Color(0xFF4A4AFF),
                                CircleShape
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = if (currency == "INR") "₹" else currency.first().toString(),
                            color = Color.White,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = currency,
                            color = Color.White,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                        if (isFrom) {
                            Icon(
                                imageVector = Icons.Default.KeyboardArrowDown,
                                contentDescription = "Select currency",
                                tint = Color.Gray,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }

                Text(
                    text = if (isFrom) "Send" else "Receive",
                    color = Color.White,
                    fontSize = 16.sp
                )
            }

            if (isFrom) {
                BasicTextField(
                    value = balance,
                    onValueChange = onAmountChange,
                    textStyle = TextStyle(
                        color = Color.White,
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Bold
                    ),
                    singleLine = true
                )
            } else {
                Text(
                    text = if (currency == "INR") "₹ $balance" else balance,
                    color = Color.White,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = balanceLabel,
                    color = Color.Gray,
                    fontSize = 14.sp
                )
                Text(
                    text = totalBalance,
                    color = Color.Gray,
                    fontSize = 14.sp
                )
            }
        }
    }
}

@Composable
fun ExchangeControlsCard(
    onSwapCurrencies: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center
    ) {
        IconButton(
            onClick = onSwapCurrencies,
            modifier = Modifier
                .background(Color(0xFF1A1A1A), CircleShape)
                .size(48.dp)
        ) {
            Icon(
                imageVector = Icons.Default.SwapVert,
                contentDescription = "Swap",
                tint = Color.White
            )
        }
    }
}

@Composable
fun ExchangeDetailsCard() {
    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        ExchangeDetailRow("Rate", "1 ETH = ₹1,76,138.80")
        ExchangeDetailRow("Spread", "0.2%")
        ExchangeDetailRow("Gas fee", "₹ 422.73")

        HorizontalDivider(
            color = Color(0xFF2A2A2A),
            thickness = 1.dp
        )

        ExchangeDetailRow("You will receive", "₹ 1,75,716.07", isHighlighted = true)
    }
}

@Composable
fun ExchangeDetailRow(
    label: String,
    value: String,
    isHighlighted: Boolean = false
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            color = if (isHighlighted) Color.White else Color.Gray,
            fontSize = 14.sp,
            fontWeight = if (isHighlighted) FontWeight.SemiBold else FontWeight.Normal
        )

        Text(
            text = value,
            color = Color.White,
            fontSize = 14.sp,
            fontWeight = if (isHighlighted) FontWeight.SemiBold else FontWeight.Normal
        )
    }
}