package com.omveer.raman.dronacharyagroupofinstitutions.Fragments;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.provider.ContactsContract;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.omveer.raman.dronacharyagroupofinstitutions.Activities.MainActivity;
import com.omveer.raman.dronacharyagroupofinstitutions.Adapters.AnnouncementAdapter;
import com.omveer.raman.dronacharyagroupofinstitutions.Adapters.UpcomingEventsAdapter;
import com.omveer.raman.dronacharyagroupofinstitutions.DataClasses.AnnouncementData;
import com.omveer.raman.dronacharyagroupofinstitutions.R;
import com.omveer.raman.dronacharyagroupofinstitutions.databinding.FragmentAnnouncementBinding;
import com.omveer.raman.dronacharyagroupofinstitutions.databinding.FragmentUpcomingEventsBinding;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

public class UpcomingEventsFragment extends Fragment {
    FragmentUpcomingEventsBinding binding;
    ArrayList<AnnouncementData> list;
    UpcomingEventsAdapter adapter;
    LinearLayoutManager linearLayoutManager;
    FirebaseDatabase database;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        binding = FragmentUpcomingEventsBinding.inflate(getLayoutInflater(), container, false);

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
        database.getReference().child("Upcoming Events").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                list = new ArrayList<>();
                for(DataSnapshot snapshot1: snapshot.getChildren()){
                    AnnouncementData data = snapshot1.getValue(AnnouncementData.class);
                    data.getLastDate();

                    list.add(data);
                }
                if(list.isEmpty()){
                    binding.progressBar.setVisibility(View.GONE);
                    binding.announcementRecyclerView.setVisibility(View.GONE);
                    binding.noDataFound.setVisibility(View.VISIBLE);

                }
                else {
                    adapter = new UpcomingEventsAdapter(getActivity(), list);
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