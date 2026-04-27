package com.example.mentalhealthjournal;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.*;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {

    Button journalBtn, moodBtn, meditationBtn, securityBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        journalBtn = findViewById(R.id.journalBtn);
        moodBtn = findViewById(R.id.moodBtn);
        meditationBtn = findViewById(R.id.meditationBtn);
        securityBtn = findViewById(R.id.securityBtn);

        securityBtn.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, SecurityActivity.class)));

        journalBtn.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, JournalActivity.class)));

        moodBtn.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, MoodTrackerActivity.class)));

        meditationBtn.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, MeditationActivity.class)));


    }
}
