
package com.example.saferoute;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import android.widget.Toast;

public class DashboardActivity extends Activity {

    Button btnTrustedContacts;
    Button btnSafeJourney;
    Button btnEmergency;
    Button btnSettings;
    Button btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // Initialize buttons
        btnTrustedContacts = findViewById(R.id.btnTrustedContacts);
        btnSafeJourney = findViewById(R.id.btnSafeJourney);
        btnEmergency = findViewById(R.id.btnEmergency);
        btnSettings = findViewById(R.id.btnSettings);
        btnLogout = findViewById(R.id.btnLogout);

        // Trusted Contacts
        btnTrustedContacts.setOnClickListener(v -> {
            Intent intent = new Intent(
                    DashboardActivity.this,
                    ContactsActivity.class
            );
            startActivity(intent);
        });

        // Safe Journey
        btnSafeJourney.setOnClickListener(v -> {
            Intent intent = new Intent(
                    DashboardActivity.this,
                    JourneyActivity.class
            );
            startActivity(intent);
        });

        // Emergency
        btnEmergency.setOnClickListener(v -> {
            Intent intent = new Intent(
                    DashboardActivity.this,
                    EmergencyActivity.class
            );
            startActivity(intent);
        });

        // Settings
        btnSettings.setOnClickListener(v -> {
            Intent intent = new Intent(
                    DashboardActivity.this,
                    SettingsActivity.class
            );
            startActivity(intent);
        });

        // Logout
        btnLogout.setOnClickListener(v -> {
            getSharedPreferences("SafeRoutePrefs", MODE_PRIVATE)
                    .edit()
                    .clear()
                    .apply();

            Toast.makeText(
                    DashboardActivity.this,
                    "Logged out successfully",
                    Toast.LENGTH_SHORT
            ).show();

            Intent intent = new Intent(
                    DashboardActivity.this,
                    LoginActivity.class
            );

            intent.setFlags(
                    Intent.FLAG_ACTIVITY_NEW_TASK |
                            Intent.FLAG_ACTIVITY_CLEAR_TASK
            );

            startActivity(intent);
            finish();
        });
    }
}
