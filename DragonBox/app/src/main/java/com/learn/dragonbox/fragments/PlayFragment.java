package com.learn.dragonbox.fragments;

import android.content.Intent;
import android.os.Bundle;

import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.learn.dragonbox.Addition;
import com.learn.dragonbox.Alphabets;
import com.learn.dragonbox.Division;
import com.learn.dragonbox.MatchingShapes;
import com.learn.dragonbox.Multiplication;
import com.learn.dragonbox.Numbers;
import com.learn.dragonbox.R;
import com.learn.dragonbox.Subtraction;
import com.learn.dragonbox.SupriseGame;

public class PlayFragment extends Fragment {

    private CardView cardView, cardView2, cardView3, cardView4, cardView5, cardView6;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View rootView = inflater.inflate(R.layout.fragment_play, container, false);

        cardView = rootView.findViewById(R.id.addition);
        cardView2 = rootView.findViewById(R.id.subtraction);
        cardView3 = rootView.findViewById(R.id.division);
        cardView4 = rootView.findViewById(R.id.multiplication);
        cardView5 = rootView.findViewById(R.id.matchingShape);
        cardView6 = rootView.findViewById(R.id.supriseGame);

        // Set an OnClickListener on the CardView
        cardView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Start the new activity
                Intent intent = new Intent(getActivity(), Addition.class);
                startActivity(intent);
            }
        });

        // Set an OnClickListener on the CardView
        cardView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Start the new activity
                Intent intent = new Intent(getActivity(), Subtraction.class);
                startActivity(intent);
            }
        });

        // Set an OnClickListener on the CardView
        cardView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Start the new activity
                Intent intent = new Intent(getActivity(), Division.class);
                startActivity(intent);
            }
        });

        // Set an OnClickListener on the CardView
        cardView4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Start the new activity
                Intent intent = new Intent(getActivity(), Multiplication.class);
                startActivity(intent);
            }
        });

        // Set an OnClickListener on the CardView
        cardView5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Start the new activity
                Intent intent = new Intent(getActivity(), MatchingShapes.class);
                startActivity(intent);
            }
        });

        // Set an OnClickListener on the CardView
        cardView6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Start the new activity
                Intent intent = new Intent(getActivity(), SupriseGame.class);
                startActivity(intent);
            }
        });

        return rootView;
    }
};
