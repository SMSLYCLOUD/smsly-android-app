package io.smsly.app.data.network

import retrofit2.Response
import retrofit2.http.*

/**
 * Platform API Service (FastAPI - Port 8080)
 * 
 * Handles all messaging, verification, and product operations.
 */
interface PlatformApiService {
    
    // =========================================================================
    // SMS
    // =========================================================================
    
    @POST("v1/messages/sms")
    suspend fun sendSMS(@Body request: SendSMSRequest): Response<SMSResponse>
    
    @POST("v1/messages/bulk")
    suspend fun sendBulkSMS(@Body request: BulkSMSRequest): Response<BulkSMSResponse>
    
    @GET("v1/messages/{messageId}/status")
    suspend fun getSMSStatus(@Path("messageId") messageId: String): Response<MessageStatus>
    
    // =========================================================================
    // OTP / Verification
    // =========================================================================
    
    @POST("v1/otp/send")
    suspend fun sendOTP(@Body request: SendOTPRequest): Response<OTPResponse>
    
    @POST("v1/otp/verify")
    suspend fun verifyOTP(@Body request: VerifyOTPRequest): Response<VerifyOTPResponse>
    
    @POST("v1/otp/{verificationId}/resend")
    suspend fun resendOTP(@Path("verificationId") verificationId: String): Response<OTPResponse>
    
    // =========================================================================
    // WhatsApp
    // =========================================================================
    
    @POST("v1/whatsapp/messages")
    suspend fun sendWhatsApp(@Body request: SendWhatsAppRequest): Response<WhatsAppResponse>
    
    @GET("v1/whatsapp/templates")
    suspend fun getWhatsAppTemplates(): Response<List<WhatsAppTemplate>>
    
    // =========================================================================
    // Email
    // =========================================================================
    
    @POST("v1/email/send")
    suspend fun sendEmail(@Body request: SendEmailRequest): Response<EmailResponse>
    
    @GET("v1/email/status/{messageId}")
    suspend fun getEmailStatus(@Path("messageId") messageId: String): Response<EmailStatus>
    
    // =========================================================================
    // Voice
    // =========================================================================
    
    @POST("v1/voice/calls")
    suspend fun initiateCall(@Body request: InitiateCallRequest): Response<CallResponse>
    
    @GET("v1/voice/calls/{callId}")
    suspend fun getCall(@Path("callId") callId: String): Response<CallResponse>
    
    // =========================================================================
    // Analytics
    // =========================================================================
    
    @GET("v1/analytics/overview")
    suspend fun getAnalyticsOverview(
        @Query("start_date") startDate: String,
        @Query("end_date") endDate: String
    ): Response<AnalyticsOverview>
    
    // =========================================================================
    // Health
    // =========================================================================
    
    @GET("v1/health")
    suspend fun healthCheck(): Response<HealthResponse>
}

// =========================================================================
// Request/Response Data Classes
// =========================================================================

// SMS
data class SendSMSRequest(
    val to: String,
    val from: String,
    val text: String,
    val callback_url: String? = null
)

data class SMSResponse(
    val message_id: String,
    val status: String,
    val to: String,
    val segments: Int,
    val cost: Double
)

data class BulkSMSRequest(
    val messages: List<SendSMSRequest>
)

data class BulkSMSResponse(
    val batch_id: String,
    val total: Int,
    val accepted: Int,
    val rejected: Int
)

data class MessageStatus(
    val message_id: String,
    val status: String,
    val delivered_at: String?,
    val error_code: String?
)

// OTP
data class SendOTPRequest(
    val phone_number: String,
    val channel: String = "sms",
    val code_length: Int = 6,
    val expiry_seconds: Int = 300
)

data class OTPResponse(
    val verification_id: String,
    val status: String,
    val expires_at: String
)

data class VerifyOTPRequest(
    val phone_number: String,
    val code: String
)

data class VerifyOTPResponse(
    val verification_id: String,
    val status: String,
    val valid: Boolean
)

// WhatsApp
data class SendWhatsAppRequest(
    val to: String,
    val template_name: String,
    val language: String = "en",
    val parameters: Map<String, String>? = null
)

data class WhatsAppResponse(
    val message_id: String,
    val status: String,
    val to: String
)

data class WhatsAppTemplate(
    val name: String,
    val language: String,
    val status: String,
    val category: String
)

// Email
data class SendEmailRequest(
    val to: List<EmailAddress>,
    val from: EmailAddress,
    val subject: String,
    val html_body: String? = null,
    val text_body: String? = null
)

data class EmailAddress(
    val email: String,
    val name: String? = null
)

data class EmailResponse(
    val message_id: String,
    val status: String,
    val accepted: List<String>,
    val rejected: List<String>
)

data class EmailStatus(
    val message_id: String,
    val status: String,
    val events: List<Map<String, Any>>
)

// Voice
data class InitiateCallRequest(
    val to: String,
    val from: String,
    val twiml_url: String? = null
)

data class CallResponse(
    val call_id: String,
    val status: String,
    val to: String,
    val from: String,
    val duration: Int?
)

// Analytics
data class AnalyticsOverview(
    val period_start: String,
    val period_end: String,
    val total_sent: Int,
    val total_delivered: Int,
    val total_failed: Int,
    val delivery_rate: Double,
    val by_channel: List<ChannelStats>
)

data class ChannelStats(
    val channel: String,
    val sent: Int,
    val delivered: Int,
    val failed: Int,
    val cost: Double
)

// Health
data class HealthResponse(
    val status: String,
    val version: String
)
