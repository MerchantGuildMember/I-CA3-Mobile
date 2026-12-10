package com.smartbed.i_ca3mobile

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.lifecycleScope
import com.smartbed.i_ca3mobile.ui.SmartBedApp
import com.smartbed.i_ca3mobile.ui.theme.ICA3MobileTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val app = applicationContext as SmartBedApplication
        lifecycleScope.launch {
            try {
                val token = app.container.repository.login(
                    email = "carer@example.com",
                    password = "password123"
                )
                Log.d("SmartBedLogcatTest", "Login succeeded, token=$token")

                val beds = app.container.repository.getBeds()
                beds.forEach { bed ->
                    Log.d("SmartBedLogcatTest", "Bed resident: ${bed.residentName} (id=${bed.id})")
                }

                val firstBed = beds.firstOrNull()
                if (firstBed != null) {
                    val latestReading = app.container.repository.getLatestReading(firstBed.id)
                    Log.d("SmartBedLogcatTest", "Latest reading for ${firstBed.id}: $latestReading")
                } else {
                    Log.d("SmartBedLogcatTest", "No beds returned; skipping getLatestReading")
                }
            } catch (e: Exception) {
                Log.e("SmartBedLogcatTest", "Logcat smoke test failed", e)
            }
        }

        enableEdgeToEdge()
        setContent {
            ICA3MobileTheme {
                SmartBedApp()

            }
        }
    }
}



@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ICA3MobileTheme {
        Greeting("Android")
    }
}