package com.example.mentalhealthjournal;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AlertDialog;
import android.os.Bundle;
import android.widget.*;
import android.content.SharedPreferences;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;

public class JournalActivity extends AppCompatActivity {

    EditText titleInput, textInput;
    TextView dateText;
    Button saveBtn, viewBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_journal);

        // Link UI
        dateText = findViewById(R.id.dateText);
        titleInput = findViewById(R.id.titleInput);
        textInput = findViewById(R.id.textInput);
        saveBtn = findViewById(R.id.saveBtn);
        viewBtn = findViewById(R.id.viewBtn);

        // Set current date
        String date = new SimpleDateFormat("MM.dd.yyyy", Locale.getDefault()).format(new Date());
        dateText.setText("Date: " + date);

        // SharedPreferences
        SharedPreferences prefs = getSharedPreferences("JournalPrefs", MODE_PRIVATE);

        // Save button
        saveBtn.setOnClickListener(v -> {
            String title = titleInput.getText().toString().trim();
            String text = textInput.getText().toString().trim();

            if(title.isEmpty() && text.isEmpty()){
                Toast.makeText(this, "Please enter a title or text.", Toast.LENGTH_SHORT).show();
                return;
            }

            // Use timestamp as key to allow multiple entries
            String key = "journal_" + System.currentTimeMillis();

            prefs.edit()
                    .putString(key + "_title", title)
                    .putString(key + "_text", text)
                    .apply();

            Toast.makeText(this, "Journal saved!", Toast.LENGTH_SHORT).show();

            // Clear text boxes
            titleInput.setText("");
            textInput.setText("");
        });

        // View journals button
        viewBtn.setOnClickListener(v -> {
            Map<String, ?> allEntries = prefs.getAll();
            if(allEntries.isEmpty()){
                Toast.makeText(this, "No journals found.", Toast.LENGTH_SHORT).show();
                return;
            }

            StringBuilder sb = new StringBuilder();
            for(String key : allEntries.keySet()){
                if(key.endsWith("_title")){
                    String title = (String) allEntries.get(key);
                    String textKey = key.replace("_title", "_text");
                    String text = (String) allEntries.get(textKey);
                    sb.append("Title: ").append(title).append("\n");
                    sb.append("Text: ").append(text).append("\n\n");
                }
            }

            new AlertDialog.Builder(this)
                    .setTitle("Saved Journals")
                    .setMessage(sb.toString())
                    .setPositiveButton("OK", null)
                    .show();
        });
    }
}
