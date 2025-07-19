package com.sajjad_sohrabi.niopdcstreamliner

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@HiltAndroidTest
@RunWith(AndroidJUnit4::class)
class MainActivityTest {

    @get:Rule(order = 0)
    val hiltRule = HiltAndroidRule(this)

    @get:Rule(order = 1)
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Before
    fun setup() {
        hiltRule.inject()
    }

    @Test
    fun mainActivity_displaysRequiredUIElements() {
        // Verify app title is displayed
        composeTestRule.onNodeWithText("NIOPDC Streamliner").assertIsDisplayed()
        
        // Verify buttons are displayed
        composeTestRule.onNodeWithText("Load Page").assertIsDisplayed()
        composeTestRule.onNodeWithText("Refresh JS").assertIsDisplayed()
        composeTestRule.onNodeWithText("Settings").assertIsDisplayed()
        composeTestRule.onNodeWithText("Clear").assertIsDisplayed()
        
        // Verify input field label is displayed
        composeTestRule.onNodeWithText("Enter text").assertIsDisplayed()
    }
} 