package com.example.mini_projet2_dev_mobile;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ExpertAdapter extends ArrayAdapter<Expert> {

    public ExpertAdapter(Context context, List<Expert> experts) {
        super(context, 0, new ArrayList<>(experts));
    }

    public void updateExperts(List<Expert> nouveauxExperts) {
        clear();
        addAll(nouveauxExperts);
        notifyDataSetChanged();
    }

    private static class ViewHolder {
        ImageView imgIcone;
        TextView txtNom;
        TextView txtSpecialite;
        TextView txtTarif;
        TextView txtDisponibilite;
        View pastille;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;

        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_expert, parent, false);
            holder = new ViewHolder();
            holder.imgIcone = convertView.findViewById(R.id.imgIconeExpert);
            holder.txtNom = convertView.findViewById(R.id.txtNomExpert);
            holder.txtSpecialite = convertView.findViewById(R.id.txtSpecialiteExpert);
            holder.txtTarif = convertView.findViewById(R.id.txtTarifExpert);
            holder.txtDisponibilite = convertView.findViewById(R.id.txtDisponibiliteExpert);
            holder.pastille = convertView.findViewById(R.id.viewPastille);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        Expert expert = getItem(position);
        if (expert == null) return convertView;

        holder.imgIcone.setImageResource(expert.getIconeResId());
        holder.txtNom.setText(expert.getNom());
        holder.txtSpecialite.setText(expert.getSpecialite());
        holder.txtTarif.setText(String.format(Locale.getDefault(), "%.0f DT/h", expert.getTarifHoraire()));

        if (expert.isEstDisponible()) {
            holder.pastille.setBackgroundResource(R.drawable.dot_green);
            holder.txtDisponibilite.setText("Disponible");
        } else {
            holder.pastille.setBackgroundResource(R.drawable.dot_red);
            holder.txtDisponibilite.setText("Indisponible");
        }

        convertView.setBackgroundColor(Color.WHITE);
        holder.txtTarif.setTextColor(Color.DKGRAY);
        holder.txtTarif.setPaintFlags(
                holder.txtTarif.getPaintFlags() & ~Paint.STRIKE_THRU_TEXT_FLAG
        );

        if (!expert.isEstDisponible() && expert.getTarifHoraire() > 50.0) {
            convertView.setBackgroundColor(Color.LTGRAY);
            holder.txtTarif.setTextColor(Color.RED);
            holder.txtTarif.setPaintFlags(
                    holder.txtTarif.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG
            );
        }

        return convertView;
    }
}
