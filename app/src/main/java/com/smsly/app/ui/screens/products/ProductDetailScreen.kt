package com.smsly.app.ui.screens.products

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.smsly.app.data.model.ProductRepository
import com.smsly.app.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductDetailScreen(
    productId: String,
    onNavigateBack: () -> Unit
) {
    val product = ProductRepository.getProduct(productId)
    var selectedTab by remember { mutableIntStateOf(0) }
    
    if (product == null) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Product not found")
        }
        return
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(product.name, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { }) {
                        Icon(Icons.Default.MoreVert, contentDescription = "More")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            // Header Card
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.Transparent)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Brush.linearGradient(listOf(product.color, product.color.copy(alpha = 0.7f))))
                            .padding(24.dp)
                    ) {
                        Column {
                            Box(
                                modifier = Modifier
                                    .size(56.dp)
                                    .clip(RoundedCornerShape(14.dp))
                                    .background(Color.White.copy(alpha = 0.2f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Default.Api, contentDescription = null, tint = Color.White, modifier = Modifier.size(28.dp))
                            }
                            Spacer(modifier = Modifier.height(16.dp))
                            Text(product.name, style = MaterialTheme.typography.headlineSmall, color = Color.White, fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(product.description, style = MaterialTheme.typography.bodyLarge, color = Color.White.copy(alpha = 0.9f))
                            Spacer(modifier = Modifier.height(16.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                Button(
                                    onClick = { },
                                    colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = product.color)
                                ) {
                                    Icon(Icons.Default.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("Get Started")
                                }
                                OutlinedButton(
                                    onClick = { },
                                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White)
                                ) {
                                    Icon(Icons.Default.MenuBook, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("Docs")
                                }
                            }
                        }
                    }
                }
            }
            
            // Tabs
            item {
                ScrollableTabRow(
                    selectedTabIndex = selectedTab,
                    modifier = Modifier.fillMaxWidth(),
                    edgePadding = 16.dp
                ) {
                    product.tabs.forEachIndexed { index, tab ->
                        Tab(
                            selected = selectedTab == index,
                            onClick = { selectedTab = index },
                            text = { Text(tab) }
                        )
                    }
                }
            }
            
            // Tab Content
            item {
                when (product.tabs.getOrNull(selectedTab)) {
                    "Overview" -> OverviewContent(product)
                    "Send", "Messages", "Send OTP" -> SendContent(product)
                    "Inbox" -> InboxContent()
                    "Templates" -> TemplatesContent()
                    "Analytics" -> AnalyticsContent()
                    "Logs" -> LogsContent(product)
                    "Settings" -> SettingsContent()
                    "API" -> APIContent(product)
                    else -> GenericTabContent(product.tabs.getOrNull(selectedTab) ?: "")
                }
            }
        }
    }
}

@Composable
fun OverviewContent(product: com.smsly.app.data.model.Product) {
    Column(modifier = Modifier.padding(16.dp)) {
        // Stats Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            listOf(
                Triple("Sent", "45.6K", Success),
                Triple("Delivered", "98.2%", Primary),
                Triple("Response", "24.5%", VoiceColor)
            ).forEach { (label, value, color) ->
                Card(
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(value, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = color)
                        Text(label, style = MaterialTheme.typography.labelSmall, color = TextSecondary)
                    }
                }
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Quick Actions
        Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp)) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Quick Actions", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(12.dp))
                listOf("Send test message", "View documentation", "Generate API key", "Configure webhooks").forEach { action ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.ArrowForward, contentDescription = null, tint = Primary, modifier = Modifier.size(20.dp))
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(action, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Recent Activity
        Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp)) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Recent Activity", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(12.dp))
                listOf(
                    Triple("Message delivered", "+1 234 567 8901", "2m ago"),
                    Triple("Message sent", "+1 987 654 3210", "5m ago"),
                    Triple("Template updated", "Welcome Message", "1h ago")
                ).forEach { (title, subtitle, time) ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(Success.copy(alpha = 0.1f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Success, modifier = Modifier.size(20.dp))
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(title, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
                            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                        }
                        Text(time, style = MaterialTheme.typography.labelSmall, color = TextMuted)
                    }
                }
            }
        }
    }
}

