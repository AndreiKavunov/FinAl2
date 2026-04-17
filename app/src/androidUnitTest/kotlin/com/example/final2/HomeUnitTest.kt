package com.example.final2

import com.arkivanov.decompose.DefaultComponentContext
import com.arkivanov.essenty.lifecycle.LifecycleRegistry
import com.arkivanov.essenty.lifecycle.resume
import com.example.final2.core.data.repository.FaceRepository
import com.example.final2.feature.home.commonMain.DefaultHomeComponent
import com.example.final2.feature.home.commonMain.HomeComponent
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class HomeUnitTest {

    @Test
    fun testHomeComponent_initialCountIsZero() = runTest {
        val mockRepository = mockk<FaceRepository> {
            coEvery { getCount() } returns 0
        }
        
        val component = createTestHomeComponent(mockRepository)
        
        assertEquals(0, component.count.first())
    }

    @Test
    fun testHomeComponent_incrementUpdatesCount() = runTest {
        val mockRepository = mockk<FaceRepository> {
            coEvery { getCount() } returns 0
            coEvery { incrementCount() } returns 1
        }
        
        val component = createTestHomeComponent(mockRepository)
        
        assertEquals(0, component.count.first())
        
        component.increment()
        
        Thread.sleep(100)
        
        assertEquals(1, component.count.first())
    }

    @Test
    fun testHomeComponent_decrementUpdatesCount() = runTest {
        val mockRepository = mockk<FaceRepository> {
            coEvery { getCount() } returns 0
            coEvery { decrementCount() } returns -1
        }
        
        val component = createTestHomeComponent(mockRepository)
        
        assertEquals(0, component.count.first())
        
        component.decrement()
        
        Thread.sleep(100)
        
        assertEquals(-1, component.count.first())
    }

    private fun createTestHomeComponent(repository: FaceRepository): HomeComponent {
        val lifecycle = LifecycleRegistry()
        val componentContext = DefaultComponentContext(lifecycle = lifecycle)
        lifecycle.resume()
        
        return DefaultHomeComponent(
            componentContext = componentContext,
            onNavigateToDetails = { _ -> },
            repository = repository
        )
    }
}
