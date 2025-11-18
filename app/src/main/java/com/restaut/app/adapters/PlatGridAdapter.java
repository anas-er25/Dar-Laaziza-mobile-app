package com.restaut.app.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.restaut.app.models.Plat;
import com.restaut.app.R;
import com.restaut.app.utils.PanierManager;

import java.util.List;

public class PlatGridAdapter extends BaseAdapter {

    private Context context;
    private List<Plat> plats;

    public PlatGridAdapter(Context context, List<Plat> plats) {
        this.context = context;
        this.plats = plats;
    }

    @Override
    public int getCount() {
        return plats.size();
    }

    @Override
    public Object getItem(int position) {
        return plats.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_plat_grid, parent, false);
        }

        Plat plat = plats.get(position);

        ImageView imageView = convertView.findViewById(R.id.gridPlatImage);
        TextView nomView = convertView.findViewById(R.id.gridPlatNom);
        TextView prixView = convertView.findViewById(R.id.gridPlatPrix);
        View badgePlatJour = convertView.findViewById(R.id.gridBadgePlatJour);

        // Set data
        nomView.setText(plat.getNom());
        prixView.setText(String.format("%.2f DH", plat.getPrix()));

        // Afficher badge plat du jour
        if (plat.isPlatDuJour()) {
            badgePlatJour.setVisibility(View.VISIBLE);
        } else {
            badgePlatJour.setVisibility(View.GONE);
        }

        // Image
        String imageName = plat.getImagePath();
        int resId = context.getResources().getIdentifier(imageName, "drawable", context.getPackageName());
        if (resId != 0) {
            imageView.setImageResource(resId);
        }

        // Clic sur l'item pour ouvrir le détail
        convertView.setOnClickListener(v -> {
            // TODO: Ouvrir AlertDialog avec détail du plat
            showPlatDetailDialog(plat);
        });

        return convertView;
    }

    // Dans PlatGridAdapter.java, modifier la méthode showPlatDetailDialog :
    private void showPlatDetailDialog(Plat plat) {
        android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(context);
        builder.setTitle(plat.getNom())
                .setMessage(plat.getDescription() + "\n\nPrix: " + plat.getPrix() + " DH")
                .setPositiveButton("Ajouter au panier", (dialog, which) -> {
                    PanierManager.getInstance().ajouterAuPanier(plat);
                    android.widget.Toast.makeText(context, plat.getNom() + " ajouté!",
                            android.widget.Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Fermer", null)
                .show();
    }
}