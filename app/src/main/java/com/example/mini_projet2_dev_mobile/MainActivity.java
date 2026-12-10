package com.example.mini_projet2_dev_mobile;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.ListView;
import android.widget.TextView;

import java.util.ArrayList;

public class MainActivity extends Activity {

    private ArrayList<Expert> tousLesExperts;
    private ExpertAdapter adapter;
    private CheckBox checkDisponibles;
    private ListView listeExperts;

    private TextView txtNombreExperts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        checkDisponibles = findViewById(R.id.checkDisponibles);
        listeExperts = findViewById(R.id.listViewExperts);

        // 12 expert yitcharjew 9bal ma tabda
        tousLesExperts = creerListeExperts();

        // instance wa7da mil adapteur tita3mil
        adapter = new ExpertAdapter(this, tousLesExperts);
        listeExperts.setAdapter(adapter);

        txtNombreExperts = findViewById(R.id.txtNombreExperts);

        txtNombreExperts.setText(
                "Résultats : " + adapter.getCount()
        );

        // Filtrage dynamique m3a 7ifadh 3la l'instance mta3 adapter
        checkDisponibles.setOnCheckedChangeListener((buttonView, isChecked) ->
                appliquerFiltre(isChecked)
        );

        // postition tmathil lposition fi lista li mawjoda
        listeExperts.setOnItemClickListener((parent, view, position, id) -> {
            Expert expert = adapter.getItem(position);
            if (expert == null) return;

            Intent intent = new Intent(MainActivity.this, DetailActivity.class);
            intent.putExtra(ExtraKeys.MH_EXPERT_NOM, expert.getNom());
            intent.putExtra(ExtraKeys.MH_EXPERT_SPECIALITE, expert.getSpecialite());
            intent.putExtra(ExtraKeys.MH_EXPERT_TARIF, expert.getTarifHoraire());
            intent.putExtra(ExtraKeys.MH_EXPERT_TELEPHONE, expert.getTelephone());
            intent.putExtra(ExtraKeys.MH_EXPERT_EMAIL, expert.getEmail());
            intent.putExtra(ExtraKeys.MH_EXPERT_LATITUDE, expert.getLatitude());
            intent.putExtra(ExtraKeys.MH_EXPERT_LONGITUDE, expert.getLongitude());
            intent.putExtra(ExtraKeys.MH_EXPERT_DISPONIBLE, expert.isEstDisponible());
            intent.putExtra(ExtraKeys.MH_EXPERT_ICONE, expert.getIconeResId());
            intent.putExtra(ExtraKeys.MH_POSITION, position);
            intent.putExtra(ExtraKeys.MH_TOTAL, adapter.getCount());

            // Intent explicite : l'activité li 7ajtin beha ma3rofa mili n7ilo app
            startActivity(intent);
        });
    }

    private void appliquerFiltre(boolean seulementDisponibles) {
        ArrayList<Expert> resultat = new ArrayList<>();

        for (Expert expert : tousLesExperts) {
            if (!seulementDisponibles || expert.isEstDisponible()) {
                resultat.add(expert);
            }
        }

        // n3awdo n7Ilo ladapteur li 3andna maghir manzido wa7id jdid
        adapter.updateExperts(resultat);

        txtNombreExperts.setText(
                "Résultats : " + adapter.getCount()
        );
    }

    private ArrayList<Expert> creerListeExperts() {
        ArrayList<Expert> liste = new ArrayList<>();

        // Données fictives d'exemple
        liste.add(new Expert("Ahmed Ben Salem", "Plombier", 45,
                "20123456", "ahmed.plombier@example.com", 36.8065, 10.1815,
                true, R.drawable.ic_plumber));
        liste.add(new Expert("Sami Trabelsi", "Serrurier", 65,
                "20234567", "sami.serrurier@example.com", 36.8120, 10.1750,
                false, R.drawable.ic_lock));
        liste.add(new Expert("Mariem Gharbi", "Électricienne", 55,
                "20345678", "mariem.electricite@example.com", 36.8000, 10.1900,
                true, R.drawable.ic_electricity));
        liste.add(new Expert("Hatem Jaziri", "Réparateur de machine à café", 70,
                "20456789", "hatem.cafe@example.com", 36.8180, 10.1650,
                false, R.drawable.ic_repair));
        liste.add(new Expert("Youssef Khelifi", "Technicien télécom", 40,
                "20567890", "youssef.telecom@example.com", 36.7900, 10.1800,
                true, R.drawable.ic_phone));
        liste.add(new Expert("Ines Mansour", "Spécialiste climatisation", 60,
                "20678901", "ines.clim@example.com", 36.8250, 10.1850,
                false, R.drawable.ic_home));
        liste.add(new Expert("Walid Ben Amor", "Vitrier", 50,
                "20789012", "walid.vitrerie@example.com", 36.8050, 10.1600,
                true, R.drawable.ic_home));
        liste.add(new Expert("Amine Dridi", "Menuisier", 48,
                "20890123", "amine.menuiserie@example.com", 36.8150, 10.2000,
                false, R.drawable.ic_repair));
        liste.add(new Expert("Nour Karray", "Informaticienne", 75,
                "20901234", "nour.informatique@example.com", 36.7950, 10.1700,
                true, R.drawable.ic_phone));
        liste.add(new Expert("Fares Mejri", "Chauffagiste", 58,
                "21012345", "fares.chauffage@example.com", 36.8300, 10.1750,
                false, R.drawable.ic_home));
        liste.add(new Expert("Salma Ben Yedder", "Peintre", 35,
                "21123456", "salma.peinture@example.com", 36.8080, 10.2050,
                true, R.drawable.ic_repair));
        liste.add(new Expert("Karim Saidi", "Réparateur électroménager", 52,
                "21234567", "karim.reparation@example.com", 36.8000, 10.1550,
                false, R.drawable.ic_plumber));

        return liste;
    }
}
