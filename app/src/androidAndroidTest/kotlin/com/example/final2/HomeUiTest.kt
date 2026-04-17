package com.example.final2

import androidx.activity.ComponentActivity
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.arkivanov.decompose.DefaultComponentContext
import com.arkivanov.essenty.lifecycle.LifecycleRegistry
import com.arkivanov.essenty.lifecycle.resume
import com.example.final2.core.data.repository.FaceRepository
import com.example.final2.feature.home.commonMain.DefaultHomeComponent
import com.example.final2.feature.home.commonMain.HomeContent
import com.example.final2.feature.home.commonMain.HomeComponent
import io.mockk.coEvery
import io.mockk.mockk
import org.junit.Rule
import org.junit.Test

class HomeUiTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<ComponentActivity>()

    private fun createTestHomeComponent(): HomeComponent {
        val lifecycle = LifecycleRegistry()
        val componentContext = DefaultComponentContext(lifecycle = lifecycle)
        lifecycle.resume()
        
        val mockRepository = mockk<FaceRepository> {
            coEvery { getCount() } returns 0
            coEvery { incrementCount() } returns 1
            coEvery { decrementCount() } returns -1
        }
        
        return DefaultHomeComponent(
            componentContext = componentContext,
            onNavigateToDetails = { _ -> },
            repository = mockRepository
        )
    }

    @Test
    fun testHomeScreen_initialCountIsZero() {
        val component = createTestHomeComponent()

        composeTestRule.setContent {
            HomeContent(component)
        }

        Thread.sleep(100)

        composeTestRule
            .onNodeWithText("Count: 0")
            .assertIsDisplayed()
    }

    @Test
    fun testHomeScreen_incrementButton_updatesCount() {
        val component = createTestHomeComponent()

        composeTestRule.setContent {
            HomeContent(component)
        }

        Thread.sleep(100)

        composeTestRule
            .onNodeWithText("+")
            .performClick()

        Thread.sleep(100)

        composeTestRule
            .onNodeWithText("Count: 1")
            .assertIsDisplayed()
    }

    @Test
    fun testHomeScreen_decrementButton_updatesCount() {
        val component = createTestHomeComponent()

        composeTestRule.setContent {
            HomeContent(component)
        }

        Thread.sleep(100)

        composeTestRule
            .onNodeWithText("-")
            .performClick()

        Thread.sleep(100)

        composeTestRule
            .onNodeWithText("Count: -1")
            .assertIsDisplayed()
    }
}
