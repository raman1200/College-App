package com.omveer.raman.dronacharyagroupofinstitutions.Adapters;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.core.view.MotionEventCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.omveer.raman.dronacharyagroupofinstitutions.DataClasses.GalleryData;
import com.omveer.raman.dronacharyagroupofinstitutions.R;
import com.omveer.raman.dronacharyagroupofinstitutions.databinding.GalleryRecyclerViewBinding;

import java.util.ArrayList;

public class GalleryAdapter extends RecyclerView.Adapter<GalleryAdapter.GalleryViewHolder>{

    Context context;
    ArrayList<GalleryData> list;

    public GalleryAdapter(Context context, ArrayList<GalleryData> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public GalleryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.gallery_recycler_view, parent, false);
        return new GalleryViewHolder(view);
    }

    @SuppressLint("ClickableViewAccessibility")
    @Override
    public void onBindViewHolder(@NonNull GalleryViewHolder holder, int position) {
        GalleryData data = list.get(position);
        holder.binding.event.setText(data.getEvent());
        ImageAdapter adapter = new ImageAdapter(context, data.getImageList());

        holder.binding.imageRecyclerView.setLayoutManager(new LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false));
        holder.binding.imageRecyclerView.setAdapter(adapter);
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class GalleryViewHolder extends RecyclerView.ViewHolder{
        GalleryRecyclerViewBinding binding;

        public GalleryViewHolder(@NonNull View itemView) {
            super(itemView);
            binding = GalleryRecyclerViewBinding.bind(itemView);
        }
    }
}
