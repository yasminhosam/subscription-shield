package com.example.subscriptionshield.data.mapper

import com.example.subscriptionshield.data.local.entity.SubscriptionEntity
import com.example.subscriptionshield.domain.model.Subscription

fun SubscriptionEntity.toDomain(): Subscription{
    return Subscription(
        id = id,
        name = name,
        price = price,
        cycle = cycle

    )
}

fun Subscription.toEntity(): SubscriptionEntity{
    return SubscriptionEntity(
        id = id,
        name = name,
        price = price,
        cycle = cycle
    )
}