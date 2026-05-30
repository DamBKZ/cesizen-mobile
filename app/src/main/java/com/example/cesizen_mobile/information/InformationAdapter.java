package com.example.cesizen_mobile.information;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import fr.cesizen.mobile.R;
import fr.cesizen.mobile.data.model.InformationResponse;

public class InformationAdapter extends RecyclerView.Adapter<InformationAdapter.InfoViewHolder> {

    public interface OnInfoClickListener {
        void onClick(InformationResponse info);
    }

    private final List<InformationResponse> list;
    private final OnInfoClickListener listener;

    public InformationAdapter(List<InformationResponse> list, OnInfoClickListener listener) {
        this.list = list;
        this.listener = listener;
    }

    @NonNull
    @Override
    public InfoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_information, parent, false);
        return new InfoViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull InfoViewHolder holder, int position) {
        InformationResponse info = list.get(position);

        holder.title.setText(info.getTitle());
        holder.category.setText(info.getCategoryName());

        holder.container.setOnClickListener(v -> listener.onClick(info));
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class InfoViewHolder extends RecyclerView.ViewHolder {
        TextView title, category;
        LinearLayout container;

        public InfoViewHolder(@NonNull View itemView) {
            super(itemView);
            container = (LinearLayout) itemView;
            title = itemView.findViewById(R.id.info_title);
            category = itemView.findViewById(R.id.info_category);
        }
    }
}
