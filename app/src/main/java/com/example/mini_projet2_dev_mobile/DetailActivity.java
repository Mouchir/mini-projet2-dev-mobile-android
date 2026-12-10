package com.example.mini_projet2_dev_mobile;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.Locale;

// hethi activité fiche d'intervention twari profil complet mta3 l'expert w actions mte30à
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
        // naffichiw layout mta3 fiche détaillée.
        setContentView(R.layout.activity_detail);

        // Njibou Intent elli jé men MainActivity w ne5o les extras wa7da wa7da.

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

        // valeurs de secours ken une information ma tba3thetch (null)

        if (nom == null) nom = "Expert";
        if (specialite == null) specialite = "Spécialité non précisée";
        if (telephone == null) telephone = "";
        if (email == null) email = "";

        // narbto les éléments XML b les variables Java

        ImageView img = findViewById(R.id.imgDetailExpert);
        TextView txtNom = findViewById(R.id.txtDetailNom);
        TextView txtSpecialite = findViewById(R.id.txtDetailSpecialite);
        TextView txtTarif = findViewById(R.id.txtDetailTarif);
        TextView txtTelephone = findViewById(R.id.txtDetailTelephone);
        TextView txtEmail = findViewById(R.id.txtDetailEmail);
        TextView txtCoordonnees = findViewById(R.id.txtDetailCoordonnees);
        TextView txtDisponibilite = findViewById(R.id.txtDetailDisponibilite);
        TextView txtRang = findViewById(R.id.txtDetailRang);

        // naffichiw les informations récupérées fel écran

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

        // position + 1 5ater el index yabda men 0, ama rang yabda men 1

        txtRang.setText("Intervenant n°" + (position + 1) + " sur " + total);

        // nnjibou les 3 boutons mta3 actions rapides

        Button btnAppeler = findViewById(R.id.btnAppeler);
        Button btnLocaliser = findViewById(R.id.btnLocaliser);
        Button btnDevis = findViewById(R.id.btnDevis);

        // kol bouton y3ayet lel méthode elli tnajjem ta3mel l'action mte3ou

        btnAppeler.setOnClickListener(v -> appelerExpert());
        btnLocaliser.setOnClickListener(v -> localiserExpert());
        btnDevis.setOnClickListener(v -> demanderDevis());
    }

    //y7ell écran téléphone w ya3mer numéro, ama ma ya3melch appel direct
    private void appelerExpert() {
        Intent intent = new Intent(Intent.ACTION_DIAL);
        intent.setData(Uri.parse("tel:" + telephone));
        lancerIntentSecurise(intent, "Aucune application téléphonique n'est disponible.");
    }
    //yba3th coordonnées GPS lel application de cartographie
    private void localiserExpert() {
        String coordonnees = latitude + "," + longitude;
        Uri uri = Uri.parse("geo:" + coordonnees + "?q=" + coordonnees + "(" + Uri.encode(nom) + ")");
        Intent intent = new Intent(Intent.ACTION_VIEW, uri);
        lancerIntentSecurise(intent, "Aucune application de cartographie n'est disponible.");
    }

    // y7ell application email b destinataire, sujet w message deja m3abbi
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

    // 9bal startActivity(), netthabtou ken fama application tnajem ta3mel l'action

    private void lancerIntentSecurise(Intent intent, String messageErreur) {
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            // ken ma fama 7atta application, na3lmo luser b Toast

            Toast.makeText(this, messageErreur, Toast.LENGTH_LONG).show();
        }
    }
}
