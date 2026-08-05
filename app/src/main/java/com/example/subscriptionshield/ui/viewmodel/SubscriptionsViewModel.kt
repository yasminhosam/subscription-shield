package com.example.subscriptionshield.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.subscriptionshield.domain.model.BillingCycle
import com.example.subscriptionshield.domain.model.Subscription
import com.example.subscriptionshield.domain.repository.SubscriptionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed interface SubscriptionsUiState{
    object Loading: SubscriptionsUiState
    object Empty: SubscriptionsUiState
    data class Success(val subscriptions: List<Subscription>) : SubscriptionsUiState
}
@HiltViewModel
class SubscriptionsViewModel @Inject constructor(
    private val repository: SubscriptionRepository
):ViewModel() {
    val uiState:StateFlow<SubscriptionsUiState> = repository.getAll()
        .map { list ->
            if (list.isEmpty()) {
                SubscriptionsUiState.Empty
            } else {
                SubscriptionsUiState.Success(list)
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = SubscriptionsUiState.Loading
        )
    fun addSubscription(name:String,price:Double,cycle: BillingCycle){
        viewModelScope.launch {
            val newSub=Subscription(
                name=name,
                price = price,
                cycle = cycle
            )
            repository.add(newSub)
        }
    }
}