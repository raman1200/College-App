package com.omveer.raman.dronacharyagroupofinstitutions.Adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.omveer.raman.dronacharyagroupofinstitutions.Activities.FacultyActivity;
import com.omveer.raman.dronacharyagroupofinstitutions.DataClasses.DepartmentData;
import com.omveer.raman.dronacharyagroupofinstitutions.DataClasses.FacultyData;
import com.omveer.raman.dronacharyagroupofinstitutions.R;
import com.omveer.raman.dronacharyagroupofinstitutions.databinding.DepartmentBinding;
import java.util.ArrayList;
import java.util.List;

public class DepartmentAdapter extends RecyclerView.Adapter<DepartmentAdapter.viewHolder> {

    Context context;
    ArrayList<DepartmentData> list;

    public DepartmentAdapter(Context context, ArrayList<DepartmentData> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public viewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.department, parent,false);
        return new viewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull viewHolder holder, int position) {
        DepartmentData data = list.get(position);
        String department = data.getItemText();
        holder.binding.branchTv.setText(department);
        boolean isExpandable = data.isExpandable();
        holder.binding.expandableLayout.setVisibility(isExpandable ? View.VISIBLE : View.GONE);
        if(isExpandable){
            holder.binding.arrow.setImageResource(R.drawable.arrow_up);
        }
        else {
            holder.binding.arrow.setImageResource(R.drawable.arrow_down);
        }
        holder.binding.faculty.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(context, FacultyActivity.class);
                intent.putExtra("department", department);
                context.startActivity(intent);
            }
        });
        holder.binding.branchLl.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                data.setExpandable(!data.isExpandable());
                notifyItemChanged(holder.getAdapterPosition());
            }
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class viewHolder extends RecyclerView.ViewHolder{
        DepartmentBinding binding;
        public viewHolder(@NonNull View itemView) {
            super(itemView);
            binding = DepartmentBinding.bind(itemView);
        }
    }
}
