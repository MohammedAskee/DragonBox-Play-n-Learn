package com.learn.dragonbox;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.learn.dragonbox.fragments.LearnFragment;
import com.learn.dragonbox.fragments.PlayFragment;

public class DashboardAdapter extends FragmentStateAdapter {
    public DashboardAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position){
            case 0:
                return new LearnFragment();
            case 1:
                return new PlayFragment();
            default:
                return new LearnFragment();
        }
    }

    @Override
    public int getItemCount() {
        return 2;
    }
}
