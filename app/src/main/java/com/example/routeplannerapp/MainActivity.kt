package com.example.routeplannerapp

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // UI Components
    private lateinit var locationSearch: EditText
    private lateinit var createVideoBtn: Button
    private lateinit var routeSettingsBtn: Button
    private lateinit var saveBtn: Button
    private lateinit var loadBtn: Button
    private lateinit var deleteBtn: Button
    private lateinit var routeNameDisplay: TextView
    private lateinit var mapPlaceholder: RelativeLayout

    // Demo route state
    private var hasRoute = true  // Start with a route like Figma
    private var currentRouteName = "Kochi - Los Angeles"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initializeViews()
        setupLocationSearch()
        setupButtons()
        updateUI()
    }

    private fun initializeViews() {
        locationSearch = findViewById(R.id.location_search)
        createVideoBtn = findViewById(R.id.create_video_btn)
        routeSettingsBtn = findViewById(R.id.route_settings_btn)
        saveBtn = findViewById(R.id.save_btn)
        loadBtn = findViewById(R.id.load_btn)
        deleteBtn = findViewById(R.id.delete_btn)
        routeNameDisplay = findViewById(R.id.route_name_display)

        // Start with route visible like in Figma
        routeNameDisplay.visibility = View.VISIBLE
        routeNameDisplay.text = currentRouteName
    }

    private fun setupLocationSearch() {
        // Sample locations matching Figma style
        val sampleLocations = listOf(
            "New York",
            "London, United Kingdom",
            "Heathrow LHR",
            "Stansted STN",
            "Paris, France",
            "Tokyo, Japan",
            "Kochi, India",
            "Los Angeles, USA",
            "Dubai, UAE",
            "Singapore"
        )

        // Setup autocomplete for location search
        val adapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, sampleLocations)
        if (locationSearch is AutoCompleteTextView) {
            (locationSearch as AutoCompleteTextView).apply {
                setAdapter(adapter)
                threshold = 1
            }
        }

        locationSearch.setOnFocusChangeListener { _, hasFocus ->
            if (hasFocus) {
                showToast("Search for locations to add to route...")
            }
        }

        // Handle location selection
        locationSearch.setOnEditorActionListener { _, _, _ ->
            val location = locationSearch.text.toString()
            if (location.isNotEmpty()) {
                createDemoRoute(location)
            }
            false
        }
    }

    private fun setupButtons() {
        createVideoBtn.setOnClickListener {
            if (hasRoute) {
                showToast("🎬 Creating video for: $currentRouteName")
                simulateVideoCreation()
            } else {
                showToast("Please create a route first!")
            }
        }

        routeSettingsBtn.setOnClickListener {
            showRouteSettings()
        }

        saveBtn.setOnClickListener {
            saveRoute()
        }

        loadBtn.setOnClickListener {
            loadRoute()
        }

        deleteBtn.setOnClickListener {
            deleteRoute()
        }
    }

    private fun createDemoRoute(destination: String) {
        hasRoute = true
        currentRouteName = "Route to $destination"
        updateUI()
        showToast("✈️ Route created to $destination!")
        locationSearch.setText("")
    }

    private fun updateUI() {
        if (hasRoute) {
            routeNameDisplay.text = currentRouteName
            routeNameDisplay.visibility = View.VISIBLE
        } else {
            routeNameDisplay.visibility = View.GONE
        }
    }

    private fun simulateVideoCreation() {
        showToast("🎬 Generating route video...")

        // Simulate processing time
        android.os.Handler(android.os.Looper.getMainLooper()).postDelayed({
            showToast("✅ Video created successfully!")

            // Show video ready dialog
            androidx.appcompat.app.AlertDialog.Builder(this)
                .setTitle("Video Ready! 🎥")
                .setMessage("Your route video has been created successfully.\n\nRoute: $currentRouteName")
                .setPositiveButton("Share") { _, _ ->
                    showToast("Sharing video...")
                }
                .setNegativeButton("Save to Gallery") { _, _ ->
                    showToast("Video saved to gallery!")
                }
                .setNeutralButton("Close", null)
                .show()
        }, 2500)
    }

    private fun showRouteSettings() {
        val options = arrayOf(
            "🚗 Driving",
            "✈️ Flying",
            "🚂 Train",
            "🚶 Walking",
            "🚴 Cycling",
            "🚌 Transit"
        )

        androidx.appcompat.app.AlertDialog.Builder(this)
            .setTitle("Route Settings")
            .setItems(options) { _, which ->
                val selected = options[which]
                showToast("Route mode: $selected")
            }
            .show()
    }

    private fun saveRoute() {
        if (!hasRoute) {
            showToast("No route to save!")
            return
        }

        val input = EditText(this)
        input.setText(currentRouteName)

        androidx.appcompat.app.AlertDialog.Builder(this)
            .setTitle("💾 Save Route")
            .setMessage("Enter route name:")
            .setView(input)
            .setPositiveButton("Save") { _, _ ->
                val routeName = input.text.toString()
                if (routeName.isNotEmpty()) {
                    currentRouteName = routeName
                    updateUI()
                    showToast("💾 Route '$routeName' saved!")
                } else {
                    showToast("Please enter a route name")
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun loadRoute() {
        val savedRoutes = arrayOf(
            "✈️ Kochi - Los Angeles",
            "🏠 Home to Work",
            "✈️ Dubai Trip",
            "🌍 Europe Tour",
            "🏖️ Weekend Getaway",
            "🚗 City Road Trip",
            "⛩️ Tokyo Adventure"
        )

        androidx.appcompat.app.AlertDialog.Builder(this)
            .setTitle("📂 Load Route")
            .setItems(savedRoutes) { _, which ->
                val selectedRoute = savedRoutes[which].substring(2) // Remove emoji
                hasRoute = true
                currentRouteName = selectedRoute
                updateUI()
                showToast("📂 Loaded: $selectedRoute")
            }
            .show()
    }

    private fun deleteRoute() {
        if (!hasRoute) {
            showToast("No route to delete!")
            return
        }

        androidx.appcompat.app.AlertDialog.Builder(this)
            .setTitle("🗑️ Delete Route")
            .setMessage("Are you sure you want to delete '$currentRouteName'?")
            .setPositiveButton("Delete") { _, _ ->
                hasRoute = false
                currentRouteName = ""
                updateUI()
                showToast("🗑️ Route deleted!")
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}