package com.learn.dragonbox;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import android.os.Bundle;
import android.widget.Toast;

import java.util.Random;


public class Multiplication extends AppCompatActivity {

    private TextView questionTextView;
    private TextView levelTextView;
    private EditText answerEditText;
    private Button submitButton;

    private int currentLevel;
    private int factor1;
    private int factor2;
    private Random random;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_multiplication);

        levelTextView = findViewById(R.id.levelTextView);
        questionTextView = findViewById(R.id.questionTextView);
        answerEditText = findViewById(R.id.answerEditText);
        submitButton = findViewById(R.id.submitButton);

        currentLevel = 1;
        random = new Random();
        generateQuestion();

        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                checkAnswer();
            }
        });
    }

    private void generateQuestion() {
        factor1 = random.nextInt(10) + 1; // Generate a random factor between 1 and 10
        factor2 = random.nextInt(10) + 1; // Generate a random factor between 1 and 10

        levelTextView.setText(String.format("Level %d", currentLevel));
        questionTextView.setText(String.format("%d x %d = ?", factor1, factor2));
        answerEditText.setText("");
    }

    private void checkAnswer() {
        String answerText = answerEditText.getText().toString().trim();

        if (!answerText.isEmpty()) {
            int answer = Integer.parseInt(answerText);

            if (answer == (factor1 * factor2)) {
                currentLevel++;
                if (currentLevel <= 15) {
                    generateQuestion();
                    showToast("Correct! Move to the next level.");
                } else {
                    showCompletionDialog();
                }
            } else {
                showToast("Incorrect answer. Please try again.");
            }
        } else {
            showToast("Please enter an answer.");
        }
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    private void showCompletionDialog() {
        CompletionDialogFragment dialogFragment = new CompletionDialogFragment();
        dialogFragment.show(getSupportFragmentManager(), "completion_dialog");
    }

    public static class CompletionDialogFragment extends DialogFragment {
        @Override
        public Dialog onCreateDialog(Bundle savedInstanceState) {
            AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
            LayoutInflater inflater = requireActivity().getLayoutInflater();

            View dialogView = inflater.inflate(R.layout.dialog_completion, null);
            builder.setView(dialogView)
                    .setTitle("Congratulations!")
                    .setPositiveButton("Retry", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            // Retry from the beginning
                            // Add any additional logic here if needed
                            Intent intent = new Intent(getActivity(), Multiplication.class);
                            startActivity(intent);
                            getActivity().finish();
                            dismiss();
                        }
                    })
                    .setNegativeButton("Return", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            // Return to the parent page
                            // Add any additional logic here if needed
                            getActivity().finish();
                            dismiss();
                        }
                    });

            return builder.create();
        }
    }
}