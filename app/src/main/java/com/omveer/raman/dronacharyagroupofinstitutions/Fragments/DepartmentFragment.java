package com.omveer.raman.dronacharyagroupofinstitutions.Fragments;

import android.os.Bundle;

import androidx.annotation.NonNull;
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
import com.omveer.raman.dronacharyagroupofinstitutions.Adapters.DepartmentAdapter;
import com.omveer.raman.dronacharyagroupofinstitutions.DataClasses.DepartmentData;
import com.omveer.raman.dronacharyagroupofinstitutions.DataClasses.FacultyData;
import com.omveer.raman.dronacharyagroupofinstitutions.R;
import com.omveer.raman.dronacharyagroupofinstitutions.databinding.FragmentDepartmentBinding;

import java.util.ArrayList;

public class DepartmentFragment extends Fragment {
    FragmentDepartmentBinding binding;
    ArrayList<DepartmentData> list;
    FirebaseDatabase database;
    DepartmentAdapter adapter;
    String[] department = new String[]{
            "APPLIED SCIENCE & HUMANITIES (1ST YEAR)",
            "COMPUTER SCIENCE & ENGINEERING",
            "COMPUTER SCIENCE & INFORMATION TECHNOLOGY",
            "INFORMATION TECHNOLOGY",
            "ELECTRONICS & COMMUNICATION ENGINEERING",
            "ELECTRONICS & COMPUTER ENGINEERING",
            "MECHANICAL ENGINEERING",
            "CSE (ARTIFICIAL INTELLIGENCE & MACHINE LEARNING)",
            "MASTER OF BUSINESS ADMINISTRATION (MBA)"
    };


    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        binding = FragmentDepartmentBinding.inflate(inflater, container, false);
        list = new ArrayList<>();


        for (String s : department) {
            list.add(new DepartmentData(s));
        }

        adapter = new DepartmentAdapter(getActivity(), list);
        binding.departmentRecyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        adapter.notifyDataSetChanged();
        binding.departmentRecyclerView.setAdapter(adapter);
        return binding.getRoot();
    }

}