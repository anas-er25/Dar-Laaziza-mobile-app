package com.restaut.app.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.restaut.app.R;
import com.restaut.app.models.Plat;
import com.restaut.app.ui.PanierActivity;
import com.restaut.app.utils.PanierManager;

import java.util.List;

public class PanierAdapter extends ArrayAdapter<Plat> {

    private Context context;
    private List<Plat> panier;
    private PanierManager panierManager;
    public PanierAdapter(Context context, List<Plat> panier) {
        super(context, R.layout.item_panier, panier);
        this.context = context;
        this.panier = panier;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_panier, parent, false);
        }

        Plat plat = panier.get(position);

        ImageView imageView = convertView.findViewById(R.id.panierPlatImage);
        TextView nomView = convertView.findViewById(R.id.panierPlatNom);
        TextView prixView = convertView.findViewById(R.id.panierPlatPrix);
        TextView quantiteView = convertView.findViewById(R.id.panierPlatQuantite);
        Button btnPlus = convertView.findViewById(R.id.btnPlus);
        Button btnMoins = convertView.findViewById(R.id.btnMoins);
        Button btnSupprimer = convertView.findViewById(R.id.btnSupprimer);

        panierManager = PanierManager.getInstance();

        // Set data
        nomView.setText(plat.getNom());
        prixView.setText(String.format("%.2f DH", plat.getPrix()));
        quantiteView.setText("1"); // Pour l'instant quantité fixe

        // Image
        String imageName = plat.getImagePath();
        int resId = context.getResources().getIdentifier(imageName, "drawable", context.getPackageName());
        if (resId != 0) {
            imageView.setImageResource(resId);
        }

        // Boutons de quantité
        btnPlus.setOnClickListener(v -> {
            // TODO: Implémenter l'augmentation de quantité
            Toast.makeText(context, "Quantité augmentée", Toast.LENGTH_SHORT).show();
        });

        btnMoins.setOnClickListener(v -> {
            // TODO: Implémenter la diminution de quantité
            Toast.makeText(context, "Quantité diminuée", Toast.LENGTH_SHORT).show();
        });

        // Bouton supprimer
        // Dans PanierAdapter.java, modifier le onClickListener du bouton Supprimer :
        btnSupprimer.setOnClickListener(v -> {
            panierManager.retirerDuPanier(position);
            panier.remove(position);
            notifyDataSetChanged();

            // Notifier l'activité pour mettre à jour le total
            if (context instanceof PanierActivity) {
                ((PanierActivity) context).updateTotal();
            }

            Toast.makeText(context, plat.getNom() + " retiré du panier", Toast.LENGTH_SHORT).show();
        });

        return convertView;
    }
}