@Composable
fun SendContent(product: com.smsly.app.data.model.Product) {
    Column(modifier = Modifier.padding(16.dp)) {
        Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp)) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Send Message", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(16.dp))
                OutlinedTextField(
                    value = "",
                    onValueChange = { },
                    label = { Text("Recipient") },
                    placeholder = { Text("+1 234 567 8901") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )
                Spacer(modifier = Modifier.height(12.dp))
                OutlinedTextField(
                    value = "",
                    onValueChange = { },
                    label = { Text("Message") },
                    placeholder = { Text("Enter your message...") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    minLines = 4
                )
                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = { },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = product.color)
                ) {
                    Icon(Icons.Default.Send, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Send Message")
                }
            }
        }
    }
}

@Composable
fun InboxContent() {
    Column(modifier = Modifier.padding(16.dp)) {
        Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp)) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Inbox", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(16.dp))
                listOf(
                    Triple("+1 234 567 8901", "Thanks for the update!", "2m ago"),
                    Triple("+1 987 654 3210", "Got it, will do", "15m ago"),
                    Triple("+1 555 123 4567", "Hello there!", "1h ago")
                ).forEach { (sender, message, time) ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(RoundedCornerShape(22.dp))
                                .background(Primary.copy(alpha = 0.1f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Default.Person, contentDescription = null, tint = Primary)
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(sender, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
                            Text(message, style = MaterialTheme.typography.bodySmall, color = TextSecondary, maxLines = 1)
                        }
                        Text(time, style = MaterialTheme.typography.labelSmall, color = TextMuted)
                    }
                    HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))
                }
            }
        }
    }
}

@Composable
fun TemplatesContent() {
    Column(modifier = Modifier.padding(16.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Templates", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Button(onClick = { }, shape = RoundedCornerShape(8.dp)) {
                Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text("New")
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        listOf(
            Triple("Welcome Message", "Welcome {{name}} to our service!", "Active"),
            Triple("Order Confirmation", "Your order #{{order_id}} is confirmed", "Active"),
            Triple("Password Reset", "Your verification code is {{code}}", "Draft")
        ).forEach { (name, content, status) ->
            Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp), shape = RoundedCornerShape(12.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(name, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
                        Text(content, style = MaterialTheme.typography.bodySmall, color = TextSecondary, maxLines = 1)
                    }
                    Surface(
                        shape = RoundedCornerShape(4.dp),
                        color = if (status == "Active") Success.copy(alpha = 0.1f) else TextMuted.copy(alpha = 0.1f)
                    ) {
                        Text(
                            status,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            style = MaterialTheme.typography.labelSmall,
                            color = if (status == "Active") Success else TextMuted
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun AnalyticsContent() {
    Column(modifier = Modifier.padding(16.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            listOf(
                Triple("Total Sent", "45,678", Primary),
                Triple("Delivered", "44,890", Success),
                Triple("Failed", "788", Error)
            ).forEach { (label, value, color) ->
                Card(modifier = Modifier.weight(1f), shape = RoundedCornerShape(16.dp)) {
                    Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(value, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = color)
                        Text(label, style = MaterialTheme.typography.labelSmall, color = TextSecondary)
                    }
                }
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp)) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Delivery Rate", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
                Text("98.2%", style = MaterialTheme.typography.displaySmall, fontWeight = FontWeight.Bold, color = Success)
                Spacer(modifier = Modifier.height(8.dp))
                LinearProgressIndicator(progress = { 0.982f }, modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(4.dp)))
            }
        }
    }
}

@Composable
fun LogsContent(product: com.smsly.app.data.model.Product) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Recent Logs", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))
        listOf(
            listOf("Delivered", "+1 234 567 8901", "msg_abc123", "2m ago"),
            listOf("Sent", "+1 987 654 3210", "msg_def456", "5m ago"),
            listOf("Failed", "+1 555 000 0000", "msg_ghi789", "10m ago"),
            listOf("Delivered", "+1 111 222 3333", "msg_jkl012", "15m ago")
        ).forEach { (status, recipient, id, time) ->
            Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp), shape = RoundedCornerShape(12.dp)) {
                Row(modifier = Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier.size(32.dp).clip(RoundedCornerShape(8.dp)).background(
                            when (status) { "Delivered" -> Success.copy(alpha = 0.1f); "Failed" -> Error.copy(alpha = 0.1f); else -> Primary.copy(alpha = 0.1f) }
                        ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            when (status) { "Delivered" -> Icons.Default.CheckCircle; "Failed" -> Icons.Default.Error; else -> Icons.Default.Send },
                            contentDescription = null,
                            tint = when (status) { "Delivered" -> Success; "Failed" -> Error; else -> Primary },
                            modifier = Modifier.size(16.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(recipient, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
                        Text(id, style = MaterialTheme.typography.labelSmall, color = TextMuted)
                    }
                    Column(horizontalAlignment = Alignment.End) {
                        Surface(shape = RoundedCornerShape(4.dp), color = when (status) { "Delivered" -> Success.copy(alpha = 0.1f); "Failed" -> Error.copy(alpha = 0.1f); else -> Primary.copy(alpha = 0.1f) }) {
                            Text(status, modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp), style = MaterialTheme.typography.labelSmall, color = when (status) { "Delivered" -> Success; "Failed" -> Error; else -> Primary })
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(time, style = MaterialTheme.typography.labelSmall, color = TextMuted)
                    }
                }
            }
        }
    }
}

