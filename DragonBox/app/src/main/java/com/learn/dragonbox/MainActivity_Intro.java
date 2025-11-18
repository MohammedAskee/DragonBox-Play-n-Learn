package com.learn.dragonbox;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class MainActivity_Intro extends AppCompatActivity {
    private Button button;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_intro);

        button = (Button) findViewById(R.id.skip);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openProfile();
                finish();
            }
        });

        //Check if the application is opened for the first time
        SharedPreferences preferences = getSharedPreferences("PREFERANCES", MODE_PRIVATE);
        String FirstTime = preferences.getString("FirstTimeInstall", "");

        if (FirstTime.equals("Yes")){

            //If application was opened for the first time
            Intent intent = new Intent(MainActivity_Intro.this,MainActivity_Profile.class );
            startActivity(intent);
            finish();

        } else {

            //Else
            SharedPreferences.Editor editor = preferences.edit();
            editor.putString("FirstTimeInstall", "Yes");
            editor.apply();
            finish();
        }

    }

    public void openProfile() {
        Intent intent = new Intent(this, MainActivity_Profile.class);
        startActivity(intent);
        finish();
    }
}