package com.itera.pam.p11

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.runComposeUiTest
import kotlin.test.Test

@OptIn(ExperimentalTestApi::class)
class AppUiTest {

    @Test
    fun menuDapatBerpindahKeSemuaLayarInstruksiDanKembali() = runComposeUiTest {
        setContent {
            App()
        }

        onNodeWithText("Hands-on Pertemuan 11").assertIsDisplayed()

        onNodeWithText("Latihan 1 - Unit Test Counter").performClick()
        onNodeWithText("Hands-on 1: Unit Test Dasar — Counter").assertIsDisplayed()
        onNodeWithText("< Kembali ke Menu").performClick()

        onNodeWithText("Latihan 2 - Fake ClockProvider").performClick()
        onNodeWithText("Hands-on 2: Test Double — Fake ClockProvider").assertIsDisplayed()
        onNodeWithText("< Kembali ke Menu").performClick()

        onNodeWithText("Latihan 3 - Koin DI Module").performClick()
        onNodeWithText("Hands-on 3: Koin DI Module").assertIsDisplayed()
        onNodeWithText("< Kembali ke Menu").performClick()

        onNodeWithText("Hands-on Pertemuan 11").assertIsDisplayed()
    }
}
