package com.example.subscriptionshield.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.subscriptionshield.data.local.dao.SubscriptionDao
import com.example.subscriptionshield.data.local.entity.SubscriptionEntity

@Database(entities = [SubscriptionEntity::class], version = 1)
abstract class AppDatabase: RoomDatabase() {

    abstract fun subscriptionDao(): SubscriptionDao

}