package io.smsly.app.data.network

import retrofit2.Response
import retrofit2.http.*

/**
 * Backend API Service (Django - Port 8000)
 * 
 * Handles authentication, user management, and account operations.
 */
interface BackendApiService {
    
    // =========================================================================
    // Authentication
    // =========================================================================
    
    @POST("api/v1/login/")
    suspend fun login(@Body request: LoginRequest): Response<AuthResponse>
    
    @POST("api/v1/register/")
    suspend fun register(@Body request: RegisterRequest): Response<AuthResponse>
    
    @POST("api/v1/logout/")
    suspend fun logout(): Response<Unit>
    
    @GET("api/v1/me/")
    suspend fun getProfile(): Response<UserProfile>
    
    // =========================================================================
    // Projects
    // =========================================================================
    
    @GET("api/v1/projects/")
    suspend fun listProjects(): Response<List<Project>>
    
    @GET("api/v1/projects/{id}/")
    suspend fun getProject(@Path("id") id: String): Response<Project>
    
    @POST("api/v1/projects/")
    suspend fun createProject(@Body request: CreateProjectRequest): Response<Project>
    
    // =========================================================================
    // API Keys
    // =========================================================================
    
    @GET("api/console/api-keys/")
    suspend fun listApiKeys(): Response<List<ApiKey>>
    
    @POST("api/console/api-keys/")
    suspend fun createApiKey(@Body request: CreateApiKeyRequest): Response<ApiKey>
    
    @DELETE("api/console/api-keys/{id}/")
    suspend fun revokeApiKey(@Path("id") id: String): Response<Unit>
    
    // =========================================================================
    // Wallet
    // =========================================================================
    
    @GET("api/v1/wallet/balance/")
    suspend fun getWalletBalance(): Response<WalletBalance>
    
    @GET("api/v1/wallet/transactions/")
    suspend fun getTransactions(
        @Query("page") page: Int = 1,
        @Query("page_size") pageSize: Int = 20
    ): Response<PaginatedResponse<Transaction>>
}

// =========================================================================
// Request/Response Data Classes
// =========================================================================

data class LoginRequest(
    val email: String,
    val password: String
)

data class RegisterRequest(
    val email: String,
    val password: String,
    val first_name: String,
    val last_name: String
)

data class AuthResponse(
    val token: String,
    val user: UserProfile
)

data class UserProfile(
    val id: String,
    val email: String,
    val first_name: String,
    val last_name: String,
    val avatar_url: String?,
    val account_type: String,
    val created_at: String
)

data class Project(
    val id: String,
    val name: String,
    val description: String?,
    val status: String,
    val created_at: String
)

data class CreateProjectRequest(
    val name: String,
    val description: String?
)

data class ApiKey(
    val id: String,
    val name: String,
    val prefix: String,
    val scopes: List<String>,
    val created_at: String,
    val last_used_at: String?
)

data class CreateApiKeyRequest(
    val name: String,
    val scopes: List<String>
)

data class WalletBalance(
    val balance: Double,
    val currency: String,
    val pending: Double
)

data class Transaction(
    val id: String,
    val type: String,
    val amount: Double,
    val currency: String,
    val description: String,
    val created_at: String
)

data class PaginatedResponse<T>(
    val results: List<T>,
    val count: Int,
    val next: String?,
    val previous: String?
)
