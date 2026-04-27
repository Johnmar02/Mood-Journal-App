package com.example.mentalhealthjournal;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AlertDialog;
import android.os.Bundle;
import android.widget.*;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MoodTrackerActivity extends AppCompatActivity {

    Spinner monSpinner, tueSpinner, wedSpinner, thuSpinner, friSpinner, satSpinner, sunSpinner;
    Button saveAllBtn, viewMoodsBtn;
    TextView dateText;
    String[] moods = {"Happy 😊", "Sad 😢", "Anxious 😟", "Angry 😠", "Lonely 😔"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mood_tracker);

        // Link UI
        dateText = findViewById(R.id.dateText);
        monSpinner = findViewById(R.id.monSpinner);
        tueSpinner = findViewById(R.id.tueSpinner);
        wedSpinner = findViewById(R.id.wedSpinner);
        thuSpinner = findViewById(R.id.thuSpinner);
        friSpinner = findViewById(R.id.friSpinner);
        satSpinner = findViewById(R.id.satSpinner);
        sunSpinner = findViewById(R.id.sunSpinner);
        saveAllBtn = findViewById(R.id.saveAllBtn);
        viewMoodsBtn = findViewById(R.id.viewMoodsBtn);

        // Date display
        String date = new SimpleDateFormat("MM.dd.yyyy", Locale.getDefault()).format(new Date());
        dateText.setText("Week of: " + date);

        // Adapter setup with black text and light dropdown background
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, moods) {
            @Override
            public View getView(int position, View convertView, ViewGroup parent) {
                TextView view = (TextView) super.getView(position, convertView, parent);
                view.setTextColor(Color.WHITE); // Selected item text color
                return view;
            }

            @Override
            public View getDropDownView(int position, View convertView, ViewGroup parent) {
                TextView view = (TextView) super.getDropDownView(position, convertView, parent);
                view.setTextColor(Color.BLACK); // Dropdown text color
                view.setBackgroundColor(Color.parseColor("#FFF9C4")); // Calm light yellow background
                view.setPadding(16,16,16,16);
                return view;
            }
        };
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        // Set adapter for all spinners
        monSpinner.setAdapter(adapter);
        tueSpinner.setAdapter(adapter);
        wedSpinner.setAdapter(adapter);
        thuSpinner.setAdapter(adapter);
        friSpinner.setAdapter(adapter);
        satSpinner.setAdapter(adapter);
        sunSpinner.setAdapter(adapter);

        // SharedPreferences
        SharedPreferences prefs = getSharedPreferences("MoodPrefs", MODE_PRIVATE);
        loadSavedMoods(prefs);

        // Save all moods
        saveAllBtn.setOnClickListener(v -> {
            prefs.edit()
                    .putString("Mon", monSpinner.getSelectedItem().toString())
                    .putString("Tue", tueSpinner.getSelectedItem().toString())
                    .putString("Wed", wedSpinner.getSelectedItem().toString())
                    .putString("Thu", thuSpinner.getSelectedItem().toString())
                    .putString("Fri", friSpinner.getSelectedItem().toString())
                    .putString("Sat", satSpinner.getSelectedItem().toString())
                    .putString("Sun", sunSpinner.getSelectedItem().toString())
                    .apply();

            Toast.makeText(this, "Weekly moods saved!", Toast.LENGTH_SHORT).show();
        });

        // View saved moods
        viewMoodsBtn.setOnClickListener(v -> {
            StringBuilder sb = new StringBuilder();
            String[] days = {"Mon","Tue","Wed","Thu","Fri","Sat","Sun"};
            for (String day : days) {
                String mood = prefs.getString(day, "Not set");
                sb.append(day).append(": ").append(mood).append("\n");
            }
            new AlertDialog.Builder(this)
                    .setTitle("Saved Weekly Moods")
                    .setMessage(sb.toString())
                    .setPositiveButton("OK", null)
                    .show();
        });
    }

    private void loadSavedMoods(SharedPreferences prefs) {
        setSpinner(monSpinner, prefs.getString("Mon", null));
        setSpinner(tueSpinner, prefs.getString("Tue", null));
        setSpinner(wedSpinner, prefs.getString("Wed", null));
        setSpinner(thuSpinner, prefs.getString("Thu", null));
        setSpinner(friSpinner, prefs.getString("Fri", null));
        setSpinner(satSpinner, prefs.getString("Sat", null));
        setSpinner(sunSpinner, prefs.getString("Sun", null));
    }

    private void setSpinner(Spinner spinner, String value) {
        if (value == null) return;
        ArrayAdapter adapter = (ArrayAdapter) spinner.getAdapter();
        int pos = adapter.getPosition(value);
        if (pos >= 0) spinner.setSelection(pos);
    }
}
