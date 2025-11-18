package com.restaut.app.ui;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

/**
 * Adapter pour ViewPager2 : retourne les fragments Liste / Grille
 */
public class MenuPagerAdapter extends FragmentStateAdapter {

    public MenuPagerAdapter(@NonNull FragmentActivity fa) {
        super(fa);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        if (position == 0) {
            return new MenuListFragment();
        } else {
            return new MenuGridFragment();
        }
    }

    @Override
    public int getItemCount() {
        return 2;
    }
}
