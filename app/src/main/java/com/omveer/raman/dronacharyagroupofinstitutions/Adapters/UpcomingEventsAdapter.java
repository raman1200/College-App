package com.omveer.raman.dronacharyagroupofinstitutions.Adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.omveer.raman.dronacharyagroupofinstitutions.Activities.ZoomImageActivity;
import com.omveer.raman.dronacharyagroupofinstitutions.DataClasses.AnnouncementData;
import com.omveer.raman.dronacharyagroupofinstitutions.R;
import com.omveer.raman.dronacharyagroupofinstitutions.databinding.UpcomingEventsRvBinding;

import java.util.ArrayList;

public class UpcomingEventsAdapter extends RecyclerView.Adapter<UpcomingEventsAdapter.UpcomingEventsViewHolder>{

    Context context;
    ArrayList<AnnouncementData> list;

    public UpcomingEventsAdapter(Context context, ArrayList<AnnouncementData> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public UpcomingEventsViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.upcoming_events_rv, parent, false);
        return new UpcomingEventsViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull UpcomingEventsViewHolder holder, int position) {
        AnnouncementData data = list.get(position);
        holder.binding.title.setText(data.getTitle());
        holder.binding.description.setText(data.getDescription());
        holder.binding.uploadedBy.setText(data.getUploadedBy());
        holder.binding.time.setText(data.getTime());
        holder.binding.date.setText(data.getDate());
        holder.binding.lastDate.setText(data.getLastDate());



        if(data.getImageUrl()!=null){
            holder.binding.image.setVisibility(View.VISIBLE);
            Glide.with(context).load(data.getImageUrl()).into(holder.binding.image);
            holder.binding.image.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent intent = new Intent(context, ZoomImageActivity.class);
                    intent.putExtra("image", data.getImageUrl());
                    context.startActivity(intent);
                }
            });
        }
        else{
            holder.binding.image.setVisibility(View.GONE);
        }
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class UpcomingEventsViewHolder extends RecyclerView.ViewHolder{
        UpcomingEventsRvBinding binding;
        public UpcomingEventsViewHolder(@NonNull View itemView) {
            super(itemView);
            binding = UpcomingEventsRvBinding.bind(itemView);
        }
    }
}
