package com.truth.app

import android.Manifest
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.pm.PackageManager
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.MapView
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.model.*

class GuardianModeActivity : AppCompatActivity(), OnMapReadyCallback {

    private var isTracking = false
    private lateinit var toggleTrackingButton: Button
    private lateinit var requestCheckInButton: Button
    private lateinit var mapView: MapView
    private var googleMap: GoogleMap? = null
    private var locationMarker: Marker? = null
    private var safeZoneCircle: Circle? = null

    private val locationReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context?, intent: Intent?) {
            if (intent?.action == LocationService.ACTION_LOCATION_UPDATE) {
                val latitude = intent.getDoubleExtra(LocationService.EXTRA_LATITUDE, 0.0)
                val longitude = intent.getDoubleExtra(LocationService.EXTRA_LONGITUDE, 0.0)
                updateMapLocation(latitude, longitude)
                checkSafeZone(LatLng(latitude, longitude))
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_guardian_mode)

        toggleTrackingButton = findViewById(R.id.buttonToggleTracking)
        requestCheckInButton = findViewById(R.id.buttonRequestCheckIn)
        mapView = findViewById(R.id.mapView)

        mapView.onCreate(savedInstanceState)
        mapView.getMapAsync(this)

        toggleTrackingButton.setOnClickListener {
            if (isTracking) {
                stopLocationService()
            } else {
                checkPermissionsAndStartService()
            }
        }

        requestCheckInButton.setOnClickListener {
            // In a real app, this would send a push notification to the child's device.
            // For now, we simulate it by launching the activity directly.
            startActivity(Intent(this, SafetyCheckActivity::class.java))
        }

        registerReceiver(locationReceiver, IntentFilter(LocationService.ACTION_LOCATION_UPDATE))
    }

    private fun updateMapLocation(latitude: Double, longitude: Double) {
        val newLocation = LatLng(latitude, longitude)
        googleMap?.let {
            if (locationMarker == null) {
                locationMarker = it.addMarker(MarkerOptions().position(newLocation).title("Child's Location"))
            } else {
                locationMarker?.position = newLocation
            }
            it.moveCamera(CameraUpdateFactory.newLatLngZoom(newLocation, 15f))
        }
    }

    private fun checkPermissionsAndStartService() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.ACCESS_FINE_LOCATION), LOCATION_PERMISSION_REQUEST_CODE)
        } else {
            startLocationService()
        }
    }

    private fun startLocationService() {
        val serviceIntent = Intent(this, LocationService::class.java)
        startService(serviceIntent)
        isTracking = true
        toggleTrackingButton.text = "Stop Tracking"
        Toast.makeText(this, "Location tracking started.", Toast.LENGTH_SHORT).show()
    }

    private fun stopLocationService() {
        val serviceIntent = Intent(this, LocationService::class.java)
        stopService(serviceIntent)
        isTracking = false
        toggleTrackingButton.text = "Start Tracking"
        Toast.makeText(this, "Location tracking stopped.", Toast.LENGTH_SHORT).show()
    }

    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>, grantResults: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == LOCATION_PERMISSION_REQUEST_CODE) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                startLocationService()
            } else {
                Toast.makeText(this, "Location permission denied.", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onMapReady(map: GoogleMap) {
        googleMap = map
        googleMap?.setOnMapLongClickListener { latLng ->
            addOrUpdateSafeZone(latLng)
        }
    }

    private fun addOrUpdateSafeZone(latLng: LatLng) {
        safeZoneCircle?.remove()
        safeZoneCircle = googleMap?.addCircle(
            CircleOptions()
                .center(latLng)
                .radius(100.0) // 100 meters
                .strokeColor(Color.BLUE)
                .fillColor(0x220000FF)
                .strokeWidth(5f)
        )
        Toast.makeText(this, "Safe Zone created.", Toast.LENGTH_SHORT).show()
    }

    private fun checkSafeZone(currentLocation: LatLng) {
        safeZoneCircle?.let {
            val distance = FloatArray(1)
            android.location.Location.distanceBetween(
                currentLocation.latitude,
                currentLocation.longitude,
                it.center.latitude,
                it.center.longitude,
                distance
            )
            if (distance[0] > it.radius) {
                // The child is outside the safe zone
                NotificationHelper.showHighPriorityAlert(this, "Safe Zone Alert", "Your child has left the designated Safe Zone.", "Child", "Exited Safe Zone")

            }
        }
    }

    override fun onResume() {
        super.onResume()
        mapView.onResume()
    }

    override fun onStart() {
        super.onStart()
        mapView.onStart()
    }

    override fun onStop() {
        super.onStop()
        mapView.onStop()
    }

    override fun onPause() {
        super.onPause()
        mapView.onPause()
    }

    override fun onDestroy() {
        super.onDestroy()
        unregisterReceiver(locationReceiver)
        mapView.onDestroy()
    }

    override fun onLowMemory() {
        super.onLowMemory()
        mapView.onLowMemory()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        mapView.onSaveInstanceState(outState)
    }

    companion object {
        private const val LOCATION_PERMISSION_REQUEST_CODE = 1
    }
}
