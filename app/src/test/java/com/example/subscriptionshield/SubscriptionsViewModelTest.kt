package com.example.subscriptionshield

import com.example.subscriptionshield.domain.model.BillingCycle
import com.example.subscriptionshield.domain.model.Subscription
import com.example.subscriptionshield.domain.usecase.CalculateTotalExpensesUseCase
import com.example.subscriptionshield.ui.viewmodel.SubscriptionsUiState
import com.example.subscriptionshield.ui.viewmodel.SubscriptionsViewModel
import com.example.subscriptionshield.util.MainDispatcherRule
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest

import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class SubscriptionsViewModelTest {
    @get:Rule
    val mainDispatcherRule=MainDispatcherRule(StandardTestDispatcher())

    private lateinit var fakeRepository: FakeSubscriptionRepository
    private lateinit var viewModelTest: SubscriptionsViewModel

    @Before
    fun setUp(){

        fakeRepository=FakeSubscriptionRepository()
        viewModelTest= SubscriptionsViewModel(fakeRepository, CalculateTotalExpensesUseCase())
    }

    @Test
    fun `when repository is empty, initial uiState should be Empty`()= runTest {
        backgroundScope.launch {
            viewModelTest.uiState.collect {}
        }
        advanceUntilIdle()
        assertEquals(SubscriptionsUiState.Empty,viewModelTest.uiState.value)
    }
    @Test
    fun `when adding a subscription, uiState changes to Success with correct data`() = runTest {
        //  Given
        backgroundScope.launch {
            viewModelTest.uiState.collect {}
        }

        //  When
        viewModelTest.addSubscription(
            name = "Netflix",
            price = 150.0,
            cycle = BillingCycle.MONTHLY
        )


        advanceUntilIdle()

        // Then
        val currentState = viewModelTest.uiState.value

        assertTrue(currentState is SubscriptionsUiState.Success)

        val successState = currentState as SubscriptionsUiState.Success


        assertEquals(1, successState.subscriptions.size)
        assertEquals("Netflix", successState.subscriptions[0].name)
        assertEquals(150.0, successState.subscriptions[0].price, 0.0)
        assertEquals(BillingCycle.MONTHLY, successState.subscriptions[0].cycle)
    }

    @Test
    fun `when swipe to delete, subscription is removed from state `() =runTest {
        backgroundScope.launch {
            viewModelTest.uiState.collect {}
        }
        val testSubscription = Subscription(
            name = "test",
            price = 100.0,
            cycle = BillingCycle.MONTHLY
        )
        fakeRepository.add(testSubscription)
        advanceUntilIdle()

        viewModelTest.deleteSubscription(testSubscription)
        advanceUntilIdle()


        val currentState = viewModelTest.uiState.value
        assertEquals(SubscriptionsUiState.Empty, currentState)

    }

}