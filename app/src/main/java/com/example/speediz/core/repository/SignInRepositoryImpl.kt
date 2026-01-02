package com.example.speediz.core.repository

import com.example.speediz.core.network.SafeApiRequest
import com.example.speediz.core.network.services.ApiService
import javax.inject.Inject

class SignInRepositoryImpl @Inject constructor(
    private val api: ApiService
) : SafeApiRequest(), SignInRepository {
}