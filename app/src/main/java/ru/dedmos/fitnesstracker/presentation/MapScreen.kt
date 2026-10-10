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
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBackIos
import androidx.compose.material.icons.filled.Flag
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat.checkSelfPermission
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.google.android.gms.common.api.ResolvableApiException
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.LocationSettingsRequest
import com.google.android.gms.location.Priority
import org.maplibre.compose.camera.CameraPosition
import org.maplibre.compose.camera.rememberCameraState
import org.maplibre.compose.expressions.dsl.const
import org.maplibre.compose.layers.CircleLayer
import org.maplibre.compose.layers.LineLayer
import org.maplibre.compose.map.MaplibreMap
import org.maplibre.compose.sources.GeoJsonData
import org.maplibre.compose.sources.rememberGeoJsonSource
import org.maplibre.compose.style.BaseStyle
import org.maplibre.spatialk.geojson.LineString
import org.maplibre.spatialk.geojson.Point
import org.maplibre.spatialk.geojson.Position

@Composable
fun MapScreen(
    modifier: Modifier = Modifier,
    viewModel: MapScreenViewModel = hiltViewModel(),
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val state = viewModel.state.collectAsState()


    var isNavBack by remember {mutableStateOf(false) }

    val handleBAck = {
        if(!isNavBack){
            isNavBack = true
            onBack()
        }
    }

    val locationSettingsLauncher =
        rememberLauncherForActivityResult(
            ActivityResultContracts.StartIntentSenderForResult()
        ) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                viewModel.processCommands(MapCommands.GetCurrentPosition)
            }
        }

    var isProgrammaticCameraMove by remember {
        mutableStateOf(false)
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
            zoom = 16.2
        )
    )

    if (state.value is States.Initial) {

        LaunchedEffect(
            (state.value as States.Initial).currentLocation.latitude,
            (state.value as States.Initial).currentLocation.longitude
        ) {

            if (
                (state.value as States.Initial).currentLocation.latitude != 0.0 &&
                (state.value as States.Initial).currentLocation.longitude != 0.0
            ) {

                isProgrammaticCameraMove = true

                try {

                    cameraState.animateTo(
                        CameraPosition(
                            target = Position(
                                (state.value as States.Initial).currentLocation.longitude,
                                (state.value as States.Initial).currentLocation.latitude
                            ),
                            zoom = 16.2
                        )
                    )

                } finally {
                    isProgrammaticCameraMove = false
                }
            }
        }
    }

    LaunchedEffect(cameraState.position.target, state.value) {

        if (state.value !is States.Initial) {
            return@LaunchedEffect
        }

        if (isProgrammaticCameraMove) {
            return@LaunchedEffect
        }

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
                    if(!(state.value is States.DoActivity)){
                        Icon(
                            modifier = Modifier
                                .padding(start = 8.dp)
                                .clickable {
                                    handleBAck()
                                },
                            imageVector = Icons.AutoMirrored.Filled.ArrowBackIos,
                            contentDescription = "back",
                            tint = Color(0xFF007AFF)
                        )
                    }

                }
            )
        }

    ) { innerPadding ->

        Box(
            modifier = modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            Box(
                modifier = Modifier.fillMaxSize()
            ) {

                MaplibreMap(
                    cameraState = cameraState,
                    modifier = Modifier.fillMaxSize(),
                    baseStyle = BaseStyle.Uri(
                        "https://tiles.openfreemap.org/styles/liberty"
                    )
                ) {

                    val startLocation = when (val currentState = state.value) {

                        is States.Initial ->
                            currentState.currentLocation

                        is States.DoActivity ->
                            currentState.startPoint

                        is States.Finish ->
                            null
                    }

                    if (
                        startLocation != null &&
                        startLocation.latitude != 0.0 &&
                        startLocation.longitude != 0.0
                    ) {

                        val source = rememberGeoJsonSource(
                            data = GeoJsonData.Features(
                                Point(
                                    Position(
                                        startLocation.longitude,
                                        startLocation.latitude
                                    )
                                )
                            )
                        )

                        if (state.value is States.DoActivity) {

                            CircleLayer(
                                id = "start-location-layer",
                                source = source,
                                radius = const(10.dp),
                                color = const(Color.Red)
                            )
                        }
                        if(state.value is States.DoActivity){
                            if ((state.value as States.DoActivity).path.size >= 2) {
                                val pathSource = rememberGeoJsonSource(
                                    data = GeoJsonData.Features(
                                        LineString(
                                            (state.value as States.DoActivity).path.map {
                                                Position(
                                                    it.longitude,
                                                    it.latitude
                                                )
                                            }
                                        )
                                    )
                                )
                                LineLayer(
                                    id = "activity-path-layer",
                                    source = pathSource,
                                    color = const(Color.Blue),
                                    width = const(5.dp)
                                )
                            }
                        }
                    }
                }
                if (state.value is States.Initial) {

                    Text(
                        text = "📍",
                        modifier = Modifier.align(Alignment.Center),
                        fontSize = 40.sp
                    )
                }
            }
            if (state.value is States.Initial) {

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,

                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .fillMaxWidth()
                        .fillMaxHeight(0.33f)
                        .clip(
                            RoundedCornerShape(
                                topStart = 25.dp,
                                topEnd = 25.dp
                            )
                        )
                        .background(Color.White)
                        .pointerInput(Unit) {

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
                        fontSize = 22.sp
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
                                    viewModel.processCommands(
                                        MapCommands.SelectActivityType(
                                            ActivityType.BICYCLE
                                        )
                                    )
                                },
                                type = ActivityType.BICYCLE,
                                isSelectedType =
                                    (state.value as States.Initial).type
                            )
                        }

                        item(key = "бег") {

                            ActivityTypeCard(
                                onClick = {
                                    viewModel.processCommands(
                                        MapCommands.SelectActivityType(
                                            ActivityType.RUN
                                        )
                                    )
                                },
                                type = ActivityType.RUN,
                                isSelectedType =
                                    (state.value as States.Initial).type
                            )
                        }
                    }

                    Spacer(modifier.weight(1f))

                    Button(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 22.dp),

                        onClick = {
                            viewModel.processCommands(
                                MapCommands.StartActivity
                            )
                        },

                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF007AFF)
                        ),

                        shape = RoundedCornerShape(10.dp)

                    ) {

                        Text(
                            modifier = Modifier.padding(vertical = 7.dp),
                            text = "Старт",
                            fontWeight = FontWeight.W600,
                            fontSize = 17.sp,
                            textAlign = TextAlign.Center
                        )
                    }

                    Spacer(modifier.weight(1f))
                }
            }
            if (state.value is States.DoActivity) {

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,

                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .fillMaxWidth()
                        .fillMaxHeight(0.25f)
                        .clip(
                            RoundedCornerShape(
                                topStart = 25.dp,
                                topEnd = 25.dp
                            )
                        )
                        .background(Color.White)
                        .padding(horizontal = 24.dp)
                        .pointerInput(Unit) {

                            detectDragGestures(
                                onDrag = { change, dragAmount ->
                                    change.consume()
                                }
                            )
                        }

                ) {

                    Spacer(modifier.weight(1f))

                    Text(
                        text = (state.value as States.DoActivity).type.onActive,
                        fontWeight = FontWeight.W600,
                        fontSize = 22.sp,
                        modifier = Modifier
                            .fillMaxWidth()
                            .align(Alignment.Start)
                    )

                    Spacer(modifier.weight(1f))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {

                        Text(
                            text = String.format("%.2f",(state.value as States.DoActivity).distance),
                            fontWeight = FontWeight.W400,
                            fontSize = 24.sp
                        )

                        Text(
                            text = "${(state.value as States.DoActivity).time}",
                            fontWeight = FontWeight.W400,
                            fontSize = 24.sp
                        )
                    }

                    Button(
                        onClick = {
                            viewModel.processCommands(MapCommands.Finish)
                            handleBAck()
                        },

                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF007AFF)
                        ),

                        shape = CircleShape,
                        modifier = Modifier.size(70.dp)

                    ) {

                        Icon(
                            imageVector = Icons.Default.Flag,
                            tint = Color.White,
                            contentDescription = "Finish"
                        )
                    }

                    Spacer(modifier.weight(1f))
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
            viewModel.processCommands(
                MapCommands.GetCurrentPosition
            )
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



