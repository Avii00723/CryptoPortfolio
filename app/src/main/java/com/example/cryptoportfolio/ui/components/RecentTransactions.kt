package com.example.cryptoportfolio.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cryptoportfolio.data.*

@Composable
fun RecentTransactions(
    transactions: List<Transaction>,
    modifier: Modifier = Modifier,
    showAll: Boolean = false
) {
    val sampleTransactions = listOf(
        Transaction(
            id = "sample1",
            type = TransactionType.RECEIVE,
            currency = "BTC",
            amount = 0.002126,
            timestamp = System.currentTimeMillis() - 86400000L,
            status = TransactionStatus.COMPLETED
        ),
        Transaction(
            id = "sample2",
            type = TransactionType.SEND,
            currency = "ETH",
            amount = 0.75,
            timestamp = System.currentTimeMillis() - 2 * 86400000L,
            status = TransactionStatus.COMPLETED
        ),
        Transaction(
            id = "sample3",
            type = TransactionType.RECEIVE,
            currency = "BTC",
            amount = 0.005678,
            timestamp = System.currentTimeMillis() - 3 * 86400000L,
            status = TransactionStatus.COMPLETED
        ),
        Transaction(
            id = "sample4",
            type = TransactionType.EXCHANGE,
            currency = "LTC",
            amount = 2.5,
            timestamp = System.currentTimeMillis() - 4 * 86400000L,
            status = TransactionStatus.PENDING
        )
    )

    val displayTransactions = if (transactions.isNotEmpty()) {
        if (showAll) transactions else transactions.take(4)
    } else {
        sampleTransactions
    }

    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1A1A1A)),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Recent Transactions",
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold
                )
                if (!showAll && transactions.size > 4) {

                } else {
                    Text(
                        text = "Last ${displayTransactions.size} transactions",
                        color = Color.Gray,
                        fontSize = 12.sp
                    )
                }
            }

            if (displayTransactions.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "No transactions yet",
                            color = Color.Gray,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Medium
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Your transactions will appear here",
                            color = Color.Gray.copy(alpha = 0.7f),
                            fontSize = 12.sp
                        )
                    }
                }
            } else {
                Spacer(modifier = Modifier.height(16.dp))

                displayTransactions.forEachIndexed { index, transaction ->
                    TransactionItem(transaction)
                    if (index != displayTransactions.lastIndex) {
                        Spacer(modifier = Modifier.height(12.dp))
                    }
                }
            }
        }
    }
}

@Composable
fun TransactionItem(
    transaction: Transaction,
    modifier: Modifier = Modifier
) {
    val assetColor = AssetUtils.getAssetColor(transaction.currency)
    val amountColor = TransactionUtils.getTransactionAmountColor(transaction.type)

    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF252525)),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .background(assetColor, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = AssetUtils.getAssetSymbol(transaction.currency),
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Column {
                        Text(
                            text = transaction.type.name.lowercase()
                                .replaceFirstChar { it.uppercase() },
                            color = Color.White,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Medium
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = TransactionUtils.formatTransactionDate(transaction.timestamp),
                            color = Color.Gray,
                            fontSize = 12.sp
                        )
                    }

                    Column(horizontalAlignment = Alignment.End) {
                        Text(
                            text = transaction.currency.uppercase(),
                            color = Color.Gray,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = TransactionUtils.formatTransactionAmount(transaction),
                                color = amountColor,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.SemiBold
                            )

                            if (transaction.status == TransactionStatus.PENDING) {
                                Spacer(modifier = Modifier.width(8.dp))
                                Box(
                                    modifier = Modifier
                                        .size(8.dp)
                                        .background(
                                            Color(0xFFFF9800),
                                            CircleShape
                                        )
                                )
                            } else if (transaction.status == TransactionStatus.FAILED) {
                                Spacer(modifier = Modifier.width(8.dp))
                                Box(
                                    modifier = Modifier
                                        .size(8.dp)
                                        .background(
                                            Color(0xFFFF1744),
                                            CircleShape
                                        )
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun TransactionsList(
    transactions: List<Transaction>,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        transactions.forEachIndexed { index, transaction ->
            TransactionItem(transaction)
            if (index != transactions.lastIndex) {
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}