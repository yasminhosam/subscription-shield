package com.example.subscriptionshield

import com.example.subscriptionshield.domain.model.BillingCycle
import com.example.subscriptionshield.domain.model.Subscription
import com.example.subscriptionshield.domain.usecase.CalculateTotalExpensesUseCase
import org.junit.Assert.assertEquals
import org.junit.Test

class CalculateTotalExpensesUseCaseTest {
    private val calculateTotalExpenses = CalculateTotalExpensesUseCase()

    @Test
    fun `when list is empty,return zero`(){
        val total = calculateTotalExpenses(emptyList())


        assertEquals( 0.0,total, 0.001)
    }

    @Test
    fun `when list has monthly and yearly subscriptions, calculates correct monthly total`() {
        // Given
        val fakeSubscriptions = listOf(
            Subscription(name = "Netflix", price = 100.0, cycle = BillingCycle.MONTHLY),
            Subscription(name = "Amazon", price = 1200.0, cycle = BillingCycle.YEARLY)
        )
        //when
        val total =calculateTotalExpenses(fakeSubscriptions)
        //then
        assertEquals(200.0,total,0.001)
    }
}