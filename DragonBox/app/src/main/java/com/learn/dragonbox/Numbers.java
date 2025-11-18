package com.learn.dragonbox;

import android.annotation.SuppressLint;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;

public class Numbers extends AppCompatActivity {

    private Button previousButton, nextButton, returnButton;
    private ImageView imageView;
    private TextView textView; // Added TextView
    private MediaPlayer mediaPlayer;

    private String[] numberImages = {"number_0", "number_1", "number_2", "number_3", "number_4", "number_5", "number_6",
            "number_7", "number_8", "number_9"};

    private String[] numberTexts = {"Zero", "One", "Two", "Three", "Four", "Five",
            "Six", "Seven", "Eight", "Nine"}; // Added corresponding text for each image

    private int currentIndex = 0;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_numbers);

        previousButton = findViewById(R.id.previousButton);
        nextButton = findViewById(R.id.nextButton);
        returnButton = findViewById(R.id.returnButton);
        imageView = findViewById(R.id.imageView);
        textView = findViewById(R.id.textView); // Initialize TextView from layout

        // Load and prepare the media player
        mediaPlayer = MediaPlayer.create(this, R.raw.music);
        mediaPlayer.setLooping(true);

        nextButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showNextImage();
            }
        });

        previousButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showPreviousImage();
            }
        });

        returnButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        // Show the initial image and text
        showImageAtIndex(currentIndex);
    }

    private void showImageAtIndex(int index) {
        if (index >= 0 && index < numberImages.length) {
            int resourceId = getResources().getIdentifier(numberImages[index], "drawable", getPackageName());
            imageView.setImageResource(resourceId);
            textView.setText(numberTexts[index]); // Set the corresponding text
            mediaPlayer.start();
        }
    }

    private void showNextImage() {
        currentIndex++;
        if (currentIndex >= numberImages.length) {
            currentIndex = 0;
        }
        showImageAtIndex(currentIndex);
    }

    private void showPreviousImage() {
        currentIndex--;
        if (currentIndex < 0) {
            currentIndex = numberImages.length - 1;
        }
        showImageAtIndex(currentIndex);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        mediaPlayer.release();
        mediaPlayer = null;
    }
}