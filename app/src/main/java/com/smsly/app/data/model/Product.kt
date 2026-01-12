package com.smsly.app.data.model

import androidx.compose.ui.graphics.Color
import com.smsly.app.ui.theme.*

data class Product(
    val id: String,
    val name: String,
    val description: String,
    val category: String,
    val color: Color,
    val isPopular: Boolean = false,
    val tabs: List<String> = emptyList()
)

object ProductRepository {
    val products = listOf(
        // Messaging
        Product("sms", "SMS API", "High-throughput programmable SMS", "Messaging", SMSColor, true,
            listOf("Overview", "Send", "Inbox", "Templates", "Campaigns", "Numbers", "Analytics", "Logs", "Webhooks", "Settings", "API")),
        Product("whatsapp", "WhatsApp API", "WhatsApp Business Cloud integration", "Messaging", WhatsAppColor, true,
            listOf("Overview", "Messages", "Templates", "Media", "Contacts", "Broadcasts", "Webhooks", "Settings", "API")),
        Product("mms", "MMS API", "Send images, videos & rich media", "Messaging", Color(0xFFEC4899), false,
            listOf("Overview", "Send", "Media Library", "Templates", "Logs", "Settings", "API")),
        Product("rcs", "RCS API", "Rich Communication Services", "Messaging", Color(0xFF06B6D4), false,
            listOf("Overview", "Messages", "Rich Cards", "Carousels", "Suggested Actions", "Analytics", "API")),
        Product("email", "Email API", "Transactional & marketing email", "Messaging", EmailColor, true,
            listOf("Overview", "Send", "Templates", "Domains", "Inbox", "Logs", "Webhooks", "Settings", "API")),
        
        // Voice & Video
        Product("voice", "Voice API", "Programmable voice & IVR", "Voice & Video", VoiceColor, true,
            listOf("Overview", "Calls", "IVR Builder", "Recordings", "Conference", "Transcription", "Numbers", "Analytics", "Webhooks", "Settings", "API")),
        Product("video", "Video API", "Video rooms & live streaming", "Voice & Video", VideoColor, false,
            listOf("Overview", "Rooms", "Recordings", "Participants", "Streaming", "Settings", "API")),
        
        // Verification
        Product("verification", "Verification API", "Multi-channel OTP verification", "Verification", VerificationColor, true,
            listOf("Overview", "Send OTP", "Verify", "Templates", "Channels", "Analytics", "Logs", "Fraud Shield", "Webhooks", "Settings", "API")),
        Product("silent-otp", "Silent OTP", "Carrier-based passwordless auth", "Verification", Color(0xFFFBBF24), true,
            listOf("Overview", "Verify", "Coverage", "Analytics", "Logs", "Settings", "API")),
        
        // Infrastructure
        Product("numbers", "Numbers API", "Global DID & Sender ID management", "Infrastructure", NumbersColor, true,
            listOf("Overview", "My Numbers", "Buy", "Port", "Sender IDs", "Regulations", "Analytics", "Settings", "API")),
        
        // Engagement
        Product("marketing", "Marketing API", "Multi-channel campaign automation", "Engagement", AutomationColor, false,
            listOf("Overview", "Campaigns", "Create", "Audiences", "Templates", "Scheduling", "Analytics", "A/B Testing", "Settings", "API")),
        Product("automation", "Automation", "Customer journey orchestration", "Engagement", AutomationColor, true,
            listOf("Overview", "Journeys", "Create", "Builder", "Triggers", "Actions", "Templates", "A/B Testing", "Segments", "Analytics", "Webhooks", "Settings", "API")),
        Product("live-chat", "Live Chat API", "Real-time customer engagement", "Engagement", Color(0xFF3B82F6), false,
            listOf("Overview", "Conversations", "Agents", "Routing", "Widgets", "Analytics", "Settings", "API")),
        Product("crm", "CRM API", "Contact & identity management", "Engagement", Color(0xFFF43F5E), false,
            listOf("Overview", "Contacts", "Create", "Import", "Segments", "Tags", "Activities", "Settings", "API")),
        Product("surveys", "Survey Tools", "NPS, CSAT & feedback collection", "Engagement", NumbersColor, false,
            listOf("Overview", "Create", "Surveys", "Responses", "Templates", "Distribute", "NPS", "CSAT", "CES", "Analytics", "AI Insights", "Webhooks", "API")),
        
        // AI
        Product("ai", "AI API", "Conversational AI & smart automation", "AI", AnalyticsColor, true,
            listOf("Overview", "Assistants", "Create", "Conversations", "Training", "Intents", "Knowledge Base", "Analytics", "Settings", "API")),
        
        // Commerce
        Product("payments", "Payments", "Process payments & subscriptions", "Commerce", PaymentsColor, false,
            listOf("Overview", "Transactions", "Payouts", "Customers", "Subscriptions", "Payment Links", "Methods", "Disputes", "Analytics", "Webhooks", "Settings", "API")),
        Product("invoices", "Invoices", "Create & manage invoices", "Commerce", AnalyticsColor, false,
            listOf("Overview", "All Invoices", "Create", "Drafts", "Recurring", "Customers", "Templates", "Reminders", "Analytics", "Webhooks", "Settings", "API")),
        
        // Analytics
        Product("analytics", "Analytics", "Usage & performance insights", "Infrastructure", AnalyticsColor, false,
            listOf("Overview", "Messages", "Voice", "Engagement", "Conversion", "Revenue", "Geographic", "Real-time", "Custom", "Reports", "Alerts", "Settings", "API"))
    )
    
    val categories = listOf("Messaging", "Voice & Video", "Verification", "Infrastructure", "Engagement", "AI", "Commerce")
    
    fun getProduct(id: String): Product? = products.find { it.id == id }
    
    fun getProductsByCategory(category: String): List<Product> = products.filter { it.category == category }
}
