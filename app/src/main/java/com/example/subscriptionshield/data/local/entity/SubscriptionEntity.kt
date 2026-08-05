package com.example.subscriptionshield.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.subscriptionshield.domain.model.BillingCycle

@Entity(tableName = "subscriptions")
data class SubscriptionEntity (
    @PrimaryKey(autoGenerate = true)
    val id: Int =0,
    val name:String,
    val price:Double,
    val cycle: BillingCycle
)
