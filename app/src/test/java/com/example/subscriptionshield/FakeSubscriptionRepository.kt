package com.example.subscriptionshield

import com.example.subscriptionshield.domain.model.Subscription
import com.example.subscriptionshield.domain.repository.SubscriptionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class FakeSubscriptionRepository:SubscriptionRepository {
    private val subscriptionsFlow= MutableStateFlow<List<Subscription>>(emptyList())
    override  fun getAll(): Flow<List<Subscription>> {
        return  subscriptionsFlow.asStateFlow()
    }

    override suspend fun add(sub: Subscription) {
        subscriptionsFlow.update { currentList ->currentList+sub }
    }

    override suspend fun delete(subscription: Subscription) {
        subscriptionsFlow.update { currentList -> currentList - subscription  }
    }

    fun populateWithDummyData(data: List<Subscription>) {
        subscriptionsFlow.value = data
    }
}