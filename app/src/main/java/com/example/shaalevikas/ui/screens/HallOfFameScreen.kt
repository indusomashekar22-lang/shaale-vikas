package com.example.shaalevikas.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import com.example.shaalevikas.models.Donor
import com.example.shaalevikas.ui.theme.ShaaleVikasTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HallOfFameScreen(onBack: () -> Unit) {
    val donors = listOf(
        Donor("Rajesh Kumar", 10000.0, "Happy to help my old school!"),
        Donor("Anjali Sharma", 5000.0, "For the better future of kids."),
        Donor("Suresh Prabhu", 20000.0, "Supporting the roof repair."),
        Donor("Alumni Batch 2010", 15000.0, "A small contribution from our batch.")
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Donor Hall of Fame") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp)
        ) {
            item {
                Text(
                    "Our Generous Supporters",
                    style = MaterialTheme.typography.headlineMedium,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
            }
            items(donors) { donor ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = donor.name,
                                fontWeight = FontWeight.Bold,
                                style = MaterialTheme.typography.titleLarge
                            )
                            Text(
                                text = "₹${donor.amount}",
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.ExtraBold
                            )
                        }
                        donor.message?.let {
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "\"$it\"",
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HallOfFamePreview() {
    ShaaleVikasTheme {
        HallOfFameScreen({})
    }
}
