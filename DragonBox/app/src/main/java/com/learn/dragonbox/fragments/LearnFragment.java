package com.learn.dragonbox.fragments;

import android.annotation.SuppressLint;
    import android.content.Intent;
    import android.os.Bundle;

    import androidx.cardview.widget.CardView;
    import androidx.fragment.app.Fragment;
    import androidx.viewpager2.widget.ViewPager2;

    import android.view.LayoutInflater;
    import android.view.View;
    import android.view.ViewGroup;

    import com.learn.dragonbox.Alphabets;
    import com.learn.dragonbox.Animals;
    import com.learn.dragonbox.Birds;
    import com.learn.dragonbox.Numbers;
    import com.learn.dragonbox.R;
    import com.learn.dragonbox.Shapes;
    import com.learn.dragonbox.Vehicles;


public class LearnFragment extends Fragment {

    private CardView cardView, cardView2, cardView3, cardView4, cardView5, cardView6;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View rootView = inflater.inflate(R.layout.fragment_learn, container, false);

        cardView = rootView.findViewById(R.id.alphabets);
        cardView2 = rootView.findViewById(R.id.numbers);
        cardView3 = rootView.findViewById(R.id.shapes);
        cardView4 = rootView.findViewById(R.id.animals);
        cardView5 = rootView.findViewById(R.id.birds);
        cardView6 = rootView.findViewById(R.id.vehicle);

        // Set an OnClickListener on the CardView
        cardView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Start the new activity
                Intent intent = new Intent(getActivity(), Alphabets.class);
                startActivity(intent);
            }
        });

        // Set an OnClickListener on the CardView
        cardView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Start the new activity
                Intent intent = new Intent(getActivity(), Numbers.class);
                startActivity(intent);
            }
        });

        // Set an OnClickListener on the CardView
        cardView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Start the new activity
                Intent intent = new Intent(getActivity(), Shapes.class);
                startActivity(intent);
            }
        });

        // Set an OnClickListener on the CardView
        cardView4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Start the new activity
                Intent intent = new Intent(getActivity(), Animals.class);
                startActivity(intent);
            }
        });

        // Set an OnClickListener on the CardView
        cardView5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Start the new activity
                Intent intent = new Intent(getActivity(), Birds.class);
                startActivity(intent);
            }
        });

        // Set an OnClickListener on the CardView
        cardView6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Start the new activity
                Intent intent = new Intent(getActivity(), Vehicles.class);
                startActivity(intent);
            }
        });


        return rootView;
    }
};
