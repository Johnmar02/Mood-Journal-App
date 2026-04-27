package com.example.mentalhealthjournal;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.content.SharedPreferences;
import android.content.Intent;

public class LoginActivity extends AppCompatActivity {

    EditText nameInput, passwordInput;
    Button loginBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login); // make sure the xml exists

        nameInput = findViewById(R.id.nameInput);
        passwordInput = findViewById(R.id.passwordInput);
        loginBtn = findViewById(R.id.loginBtn);

        loginBtn.setOnClickListener(v -> {
            String userRaw = nameInput.getText().toString().trim();
            String pass = passwordInput.getText().toString().trim();

            if (userRaw.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Please enter username and password", Toast.LENGTH_SHORT).show();
                return;
            }

            String user = userRaw.toLowerCase();

            SharedPreferences prefs = getSharedPreferences("UserPrefs", MODE_PRIVATE);
            String savedPassword = prefs.getString(user, null);

            // fallback: check old prefs name if any (keeps backward compatibility)
            if (savedPassword == null) {
                SharedPreferences oldPrefs = getSharedPreferences("Users", MODE_PRIVATE);
                savedPassword = oldPrefs.getString(user, null);
            }

            if (savedPassword != null && savedPassword.equals(pass)) {
                Toast.makeText(this, "Login successful!", Toast.LENGTH_SHORT).show();

                // Save current logged-in username so other activities can access it (optional)
                getSharedPreferences("UserPrefs", MODE_PRIVATE)
                        .edit()
                        .putString("CURRENT_USER", user)
                        .apply();

                // go to main app (change to MoodTrackerActivity if you prefer)
                startActivity(new Intent(LoginActivity.this, MainActivity.class));
                finish();
            } else {
                Toast.makeText(this, "Incorrect username or password!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
