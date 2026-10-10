@file:OptIn(ExperimentalMaterial3Api::class)

package ru.dedmos.fitnesstracker.presentation.map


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
import androidx.compose.foundation.layout.BoxScope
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
import androidx.compose.foundation.lazy.items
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
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.res.stringResource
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
import ru.dedmos.fitnesstracker.R
import ru.dedmos.fitnesstracker.domain.ActivityType
import ru.dedmos.fitnesstracker.presentation.formatters.durationText
import ru.dedmos.fitnesstracker.presentation.mappers.activeTitleRes
import ru.dedmos.fitnesstracker.presentation.ui.theme.LocalAppColors

private const val DEFAULT_ZOOM = 16.2
private const val MAP_STYLE_URL = "https://tiles.openfreemap.org/styles/liberty"

@Composable
fun MapScreen(
    modifier: Modifier = Modifier,
    viewModel: MapScreenViewModel = hiltViewModel(),
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val state by viewModel.state.collectAsState()

    val locationSettingsLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.StartIntentSenderForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            viewModel.processCommand(MapCommand.GetCurrentPosition)
        }
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        val granted = permissions[Manifest.permission.ACCESS_FINE_LOCATION] == true ||
            permissions[Manifest.permission.ACCESS_COARSE_LOCATION] == true
        if (granted) {
            checkLocationSettings(context, locationSettingsLauncher, viewModel)
        }
    }

    LaunchedEffect(Unit) {
        if (hasLocationPermission(context)) {
            checkLocationSettings(context, locationSettingsLauncher, viewModel)
        } else {
            permissionLauncher.launch(
                arrayOf(
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                )
            )
        }
    }

    val cameraState = rememberCameraState(
        firstPosition = CameraPosition(target = Position(0.0, 0.0), zoom = DEFAULT_ZOOM)
    )

    var isProgrammaticCameraMove by remember { mutableStateOf(false) }

    val initialState = state as? MapScreenState.Initial
    if (initialState != null) {
        LaunchedEffect(initialState.currentLocation) {
            val target = initialState.currentLocation
            if (target.latitude == 0.0 && target.longitude == 0.0) return@LaunchedEffect

            isProgrammaticCameraMove = true
            try {
                cameraState.animateTo(
                    CameraPosition(
                        target = Position(target.longitude, target.latitude),
                        zoom = DEFAULT_ZOOM
                    )
                )
            } finally {
                isProgrammaticCameraMove = false
            }
        }

        LaunchedEffect(cameraState.position.target) {
            if (isProgrammaticCameraMove) return@LaunchedEffect
            val position = cameraState.position.target
            viewModel.processCommand(
                MapCommand.SetCoordinates(lat = position.latitude, long = position.longitude)
            )
        }
    }

    Scaffold(
        modifier = modifier,
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.map_title),
                        fontWeight = FontWeight.W600,
                        fontSize = 17.sp
                    )
                },
                navigationIcon = {
                    if (state !is MapScreenState.DoActivity) {
                        Icon(
                            modifier = Modifier
                                .padding(start = 8.dp)
                                .clickable { onBack() },
                            imageVector = Icons.AutoMirrored.Filled.ArrowBackIos,
                            contentDescription = stringResource(R.string.cd_back),
                            tint = MaterialTheme.colorScheme.primary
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
            ActivityMap(state = state, cameraState = cameraState)

            when (val current = state) {
                is MapScreenState.Initial -> InitialBottomSheet(
                    state = current,
                    onSelectType = {
                        viewModel.processCommand(MapCommand.SelectActivityType(it))
                    },
                    onStart = { viewModel.processCommand(MapCommand.StartActivity) }
                )

                is MapScreenState.DoActivity -> ActiveActivityBottomSheet(
                    state = current,
                    onFinish = {
                        viewModel.processCommand(MapCommand.Finish)
                        onBack()
                    }
                )
            }
        }
    }
}

