package ro.ase.dam.lab06;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Locale;

import ro.ase.dam.R;
import ro.ase.dam.lab05.AparatFoto;

public class AparatAdapter extends BaseAdapter {

    private final Context context;
    private final ArrayList<AparatFoto> aparate;
    private final SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy", Locale.getDefault());

    public AparatAdapter(Context context, ArrayList<AparatFoto> aparate) {
        this.context = context;
        this.aparate = aparate;
    }

    @Override
    public int getCount() {
        return aparate.size();
    }

    @Override
    public AparatFoto getItem(int position) {
        return aparate.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_aparat, parent, false);
            holder = new ViewHolder();
            holder.tvMarca = convertView.findViewById(R.id.tvMarca);
            holder.tvDetalii = convertView.findViewById(R.id.tvDetalii);
            holder.tvGarantie = convertView.findViewById(R.id.tvGarantie);
            holder.tvStabilizare = convertView.findViewById(R.id.tvStabilizare);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        AparatFoto aparat = aparate.get(position);
        holder.tvMarca.setText(aparat.getMarca());
        holder.tvDetalii.setText(context.getString(R.string.lab06_item_detalii,
                aparat.getTip().name(), aparat.getRezolutieMP()));
        holder.tvGarantie.setText(context.getString(R.string.lab06_item_garantie,
                sdf.format(aparat.getDataExpirareGarantie())));
        holder.tvStabilizare.setText(aparat.isStabilizare()
                ? R.string.lab06_cu_stabilizare : R.string.lab06_fara_stabilizare);

        return convertView;
    }

    static class ViewHolder {
        TextView tvMarca;
        TextView tvDetalii;
        TextView tvGarantie;
        TextView tvStabilizare;
    }
}