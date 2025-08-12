package com.example.cryptoportfolio.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.FolderOpen
import androidx.compose.material.icons.filled.InsertChartOutlined
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material.icons.filled.PieChart
import androidx.compose.material.icons.filled.Receipt
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material.icons.outlined.AccountBalanceWallet
import androidx.compose.material.icons.outlined.InsertChartOutlined
import androidx.compose.material.icons.outlined.PieChart
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material.icons.outlined.TrendingUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import com.example.cryptoportfolio.data.Transaction
import com.example.cryptoportfolio.data.TransactionStatus
import com.example.cryptoportfolio.data.TransactionType
import com.example.cryptoportfolio.ui.screen.CryptoExchangeApp
import com.example.cryptoportfolio.ui.screen.ExchangeScreen
import com.example.cryptoportfolio.ui.screen.PortfolioDashboardScreen
import com.example.cryptoportfolio.viewmodel.CryptoViewModel
import java.util.UUID

data class NavItem(
    val route: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val label: String
)

data class QuickAction(
    val label: String,
    val icon: ImageVector,
    val onClick: () -> Unit
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UnifiedBottomNavigation(
    currentRoute: String,
    onNavigate: (String) -> Unit,
    onAddTransaction: () -> Unit = {},
    onAddCoin: () -> Unit = {},
    onAddPortfolio: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val navItems = listOf(
        NavItem("analytics", Icons.Filled.TrendingUp, Icons.Outlined.TrendingUp, "Analytics"),
        NavItem("exchange", Icons.Filled.Refresh, Icons.Outlined.Refresh, "Exchange"),
        NavItem("Record", Icons.Filled.InsertChartOutlined, Icons.Outlined.InsertChartOutlined, "Record"),
        NavItem("wallet", Icons.Filled.AccountBalanceWallet, Icons.Outlined.AccountBalanceWallet, "Wallet")
    )

    var showQuickActions by remember { mutableStateOf(false) }
    var isPressed by remember { mutableStateOf(false) }
    val haptic = LocalHapticFeedback.current

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(100.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color.Transparent,
                            Color(0x1A4A4AFF),
                            Color(0x404A4AFF),
                            Color(0x804A4AFF),
                            Color(0xFF1A1A1A)
                        )
                    )
                )
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color.Transparent,
                            Color(0x304A4AFF).copy(alpha = 0.3f),
                            Color(0x604A4AFF).copy(alpha = 0.5f)
                        )
                    )
                )
                .blur(20.dp)
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
                .align(Alignment.BottomCenter)
                .padding(horizontal = 20.dp, vertical = 16.dp)
        ) {
            AnimatedVisibility(
                visible = showQuickActions,
                enter = fadeIn(tween(200)) + scaleIn(tween(200)),
                exit = fadeOut(tween(200)) + scaleOut(tween(200)),
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .offset(y = (-80).dp, x = (-8).dp)
                    .zIndex(10f)
            ) {
                QuickActionsMenu(
                    onAddTransaction = {
                        onAddTransaction()
                        showQuickActions = false
                        isPressed = false
                    },
                    onAddCoin = {
                        onAddCoin()
                        showQuickActions = false
                        isPressed = false
                    },
                    onAddPortfolio = {
                        onAddPortfolio()
                        showQuickActions = false
                        isPressed = false
                    }
                )
            }

            Row(
                modifier = Modifier.fillMaxSize(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    modifier = Modifier
                        .weight(1f)
                        .height(60.dp)
                        .clip(RoundedCornerShape(24.dp))
                        .border(
                            1.dp,
                            Color.White.copy(alpha = 0.2f),
                            RoundedCornerShape(24.dp)
                        )
                        .background(
                            brush = Brush.horizontalGradient(
                                colors = listOf(
                                    Color.Black.copy(alpha = 0.8f),
                                    Color(0xFF1A1A1A).copy(alpha = 0.9f),
                                    Color.Black.copy(alpha = 0.8f)
                                )
                            )
                        ),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    navItems.forEach { item ->
                        val isSelected = currentRoute == item.route
                        NavItemComponent(
                            item = item,
                            isSelected = isSelected,
                            onClick = {
                                onNavigate(item.route)
                                haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                            },
                            modifier = Modifier.weight(1f)
                        )
                    }

                }

                Spacer(modifier = Modifier.width(12.dp))

                if (currentRoute == "analytics") {
                    UnifiedFloatingActionButton(
                        onClick = {
                            isPressed = !isPressed
                            showQuickActions = !showQuickActions
                            haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                        },
                        isPressed = isPressed
                    )
                }
            }

            if (showQuickActions) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .offset(y = (-16).dp)
                        .background(Color.Transparent)
                        .clickable {
                            showQuickActions = false
                            isPressed = false
                        }
                        .zIndex(5f)
                )
            }
        }
    }
}

