package com.learn.dragonbox;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SupriseGame extends AppCompatActivity {
    private TextView questionTextView;
    private RadioGroup optionsRadioGroup;
    private Button nextButton;

    private String[] questions = {
            "Question 1",
            "Question 2",
            "Question 3",
            // Add more questions here
    };

    private String[][] options = {
            {"Option 1", "Option 2", "Option 3", "Option 4"},
            {"Option 1", "Option 2", "Option 3", "Option 4"},
            {"Option 1", "Option 2", "Option 3", "Option 4"},
            // Add more options here
    };

    private int[] correctAnswers = {2, 3, 1}; // Add the correct answers for each question here

    private int currentQuestionIndex = 0;
    private int score = 0;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_suprise_game);

        questionTextView = findViewById(R.id.questionTextView);
        optionsRadioGroup = findViewById(R.id.optionsRadioGroup);
        nextButton = findViewById(R.id.nextButton);

        showQuestion(currentQuestionIndex);

        nextButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                checkAnswer();
            }
        });
    }

    private void showQuestion(int questionIndex) {
        if (questionIndex < questions.length) {
            questionTextView.setText(questions[questionIndex]);

            RadioButton option1 = findViewById(R.id.option1RadioButton);
            RadioButton option2 = findViewById(R.id.option2RadioButton);
            RadioButton option3 = findViewById(R.id.option3RadioButton);
            RadioButton option4 = findViewById(R.id.option4RadioButton);

            option1.setText(options[questionIndex][0]);
            option2.setText(options[questionIndex][1]);
            option3.setText(options[questionIndex][2]);
            option4.setText(options[questionIndex][3]);

            optionsRadioGroup.clearCheck();
        } else {
            showResult();
        }
    }

    private void checkAnswer() {
        int selectedRadioButtonId = optionsRadioGroup.getCheckedRadioButtonId();

        if (selectedRadioButtonId != -1) {
            RadioButton selectedRadioButton = findViewById(selectedRadioButtonId);
            int selectedOptionIndex = optionsRadioGroup.indexOfChild(selectedRadioButton);

            if (selectedOptionIndex == correctAnswers[currentQuestionIndex]) {
                score++;
            }

            currentQuestionIndex++;
            showQuestion(currentQuestionIndex);
        } else {
            Toast.makeText(this, "Please select an option", Toast.LENGTH_SHORT).show();
        }
    }

    private void showResult() {
        double percentage = (double) score / questions.length * 100;
        String resultMessage = "Quiz Complete!\nScore: " + score + "/" + questions.length + " (" + percentage + "%)";

        Toast.makeText(this, resultMessage, Toast.LENGTH_LONG).show();
        // You can customize the result display further, such as showing it in a dialog or a separate activity.
    }
}