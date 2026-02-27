package com.example.course;


import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.io.File;
import java.util.List;

public class ListingsAdapter extends RecyclerView.Adapter<ListingsAdapter.ViewHolder> {

    private List<Listing> listings;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(Listing listing);
    }

    public ListingsAdapter(List<Listing> listings, OnItemClickListener listener) {
        this.listings = listings;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_listing, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Listing listing = listings.get(position);
        holder.address.setText(listing.getFullAddress());
        // Загружаем изображение из локального файла
        File imgFile = new File(listing.getPhotoPath());
        if (imgFile.exists()) {
            Glide.with(holder.itemView.getContext())
                    .load(imgFile)
                    .centerCrop()
                    .into(holder.image);
        } else {
            holder.image.setImageResource(android.R.color.darker_gray); // нужен плейсхолдер
        }
        holder.itemView.setOnClickListener(v -> listener.onItemClick(listing));
    }

    @Override
    public int getItemCount() {
        return listings.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView image;
        TextView address;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.item_image);
            address = itemView.findViewById(R.id.item_address);
        }
    }
}