@Composable
private fun NavItemComponent(
    item: NavItem,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val backgroundColor by animateColorAsState(
        targetValue = if (isSelected) Color(0xFF4A4AFF) else Color.Transparent,
        animationSpec = tween(200)
    )
    val iconColor by animateColorAsState(
        targetValue = if (isSelected) Color.White else Color.White.copy(alpha = 0.6f),
        animationSpec = tween(200)
    )
    val textColor = if (isSelected) Color.White else Color.Gray

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(50))
            .clickable { onClick() }
            .background(backgroundColor)
            .padding(vertical = 6.dp, horizontal = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = if (isSelected) item.selectedIcon else item.unselectedIcon,
                contentDescription = item.label,
                tint = iconColor,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = item.label,
                color = textColor,
                fontWeight = FontWeight.Medium,
                fontSize = 10.sp
            )
        }
    }
}

@Composable
fun CryptoAppWithNavigation(viewModel: CryptoViewModel) {
    var currentRoute by remember { mutableStateOf("analytics") }
    var showAddTransactionDialog by remember { mutableStateOf(false) }
    var showAddCoinDialog by remember { mutableStateOf(false) }
    var showCreatePortfolioDialog by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize()) {
        when (currentRoute) {
            "analytics" -> PortfolioDashboardScreen(
                viewModel = viewModel,
                onNavigateToExchange = { currentRoute = "exchange" }
            )
            "exchange" -> CryptoExchangeApp()
            "Record" -> AnalyticsScreen()
            "wallet" -> WalletScreen()
        }

        UnifiedBottomNavigation(
            currentRoute = currentRoute,
            onNavigate = { route -> currentRoute = route },
            onAddTransaction = { showAddTransactionDialog = true },
            onAddCoin = { showAddCoinDialog = true },
            onAddPortfolio = { showCreatePortfolioDialog = true },
            modifier = Modifier.align(Alignment.BottomCenter)
        )

        if (showAddTransactionDialog) {
            AddTransactionDialog(
                onDismiss = { showAddTransactionDialog = false },
                onConfirm = { tx ->
                    viewModel.addTransaction(tx)
                    showAddTransactionDialog = false
                }
            )
        }
        if (showAddCoinDialog) {
            AddCoinDialog(
                onDismiss = { showAddCoinDialog = false },
                onConfirm = { symbol ->
                    showAddCoinDialog = false
                }
            )
        }
        if (showCreatePortfolioDialog) {
            CreatePortfolioDialog(
                onDismiss = { showCreatePortfolioDialog = false },
                onConfirm = { name ->
                    viewModel.createPortfolio(name)
                    showCreatePortfolioDialog = false
                }
            )
        }
    }
}

@Composable
fun UnifiedFloatingActionButton(
    onClick: () -> Unit,
    isPressed: Boolean = false
) {
    val rotationAngle by animateFloatAsState(
        targetValue = if (isPressed) 45f else 0f,
        animationSpec = tween(300, easing = FastOutSlowInEasing),
        label = "rotation"
    )
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.95f else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessHigh
        ),
        label = "scale"
    )

    Box(
        modifier = Modifier
            .size(48.dp)
            .scale(scale)
            .clip(CircleShape)
            .border(1.dp, Color.White.copy(alpha = 0.2f), CircleShape)
            .background(
                brush = Brush.radialGradient(
                    colors = listOf(
                        Color.White,
                        Color.White.copy(alpha = 0.9f)
                    )
                )
            )
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = Icons.Filled.Add,
            contentDescription = if (isPressed) "Close" else "Add",
            tint = Color(0xFF4A4AFF),
            modifier = Modifier
                .size(20.dp)
                .rotate(rotationAngle)
        )
    }
}

@Composable
private fun QuickActionsMenu(
    onAddTransaction: () -> Unit,
    onAddCoin: () -> Unit,
    onAddPortfolio: () -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalAlignment = Alignment.End
    ) {
        val quickActions = listOf(
            QuickAction("Add Transaction", Icons.Filled.Receipt, onAddTransaction),
            QuickAction("Add Coin", Icons.Filled.MonetizationOn, onAddCoin),
            QuickAction("New Portfolio", Icons.Filled.FolderOpen, onAddPortfolio)
        )
        quickActions.forEach { action -> QuickActionButton(action) }
    }
}

