package com.restaut.app.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.restaut.app.models.Plat;
import com.restaut.app.R;
import com.restaut.app.utils.PanierManager;

import java.util.List;

public class PlatListAdapter extends ArrayAdapter<Plat> {

    private Context context;
    private List<Plat> plats;

    public PlatListAdapter(Context context, List<Plat> plats) {
        super(context, R.layout.item_plat_list, plats);
        this.context = context;
        this.plats = plats;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_plat_list, parent, false);
        }

        Plat plat = plats.get(position);

        ImageView imageView = convertView.findViewById(R.id.platImage);
        TextView nomView = convertView.findViewById(R.id.platNom);
        TextView prixView = convertView.findViewById(R.id.platPrix);
        TextView descView = convertView.findViewById(R.id.platDescription);
        Button btnAjouter = convertView.findViewById(R.id.btnAjouterPanier);
        View badgePlatJour = convertView.findViewById(R.id.badgePlatJour);

        // Set data
        nomView.setText(plat.getNom());
        prixView.setText(String.format("%.2f DH", plat.getPrix()));
        descView.setText(plat.getDescription());

        // Afficher badge plat du jour
        if (plat.isPlatDuJour()) {
            badgePlatJour.setVisibility(View.VISIBLE);
        } else {
            badgePlatJour.setVisibility(View.GONE);
        }

        // Image (pour l'instant avec une ressource drawable)
        String imageName = plat.getImagePath();
        int resId = context.getResources().getIdentifier(imageName, "drawable", context.getPackageName());
        if (resId != 0) {
            imageView.setImageResource(resId);
        }

        // Bouton ajouter au panier
        // Dans PlatListAdapter.java, modifier le onClickListener du bouton Ajouter :
        btnAjouter.setOnClickListener(v -> {
            PanierManager.getInstance().ajouterAuPanier(plat);
            android.widget.Toast.makeText(context, plat.getNom() + " ajouté au panier!",
                    android.widget.Toast.LENGTH_SHORT).show();
        });

        return convertView;
    }
}