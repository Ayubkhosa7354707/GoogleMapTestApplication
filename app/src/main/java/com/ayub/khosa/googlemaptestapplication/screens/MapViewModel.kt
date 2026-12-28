package com.ayub.khosa.googlemaptestapplication.screens


import android.annotation.SuppressLint
import android.content.Context
import android.content.pm.PackageManager
import android.location.Location
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.google.android.gms.maps.model.LatLng
import androidx.compose.runtime.State
import androidx.core.content.ContextCompat
import androidx.lifecycle.viewModelScope
import com.ayub.khosa.firebasechatappapplicationcompose.utils.FlowBackResponse
import com.ayub.khosa.googlemaptestapplication.utils.PrintLogs
import com.google.android.gms.common.api.Response
import com.google.android.gms.location.CurrentLocationRequest
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.google.android.gms.tasks.CancellationTokenSource
import kotlinx.coroutines.cancel
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.channels.trySendBlocking
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.launch

class MapViewModel : ViewModel() {

    // State to hold the user's location as LatLng (latitude and longitude)
    private val _userLocation = mutableStateOf<LatLng?>(null)
    val userLocation: State<LatLng?> = _userLocation


    @SuppressLint("MissingPermission") // Ensure permissions are checked before calling
    fun fetchUserLocation(fusedLocationClient: FusedLocationProviderClient) =
        viewModelScope.launch {

            PrintLogs.printInfo("fetchUserLocation")




            try {


                fusedLocationClient.getCurrentLocation(
                    Priority.PRIORITY_HIGH_ACCURACY,
                    CancellationTokenSource().token
                ).addOnSuccessListener { location: Location? ->
                    if (location != null) {
                        val userLatLng = LatLng(location.latitude, location.longitude)
                        PrintLogs.printInfo("fetchUserLocation userLatLng -> " + userLatLng.toString())
                        _userLocation.value = userLatLng
                    }
                }

                PrintLogs.printInfo("fetchUserLocation success")
            } catch (e: Exception) {
                e.printStackTrace()
                PrintLogs.printE("fetchUserLocation error -> " + e.message)
            }
        }


}