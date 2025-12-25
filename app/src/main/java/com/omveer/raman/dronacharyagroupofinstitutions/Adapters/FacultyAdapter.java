package com.omveer.raman.dronacharyagroupofinstitutions.Adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.omveer.raman.dronacharyagroupofinstitutions.DataClasses.FacultyData;
import com.omveer.raman.dronacharyagroupofinstitutions.R;
import com.omveer.raman.dronacharyagroupofinstitutions.databinding.FacultyRecyclerViewBinding;

import java.util.ArrayList;

public class FacultyAdapter extends RecyclerView.Adapter<FacultyAdapter.FacultyViewHolder>{

    Context context;
    ArrayList<FacultyData> list;

    public FacultyAdapter(Context context, ArrayList<FacultyData> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public FacultyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.faculty_recycler_view, parent, false);
        return new FacultyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FacultyViewHolder holder, int position) {
        FacultyData data = list.get(position);
        Glide.with(context).load(data.getImage()).placeholder(R.drawable.user).into(holder.binding.facultyImage);
        holder.binding.facultyName.setText(data.getName());
        holder.binding.post.setText(data.getPost());
        holder.binding.emailId.setText(data.getEmail());
        holder.binding.degree.setText(data.getDegree());
        holder.binding.specialization.setText(data.getSpecialization());
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class FacultyViewHolder extends RecyclerView.ViewHolder{
        FacultyRecyclerViewBinding binding;
        public FacultyViewHolder(@NonNull View itemView) {
            super(itemView);
            binding = FacultyRecyclerViewBinding.bind(itemView);
        }
    }
}
