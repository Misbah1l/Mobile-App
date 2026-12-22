
package com.example.saferoute;

import android.Manifest;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Location;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import android.location.LocationManager;

import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class JourneyActivity extends Activity {

    private static final int LOCATION_PERMISSION_CODE = 101;

    EditText etDestination;
    Button btnStartJourney, btnEndJourney, btnGetLocation;
    TextView tvJourneyStatus, tvCurrentLocation;

    LocationManager locationManager;

    boolean journeyActive = false;
    String currentLocation = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_journey);

        etDestination = findViewById(R.id.etDestination);
        btnStartJourney = findViewById(R.id.btnStartJourney);
        btnEndJourney = findViewById(R.id.btnEndJourney);
        btnGetLocation = findViewById(R.id.btnGetLocation);
        tvJourneyStatus = findViewById(R.id.tvJourneyStatus);
        tvCurrentLocation = findViewById(R.id.tvCurrentLocation);

        locationManager = (LocationManager)
                getSystemService(LOCATION_SERVICE);

        btnGetLocation.setOnClickListener(v -> getCurrentLocation());

        btnStartJourney.setOnClickListener(v -> startJourney());

        btnEndJourney.setOnClickListener(v -> endJourney());

        btnEndJourney.setEnabled(false);
    }

    private void getCurrentLocation() {

        if (ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(
                    this,
                    new String[]{
                            Manifest.permission.ACCESS_FINE_LOCATION,
                            Manifest.permission.ACCESS_COARSE_LOCATION
                    },
                    LOCATION_PERMISSION_CODE
            );

            return;
        }

        try {

            Location location = locationManager
                    .getLastKnownLocation(LocationManager.GPS_PROVIDER);

            if (location == null) {
                location = locationManager
                        .getLastKnownLocation(LocationManager.NETWORK_PROVIDER);
            }

            if (location != null) {

                currentLocation =
                        location.getLatitude() + ", "
                                + location.getLongitude();

                tvCurrentLocation.setText(
                        "Current Location: " + currentLocation
                );

            } else {

                tvCurrentLocation.setText(
                        "Location unavailable. Please enable GPS."
                );
            }

        } catch (SecurityException e) {

            Toast.makeText(this,
                    "Location permission required",
                    Toast.LENGTH_SHORT).show();
        }
    }

    private void startJourney() {

        String destination = etDestination.getText()
                .toString().trim();

        if (destination.isEmpty()) {

            etDestination.setError("Enter your destination");
            return;
        }

        if (currentLocation.isEmpty()) {

            Toast.makeText(this,
                    "Please get your current location first",
                    Toast.LENGTH_SHORT).show();

            return;
        }

        journeyActive = true;

        tvJourneyStatus.setText(
                "Journey Status: Active\nDestination: " + destination
        );

        btnStartJourney.setEnabled(false);
        btnEndJourney.setEnabled(true);

        Toast.makeText(this,
                "Your journey has started!",
                Toast.LENGTH_SHORT).show();

        // Open Google Maps directions
        Uri uri = Uri.parse(
                "https://www.google.com/maps/dir/?api=1&origin="
                        + Uri.encode(currentLocation)
                        + "&destination="
                        + Uri.encode(destination)
        );

        Intent intent = new Intent(Intent.ACTION_VIEW, uri);

        startActivity(intent);
    }

    private void endJourney() {

        journeyActive = false;

        tvJourneyStatus.setText("Journey Status: Completed");

        btnStartJourney.setEnabled(true);
        btnEndJourney.setEnabled(false);

        Toast.makeText(this,
                "Journey completed safely!",
                Toast.LENGTH_LONG).show();
    }

    @Override
    public void onRequestPermissionsResult(
            int requestCode,
            String[] permissions,
            int[] grantResults) {

        super.onRequestPermissionsResult(
                requestCode, permissions, grantResults);

        if (requestCode == LOCATION_PERMISSION_CODE) {

            if (grantResults.length > 0 &&
                    grantResults[0] == PackageManager.PERMISSION_GRANTED) {

                getCurrentLocation();

            } else {

                Toast.makeText(this,
                        "Location permission denied",
                        Toast.LENGTH_SHORT).show();
            }
        }
    }
}
