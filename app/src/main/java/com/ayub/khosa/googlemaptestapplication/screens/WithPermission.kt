package com.ayub.khosa.googlemaptestapplication.screens


import android.content.pm.PackageManager
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext


@Composable
fun WithPermission(
    modifier: Modifier = Modifier,
    permission_ACCESS_FINE_LOCATION: String,
    permission_ACCESS_COARSE_LOCATION: String,
    content: @Composable () -> Unit
) {
    val context = LocalContext.current
    var permissionGranted_ACCESS_FINE_LOCATION by remember {
        mutableStateOf(context.checkSelfPermission(permission_ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED)
    }
    var permissionGranted_ACCESS_COARSE_LOCATION by remember {
        mutableStateOf(context.checkSelfPermission(permission_ACCESS_COARSE_LOCATION) == PackageManager.PERMISSION_GRANTED)
    }
    if (!permissionGranted_ACCESS_FINE_LOCATION) {
        PermissionRequiredScreen(
            modifier = modifier, permissionname = "ACCESS_FINE_LOCATION",
            permission = permission_ACCESS_FINE_LOCATION
        ) {
            permissionGranted_ACCESS_FINE_LOCATION = true
        }
    } else if (!permissionGranted_ACCESS_COARSE_LOCATION) {
        PermissionRequiredScreen(
            modifier = modifier, permissionname = "ACCESS_COARSE_LOCATION",
            permission = permission_ACCESS_COARSE_LOCATION
        ) {
            permissionGranted_ACCESS_COARSE_LOCATION = true
        }
    } else {
        Surface(modifier = modifier) {
            content()
        }
    }
}