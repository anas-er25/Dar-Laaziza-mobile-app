package com.restaut.app.ui;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.restaut.app.R;
import com.restaut.app.adapters.PanierAdapter;
import com.restaut.app.models.Plat;
import com.restaut.app.utils.MediaController;
import com.restaut.app.utils.PanierManager;

import java.util.List;

public class PanierActivity extends AppCompatActivity {

    private ListView listView;
    private EditText etNomClient, etNumeroTable;
    private Button btnConfirmer;
    private TextView tvTotal, tvPanierVide;

    private List<Plat> panier;
    private PanierAdapter adapter;
    private MediaPlayer soundNotification;
    private MediaController mediaController;
    private PanierManager panierManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_panier);

        mediaController = MediaController.getInstance(this);
        panierManager = PanierManager.getInstance();

        initViews();
        setupPanier();
        setupClickListeners();
    }

    private void initViews() {
        listView = findViewById(R.id.panierListView);
        etNomClient = findViewById(R.id.etNomClient);
        etNumeroTable = findViewById(R.id.etNumeroTable);
        btnConfirmer = findViewById(R.id.btnConfirmer);
        tvTotal = findViewById(R.id.tvTotal);
        tvPanierVide = findViewById(R.id.tvPanierVide);

        // Initialiser le son de confirmation
        soundNotification = MediaPlayer.create(this, R.raw.bssahha);
    }

    private void setupPanier() {
        // Récupérer le panier depuis le PanierManager
        panier = panierManager.getPanier();
        adapter = new PanierAdapter(this, panier);
        listView.setAdapter(adapter);

        updateUI();
    }

    private void updateUI() {
        if (panier.isEmpty()) {
            tvPanierVide.setVisibility(View.VISIBLE);
            listView.setVisibility(View.GONE);
            tvTotal.setVisibility(View.GONE);
            btnConfirmer.setEnabled(false);
            btnConfirmer.setAlpha(0.5f);
        } else {
            tvPanierVide.setVisibility(View.GONE);
            listView.setVisibility(View.VISIBLE);
            tvTotal.setVisibility(View.VISIBLE);
            btnConfirmer.setEnabled(true);
            btnConfirmer.setAlpha(1.0f);
            updateTotal();
        }
    }

    private void setupClickListeners() {
        btnConfirmer.setOnClickListener(v -> {
            if (validateCommande()) {
                showConfirmationDialog();
            }
        });
    }

    private boolean validateCommande() {
        if (panier.isEmpty()) {
            Toast.makeText(this, "Le panier est vide", Toast.LENGTH_SHORT).show();
            return false;
        }

        String nomClient = etNomClient.getText().toString().trim();
        String numeroTable = etNumeroTable.getText().toString().trim();

        if (nomClient.isEmpty()) {
            etNomClient.setError("Le nom du client est requis");
            etNomClient.requestFocus();
            return false;
        }

        if (numeroTable.isEmpty()) {
            etNumeroTable.setError("Le numéro de table est requis");
            etNumeroTable.requestFocus();
            return false;
        }

        return true;
    }

    private void showConfirmationDialog() {
        String nomClient = etNomClient.getText().toString().trim();
        String numeroTable = etNumeroTable.getText().toString().trim();
        String total = tvTotal.getText().toString();

        new AlertDialog.Builder(this)
                .setTitle("Confirmer la commande")
                .setMessage("Client: " + nomClient +
                        "\nTable: " + numeroTable +
                        "\n" + total +
                        "\n\nNombre de plats: " + panier.size() +
                        "\n\nConfirmer la commande ?")
                .setPositiveButton("Confirmer", (dialog, which) -> {
                    confirmerCommande(nomClient, numeroTable);
                })
                .setNegativeButton("Annuler", null)
                .show();
    }

    private void confirmerCommande(String nomClient, String numeroTable) {
        // Jouer le son de notification
        if (soundNotification != null) {
            soundNotification.start();
        }

        // Simuler l'envoi de la commande
        Toast.makeText(this, "Commande confirmée pour " + nomClient + "! Bssahha!", Toast.LENGTH_LONG).show();

        // Vider le panier via le PanierManager
        panierManager.viderPanier();
        adapter.notifyDataSetChanged();
        updateUI();

        // Réinitialiser les champs
        etNomClient.setText("");
        etNumeroTable.setText("");

        // Optionnel: Retourner au menu après confirmation
        new android.os.Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                finish();
                overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
            }
        }, 2000);
    }

    public void updateTotal() {
        double total = panierManager.getTotal();
        tvTotal.setText(String.format("Total: %.2f DH", total));
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Rafraîchir le panier quand on revient sur cette activité
        if (mediaController != null) {
            mediaController.resumeMusic();
        }

        panier.clear();
        panier.addAll(panierManager.getPanier());
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        updateUI();
    }

    @Override
    protected void onPause() {
        super.onPause();
        // Ne pas arrêter la musique ici
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (soundNotification != null) {
            soundNotification.release();
        }
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
    }
}