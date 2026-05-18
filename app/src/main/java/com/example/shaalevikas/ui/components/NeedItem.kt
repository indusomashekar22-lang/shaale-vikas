package com.example.shaalevikas.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import com.example.shaalevikas.models.SchoolNeed
import com.example.shaalevikas.ui.theme.ShaaleVikasTheme

@Composable
fun NeedItem(
    need: SchoolNeed,
    onPledgeClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth()
        ) {
            Text(
                text = need.title,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = need.description,
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(12.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Goal: ₹${need.costEstimate}",
                    fontWeight = FontWeight.Medium
                )
                Text(
                    text = "${(need.progress * 100).toInt()}%",
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            LinearProgressIndicator(
                progress = { need.progress },
                modifier = Modifier.fillMaxWidth(),
                color = MaterialTheme.colorScheme.primary,
                trackColor = MaterialTheme.colorScheme.surfaceVariant,
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            Button(
                onClick = onPledgeClick,
                modifier = Modifier.align(androidx.compose.ui.Alignment.End),
                enabled = !need.isCompleted
            ) {
                Text(if (need.isCompleted) "Completed" else "Pledge Support")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun NeedItemPreview() {
    ShaaleVikasTheme {
        NeedItem(
            need = SchoolNeed(
                "1",
                "Repair Leaking Roof",
                "The roof in Grade 3 classroom leaks during rain.",
                50000.0,
                30000.0
            ),
            onPledgeClick = {}
        )
    }
}
