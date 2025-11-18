package com.learn.dragonbox;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

public class Animals extends AppCompatActivity {

    private Button previousButton, nextButton, returnButton;
    private ImageView imageView;
    private TextView textView; // Added TextView

    private MediaPlayer mediaPlayer;

    private String[] animalImages = {"animal1", "animal2","animal3", "animal4","animal5", "animal6","animal7", "animal8", "animal9","animal10", "animal11",
            "animal12", "animal13","animal14", "animal15","animal16"};
    private String[] animalTexts = {"Cheetah", "Camel", "Giraffe", "Koala", "Rat", "Tiger",
            "Crocodile", "Elephant", "Dog", "Cat", "Skunk", "Panda", "Moose", "Rhino", "Frog", "Horse"}; // Added corresponding text for each image

    private int currentIndex = 0;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_animals);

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
        if (index >= 0 && index < animalImages.length) {
            int resourceId = getResources().getIdentifier(animalImages[index], "drawable", getPackageName());
            imageView.setImageResource(resourceId);
            textView.setText(animalTexts[index]); // Set the corresponding text
            mediaPlayer.start();
        }
    }

    private void showNextImage() {
        currentIndex++;
        if (currentIndex >= animalImages.length) {
            currentIndex = 0;
        }
        showImageAtIndex(currentIndex);
    }

    private void showPreviousImage() {
        currentIndex--;
        if (currentIndex < 0) {
            currentIndex = animalImages.length - 1;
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