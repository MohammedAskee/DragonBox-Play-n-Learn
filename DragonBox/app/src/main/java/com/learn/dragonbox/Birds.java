package com.learn.dragonbox;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

public class Birds extends AppCompatActivity {

    private Button previousButton, nextButton, returnButton;
    private ImageView imageView;
    private TextView textView; // Added TextView

    private MediaPlayer mediaPlayer;

    private String[] birdImages = {"bird1", "bird2", "bird3", "bird4", "bird5", "bird6", "bird7", "bird8", "bird9", "bird10", };
    private String[] birdTexts = {"Duck", "Ostrich", "Owl", "Hornbill", "Pelican", "Eagle",
            "Dove", "Woodpecker", "Goose", "Emu"}; // Added corresponding text for each image


    private int currentIndex = 0;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_birds);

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

        // Show the initial image
        showImageAtIndex(currentIndex);
    }

    private void showImageAtIndex(int index) {
        if (index >= 0 && index < birdImages.length) {
            int resourceId = getResources().getIdentifier(birdImages[index], "drawable", getPackageName());
            imageView.setImageResource(resourceId);
            textView.setText(birdTexts[index]); // Set the corresponding text

            mediaPlayer.start();
        }
    }

    private void showNextImage() {
        currentIndex++;
        if (currentIndex >= birdImages.length) {
            currentIndex = 0;
        }
        showImageAtIndex(currentIndex);
    }

    private void showPreviousImage() {
        currentIndex--;
        if (currentIndex < 0) {
            currentIndex = birdImages.length - 1;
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