@Composable
fun SettingsContent() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Settings", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))
        Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp)) {
            Column {
                listOf(
                    Triple("Webhook URL", "https://api.example.com/webhook", Icons.Default.Link),
                    Triple("Sender ID", "SMSLY", Icons.Default.Badge),
                    Triple("Rate Limit", "100 msg/sec", Icons.Default.Speed),
                    Triple("Retry Policy", "3 attempts", Icons.Default.Refresh)
                ).forEach { (label, value, icon) ->
                    Row(modifier = Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(icon, contentDescription = null, tint = Primary, modifier = Modifier.size(24.dp))
                        Spacer(modifier = Modifier.width(16.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(label, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
                            Text(value, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                        }
                        Icon(Icons.Default.ChevronRight, contentDescription = null, tint = TextMuted)
                    }
                    HorizontalDivider()
                }
            }
        }
    }
}

@Composable
fun APIContent(product: com.smsly.app.data.model.Product) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("API Reference", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))
        listOf(
            Triple("POST", "/v1/${product.id}/send", "Send message"),
            Triple("GET", "/v1/${product.id}/status/{id}", "Get status"),
            Triple("GET", "/v1/${product.id}/logs", "List logs"),
            Triple("DELETE", "/v1/${product.id}/{id}", "Cancel message")
        ).forEach { (method, endpoint, description) ->
            Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp), shape = RoundedCornerShape(12.dp)) {
                Row(modifier = Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        shape = RoundedCornerShape(4.dp),
                        color = when (method) { "POST" -> Success; "DELETE" -> Error; else -> Primary }.copy(alpha = 0.1f)
                    ) {
                        Text(
                            method,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = when (method) { "POST" -> Success; "DELETE" -> Error; else -> Primary }
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(endpoint, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Medium)
                        Text(description, style = MaterialTheme.typography.labelSmall, color = TextSecondary)
                    }
                }
            }
        }
    }
}

@Composable
fun GenericTabContent(tabName: String) {
    Box(modifier = Modifier.fillMaxWidth().padding(32.dp), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(Icons.Default.Construction, contentDescription = null, modifier = Modifier.size(48.dp), tint = TextMuted)
            Spacer(modifier = Modifier.height(16.dp))
            Text(tabName, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
            Text("This feature is coming soon", style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
        }
    }
}
