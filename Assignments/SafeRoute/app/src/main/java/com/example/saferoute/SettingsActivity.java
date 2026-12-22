
package com.example.saferoute;

import android.app.Activity;
import android.os.Bundle;
import android.content.SharedPreferences;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Button;
import android.widget.Toast;

public class SettingsActivity extends Activity {

    Switch switchNotifications;
    Switch switchDarkMode;
    TextView tvAppVersion;
    Button btnBack;

    SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        switchNotifications = findViewById(R.id.switchNotifications);
        switchDarkMode = findViewById(R.id.switchDarkMode);
        tvAppVersion = findViewById(R.id.tvAppVersion);
        btnBack = findViewById(R.id.btnBack);

        preferences = getSharedPreferences(
                "SafeRouteSettings", MODE_PRIVATE);

        switchNotifications.setChecked(
                preferences.getBoolean("notifications", true));

        switchDarkMode.setChecked(
                preferences.getBoolean("dark_mode", false));

        tvAppVersion.setText("SafeRoute Version 1.0");

        switchNotifications.setOnCheckedChangeListener(
                (buttonView, isChecked) -> {

                    preferences.edit()
                            .putBoolean("notifications", isChecked)
                            .apply();

                    Toast.makeText(this,
                            "Notification preference saved",
                            Toast.LENGTH_SHORT).show();
                });

        switchDarkMode.setOnCheckedChangeListener(
                (buttonView, isChecked) -> {

                    preferences.edit()
                            .putBoolean("dark_mode", isChecked)
                            .apply();

                    Toast.makeText(this,
                            "Dark mode preference saved. "
                                    + "Full theme switching can be added next.",
                            Toast.LENGTH_SHORT).show();
                });

        btnBack.setOnClickListener(v -> finish());
    }
}
