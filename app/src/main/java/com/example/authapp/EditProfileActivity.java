package com.example.authapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class EditProfileActivity extends AppCompatActivity {

    private EditText etEditName;
    private Button btnUpdateProfile, btnDeleteAccount;
    private DatabaseHelper dbHelper;
    private String userEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile);

        etEditName = findViewById(R.id.etEditName);
        btnUpdateProfile = findViewById(R.id.btnUpdateProfile);
        btnDeleteAccount = findViewById(R.id.btnDeleteAccount);
        dbHelper = new DatabaseHelper(this);

        userEmail = getIntent().getStringExtra("USER_EMAIL");

        String currentName = dbHelper.getUserName(userEmail);
        etEditName.setText(currentName);

        btnUpdateProfile.setOnClickListener(v -> {
            String newName = etEditName.getText().toString().trim();
            if (newName.isEmpty()) {
                Toast.makeText(EditProfileActivity.this, "Please enter a name", Toast.LENGTH_SHORT).show();
            } else {
                boolean success = dbHelper.updateName(userEmail, newName);
                if (success) {
                    Toast.makeText(EditProfileActivity.this, "Profile updated", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(EditProfileActivity.this, "Failed to update", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btnDeleteAccount.setOnClickListener(v -> {
            boolean success = dbHelper.deleteAccount(userEmail);
            if (success) {
                Toast.makeText(EditProfileActivity.this, "Account Deleted", Toast.LENGTH_SHORT).show();
                android.content.Intent intent = new android.content.Intent(EditProfileActivity.this, LoginActivity.class);
                intent.setFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK | android.content.Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
            } else {
                Toast.makeText(EditProfileActivity.this, "Failed to delete account", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