@Composable
private fun QuickActionButton(action: QuickAction) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier
            .clip(RoundedCornerShape(16.dp))
            .background(
                brush = Brush.horizontalGradient(
                    colors = listOf(
                        Color.Black.copy(alpha = 0.9f),
                        Color(0xFF1A1A1A).copy(alpha = 0.95f)
                    )
                )
            )
            .border(1.dp, Color.White.copy(alpha = 0.15f), RoundedCornerShape(16.dp))
            .clickable { action.onClick() }
            .padding(horizontal = 12.dp, vertical = 8.dp)
    ) {
        Text(
            text = action.label,
            color = Color.White,
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium
        )
        Box(
            modifier = Modifier
                .size(24.dp)
                .background(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            Color(0xFF4A4AFF),
                            Color(0xFF3A3AEF)
                        )
                    ),
                    shape = CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = action.icon,
                contentDescription = action.label,
                tint = Color.White,
                modifier = Modifier.size(12.dp)
            )
        }
    }
}

@Composable
fun CreatePortfolioDialog(
    onDismiss: () -> Unit,
    onConfirm: (String) -> Unit
) {
    var name by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = Color(0xFF1A1A1A),
        title = { Text("Create New Portfolio", color = Color.White) },
        text = {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Portfolio name", color = Color.White.copy(0.8f)) },
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    focusedBorderColor = Color(0xFF4A4AFF),
                    unfocusedBorderColor = Color.Gray
                )
            )
        },
        confirmButton = {
            TextButton(
                onClick = { if (name.isNotBlank()) onConfirm(name.trim()) }
            ) { Text("Create", color = Color(0xFF4A4AFF)) }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel", color = Color.Gray) }
        }
    )
}

@Composable
fun AddCoinDialog(
    onDismiss: () -> Unit,
    onConfirm: (String) -> Unit
) {
    var symbol by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = Color(0xFF1A1A1A),
        title = { Text("Add Coin to Watchlist", color = Color.White) },
        text = {
            OutlinedTextField(
                value = symbol,
                onValueChange = { symbol = it.uppercase() },
                label = { Text("Symbol (e.g., BTC, ETH)", color = Color.White.copy(0.8f)) },
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    focusedBorderColor = Color(0xFF4A4AFF),
                    unfocusedBorderColor = Color.Gray
                )
            )
        },
        confirmButton = {
            TextButton(
                onClick = { if (symbol.isNotBlank()) onConfirm(symbol.trim()) }
            ) { Text("Add", color = Color(0xFF4A4AFF)) }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel", color = Color.Gray) }
        }
    )
}

@Composable
fun AddTransactionDialog(
    onDismiss: () -> Unit,
    onConfirm: (Transaction) -> Unit
) {
    var typeExpanded by remember { mutableStateOf(false) }
    var type by remember { mutableStateOf(TransactionType.RECEIVE) }
    var symbol by remember { mutableStateOf("") }
    var amountText by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = Color(0xFF1A1A1A),
        title = { Text("Add Transaction", color = Color.White) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Box {
                    ElevatedCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { typeExpanded = true }
                    ) {
                        Text(
                            text = "Type: ${type.name}",
                            modifier = Modifier.padding(12.dp),
                            color = Color.White
                        )
                    }
                    DropdownMenu(
                        expanded = typeExpanded,
                        onDismissRequest = { typeExpanded = false }
                    ) {
                        TransactionType.values().forEach { t ->
                            DropdownMenuItem(
                                text = { Text(t.name) },
                                onClick = {
                                    type = t
                                    typeExpanded = false
                                }
                            )
                        }
                    }
                }

                OutlinedTextField(
                    value = symbol,
                    onValueChange = { symbol = it.uppercase() },
                    label = { Text("Symbol (e.g., BTC)", color = Color.White.copy(0.8f)) },
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedBorderColor = Color(0xFF4A4AFF),
                        unfocusedBorderColor = Color.Gray
                    )
                )

                OutlinedTextField(
                    value = amountText,
                    onValueChange = { amountText = it },
                    label = { Text("Amount", color = Color.White.copy(0.8f)) },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedBorderColor = Color(0xFF4A4AFF),
                        unfocusedBorderColor = Color.Gray
                    )
                )
            }
        },
        confirmButton = {
            TextButton(onClick = {
                val amount = amountText.toDoubleOrNull()
                if (symbol.isNotBlank() && amount != null && amount > 0.0) {
                    onConfirm(
                        Transaction(
                            id = UUID.randomUUID().toString(),
                            type = type,
                            amount = amount,
                            timestamp = System.currentTimeMillis(),
                            status = TransactionStatus.COMPLETED,
                            currency = TODO()
                        )
                    )
                }
            }) { Text("Add", color = Color(0xFF4A4AFF)) }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel", color = Color.Gray) }
        }
    )
}

@Composable
fun WalletScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0A0A0A)),
        contentAlignment = Alignment.Center
    ) {
        Text(
            "Wallet Screen",
            color = Color.White,
            fontSize = 22.sp,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun AnalyticsScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0A0A0A)),
        contentAlignment = Alignment.Center
    ) {
        Text(
            "Analytics Screen",
            color = Color.White,
            fontSize = 22.sp,
            textAlign = TextAlign.Center
        )
    }
}