package com.learn.dragonbox;


import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
public class MatchingShapes extends AppCompatActivity{

    private TextView levelTextView;
    private ImageView questionImageView;
    private List<Drawable> shapeImages;
    private int currentLevel;
    private Random random;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_matching_shapes);

        levelTextView = findViewById(R.id.levelTextView);
        questionImageView = findViewById(R.id.questionImageView);
        Button answerButton1 = findViewById(R.id.answerButton1);
        Button answerButton2 = findViewById(R.id.answerButton2);
        Button answerButton3 = findViewById(R.id.answerButton3);


        currentLevel = 1;
        random = new Random();
        shapeImages = new ArrayList<>();
        shapeImages.add(getDrawable(R.drawable.shape1));
        shapeImages.add(getDrawable(R.drawable.shape2));
        shapeImages.add(getDrawable(R.drawable.shape3));
        shapeImages.add(getDrawable(R.drawable.shape4));
        shapeImages.add(getDrawable(R.drawable.shape5));
        shapeImages.add(getDrawable(R.drawable.shape6));
        shapeImages.add(getDrawable(R.drawable.shape7));
        shapeImages.add(getDrawable(R.drawable.shape8));
        shapeImages.add(getDrawable(R.drawable.shape10));
        shapeImages.add(getDrawable(R.drawable.shape11));
        shapeImages.add(getDrawable(R.drawable.shape12));
        shapeImages.add(getDrawable(R.drawable.shape13));

        startNewLevel();
    }

    private void startNewLevel() {
        Collections.shuffle(shapeImages);

        int targetIndex = random.nextInt(3);
        Drawable targetImage = shapeImages.get(targetIndex);

        levelTextView.setText(String.format("Level %d", currentLevel));
        questionImageView.setImageDrawable(targetImage);

        // Set the answer options
        Button answerButton1 = findViewById(R.id.answerButton1);
        Button answerButton2 = findViewById(R.id.answerButton2);
        Button answerButton3 = findViewById(R.id.answerButton3);

        // Randomize the order of the answer options
        List<Drawable> answerOptions = new ArrayList<>(shapeImages.subList(0, 3));
        Collections.shuffle(answerOptions);

        answerButton1.setBackground(answerOptions.get(0));
        answerButton2.setBackground(answerOptions.get(1));
        answerButton3.setBackground(answerOptions.get(2));

        // Find the index of the correct answer option
        int correctAnswerIndex = answerOptions.indexOf(targetImage);

        // Set a tag on each button to hold its index
        answerButton1.setTag(0);
        answerButton2.setTag(1);
        answerButton3.setTag(2);

        // Set the click listeners on the answer buttons
        answerButton1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                checkAnswer((int) answerButton1.getTag(), correctAnswerIndex);
            }
        });

        answerButton2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                checkAnswer((int) answerButton2.getTag(), correctAnswerIndex);
            }
        });

        answerButton3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                checkAnswer((int) answerButton3.getTag(), correctAnswerIndex);
            }
        });

    }

    private void checkAnswer(int selectedAnswerIndex, int correctAnswerIndex) {
        if (selectedAnswerIndex == correctAnswerIndex) {
            showToast("Correct! Move to the next level.");
            currentLevel++;
            if (currentLevel <= 15) {
                startNewLevel();
            } else {
                showCompletionDialog();
            }
        } else {
            showToast("Incorrect answer. Please try again.");
        }
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    private void showCompletionDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Congratulations!")
                .setMessage("You completed all levels.")
                .setPositiveButton("Retry", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        // Retry from the beginning
                        currentLevel = 1;
                        startNewLevel();
                    }
                })
                .setNegativeButton("Return", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        // Return to the parent page
                        finish();
                    }
                })
                .setCancelable(false)
                .show();
    }
}