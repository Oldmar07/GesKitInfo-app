package ao.co.isptec.aplm.geskitinfo.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ao.co.isptec.aplm.geskitinfo.ui.navigation.BottomTab
import ao.co.isptec.aplm.geskitinfo.ui.navigation.Screen
import ao.co.isptec.aplm.geskitinfo.ui.theme.*

data class TabItem(
    val tab: BottomTab,
    val icon: ImageVector,
    val targetScreen: Screen
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GesKitTopBar(
    currentScreen: Screen,
    onNavigateTo: (Screen) -> Unit,
    canNavigateBack: Boolean = false,
    onBackClick: (() -> Unit)? = null
) {
    var showMenu by remember { mutableStateOf(false) }

    TopAppBar(
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primary,
            titleContentColor = Color.White,
            navigationIconContentColor = Color.White,
            actionIconContentColor = Color.White
        ),
        title = {
            Column {
                Text(
                    text = currentScreen.tag,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    ),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "GesKitInfo · ISPTEC",
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = Color.White.copy(alpha = 0.8f)
                    )
                )
            }
        },
        navigationIcon = {
            if (canNavigateBack && onBackClick != null) {
                IconButton(onClick = onBackClick) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Voltar"
                    )
                }
            } else {
                Box(
                    modifier = Modifier
                        .padding(start = 12.dp, end = 8.dp)
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.15f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Build,
                        contentDescription = "GesKitInfo Logo",
                        tint = Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        },
        actions = {
            Button(
                onClick = { showMenu = true },
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.secondary
                ),
                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                shape = RoundedCornerShape(20.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Menu,
                    contentDescription = "Mudar Tela",
                    tint = Color.White,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "Tela ${currentScreen.code}",
                    color = Color.White,
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold)
                )
            }

            DropdownMenu(
                expanded = showMenu,
                onDismissRequest = { showMenu = false }
            ) {
                Text(
                    text = " Ir para Tela (Wireframes) ",
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.primary
                )
                HorizontalDivider()
                Screen.values().forEach { screen ->
                    DropdownMenuItem(
                        text = {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = screen.code,
                                    fontWeight = FontWeight.Bold,
                                    color = if (screen == currentScreen) MaterialTheme.colorScheme.primary else Color.Gray,
                                    modifier = Modifier.width(28.dp)
                                )
                                Text(
                                    text = screen.title,
                                    fontWeight = if (screen == currentScreen) FontWeight.Bold else FontWeight.Normal
                                )
                            }
                        },
                        onClick = {
                            showMenu = false
                            onNavigateTo(screen)
                        },
                        leadingIcon = {
                            if (screen == currentScreen) {
                                Icon(
                                    imageVector = Icons.Default.Check,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                    )
                }
            }
        }
    )
}

@Composable
fun GesKitBottomBar(
    selectedTab: BottomTab,
    onTabSelected: (BottomTab) -> Unit,
    onNavigateTo: (Screen) -> Unit
) {
    NavigationBar(
        containerColor = Color.White,
        tonalElevation = 8.dp
    ) {
        val items = listOf(
            TabItem(BottomTab.HOME, Icons.Default.Home, Screen.HOME),
            TabItem(BottomTab.PEDIDOS, Icons.Default.DateRange, Screen.HISTORY),
            TabItem(BottomTab.LOCAIS, Icons.Default.LocationOn, Screen.LOCATIONS),
            TabItem(BottomTab.PERFIL, Icons.Default.Person, Screen.AUTH)
        )

        items.forEach { item ->
            val isSelected = selectedTab == item.tab
            NavigationBarItem(
                selected = isSelected,
                onClick = {
                    onTabSelected(item.tab)
                    onNavigateTo(item.targetScreen)
                },
                icon = {
                    Icon(
                        imageVector = item.icon,
                        contentDescription = item.tab.title
                    )
                },
                label = {
                    Text(
                        text = item.tab.title,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = MaterialTheme.colorScheme.primary,
                    selectedTextColor = MaterialTheme.colorScheme.primary,
                    indicatorColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.12f),
                    unselectedIconColor = TextSecondary,
                    unselectedTextColor = TextSecondary
                )
            )
        }
    }
}

