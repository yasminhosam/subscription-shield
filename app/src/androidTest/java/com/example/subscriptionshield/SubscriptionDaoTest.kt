package com.example.subscriptionshield

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.subscriptionshield.data.local.AppDatabase
import com.example.subscriptionshield.data.local.dao.SubscriptionDao
import com.example.subscriptionshield.data.local.entity.SubscriptionEntity
import com.example.subscriptionshield.domain.model.BillingCycle
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class SubscriptionDaoTest {
    private lateinit var database: AppDatabase
    private lateinit var dao: SubscriptionDao

    @Before
    fun setup(){
        val context= ApplicationProvider.getApplicationContext<Context>()

        database = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java)
            .allowMainThreadQueries()
            .build()

        dao = database.subscriptionDao()
    }


    @After
    fun teardown(){
        database.close()
    }

    @Test
    fun insertSubscription_saveToDatabase()= runTest {
        val entity= SubscriptionEntity(id = 1, name = "Netflix", price = 150.0, cycle = BillingCycle.MONTHLY)

        dao.add(entity)

        val allSubscriptions =dao.getAll().first()

        assertTrue(allSubscriptions.contains(entity))
        assertEquals(1, allSubscriptions.size)
    }

    @Test
    fun deleteSubscription_removeFromDatabase()=runTest {
        val entity = SubscriptionEntity(id = 1, name = "Amazon", price = 30.0, cycle = BillingCycle.MONTHLY)
        dao.add(entity)

        dao.delete(entity)

        val allSubscriptions =dao.getAll().first()

        assertTrue(allSubscriptions.isEmpty())

    }

}