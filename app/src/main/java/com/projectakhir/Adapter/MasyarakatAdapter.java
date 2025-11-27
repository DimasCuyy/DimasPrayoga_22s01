package com.projectakhir.Adapter;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import com.projectakhir.ListMasyarakatActivity;
import com.projectakhir.R;
import com.projectakhir.UpdateActivity;
import com.projectakhir.db.DbHelper;
import com.projectakhir.Model.Masyarakat;
import java.io.Serializable;
import java.util.ArrayList;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class MasyarakatAdapter extends
    RecyclerView.Adapter<MasyarakatAdapter.MasyarakatViewHolder> {
    private ArrayList<Masyarakat> listMasyarakat = new ArrayList<>();
    private Activity activity;
    private DbHelper dbHelper;

    public MasyarakatAdapter(Activity activity) {
        this.activity = activity;
        dbHelper = new DbHelper(activity);
    }

    public static class MasyarakatViewHolder extends RecyclerView.ViewHolder {
        final TextView txtNIK, txtNama;
        final Button btnUbah, btnHapus;

        public MasyarakatViewHolder(@NonNull View itemView) {
            super(itemView);
            txtNIK = itemView.findViewById(R.id.tv_item_nik);
            txtNama = itemView.findViewById(R.id.tv_item_name);
            btnUbah = itemView.findViewById(R.id.btn_ubah);
            btnHapus = itemView.findViewById(R.id.btn_hapus);
        }
    }

    public void setListMasyarakat(ArrayList<Masyarakat> data) {
        listMasyarakat.clear();
        listMasyarakat.addAll(data);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public MasyarakatViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_masyarakat, parent, false);

        return new MasyarakatViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MasyarakatViewHolder holder,
                                 @SuppressLint("RecyclerView") int position) {

        holder.txtNIK.setText(listMasyarakat.get(position).getNIK());
        holder.txtNama.setText(listMasyarakat.get(position).getNama());

        holder.btnUbah.setOnClickListener(v -> {
            Intent intent = new Intent(activity, UpdateActivity.class);
            intent.putExtra("data", (Serializable) listMasyarakat.get(position));
            activity.startActivity(intent);
        });

        holder.btnHapus.setOnClickListener(v -> {
            AlertDialog.Builder builder = new AlertDialog.Builder(activity);
            builder.setTitle("Konfirmasi Hapus");
            builder.setMessage("Apakah yakin akan dihapus?");
            builder.setPositiveButton("YA", (dialog, which) -> {
                dbHelper.deleteUser(listMasyarakat.get(position).getId());
                Toast.makeText(activity, "Hapus berhasil!", Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(activity, ListMasyarakatActivity.class);
                activity.startActivity(intent);
                activity.finish();
            });

            builder.setNegativeButton("TIDAK", (dialog, which) -> dialog.dismiss());
            builder.create().show();
        });
    }

    @Override
    public int getItemCount() {
        return listMasyarakat.size();
    }
}
