package com.example.warspoils.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.warspoils.R;
import com.example.warspoils.model.Boss;

import java.util.List;

public class BossAdapter extends RecyclerView.Adapter<BossAdapter.BossViewHolder> {

    private final List<Boss> listaBosses;
    private final OnBossClickListener listener;

    public interface OnBossClickListener {
        void onBossClick(Boss boss);
    }

    public BossAdapter(List<Boss> listaBosses, OnBossClickListener listener) {
        this.listaBosses = listaBosses;
        this.listener = listener;
    }

    @NonNull
    @Override
    public BossViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_boss, parent, false);
        return new BossViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BossViewHolder holder, int position) {
        Boss boss = listaBosses.get(position);
        holder.txtItemBoss.setText(boss.toString());
        holder.itemView.setOnClickListener(v -> listener.onBossClick(boss));
    }

    @Override
    public int getItemCount() {
        return listaBosses.size();
    }

    static class BossViewHolder extends RecyclerView.ViewHolder {
        TextView txtItemBoss;

        public BossViewHolder(@NonNull View itemView) {
            super(itemView);
            txtItemBoss = itemView.findViewById(R.id.txtItemBoss);
        }
    }
}