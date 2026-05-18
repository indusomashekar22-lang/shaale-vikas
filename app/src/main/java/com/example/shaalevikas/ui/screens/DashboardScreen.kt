package com.example.shaalevikas.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material.icons.filled.Security
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import com.example.shaalevikas.models.SchoolNeed
import com.example.shaalevikas.ui.components.NeedItem
import com.example.shaalevikas.ui.theme.ShaaleVikasTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    onNavigateToHallOfFame: () -> Unit,
    onNavigateToImpact: () -> Unit,
    onNavigateToAddNeed: () -> Unit,
    isAdmin: Boolean = false // This is now passed from NavGraph, but we'll add a toggle for demo
) {
    // In a real app, this would be in a ViewModel or Database
    var needs by remember {
        mutableStateOf(
            listOf(
                SchoolNeed("1", "Repair Leaking Roof", "The roof in Grade 3 classroom leaks during rain.", 50000.0, 30000.0),
                SchoolNeed("2", "New Desks for Grade 5", "Currently, 15 students sit on the floor.", 15000.0, 2000.0),
                SchoolNeed("3", "Toilet Painting & Repair", "Improve hygiene standards for students.", 10000.0, 9000.0),
                SchoolNeed("4", "Drinking Water Filter", "Install a clean RO water system.", 25000.0, 25000.0, isCompleted = true)
            )
        )
    }

    // A simple state to simulate "Login" as Headmaster for this session
    var isHeadmasterMode by remember { mutableStateOf(isAdmin) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Column {
                        Text("Shaale-Vikas")
                        if (isHeadmasterMode) {
                            Text("Headmaster Access", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                        }
                    }
                },
                actions = {
                    // Quick Toggle for Demo: Security icon to switch to Headmaster mode
                    IconButton(onClick = { isHeadmasterMode = !isHeadmasterMode }) {
                        Icon(
                            Icons.Default.Security, 
                            contentDescription = "Toggle Admin",
                            tint = if (isHeadmasterMode) MaterialTheme.colorScheme.primary else Color.Gray
                        )
                    }
                    IconButton(onClick = onNavigateToImpact) {
                        Icon(Icons.Default.PhotoLibrary, contentDescription = "Impact Photos")
                    }
                    TextButton(onClick = onNavigateToHallOfFame) {
                        Text("Hall of Fame")
                    }
                }
            )
        },
        floatingActionButton = {
            if (isHeadmasterMode) {
                FloatingActionButton(
                    onClick = onNavigateToAddNeed,
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Add New Need")
                }
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(8.dp)
        ) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "School Needs Dashboard",
                        style = MaterialTheme.typography.headlineSmall
                    )
                }
            }
            items(needs) { need ->
                NeedItem(
                    need = need,
                    onPledgeClick = {
                        needs = needs.map {
                            if (it.id == need.id) it.copy(fundsCollected = it.fundsCollected + 500) else it
                        }
                    }
                )
            }
            
            if (needs.isEmpty()) {
                item {
                    Box(Modifier.fillParentMaxSize(), contentAlignment = Alignment.Center) {
                        Text("No needs listed. Tap + to add one (Admin only).")
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DashboardPreview() {
    ShaaleVikasTheme {
        DashboardScreen({}, {}, {})
    }
}
