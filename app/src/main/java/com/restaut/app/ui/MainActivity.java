//package com.restaut.app.ui;
//
//import android.content.Intent;
//import android.os.Bundle;
//import android.widget.Button;
//import androidx.appcompat.app.AppCompatActivity;
//
//import com.restaut.app.R;
//import com.restaut.app.utils.PanierManager;
//
//public class MainActivity extends AppCompatActivity {
//
//    private Button btnMenu, btnCommande, btnAdmin;
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//
//        deleteDatabase("dar_laaziza.db");
//        setContentView(R.layout.activity_main);
//
//        initViews();
//        setupClickListeners();
//    }
//
//    private void initViews() {
//        btnMenu = findViewById(R.id.btnMenu);
//        btnCommande = findViewById(R.id.btnCommande);
//        btnAdmin = findViewById(R.id.btnAdmin);
//    }
//
//    private void setupClickListeners() {
//        // Voir le Menu
//        btnMenu.setOnClickListener(v -> {
//            Intent intent = new Intent(MainActivity.this, MenuActivity.class);
//            startActivity(intent);
//        });
//
//        // Passer Commande (va directement au panier)
//        btnCommande.setOnClickListener(v -> {
//            Intent intent = new Intent(MainActivity.this, PanierActivity.class);
//            startActivity(intent);
//        });
//
//        // Mode Admin (avec authentification)
//        btnAdmin.setOnClickListener(v -> {
//            // TODO: Implémenter l'authentification simple
//            Intent intent = new Intent(MainActivity.this, AdminActivity.class);
//            startActivity(intent);
//        });
//    }
//
//    private void updateCommandeBadge() {
//        int count = PanierManager.getInstance().getNombreItems();
//        if (count > 0) {
//            btnCommande.setText("Passer Commande (" + count + ")");
//        } else {
//            btnCommande.setText("Passer Commande");
//        }
//    }
//
//    @Override
//    protected void onResume() {
//        super.onResume();
//        updateCommandeBadge();
//    }
//}
package com.restaut.app.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.restaut.app.R;
import com.restaut.app.utils.MediaController;
import com.restaut.app.utils.PanierManager;

public class MainActivity extends AppCompatActivity {

    private Button btnMenu, btnCommande, btnAdmin;
    private MediaController mediaController;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mediaController = MediaController.getInstance(this);

        initViews();
        setupClickListeners();
        updateCommandeBadge();
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Reprendre la musique si elle était en pause
        mediaController.resumeMusic();
        updateCommandeBadge();
    }

    @Override
    protected void onPause() {
        super.onPause();
        // Ne pas arrêter la musique ici pour qu'elle continue en arrière-plan
        // Seulement si l'utilisateur quitte vraiment l'app (voir onUserLeaveHint)
    }

    @Override
    protected void onUserLeaveHint() {
        super.onUserLeaveHint();
        // Mettre en pause quand l'utilisateur quitte l'app (bouton home, etc.)
        mediaController.pauseMusic();
    }

    private void initViews() {
        btnMenu = findViewById(R.id.btnMenu);
        btnCommande = findViewById(R.id.btnCommande);
        btnAdmin = findViewById(R.id.btnAdmin);
    }

    private void setupClickListeners() {
        // Voir le Menu
        btnMenu.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, MenuActivity.class);
            startActivity(intent);
        });

        // Passer Commande (va directement au panier)
        btnCommande.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, PanierActivity.class);
            startActivity(intent);
        });

        // Mode Admin (vidéos)
        btnAdmin.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AdminActivity.class);
            startActivity(intent);
        });
    }

    private void updateCommandeBadge() {
        int count = PanierManager.getInstance().getNombreItems();
        if (count > 0) {
            btnCommande.setText("Passer Commande (" + count + ")");
        } else {
            btnCommande.setText("Passer Commande");
        }
    }
}