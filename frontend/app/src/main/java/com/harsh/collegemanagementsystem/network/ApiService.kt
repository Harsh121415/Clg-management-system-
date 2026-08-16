package com.harsh.collegemanagementsystem.network

import com.harsh.collegemanagementsystem.model.*
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {

    @POST("api/auth/login")
    suspend fun login(
        @Body request: LoginRequest
    ): Response<LoginResponse>

    @GET("api/student/dashboard")
    suspend fun getDashboard(): Response<DashboardResponse>

    @GET("api/student/attendance")
    suspend fun getAttendance(): Response<AttendanceResponse>

    @GET("api/student/result")
    suspend fun getResult(): Response<ResultResponse>

    @GET("api/student/notice")
    suspend fun getNotice(): Response<NoticeResponse>

    @GET("api/student/complaints")
    suspend fun getComplaints(): Response<ComplaintResponse>

    @POST("api/student/complaint")
    suspend fun submitComplaint(
        @Body request: ComplaintRequest
    ): Response<Void>

    @GET("api/student/payment")
    suspend fun getPayment(): Response<PaymentResponse>

    @POST("api/student/payment/pay")
    suspend fun payFees(): Response<Void>

    @POST("api/auth/forgot-password")
    suspend fun forgotPassword(
        @Body request: ForgotPasswordRequest
    ): Response<Void>

    @GET("api/ai/analyze")
    suspend fun getAiAnalysis(): Response<AiResponse>

    @POST("api/ai/chat")
    suspend fun chat(@Body req: Map<String, String>): Response<Map<String,String>>
}
