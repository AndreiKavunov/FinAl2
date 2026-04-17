package com.example.final2

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.example.final2.androidMain.MainActivity
import org.junit.Rule
import org.junit.Test

class HomeE2ETest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun testHomeScreen_incrementCount() {
        composeTestRule
            .onNodeWithTag("countText")
            .assertIsDisplayed()

        composeTestRule
            .onNodeWithTag("incrementButton")
            .performClick()

        composeTestRule.waitForIdle()
        composeTestRule
            .onNodeWithText("Count: 1")
            .assertIsDisplayed()

        composeTestRule
            .onNodeWithTag("detailsButton")
            .performClick()

        composeTestRule.waitForIdle()
        composeTestRule
            .onNodeWithText("Details for item: 1")
            .assertIsDisplayed()
    }
}
