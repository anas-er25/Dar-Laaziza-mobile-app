package com.restaut.app.ui;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.restaut.app.R;
import com.restaut.app.db.PlatDAO;
import com.restaut.app.models.Plat;

public class AddEditPlatActivity extends AppCompatActivity {

    private EditText etNom, etPrix, etDescription, etCategorie;
    private CheckBox cbPlatDuJour;
    private Button btnSave, btnSelectImage;
    private ImageView ivPlat;

    private PlatDAO platDAO;
    private Plat plat;
    private boolean isEditMode = false;
    private String imagePath = "";

    private static final int PICK_IMAGE_REQUEST = 100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.add_edit_plat);

        initViews();
        setupDatabase();
        checkEditMode();
        setupClickListeners();
    }

    private void initViews() {
        etNom = findViewById(R.id.etNom);
        etPrix = findViewById(R.id.etPrix);
        etDescription = findViewById(R.id.etDescription);
        etCategorie = findViewById(R.id.etCategorie);
        cbPlatDuJour = findViewById(R.id.cbPlatDuJour);
        btnSave = findViewById(R.id.btnSave);
        btnSelectImage = findViewById(R.id.btnSelectImage);
        ivPlat = findViewById(R.id.ivPlat);
    }

    private void setupDatabase() {
        platDAO = new PlatDAO(this);
        platDAO.open();
    }

    private void checkEditMode() {
        int platId = getIntent().getIntExtra("plat_id", -1);
        if (platId != -1) {
            isEditMode = true;
            plat = platDAO.getPlatById(platId);
            populateFields();
        } else {
            plat = new Plat();
        }
    }

    private void populateFields() {
        if (plat != null) {
            etNom.setText(plat.getNom());
            etPrix.setText(String.valueOf(plat.getPrix()));
            etDescription.setText(plat.getDescription());
            etCategorie.setText(plat.getCategorie());
            cbPlatDuJour.setChecked(plat.isPlatDuJour());
            imagePath = plat.getImagePath();

            // Charger l'image si elle existe
            if (imagePath != null && !imagePath.isEmpty()) {
                int resId = getResources().getIdentifier(imagePath, "drawable", getPackageName());
                if (resId != 0) {
                    ivPlat.setImageResource(resId);
                }
            }
        }
    }

    private void setupClickListeners() {
        btnSelectImage.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            startActivityForResult(intent, PICK_IMAGE_REQUEST);
        });

        btnSave.setOnClickListener(v -> {
            if (validateForm()) {
                savePlat();
            }
        });
    }

    private boolean validateForm() {
        if (etNom.getText().toString().trim().isEmpty()) {
            Toast.makeText(this, "Le nom est requis", Toast.LENGTH_SHORT).show();
            return false;
        }
        if (etPrix.getText().toString().trim().isEmpty()) {
            Toast.makeText(this, "Le prix est requis", Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;
    }

    private void savePlat() {
        plat.setNom(etNom.getText().toString().trim());
        plat.setPrix(Double.parseDouble(etPrix.getText().toString()));
        plat.setDescription(etDescription.getText().toString().trim());
        plat.setCategorie(etCategorie.getText().toString().trim());
        plat.setPlatDuJour(cbPlatDuJour.isChecked());
        plat.setImagePath(imagePath);

        if (isEditMode) {
            platDAO.updatePlat(plat);
            Toast.makeText(this, "Plat modifié avec succès", Toast.LENGTH_SHORT).show();
        } else {
            platDAO.addPlat(plat);
            Toast.makeText(this, "Plat ajouté avec succès", Toast.LENGTH_SHORT).show();
        }

        setResult(RESULT_OK);
        finish();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_IMAGE_REQUEST && resultCode == Activity.RESULT_OK && data != null) {
            Uri imageUri = data.getData();
            // Pour l'instant, on simule avec une image fixe
            imagePath = "tajine_poulet";
            ivPlat.setImageResource(R.drawable.tajine_poulet);
            Toast.makeText(this, "Image sélectionnée", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (platDAO != null) {
            platDAO.close();
        }
    }
}