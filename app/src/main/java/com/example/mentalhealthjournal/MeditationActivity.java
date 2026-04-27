package com.example.mentalhealthjournal;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.*;
import android.content.Intent;
import android.net.Uri;

public class MeditationActivity extends AppCompatActivity {

    Button breathingBtn, relaxingBtn, sleepBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_meditation);

        breathingBtn = findViewById(R.id.breathingBtn);
        relaxingBtn = findViewById(R.id.relaxingBtn);
        sleepBtn = findViewById(R.id.sleepBtn);

        breathingBtn.setOnClickListener(v -> openLink("https://www.youtube.com/watch?v=LiUnFJ8P4gM"));
        relaxingBtn.setOnClickListener(v -> openLink("https://www.youtube.com/watch?v=tuiQxBB67wI"));
        sleepBtn.setOnClickListener(v -> openLink("https://www.youtube.com/watch?v=-vvpsIiUVKY&list=WL&index=21"));
    }

    private void openLink(String url) {
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
        startActivity(intent);
    }
}
