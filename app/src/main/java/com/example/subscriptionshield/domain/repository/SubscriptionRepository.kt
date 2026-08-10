package com.example.subscriptionshield.domain.repository

import com.example.subscriptionshield.domain.model.Subscription
import kotlinx.coroutines.flow.Flow

interface SubscriptionRepository {
     fun getAll(): Flow<List<Subscription>>
    suspend fun add(sub: Subscription)
    suspend fun delete(subscription: Subscription)
}