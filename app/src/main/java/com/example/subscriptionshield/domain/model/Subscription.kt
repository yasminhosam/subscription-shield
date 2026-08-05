package com.example.subscriptionshield.domain.model

data class Subscription(
    val id: Int =0,
    val name:String,
    val price:Double,
    val cycle:BillingCycle

    )
