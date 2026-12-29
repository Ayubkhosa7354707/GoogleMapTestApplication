package com.ayub.khosa.googlemaptestapplication

import android.Manifest
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.ayub.khosa.googlemaptestapplication.screens.MapScreen
import com.ayub.khosa.googlemaptestapplication.screens.MapViewModel
import com.ayub.khosa.googlemaptestapplication.screens.WithPermission
import com.ayub.khosa.googlemaptestapplication.ui.theme.GoogleMapTestApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GoogleMapTestApplicationTheme {

//                AIzaSyC6PyMmJ42TyQSBCLYksdxysrtWs73nENE
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    Greeting(
//                        name = "Android",
//                        modifier = Modifier.padding(innerPadding)
//                    )

                    WithPermission(
                        modifier = Modifier.padding(innerPadding),

                        permission_ACCESS_FINE_LOCATION = Manifest.permission.ACCESS_FINE_LOCATION,
                        permission_ACCESS_COARSE_LOCATION = Manifest.permission.ACCESS_COARSE_LOCATION,

                        ) {
                        val viewmodel = MapViewModel()
                        MapScreen(viewmodel, modifier = Modifier.padding(innerPadding))

                    }

                }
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
    GoogleMapTestApplicationTheme {
        Greeting("Android")
    }
}