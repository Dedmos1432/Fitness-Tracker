@file:OptIn(ExperimentalMaterial3Api::class)

package ru.dedmos.fitnesstracker.presentation

import android.Manifest
import android.app.Activity
import android.content.Context
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.IntentSenderRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBackIos
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.TextUnit.Companion
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.core.content.ContextCompat.checkSelfPermission
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.google.android.gms.common.api.ResolvableApiException
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.LocationSettingsRequest
import com.google.android.gms.location.Priority
import org.maplibre.compose.camera.CameraPosition
import org.maplibre.compose.camera.rememberCameraState
import org.maplibre.compose.map.MaplibreMap
import org.maplibre.compose.style.BaseStyle
import org.maplibre.spatialk.geojson.Position


@Composable
fun MapScreen(modifier: Modifier = Modifier, viewModel: MapScreenViewModel = hiltViewModel()){
    val context = LocalContext.current
    val state  = viewModel.state.collectAsState()
    val locationSettingsLauncher =
        rememberLauncherForActivityResult(
            ActivityResultContracts.StartIntentSenderForResult()
        ) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                viewModel.processCommands(MapCommands.GetCurrentPosition)
            }
        }
    val permissionLauncher =
        rememberLauncherForActivityResult(
            ActivityResultContracts.RequestMultiplePermissions()
        ) { permissions ->

            val fineLocation =
                permissions[
                    Manifest.permission.ACCESS_FINE_LOCATION
                ] == true

            val coarseLocation =
                permissions[
                    Manifest.permission.ACCESS_COARSE_LOCATION
                ] == true

            if (fineLocation || coarseLocation) {
                checkLocationSettings(
                    context = context,
                    launcher = locationSettingsLauncher,
                    viewModel = viewModel
                )
            }
        }


    LaunchedEffect(Unit) {

        val hasPermission =
            checkSelfPermission(
                context,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED ||
                    checkSelfPermission(
                        context,
                        Manifest.permission.ACCESS_COARSE_LOCATION
                    ) == PackageManager.PERMISSION_GRANTED


        if (!hasPermission) {
            permissionLauncher.launch(
                arrayOf(
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                )
            )

        } else {

            checkLocationSettings(
                context = context,
                launcher = locationSettingsLauncher,
                viewModel = viewModel
            )
        }
    }

    val cameraState = rememberCameraState(
        firstPosition = CameraPosition(
            target = Position(0.0, 0.0),
            zoom = 12.0
        )
    )
    var cameraInitialized by remember {
        mutableStateOf(false)
    }

    LaunchedEffect(
        state.value.latitude,
        state.value.longitude
    ) {
        if (
            !cameraInitialized &&
            state.value.latitude != 0.0 &&
            state.value.longitude != 0.0
        ) {
            cameraState.animateTo(
                CameraPosition(
                    target = Position(
                        state.value.longitude,
                        state.value.latitude
                    ),
                    zoom = 16.2
                )
            )

            cameraInitialized = true
        }
    }
    LaunchedEffect(cameraState.position.target) {

        val position = cameraState.position.target

        viewModel.processCommands(
            MapCommands.SetCords(
                lat = position.latitude,
                long = position.longitude
            )
        )
    }

    Scaffold(
        modifier = modifier,
        topBar = {
            CenterAlignedTopAppBar(
                title = {

                    Text(
                        text = "Новая активность",
                        fontWeight = FontWeight.W600,
                        fontSize = 17.sp
                    )
                },
                navigationIcon = {
                    Icon(
                        modifier = Modifier.padding(start = 8.dp),
                        imageVector = Icons.AutoMirrored.Filled.ArrowBackIos,
                        contentDescription = "back",
                        tint = Color(0xFF007AFF)
                    )
                }

            )

        }

    ) {innerPadding->
        Box(modifier.padding(innerPadding).fillMaxSize()){
            Box(
                modifier = Modifier.fillMaxSize()
            ) {

                MaplibreMap(
                    cameraState = cameraState,
                    modifier = Modifier.fillMaxSize(),
                    baseStyle = BaseStyle.Uri(
                        "https://tiles.openfreemap.org/styles/liberty"
                    )
                )

                Text(
                    text = "📍",
                    modifier = Modifier.align(Alignment.Center),
                    fontSize = 40.sp
                )
            }
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .fillMaxHeight(0.33f)
                    .clip(RoundedCornerShape(topStart = 25.dp, topEnd = 25.dp))
                    .background(Color.White)
                    .pointerInput(Unit){
                        detectDragGestures(
                            onDrag = { change, dragAmount ->
                                change.consume()
                            }
                        )
                    }

            ) {
                Spacer(modifier.weight(1f))
                Text(
                    text = "Погнали? :)",
                    fontWeight = FontWeight.W600,
                    fontSize = 22.sp,

                )
                Spacer(modifier.weight(1f))

                LazyRow(
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = PaddingValues(horizontal = 22.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    item(key = "велик") {
                        ActivityTypeCard(
                            onClick = {
                            },
                            type = "велик",
                            isSelected = true
                        )

                    }
                    item(key = "бег") {
                        ActivityTypeCard(
                            onClick = {
                            },
                            type = "бег",
                            isSelected = false
                        )

                    }




                }
                Spacer(modifier.weight(1f))


                Button(
                    modifier = Modifier
                        .fillMaxWidth()
                    .padding(horizontal = 22.dp),
                    onClick = {},
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF007AFF)),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text(
                        modifier = Modifier.padding(horizontal = 68.dp, vertical = 14.dp),
                        text = "Старт",
                        fontWeight = FontWeight.W600,
                        fontSize = 17.sp,
                        textAlign = TextAlign.Center
                    )

                }






            }

        }

    }
}


fun checkLocationSettings(
    context: Context,
    launcher: ActivityResultLauncher<IntentSenderRequest>,
    viewModel: MapScreenViewModel
) {

    val locationRequest =
        LocationRequest.Builder(
            Priority.PRIORITY_HIGH_ACCURACY,
            1000L
        ).build()


    val locationSettingsRequest =
        LocationSettingsRequest.Builder()
            .addLocationRequest(locationRequest)
            .build()


    val settingsClient =
        LocationServices.getSettingsClient(context)


    settingsClient
        .checkLocationSettings(locationSettingsRequest)
        .addOnSuccessListener {
            viewModel.processCommands(MapCommands.GetCurrentPosition)
        }

        .addOnFailureListener { exception ->

            if (exception is ResolvableApiException) {

                val request =
                    IntentSenderRequest.Builder(
                        exception.resolution.intentSender
                    ).build()

                launcher.launch(request)
            }
        }
}

