package ao.co.isptec.aplm.geskitinfo.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ao.co.isptec.aplm.geskitinfo.ui.components.GesKitBottomBar
import ao.co.isptec.aplm.geskitinfo.ui.components.GesKitTopBar
import ao.co.isptec.aplm.geskitinfo.ui.components.InfoNoteCard
import ao.co.isptec.aplm.geskitinfo.ui.components.StatusBadge
import ao.co.isptec.aplm.geskitinfo.ui.navigation.BottomTab
import ao.co.isptec.aplm.geskitinfo.ui.navigation.Screen
import ao.co.isptec.aplm.geskitinfo.ui.theme.GesKitInfoTheme

data class OrderHistoryItem(
    val id: String,
    val date: String,
    val equipment: String,
    val detail: String,
    val status: String,
    val targetScreen: Screen
)

@Composable
fun HistoryScreen(
    onNavigateTo: (Screen) -> Unit
) {
    var selectedFilter by remember { mutableStateOf("Todos") }
    var filterExpanded by remember { mutableStateOf(false) }

    val filterOptions = listOf("Todos", "Pendente", "Devolvido", "Repassado", "Arquivado")

    val allOrders = remember {
        listOf(
            OrderHistoryItem(
                id = "#GK-2026-014",
                date = "02 Dez",
                equipment = "Portátil Dell + carregador",
                detail = "Devolução: 03 Dez, 16:00",
                status = "PENDENTE",
                targetScreen = Screen.REQUEST_CODE
            ),
            OrderHistoryItem(
                id = "#GK-2026-011",
                date = "28 Nov",
                equipment = "Projector Epson",
                detail = "Devolvido em 29 Nov",
                status = "DEVOLVIDO",
                targetScreen = Screen.RECEIPT
            ),
            OrderHistoryItem(
                id = "#GK-2026-008",
                date = "20 Nov",
                equipment = "Router TP-Link",
                detail = "Responsabilidade transferida",
                status = "REPASSADO",
                targetScreen = Screen.TRANSFER_RESPONSIBILITY
            ),
            OrderHistoryItem(
                id = "#GK-2026-004",
                date = "10 Nov",
                equipment = "Monitor HP",
                detail = "Equipamento devolvido e verificado",
                status = "ARQUIVADO",
                targetScreen = Screen.RECEIPT
            )
        )
    }

    val filteredOrders = remember(selectedFilter) {
        if (selectedFilter == "Todos") allOrders
        else allOrders.filter { it.status.equals(selectedFilter, ignoreCase = true) }
    }

    Scaffold(
        topBar = {
            GesKitTopBar(
                currentScreen = Screen.HISTORY,
                onNavigateTo = onNavigateTo
            )
        },
        bottomBar = {
            GesKitBottomBar(
                selectedTab = BottomTab.PEDIDOS,
                onTabSelected = {},
                onNavigateTo = onNavigateTo
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.background)
                .padding(horizontal = 20.dp)
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Os meus pedidos",
                style = MaterialTheme.typography.headlineSmall.copy(
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Filter Dropdown Bar
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Filtrar por estado:",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                        fontWeight = FontWeight.Medium
                    )
                )

                Box {
                    Button(
                        onClick = { filterExpanded = true },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.White,
                            contentColor = MaterialTheme.colorScheme.primary
                        ),
                        shape = RoundedCornerShape(12.dp),
                        elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp)
                    ) {
                        Text(
                            text = selectedFilter,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Icon(
                            imageVector = Icons.Default.ArrowDropDown,
                            contentDescription = "Filtrar"
                        )
                    }

                    DropdownMenu(
                        expanded = filterExpanded,
                        onDismissRequest = { filterExpanded = false }
                    ) {
                        filterOptions.forEach { filter ->
                            DropdownMenuItem(
                                text = { Text(filter) },
                                onClick = {
                                    selectedFilter = filter
                                    filterExpanded = false
                                }
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // List of Orders
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(filteredOrders) { item ->
                    OrderHistoryCard(
                        item = item,
                        onClick = { onNavigateTo(item.targetScreen) }
                    )
                }

                item {
                    Spacer(modifier = Modifier.height(12.dp))
                    InfoNoteCard(
                        text = "Cada item abre os detalhes do pedido."
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
}

@Composable
fun OrderHistoryCard(
    item: OrderHistoryItem,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = item.id,
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    )
                    Text(
                        text = " · ${item.date}",
                        style = MaterialTheme.typography.bodySmall.copy(color = Color.Gray)
                    )
                }
                StatusBadge(status = item.status)
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = item.equipment,
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = item.detail,
                style = MaterialTheme.typography.bodySmall.copy(
                    color = Color.Gray,
                    fontWeight = FontWeight.Medium
                )
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HistoryScreenPreview() {
    GesKitInfoTheme {
        HistoryScreen(onNavigateTo = {})
    }
}
