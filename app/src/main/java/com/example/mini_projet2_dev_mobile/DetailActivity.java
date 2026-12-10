package com.example.mini_projet2_dev_mobile;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.Locale;

public class DetailActivity extends Activity {

    private String nom;
    private String specialite;
    private String telephone;
    private String email;
    private double tarifHoraire;
    private double latitude;
    private double longitude;
    private boolean estDisponible;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        Intent donnees = getIntent();
        nom = donnees.getStringExtra(ExtraKeys.MH_EXPERT_NOM);
        specialite = donnees.getStringExtra(ExtraKeys.MH_EXPERT_SPECIALITE);
        tarifHoraire = donnees.getDoubleExtra(ExtraKeys.MH_EXPERT_TARIF, 0.0);
        telephone = donnees.getStringExtra(ExtraKeys.MH_EXPERT_TELEPHONE);
        email = donnees.getStringExtra(ExtraKeys.MH_EXPERT_EMAIL);
        latitude = donnees.getDoubleExtra(ExtraKeys.MH_EXPERT_LATITUDE, 0.0);
        longitude = donnees.getDoubleExtra(ExtraKeys.MH_EXPERT_LONGITUDE, 0.0);
        estDisponible = donnees.getBooleanExtra(ExtraKeys.MH_EXPERT_DISPONIBLE, false);
        int iconeResId = donnees.getIntExtra(ExtraKeys.MH_EXPERT_ICONE, R.drawable.ic_repair);
        int position = donnees.getIntExtra(ExtraKeys.MH_POSITION, 0);
        int total = donnees.getIntExtra(ExtraKeys.MH_TOTAL, 0);

        if (nom == null) nom = "Expert";
        if (specialite == null) specialite = "Spécialité non précisée";
        if (telephone == null) telephone = "";
        if (email == null) email = "";

        ImageView img = findViewById(R.id.imgDetailExpert);
        TextView txtNom = findViewById(R.id.txtDetailNom);
        TextView txtSpecialite = findViewById(R.id.txtDetailSpecialite);
        TextView txtTarif = findViewById(R.id.txtDetailTarif);
        TextView txtTelephone = findViewById(R.id.txtDetailTelephone);
        TextView txtEmail = findViewById(R.id.txtDetailEmail);
        TextView txtCoordonnees = findViewById(R.id.txtDetailCoordonnees);
        TextView txtDisponibilite = findViewById(R.id.txtDetailDisponibilite);
        TextView txtRang = findViewById(R.id.txtDetailRang);

        img.setImageResource(iconeResId);
        txtNom.setText(nom);
        txtSpecialite.setText(specialite);
        txtTarif.setText(String.format(Locale.getDefault(), "Tarif horaire : %.0f DT/h", tarifHoraire));
        txtTelephone.setText("Téléphone : " + telephone);
        txtEmail.setText("E-mail : " + email);
        txtCoordonnees.setText(String.format(Locale.US,
                "Coordonnées GPS : %.5f, %.5f", latitude, longitude));
        txtDisponibilite.setText(estDisponible ? "Disponibilité : Disponible" : "Disponibilité : Indisponible");

        txtDisponibilite.setTextColor(
                estDisponible ? Color.rgb(46, 125, 50) : Color.RED
        );
        txtRang.setText("Intervenant n°" + (position + 1) + " sur " + total);

        Button btnAppeler = findViewById(R.id.btnAppeler);
        Button btnLocaliser = findViewById(R.id.btnLocaliser);
        Button btnDevis = findViewById(R.id.btnDevis);

        btnAppeler.setOnClickListener(v -> appelerExpert());
        btnLocaliser.setOnClickListener(v -> localiserExpert());
        btnDevis.setOnClickListener(v -> demanderDevis());
    }

    private void appelerExpert() {
        Intent intent = new Intent(Intent.ACTION_DIAL);
        intent.setData(Uri.parse("tel:" + telephone));
        lancerIntentSecurise(intent, "Aucune application téléphonique n'est disponible.");
    }

    private void localiserExpert() {
        String coordonnees = latitude + "," + longitude;
        Uri uri = Uri.parse("geo:" + coordonnees + "?q=" + coordonnees + "(" + Uri.encode(nom) + ")");
        Intent intent = new Intent(Intent.ACTION_VIEW, uri);
        lancerIntentSecurise(intent, "Aucune application de cartographie n'est disponible.");
    }

    private void demanderDevis() {
        String objet = "Demande de devis - " + specialite;
        String corps = "Bonjour,\n\n"
                + "Je souhaite demander un devis pour une intervention.\n"
                + "Intervenant : " + nom + "\n"
                + "Spécialité : " + specialite + "\n\n"
                + "Merci de me communiquer vos disponibilités et le coût estimé.\n\n"
                + "Cordialement,\n"
                + "Hassine Mouchir";

        Uri uri = Uri.parse("mailto:" + email
                + "?subject=" + Uri.encode(objet)
                + "&body=" + Uri.encode(corps));
        Intent intent = new Intent(Intent.ACTION_SENDTO);
        intent.setData(uri);
        lancerIntentSecurise(intent, "Aucune application de messagerie e-mail n'est disponible.");
    }

    private void lancerIntentSecurise(Intent intent, String messageErreur) {
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            Toast.makeText(this, messageErreur, Toast.LENGTH_LONG).show();
        }
    }
}
