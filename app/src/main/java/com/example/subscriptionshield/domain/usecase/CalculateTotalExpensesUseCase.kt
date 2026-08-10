package com.example.subscriptionshield.domain.usecase

import com.example.subscriptionshield.domain.model.BillingCycle
import com.example.subscriptionshield.domain.model.Subscription
import com.example.subscriptionshield.domain.repository.SubscriptionRepository
import javax.inject.Inject

class CalculateTotalExpensesUseCase @Inject constructor() {
    operator fun invoke(subscriptions: List<Subscription>): Double {

        return subscriptions.sumOf { sub ->
            if (sub.cycle == BillingCycle.YEARLY) {
                sub.price / 12.0
            } else {
                sub.price
            }
        }
    }

}