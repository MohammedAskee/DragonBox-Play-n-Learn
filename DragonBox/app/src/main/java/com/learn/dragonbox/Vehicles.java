package com.learn.dragonbox;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;


public class Vehicles extends AppCompatActivity {

    private Button previousButton, nextButton, returnButton;
    private ImageView imageView;
    private TextView textView; // Added TextView

    private MediaPlayer mediaPlayer;

    private String[] vehicleImages = {"vhcl1", "vhcl2", "vhcl3", "vhcl4", "vhcl5", "vhcl6", "vhcl7", "vhcl8", "vhcl9", "vhcl10"};
    private String[] vehicleTexts = {"Plane", "Forklift", "Dump Truck", "Car", "Helicopter", "Excavator",
            "Bike", "Bus", "Train", "Truck"}; // Added corresponding text for each image


    private int currentIndex = 0;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vehicles);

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
        if (index >= 0 && index < vehicleImages.length) {
            int resourceId = getResources().getIdentifier(vehicleImages[index], "drawable", getPackageName());
            imageView.setImageResource(resourceId);
            textView.setText(vehicleTexts[index]); // Set the corresponding text

            mediaPlayer.start();
        }
    }

    private void showNextImage() {
        currentIndex++;
        if (currentIndex >= vehicleImages.length) {
            currentIndex = 0;
        }
        showImageAtIndex(currentIndex);
    }

    private void showPreviousImage() {
        currentIndex--;
        if (currentIndex < 0) {
            currentIndex = vehicleImages.length - 1;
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