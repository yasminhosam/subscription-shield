package com.example.subscriptionshield

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import com.example.subscriptionshield.domain.model.BillingCycle
import com.example.subscriptionshield.domain.model.Subscription

import com.example.subscriptionshield.ui.screen.SubscriptionsContent
import com.example.subscriptionshield.ui.viewmodel.SubscriptionsUiState
import org.junit.Rule
import org.junit.Test

class SubscriptionsContentTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun whenUiStateIsEmpty_emptyMessageIsDisplayed() {
        // Given
        composeTestRule.setContent {
            SubscriptionsContent(
                uiState = SubscriptionsUiState.Empty,
                onAddClick = {}
            )
        }

        // Then
        composeTestRule
            .onNodeWithText("No subscriptions currently available. Add your first subscription!")
            .assertIsDisplayed()
    }

    @Test
    fun whenUiStateIsSuccess_subscriptionDataIsDisplayed() {
        val fakeSubscriptions = listOf(
            Subscription(name = "Netflix", price = 150.0, cycle = BillingCycle.MONTHLY),
            Subscription(name = "Amazon Prime", price = 29.0, cycle = BillingCycle.MONTHLY)
        )

        composeTestRule.setContent {
            SubscriptionsContent(
                uiState = SubscriptionsUiState.Success(fakeSubscriptions),
                onAddClick = {}
            )
        }

        // Then
        composeTestRule.onNodeWithText("Netflix").assertIsDisplayed()
        composeTestRule.onNodeWithText("150.0 EGP").assertIsDisplayed()

        composeTestRule.onNodeWithText("Amazon Prime").assertIsDisplayed()
        composeTestRule.onNodeWithText("29.0 EGP").assertIsDisplayed()
    }
}