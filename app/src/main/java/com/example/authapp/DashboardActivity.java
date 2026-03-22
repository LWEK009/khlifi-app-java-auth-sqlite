package com.example.authapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;

public class DashboardActivity extends AppCompatActivity {

    private TextView tvWelcomeText, tvCardName;
    private DatabaseHelper dbHelper;
    private String userEmail;
    private ExtendedFloatingActionButton fabAction;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // Setup Toolbar for premium look
        Toolbar toolbar = findViewById(R.id.topAppBar);
        setSupportActionBar(toolbar);

        tvWelcomeText = findViewById(R.id.tvWelcomeText);
        tvCardName = findViewById(R.id.tvCardName);
        fabAction = findViewById(R.id.fabAction);
        dbHelper = new DatabaseHelper(this);

        userEmail = getIntent().getStringExtra("USER_EMAIL");
        
        if (userEmail == null || userEmail.isEmpty()) {
            userEmail = "TestInstance@example.com"; 
        }

        updateWelcomeMessage();

        fabAction.setOnClickListener(v -> {
            Toast.makeText(this, "Welcome to the Premium Dashboard!", Toast.LENGTH_LONG).show();
            // You can add more premium features here!
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (userEmail != null) {
            updateWelcomeMessage();
        }
    }

    private void updateWelcomeMessage() {
        String userName = dbHelper.getUserName(userEmail);
        if (userName == null || userName.isEmpty()) {
            userName = "Premium User";
        }
        tvWelcomeText.setText(userName);
        tvCardName.setText(userName);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.dashboard_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.menu_edit_profile) {
            Intent intent = new Intent(DashboardActivity.this, EditProfileActivity.class);
            intent.putExtra("USER_EMAIL", userEmail);
            startActivity(intent);
            return true;
        } else if (id == R.id.menu_change_password) {
            Intent intent = new Intent(DashboardActivity.this, ChangePasswordActivity.class);
            intent.putExtra("USER_EMAIL", userEmail);
            startActivity(intent);
            return true;
        } else if (id == R.id.menu_logout) {
            Intent intent = new Intent(DashboardActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
