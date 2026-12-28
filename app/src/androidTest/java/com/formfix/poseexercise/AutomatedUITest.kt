package com.formfix.poseexercise

import android.content.Context
import android.content.Intent
import androidx.test.core.app.ApplicationProvider
import androidx.test.espresso.matcher.ViewMatchers
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.uiautomator.By
import androidx.test.uiautomator.UiDevice
import androidx.test.uiautomator.Until
import org.hamcrest.CoreMatchers
import org.junit.Assert.assertNotNull
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.Before

/**
 * Instrumented test, which will execute on an Android device.
 *
 */
@RunWith(AndroidJUnit4::class)
class AutomatedUITest {
    private lateinit var device:UiDevice
    @Before
    fun setUp() {
        // Initialize UiDevice instance
        device = UiDevice.getInstance(InstrumentationRegistry.getInstrumentation())
        device.pressHome()
        // Wait for the launcher
        val launcherPackage: String = device.currentPackageName
        ViewMatchers.assertThat(launcherPackage, CoreMatchers.notNullValue())
        device.wait(
            Until.hasObject(By.pkg(launcherPackage).depth(0)),
            5000
        )
        // Launch the app
        val context = ApplicationProvider.getApplicationContext<Context>()
        val intent =
            context.packageManager.getLaunchIntentForPackage("com.formfix.poseexercise")?.apply {
                // Clear out any previous instances
                addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK)
            }
        context.startActivity(intent)

        // wait until the app'sUI displays
        device.wait(
            Until.hasObject(By.pkg("com.formfix.poseexercise").depth(0)),
            5000
        )
    }

    @Test
    fun opensOnLoginWhenSignedOut() {
        assertNotNull("Login button", waitFor("btnLogin"))
        assertNotNull("Email field", waitFor("etUsername"))
        assertNotNull("Password field", waitFor("etPassword"))
    }

    @Test
    fun signUpLinkOpensSignUp() {
        val signUpLink = waitFor("tvSignUp")
        assertNotNull("Sign up link", signUpLink)
        signUpLink.click()
        assertNotNull("Sign up button", waitFor("btnSignUp"))
    }

    // Waits up to 10 seconds for a view with this id
    private fun waitFor(id: String) =
        device.wait(Until.findObject(By.res("com.formfix.poseexercise:id/$id")), 10000)

}
