package com.example.mentalhealthjournal;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.*;
import android.content.SharedPreferences;

public class SecurityActivity extends AppCompatActivity {

    EditText oldPassInput, newPassInput, confirmPassInput;
    TextView usernameDisplay;
    Button updateBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_security);

        // UI Elements
        usernameDisplay = findViewById(R.id.usernameDisplay);
        oldPassInput = findViewById(R.id.oldPassInput);
        newPassInput = findViewById(R.id.newPassInput);
        confirmPassInput = findViewById(R.id.confirmPassInput);
        updateBtn = findViewById(R.id.updateBtn);

        // Get SharedPreferences
        SharedPreferences prefs = getSharedPreferences("UserPrefs", MODE_PRIVATE);

        // Get the CURRENT logged-in username
        String currentUser = prefs.getString("CURRENT_USER", "Unknown User");
        usernameDisplay.setText("Logged in as: " + currentUser);

        updateBtn.setOnClickListener(v -> {
            String oldPass = oldPassInput.getText().toString().trim();
            String newPass = newPassInput.getText().toString().trim();
            String confirmPass = confirmPassInput.getText().toString().trim();

            // Get the stored password for THIS user
            String storedPass = prefs.getString(currentUser, "");

            // Validate old password
            if (!oldPass.equals(storedPass)) {
                Toast.makeText(this, "❌ Old password is incorrect!", Toast.LENGTH_SHORT).show();
                return;
            }

            // Check new password match
            if (!newPass.equals(confirmPass)) {
                Toast.makeText(this, "❌ New passwords do not match!", Toast.LENGTH_SHORT).show();
                return;
            }

            if (newPass.length() < 4) {
                Toast.makeText(this, "Password must be at least 4 characters", Toast.LENGTH_SHORT).show();
                return;
            }

            // Update the password for THIS user
            prefs.edit()
                    .putString(currentUser, newPass)
                    .apply();

            Toast.makeText(this, "✅ Password updated successfully!", Toast.LENGTH_SHORT).show();

            oldPassInput.setText("");
            newPassInput.setText("");
            confirmPassInput.setText("");
        });
    }
}