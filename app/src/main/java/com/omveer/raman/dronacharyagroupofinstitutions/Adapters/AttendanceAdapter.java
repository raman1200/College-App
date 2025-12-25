package com.omveer.raman.dronacharyagroupofinstitutions.Adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.omveer.raman.dronacharyagroupofinstitutions.DataClasses.ATT;
import com.omveer.raman.dronacharyagroupofinstitutions.DataClasses.AttendData;
import com.omveer.raman.dronacharyagroupofinstitutions.R;
import com.omveer.raman.dronacharyagroupofinstitutions.databinding.AttendRecyclerViewBinding;

import java.util.ArrayList;
import java.util.Map;

public class AttendanceAdapter extends RecyclerView.Adapter<AttendanceAdapter.AttendViewHolder> {

    Context context;
    ArrayList<AttendData> list;
    Map<String, ArrayList<ATT>> map;
    ArrayList<String> subject;
    int absent = 0;
    int present = 0;

    public AttendanceAdapter(Context context, ArrayList<AttendData> list, Map<String, ArrayList<ATT>> map, ArrayList<String> subjectList) {
        this.context = context;
        this.list = list;
        this.map = map;
        this.subject = subjectList;
    }

    @NonNull
    @Override
    public AttendViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.attend_recycler_view, parent, false);
        return new AttendViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AttendViewHolder holder, int position) {
        AttendData data = list.get(position);
        ArrayList<ATT> att = map.get(data.getDate());
        holder.binding.dat.setText(data.getDate());
        for(ATT a: att){
            if(a.getSub().equals(subject.get(0))){
                if(a.getPresent().trim().equals("true")){
                    present++;
                    holder.binding.sub1.setText("Present");
                }
                else{
                    absent++;
                    holder.binding.sub1.setText("Absent");
                }
                break;
            }
            else{
                holder.binding.sub1.setText("--");
            }
        }
        for(ATT a: att){
            if(a.getSub().equals(subject.get(3))){
                if(a.getPresent().trim().equals("true")){
                    present++;
                    holder.binding.sub4.setText("Present");
                }
                else{
                    absent++;
                    holder.binding.sub4.setText("Absent");
                }
                break;
            }
            else{
                holder.binding.sub4.setText("--");
            }
        }
        for(ATT a: att){
            if(a.getSub().equals(subject.get(1))){
                if(a.getPresent().trim().equals("true")){
                    present++;
                    holder.binding.sub2.setText("Present");
                }
                else{
                    absent++;
                    holder.binding.sub2.setText("Absent");
                }
                break;
            }
            else{
                holder.binding.sub2.setText("--");
            }
        }
        for(ATT a: att){
            if(a.getSub().equals(subject.get(2))){
                if(a.getPresent().trim().equals("true")){
                    present++;
                    holder.binding.sub3.setText("Present");
                }
                else{
                    absent++;
                    holder.binding.sub3.setText("Absent");
                }
                break;
            }
            else{
                holder.binding.sub3.setText("--");
            }
        }




    }

    @Override
    public int getItemCount() {
        return
                map.size();
    }

    public static class AttendViewHolder extends RecyclerView.ViewHolder{

        AttendRecyclerViewBinding binding;

        public AttendViewHolder(@NonNull View itemView) {
            super(itemView);
            binding = AttendRecyclerViewBinding.bind(itemView);
        }
    }
    public int getPresent() {
        return present;
    }
    public int getAbsent() {
        return absent;
    }

}
