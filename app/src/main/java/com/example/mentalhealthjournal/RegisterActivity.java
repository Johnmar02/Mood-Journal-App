package com.example.mentalhealthjournal;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.content.SharedPreferences;
import android.content.Intent;

public class RegisterActivity extends AppCompatActivity {

    EditText usernameInput, passwordInput;
    Button registerBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register); // make sure the xml exists

        usernameInput = findViewById(R.id.usernameInput);
        passwordInput = findViewById(R.id.passwordInput);
        registerBtn = findViewById(R.id.registerBtn);

        registerBtn.setOnClickListener(v -> {
            String userRaw = usernameInput.getText().toString().trim();
            String pass = passwordInput.getText().toString().trim();

            if (userRaw.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            // normalize username to lower-case so login is consistent
            String user = userRaw.toLowerCase();

            SharedPreferences prefs = getSharedPreferences("UserPrefs", MODE_PRIVATE);

            if (prefs.contains(user)) {
                Toast.makeText(this, "Username already exists!", Toast.LENGTH_SHORT).show();
                return;
            }

            prefs.edit().putString(user, pass).apply();
            Toast.makeText(this, "Account created! Please log in.", Toast.LENGTH_SHORT).show();

            // go back to login screen
            startActivity(new Intent(RegisterActivity.this, LoginActivity.class));
            finish();
        });
    }
}
