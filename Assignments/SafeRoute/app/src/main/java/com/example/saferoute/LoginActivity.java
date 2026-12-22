
package com.example.saferoute;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import java.util.Locale;

public class LoginActivity extends Activity {

    EditText email, password;
    Button login;
    TextView register;

    DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        databaseHelper = new DatabaseHelper(this);

        email = findViewById(R.id.etEmail);
        password = findViewById(R.id.etPassword);
        login = findViewById(R.id.btnLogin);
        register = findViewById(R.id.tvRegister);

        String savedEmail = getIntent().getStringExtra("email");

        if (savedEmail != null) {
            email.setText(savedEmail);
        }

        login.setOnClickListener(v -> {

            String e = email.getText().toString()
                    .trim().toLowerCase(Locale.ROOT);

            String p = password.getText().toString();

            if (e.isEmpty() || p.isEmpty()) {

                Toast.makeText(this,
                        "Please fill all fields",
                        Toast.LENGTH_SHORT).show();

            } else if (!Patterns.EMAIL_ADDRESS.matcher(e).matches()) {

                email.setError("Enter a valid email address");

            } else {

                boolean validUser =
                        databaseHelper.checkUser(e, p);

                if (validUser) {

                    Toast.makeText(this,
                            "Login Successful!",
                            Toast.LENGTH_SHORT).show();

                    Intent intent = new Intent(
                            LoginActivity.this,
                            DashboardActivity.class
                    );

                    startActivity(intent);
                    finish();

                } else {

                    Toast.makeText(this,
                            "Invalid email or password!",
                            Toast.LENGTH_LONG).show();
                }
            }
        });

        register.setOnClickListener(v -> {

            Intent intent = new Intent(
                    LoginActivity.this,
                    RegisterActivity.class
            );

            startActivity(intent);
        });
    }
}
