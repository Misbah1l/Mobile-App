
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

public class RegisterActivity extends Activity {

    EditText name, email, phone, password, confirmPassword;
    Button createAccount;
    TextView loginLink;

    DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        databaseHelper = new DatabaseHelper(this);

        name = findViewById(R.id.etName);
        email = findViewById(R.id.etRegEmail);
        phone = findViewById(R.id.etPhone);
        password = findViewById(R.id.etRegPassword);
        confirmPassword = findViewById(R.id.etConfirmPassword);

        createAccount = findViewById(R.id.btnCreateAccount);
        loginLink = findViewById(R.id.tvLogin);

        createAccount.setOnClickListener(v -> {

            String n = name.getText().toString().trim();
            String e = email.getText().toString()
                    .trim().toLowerCase(Locale.ROOT);
            String ph = phone.getText().toString().trim();
            String p = password.getText().toString();
            String cp = confirmPassword.getText().toString();

            if (n.isEmpty() || e.isEmpty() ||
                    ph.isEmpty() || p.isEmpty() || cp.isEmpty()) {

                Toast.makeText(this,
                        "Please fill all fields",
                        Toast.LENGTH_SHORT).show();

            } else if (!Patterns.EMAIL_ADDRESS.matcher(e).matches()) {

                email.setError("Enter a valid email");

            } else if (ph.length() < 7) {

                phone.setError("Enter a valid phone number");

            } else if (p.length() < 6) {

                password.setError(
                        "Password must be at least 6 characters");

            } else if (!p.equals(cp)) {

                confirmPassword.setError(
                        "Passwords do not match");

            } else {

                boolean registered = databaseHelper.registerUser(
                        n, e, ph, p
                );

                if (registered) {

                    Toast.makeText(this,
                            "Account created successfully!",
                            Toast.LENGTH_LONG).show();

                    Intent intent = new Intent(
                            RegisterActivity.this,
                            LoginActivity.class
                    );

                    intent.putExtra("email", e);

                    startActivity(intent);
                    finish();

                } else {

                    Toast.makeText(this,
                            "Registration failed. Email may already exist.",
                            Toast.LENGTH_LONG).show();
                }
            }
        });

        loginLink.setOnClickListener(v -> finish());
    }
}