@Composable
private fun BoxScope.ActivityMap(
    state: MapScreenState,
    cameraState: org.maplibre.compose.camera.CameraState
) {
    MaplibreMap(
        cameraState = cameraState,
        modifier = Modifier.fillMaxSize(),
        baseStyle = BaseStyle.Uri(MAP_STYLE_URL)
    ) {
        val startLocation = when (state) {
            is MapScreenState.Initial -> state.currentLocation
            is MapScreenState.DoActivity -> state.startPoint
        }

        val hasStart = startLocation.latitude != 0.0 || startLocation.longitude != 0.0
        if (!hasStart) return@MaplibreMap

        val startSource = rememberGeoJsonSource(
            data = GeoJsonData.Features(
                Point(Position(startLocation.longitude, startLocation.latitude))
            )
        )

        if (state is MapScreenState.DoActivity) {
            CircleLayer(
                id = "start-location-layer",
                source = startSource,
                radius = const(10.dp),
                color = const(Color.Red)
            )

            if (state.path.size >= 2) {
                val pathSource = rememberGeoJsonSource(
                    data = GeoJsonData.Features(
                        LineString(state.path.map { Position(it.longitude, it.latitude) })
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

    if (state is MapScreenState.Initial) {
        Text(
            text = stringResource(R.string.map_current_position),
            modifier = Modifier.align(Alignment.Center),
            fontSize = 40.sp
        )
    }
}

@Composable
private fun BoxScope.InitialBottomSheet(
    state: MapScreenState.Initial,
    onSelectType: (ActivityType) -> Unit,
    onStart: () -> Unit
) {
    BottomSheet(modifier = Modifier.align(Alignment.BottomCenter).fillMaxHeight(0.33f)) {
        Spacer(modifier = Modifier.weight(1f))

        Text(
            text = stringResource(R.string.map_ready_question),
            fontWeight = FontWeight.W600,
            fontSize = 22.sp
        )

        Spacer(modifier = Modifier.weight(1f))

        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 22.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            items(ActivityType.entries) { type ->
                ActivityTypeCard(
                    type = type,
                    selectedType = state.type,
                    onClick = { onSelectType(type) }
                )
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Button(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 22.dp),
            onClick = onStart,
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            ),
            shape = RoundedCornerShape(10.dp)
        ) {
            Text(
                modifier = Modifier.padding(vertical = 7.dp),
                text = stringResource(R.string.action_start),
                fontWeight = FontWeight.W600,
                fontSize = 17.sp,
                textAlign = TextAlign.Center
            )
        }

        Spacer(modifier = Modifier.weight(1f))
    }
}

@Composable
private fun BoxScope.ActiveActivityBottomSheet(
    state: MapScreenState.DoActivity,
    onFinish: () -> Unit
) {
    BottomSheet(modifier = Modifier.align(Alignment.BottomCenter).fillMaxHeight(0.25f)) {
        Spacer(modifier = Modifier.weight(1f))

        Text(
            text = stringResource(state.type.activeTitleRes()),
            fontWeight = FontWeight.W600,
            fontSize = 22.sp,
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.Start)
        )

        Spacer(modifier = Modifier.weight(1f))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = stringResource(R.string.activity_distance_km, state.distance),
                fontWeight = FontWeight.W400,
                fontSize = 24.sp
            )
            Text(
                text = durationText(state.time),
                fontWeight = FontWeight.W400,
                fontSize = 24.sp
            )
        }

        Button(
            onClick = onFinish,
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            ),
            shape = CircleShape,
            modifier = Modifier.size(70.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Flag,
                tint = MaterialTheme.colorScheme.onPrimary,
                contentDescription = stringResource(R.string.cd_finish)
            )
        }

        Spacer(modifier = Modifier.weight(1f))
    }
}

@Composable
private fun BottomSheet(
    modifier: Modifier = Modifier,
    content: @Composable androidx.compose.foundation.layout.ColumnScope.() -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(topStart = 25.dp, topEnd = 25.dp))
            .background(MaterialTheme.colorScheme.surface)
            .padding(horizontal = 24.dp)
            .pointerInput(Unit) {
                detectDragGestures { change, _ -> change.consume() }
            },
        content = content
    )
}

private fun hasLocationPermission(context: Context): Boolean =
    checkSelfPermission(context, Manifest.permission.ACCESS_FINE_LOCATION) ==
        PackageManager.PERMISSION_GRANTED ||
        checkSelfPermission(context, Manifest.permission.ACCESS_COARSE_LOCATION) ==
        PackageManager.PERMISSION_GRANTED

private fun checkLocationSettings(
    context: Context,
    launcher: ActivityResultLauncher<IntentSenderRequest>,
    viewModel: MapScreenViewModel
) {
    val locationRequest = LocationRequest.Builder(Priority.PRIORITY_HIGH_ACCURACY, 1000L).build()
    val locationSettingsRequest = LocationSettingsRequest.Builder()
        .addLocationRequest(locationRequest)
        .build()

    LocationServices.getSettingsClient(context)
        .checkLocationSettings(locationSettingsRequest)
        .addOnSuccessListener { viewModel.processCommand(MapCommand.GetCurrentPosition) }
        .addOnFailureListener { exception ->
            if (exception is ResolvableApiException) {
                launcher.launch(IntentSenderRequest.Builder(exception.resolution.intentSender).build())
            }
        }
}