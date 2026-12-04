package com.starshines.airquality.ui.screen.hourly

import android.content.res.Configuration
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.starshines.airquality.ui.theme.AirQualityTheme
import kotlinx.serialization.Serializable


@Serializable
object HourlyRoute

@Composable
//@Destination<RootGraph>(start = true)
fun HourlyScreen(
//    navigator: DestinationsNavigator,
) {

}

@Composable
private fun Content(

) {
    Scaffold(

    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.padding((innerPadding))
        ) {

        }
    }
}

@Preview(showBackground = true, showSystemUi = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun ContentPreview() {
    AirQualityTheme {
        Content()
    }
}
