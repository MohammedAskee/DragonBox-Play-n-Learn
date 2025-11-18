package com.learn.dragonbox;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.telephony.PhoneNumberFormattingTextWatcher;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

public class MainActivity_Profile extends AppCompatActivity {
    private EditText name, age;
    private Button button;

    private SharedPreferences sharedPreferences;
    private static final String PREFS_NAME = "MyPrefs";
    private static final String KEY_PROFILE_COMPLETED = "profile_completed";
    private static final String KEY_USERNAME = "username";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        name = findViewById(R.id.usrname);
        age = findViewById(R.id.age);
        button = findViewById(R.id.profile_submit);

        name.addTextChangedListener(loginTextWatcher);
        age.addTextChangedListener(loginTextWatcher);

        sharedPreferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);

        boolean profileCompleted = sharedPreferences.getBoolean(KEY_PROFILE_COMPLETED, false);
        if (profileCompleted) {
            startDashboardActivity();
        }

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = name.getText().toString();
                String dob = age.getText().toString();

                if (!dob.isEmpty() && Integer.parseInt(dob) > 16) {
                    age.setError("Age must be at least 16");
                    return;
                }

                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putBoolean(KEY_PROFILE_COMPLETED, true);
                editor.putString(KEY_USERNAME, username);
                editor.apply();

                startDashboardActivity();
            }
        });
    }

    private void startDashboardActivity() {
        Intent intent = new Intent(getApplicationContext(), MainActivity_Dashboard.class);
        startActivity(intent);
        finish();
    }

    private TextWatcher loginTextWatcher = new TextWatcher() {
        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {

        }

        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            String username = name.getText().toString().trim();
            String dob = age.getText().toString().trim();

            button.setEnabled(!username.isEmpty() && !dob.isEmpty());
        }

        @Override
        public void afterTextChanged(Editable s) {

        }
    };
}