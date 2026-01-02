package com.example.speediz

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Text
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.navigation.compose.rememberNavController
import com.example.speediz.core.network.interceptor.NetworkConnectionInterceptor
import com.example.speediz.ui.graphs.AppNavigation
import com.example.speediz.ui.theme.SpeedizTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val navController = rememberNavController()
            val internetInterceptor = NetworkConnectionInterceptor(this)
            val hasInternet = remember { mutableStateOf(internetInterceptor.isConnected()) }

            // Check internet periodically
            LaunchedEffect(Unit) {
                while (true) {
                    hasInternet.value = internetInterceptor.isConnected()
                    kotlinx.coroutines.delay(2000) // check every 2 seconds
                }
            }

            SpeedizTheme {
                if (hasInternet.value) {
                    AppNavigation(navController = navController)
                } else {
                    androidx.compose.material3.Surface {
                        Text(
                            text = "No Internet Connection",
                            color = androidx.compose.material3.MaterialTheme.colorScheme.error,
                            modifier = androidx.compose.ui.Modifier
                                .fillMaxSize()
                                .wrapContentSize()
                        )
                    }
                }
            }

        }
    }
}
