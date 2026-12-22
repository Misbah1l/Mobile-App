
package com.example.saferoute;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ContactsActivity extends Activity {

    RecyclerView recyclerContacts;
    TextView tvEmptyContacts;
    Button btnAddContact;

    DatabaseHelper databaseHelper;
    ContactAdapter adapter;
    ArrayList<Contact> contactList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contacts);

        recyclerContacts = findViewById(R.id.recyclerContacts);
        tvEmptyContacts = findViewById(R.id.tvEmptyContacts);
        btnAddContact = findViewById(R.id.btnAddContact);

        databaseHelper = new DatabaseHelper(this);

        recyclerContacts.setLayoutManager(
                new LinearLayoutManager(this)
        );

        btnAddContact.setOnClickListener(v -> showAddContactDialog());

        loadContacts();
    }

    // SHOW ADD CONTACT DIALOG

    private void showAddContactDialog() {

        View dialogView = getLayoutInflater().inflate(
                R.layout.dialog_add_contact, null
        );

        EditText etName = dialogView.findViewById(R.id.etContactName);
        EditText etPhone = dialogView.findViewById(R.id.etContactPhone);

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("Add Trusted Contact")
                .setView(dialogView)
                .setPositiveButton("Save", null)
                .setNegativeButton("Cancel", null)
                .create();

        dialog.setOnShowListener(d -> {

            dialog.getButton(AlertDialog.BUTTON_POSITIVE)
                    .setOnClickListener(v -> {

                        String name = etName.getText().toString().trim();
                        String phone = etPhone.getText().toString().trim();

                        if (name.isEmpty()) {
                            etName.setError("Enter contact name");
                            return;
                        }

                        if (phone.isEmpty()) {
                            etPhone.setError("Enter phone number");
                            return;
                        }

                        boolean inserted = databaseHelper.addContact(
                                name, phone
                        );

                        if (inserted) {

                            Toast.makeText(
                                    this,
                                    "Contact added successfully!",
                                    Toast.LENGTH_SHORT
