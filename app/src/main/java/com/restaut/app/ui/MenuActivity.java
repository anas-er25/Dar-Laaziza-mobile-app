package com.restaut.app.ui;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.restaut.app.R;
import com.restaut.app.utils.MediaController;

public class MenuActivity extends AppCompatActivity {

    private TabLayout tabLayout;
    private ViewPager2 viewPager;
    private MediaController mediaController;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        mediaController = MediaController.getInstance(this);

        initViews();
        setupViewPager();
    }

    private void initViews() {
        tabLayout = findViewById(R.id.menuTabLayout);
        viewPager = findViewById(R.id.menuViewPager);
    }

    private void setupViewPager() {
        MenuPagerAdapter adapter = new MenuPagerAdapter(this);
        viewPager.setAdapter(adapter);

        new TabLayoutMediator(tabLayout, viewPager,
                (tab, position) -> {
                    if (position == 0) tab.setText("Liste");
                    else tab.setText("Grille");
                }).attach();
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Reprendre la musique si elle était en pause
        if (mediaController != null) {
            mediaController.resumeMusic();
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        // Ne pas arrêter la musique ici pour qu'elle continue en arrière-plan
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        // Animation de retour
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
    }
}