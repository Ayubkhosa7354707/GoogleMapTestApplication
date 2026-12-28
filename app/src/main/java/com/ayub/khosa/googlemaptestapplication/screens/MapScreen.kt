package com.ayub.khosa.googlemaptestapplication.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.android.gms.location.LocationServices
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.rememberCameraPositionState

@SuppressLint("UnrememberedMutableState")
@Composable
fun MapScreen(mapViewModel: MapViewModel, modifier: Modifier) {

    var lahoreCity = LatLng(31.5204, 74.3587)
 //   var jampurCity = LatLng(29.632027, 70.589947)
    var karachiCity = LatLng(24.8608, 67.0104)
    var currentCity =   lahoreCity
    // Obtain the current context
    val context = LocalContext.current

    val fusedLocationClient = remember { LocationServices.getFusedLocationProviderClient(context) }


    val userLocation by mapViewModel.userLocation
    currentCity = userLocation ?: karachiCity



    // Initialize the camera position state, which controls the camera's position on the map

    val cameraPositionState = rememberCameraPositionState { }


    // Display the Google Map
    GoogleMap(
        modifier = Modifier.fillMaxSize(),
        cameraPositionState = cameraPositionState
    ) {
        // If the user's location is available, place a marker on the map
        currentCity?.let {
            Marker(
                state = MarkerState(position = it), // Place the marker at the user's location
                title = "Your Location", // Set the title for the marker
                snippet = "This is where you are currently located." // Set the snippet for the marker
            )
            // Move the camera to the user's location with a zoom level of 10f
            cameraPositionState.position = CameraPosition.fromLatLngZoom(it, 10f)
        }
    }


    Row(
        modifier = modifier.wrapContentSize(),
        horizontalArrangement = Arrangement.Center ,
        verticalAlignment = Alignment.Bottom
    ) {
        OutlinedButton(
            shape = RectangleShape,
            onClick = {
                // Observe the user's location from the ViewModel

                mapViewModel.fetchUserLocation(fusedLocationClient)


            },
        ) {
            Text(
                text = "Refresh",
                style = TextStyle(
                    color = Color.Blue,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Light,
                    fontFamily = FontFamily.Serif
                ),
            )
        }
    }
}