@Composable
fun StatusBadge(status: String) {
    val (bgColor, textColor) = when (status.uppercase()) {
        "ACTIVO", "2 ACTIVOS" -> Pair(StatusActiveBg, StatusActiveText)
        "PENDENTE" -> Pair(StatusPendingBg, StatusPendingText)
        "DEVOLVIDO" -> Pair(StatusReturnedBg, StatusReturnedText)
        "REPASSADO" -> Pair(StatusTransferredBg, StatusTransferredText)
        "ARQUIVADO" -> Pair(StatusArchivedBg, StatusArchivedText)
        "ALERTA", "URGENTE" -> Pair(StatusAlertBg, StatusAlertText)
        "LEMBRETE" -> Pair(Color(0xFFFFF3CD), Color(0xFF856404))
        "NORMAL" -> Pair(StatusActiveBg, StatusActiveText)
        else -> Pair(StatusActiveBg, StatusActiveText)
    }

    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(bgColor)
            .padding(horizontal = 10.dp, vertical = 4.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = status.uppercase(),
            style = MaterialTheme.typography.labelSmall.copy(
                fontWeight = FontWeight.Bold,
                fontSize = 11.sp
            ),
            color = textColor
        )
    }
}

@Composable
fun GesKitQRCodeCard(
    code: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(24.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(180.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color(0xFF0F2027))
                    .border(2.dp, MaterialTheme.colorScheme.secondary, RoundedCornerShape(16.dp))
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val side = size.minDimension
                    val cellSize = side / 7f
                    val dark = Color(0xFF00A896)
                    val light = Color(0xFF0F2027)

                    drawRect(color = dark, topLeft = androidx.compose.ui.geometry.Offset(0f, 0f), size = androidx.compose.ui.geometry.Size(cellSize * 2, cellSize * 2))
                    drawRect(color = light, topLeft = androidx.compose.ui.geometry.Offset(cellSize * 0.5f, cellSize * 0.5f), size = androidx.compose.ui.geometry.Size(cellSize, cellSize))

                    drawRect(color = dark, topLeft = androidx.compose.ui.geometry.Offset(side - cellSize * 2, 0f), size = androidx.compose.ui.geometry.Size(cellSize * 2, cellSize * 2))
                    drawRect(color = light, topLeft = androidx.compose.ui.geometry.Offset(side - cellSize * 1.5f, cellSize * 0.5f), size = androidx.compose.ui.geometry.Size(cellSize, cellSize))

                    drawRect(color = dark, topLeft = androidx.compose.ui.geometry.Offset(0f, side - cellSize * 2), size = androidx.compose.ui.geometry.Size(cellSize * 2, cellSize * 2))
                    drawRect(color = light, topLeft = androidx.compose.ui.geometry.Offset(cellSize * 0.5f, side - cellSize * 1.5f), size = androidx.compose.ui.geometry.Size(cellSize, cellSize))

                    drawRect(color = dark, topLeft = androidx.compose.ui.geometry.Offset(cellSize * 3, cellSize * 1), size = androidx.compose.ui.geometry.Size(cellSize, cellSize * 2))
                    drawRect(color = dark, topLeft = androidx.compose.ui.geometry.Offset(cellSize * 2, cellSize * 4), size = androidx.compose.ui.geometry.Size(cellSize * 3, cellSize))
                    drawRect(color = dark, topLeft = androidx.compose.ui.geometry.Offset(cellSize * 5, cellSize * 5), size = androidx.compose.ui.geometry.Size(cellSize.toFloat(), cellSize.toFloat()))
                }

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = Icons.Default.Share,
                        contentDescription = "QR Code Icon",
                        tint = Color.White,
                        modifier = Modifier.size(48.dp)
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "QR CODE",
                        style = MaterialTheme.typography.labelLarge.copy(
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.secondary,
                            letterSpacing = 2.sp
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Surface(
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.primary.copy(alpha = 0.08f)
            ) {
                Text(
                    text = code,
                    style = MaterialTheme.typography.headlineSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary,
                        letterSpacing = 2.sp
                    ),
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)
                )
            }
        }
    }
}

@Composable
fun InfoNoteCard(
    text: String,
    icon: ImageVector = Icons.Default.Info,
    backgroundColor: Color = MaterialTheme.colorScheme.primary.copy(alpha = 0.06f),
    contentColor: Color = MaterialTheme.colorScheme.primary
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = backgroundColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = contentColor,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = text,
                style = MaterialTheme.typography.bodySmall.copy(
                    color = contentColor,
                    fontWeight = FontWeight.Medium
                )
            )
        }
    }
}
