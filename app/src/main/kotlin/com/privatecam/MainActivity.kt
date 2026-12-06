package com.privatecam

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.permission
import androidx.compose.foundation.layout.align
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.relative.relativeOf
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawVector
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.unit.dp
import androidx.camera.core
import androidx.camera.lifecycle
import androidx.camera.view.PreviewView
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat

class MainActivity : ComponentActivity() {

    private static final TAG = "PrivateCamMain"
    private static final REQUEST_CAMERA_PERMISSION = 1001

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Check camera permission
        val permission = ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)

        if (permission != PackageManager.PERMISSION_GRANTED) {
            // Request permission
            activityPermission.requestPermissions(
                this,
                arrayOf(Manifest.permission.CAMERA),
                REQUEST_CAMERA_PERMISSION
            )
        }

        setContent {
            PrivateCamTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    CameraPreviewComposable()
                }
            }
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == REQUEST_CAMERA_PERMISSION) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                // Permission granted, continue
            } else {
                Toast.makeText(context = LocalContext.current, "Camera permission required", Toast.LENGTH_LONG).show()
                // Exit or disable camera features
            }
        }
    }
}

/**
 * Composable that displays the camera preview using CameraX
 */
@Composable
fun CameraPreviewComposable() {
    val context = LocalContext.current

    // Check if camera permission is granted
    val hasPermission = remember {
        canRequestPermissions(
            permissions = arrayOf(Manifest.permission.CAMERA)
        ) { granted ->
            // Handle permission result
            if (!granted) {
                Toast.makeText(context, "Camera permission denied", Toast.LENGTH_LONG).show()
            }
        }
    }

    // PreviewView for camera display
    var previewView by remember { mutableStateOf<PreviewView?>(null) }

    // Effectively initialize camera when permission is granted and view is ready
    LaunchedEffect(hasPermission) {
        if (hasPermission && previewView != null) {
            initCamera(previewView!!
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        if (hasPermission) {
            PreviewView(modifier = Modifier.fillMaxSize()) { preview ->
                previewView = preview
            }
        } else {
            Text(
                text = "Sin permiso de cámara",
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.align(Alignment.Center)
            )
        }
    }
}

/**
 * Initializes CameraX preview use case
 */
fun initCamera(previewView: PreviewView) {
    // Create preview use case
    val preview = Preview.Builder()
        .build()
        .also {
            it.setSurfaceProvider(previewView.surfaceProvider)
        }

    // Use ProcessCameraProvider to manage camera lifecycle
    val cameraProviderFuture = androidx.camera.lifecycle.ProcessCameraProvider.getInstance(LocalContext.current)

    lifecycleScope.launchWhenCreated {
        try {
            val cameraProvider = cameraProviderFuture.get()
            cameraProvider.unbindAll()

            // Bind preview use case to lifecycle
            cameraProvider.bindToLifecycle(
                this,
                androidx.lifecycle.Lifecycle.State.STARTED,
                preview
            )
        } catch (exc: Exception) {
            Log.e("PrivateCam", "Camera initialization failed", exc)
        }
    }
}