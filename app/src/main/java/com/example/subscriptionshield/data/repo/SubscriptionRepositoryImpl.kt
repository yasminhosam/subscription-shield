package com.example.subscriptionshield.data.repo

import com.example.subscriptionshield.data.local.dao.SubscriptionDao
import com.example.subscriptionshield.data.mapper.toDomain
import com.example.subscriptionshield.data.mapper.toEntity
import com.example.subscriptionshield.domain.model.Subscription
import com.example.subscriptionshield.domain.repository.SubscriptionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import javax.inject.Inject
import kotlin.collections.map


class SubscriptionRepositoryImpl @Inject constructor(
    private val subscriptionDao: SubscriptionDao,
    private val ioDispatcher: CoroutineDispatcher
): SubscriptionRepository {
    override fun getAll(): Flow<List<Subscription>> {
        return subscriptionDao.getAll()
            .map { list -> list.map { entity -> entity.toDomain() } }
            .flowOn(ioDispatcher)
    }

    override suspend fun add(sub: Subscription) {
        withContext(ioDispatcher) {
            subscriptionDao.add(sub.toEntity())
        }
    }

    override suspend fun delete(subscription: Subscription) {
        withContext(ioDispatcher) {
            subscriptionDao.delete(subscription.toEntity())
        }
    }
}