package com.starshines.airquality

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.starshines.airquality.ui.screen.daily.DailyRoute
import com.starshines.airquality.ui.screen.daily.DailyScreen
import com.starshines.airquality.ui.screen.hourly.HourlyRoute
import com.starshines.airquality.ui.screen.hourly.HourlyScreen
import com.starshines.airquality.ui.theme.AirQualityTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AirQualityTheme {
                val navController = rememberNavController()

                NavHost(
                    navController = navController,
                    startDestination = HourlyRoute
                ) {
                    composable<HourlyRoute> {
                        HourlyScreen(
                            onLocationClick = { location ->
                                navController.navigate(
                                    DailyRoute(
                                        city = location.city,
                                        state = location.state,
                                        zipcode = location.zipcode,
                                        latitude = location.latitude,
                                        longitude = location.longitude,
                                    )
                                )
                            }
                        )
                    }

                    composable<DailyRoute> {
                        DailyScreen(
                            onNavigateBack = {
                                navController.popBackStack()
                            }
                        )
                    }
                }
            }
        }
    }
}
