package com.omveer.raman.dronacharyagroupofinstitutions.Fragments;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.os.Build;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.omveer.raman.dronacharyagroupofinstitutions.Activities.FacultyActivity;
import com.omveer.raman.dronacharyagroupofinstitutions.Adapters.AnnouncementAdapter;
import com.omveer.raman.dronacharyagroupofinstitutions.Adapters.FacultyAdapter;
import com.omveer.raman.dronacharyagroupofinstitutions.DataClasses.AnnouncementData;
import com.omveer.raman.dronacharyagroupofinstitutions.databinding.FragmentAnnouncementBinding;

import java.util.ArrayList;

public class AnnouncementFragment extends Fragment {
    FragmentAnnouncementBinding binding;
    ArrayList<AnnouncementData> list;
    AnnouncementAdapter adapter;


    LinearLayoutManager linearLayoutManager;
    FirebaseDatabase database;





    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentAnnouncementBinding.inflate(getLayoutInflater(), container, false);
        list = new ArrayList<>();
        database = FirebaseDatabase.getInstance();

        linearLayoutManager = new LinearLayoutManager(this.requireActivity());
        linearLayoutManager.setReverseLayout(true);
        linearLayoutManager.setStackFromEnd(true);
        binding.announcementRecyclerView.setLayoutManager(linearLayoutManager);
        binding.announcementRecyclerView.setHasFixedSize(true);
        binding.progressBar.setVisibility(View.VISIBLE);
        getNotice();


        return binding.getRoot();
    }
    private void getNotice(){
        database.getReference().child("Notice").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                list = new ArrayList<>();
                for(DataSnapshot snapshot1: snapshot.getChildren()){
                    AnnouncementData data = snapshot1.getValue(AnnouncementData.class);
                    list.add(data);
                }
                if(list.isEmpty()){
                    binding.progressBar.setVisibility(View.GONE);
                    binding.announcementRecyclerView.setVisibility(View.GONE);
                    binding.noDataFound.setVisibility(View.VISIBLE);

                }
                else {
                    adapter = new AnnouncementAdapter(getActivity(), list);
                    adapter.notifyDataSetChanged();
                    binding.noDataFound.setVisibility(View.GONE);
                    binding.progressBar.setVisibility(View.GONE);
                    binding.announcementRecyclerView.setVisibility(View.VISIBLE);
                    binding.announcementRecyclerView.setAdapter(adapter);
                }
            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(getActivity(), error.getMessage(), Toast.LENGTH_SHORT).show();
                binding.progressBar.setVisibility(View.GONE);
            }
        });
    }


}