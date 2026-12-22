
package com.example.saferoute;

import android.Manifest;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class EmergencyActivity extends Activity {

    private static final int LOCATION_REQUEST = 201;

    Button btnGetEmergencyLocation;
    Button btnSendEmergencySMS;
    TextView tvEmergencyLocation;
    TextView tvEmergencyMessage;

    DatabaseHelper databaseHelper;

    String currentLocation = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_emergency);

        databaseHelper = new DatabaseHelper(this);

        btnGetEmergencyLocation =
                findViewById(R.id.btnGetEmergencyLocation);

        btnSendEmergencySMS =
                findViewById(R.id.btnSendEmergencySMS);

        tvEmergencyLocation =
                findViewById(R.id.tvEmergencyLocation);

        tvEmergencyMessage =
                findViewById(R.id.tvEmergencyMessage);

        btnGetEmergencyLocation.setOnClickListener(
                v -> getEmergencyLocation()
        );

        btnSendEmergencySMS.setOnClickListener(
                v -> prepareEmergencySMS()
        );
    }

    private void getEmergencyLocation() {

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
                    LOCATION_REQUEST
            );

            return;
        }

        try {

            LocationManager manager =
                    (LocationManager) getSystemService(LOCATION_SERVICE);

            Location location = manager.getLastKnownLocation(
                    LocationManager.GPS_PROVIDER
            );

            if (location == null) {
                location = manager.getLastKnownLocation(
                        LocationManager.NETWORK_PROVIDER
                );
            }

            if (location != null) {

                currentLocation =
                        "https://www.google.com/maps/search/?api=1&query="
                                + location.getLatitude()
                                + ","
                                + location.getLongitude();

                tvEmergencyLocation.setText(
                        "Location detected successfully."
                );

            } else {

                tvEmergencyLocation.setText(
                        "Location unavailable. Please enable GPS."
                );
            }

        } catch (SecurityException e) {

            Toast.makeText(this,
                    "Location permission required",
                    Toast.LENGTH_SHORT).show();
        }
    }

    private void prepareEmergencySMS() {

        java.util.ArrayList<Contact> contacts =
                databaseHelper.getAllContacts();

        if (contacts.isEmpty()) {

            Toast.makeText(this,
                    "Please add trusted contacts first.",
                    Toast.LENGTH_LONG).show();

            return;
        }

        if (currentLocation.isEmpty()) {

            Toast.makeText(this,
                    "Please detect your location first.",
                    Toast.LENGTH_LONG).show();

            return;
        }

        String message =
                "EMERGENCY ALERT!\n"
                        + "I need assistance. Please contact me.\n"
                        + "My current location: "
                        + currentLocation;

        Intent smsIntent = new Intent(Intent.ACTION_SENDTO);

        smsIntent.setData(Uri.parse("smsto:"));

        smsIntent.putExtra("sms_body", message);

        StringBuilder numbers = new StringBuilder();

        for (Contact contact : contacts) {
            if (numbers.length() > 0) {
                numbers.append(";");
            }
            numbers.append(contact.getPhone());
        }

        smsIntent.setData(
                Uri.parse("smsto:" + Uri.encode(numbers.toString()))
        );

        try {

            startActivity(smsIntent);

            tvEmergencyMessage.setText(
                    "Emergency message prepared. Review recipients "
                            + "and send it using your messaging app."
            );

        } catch (Exception e) {

            Toast.makeText(this,
                    "No messaging application available.",
                    Toast.LENGTH_LONG).show();
        }
    }

    @Override
    public void onRequestPermissionsResult(
            int requestCode,
            String[] permissions,
            int[] grantResults) {

        super.onRequestPermissionsResult(
                requestCode, permissions, grantResults);

        if (requestCode == LOCATION_REQUEST) {

            if (grantResults.length > 0 &&
                    grantResults[0] == PackageManager.PERMISSION_GRANTED) {

                getEmergencyLocation();

            } else {

                Toast.makeText(this,
                        "Location permission denied.",
                        Toast.LENGTH_SHORT).show();
            }
        }
    }
}
