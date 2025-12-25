package com.omveer.raman.dronacharyagroupofinstitutions.Activities;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.omveer.raman.dronacharyagroupofinstitutions.Adapters.FacultyAdapter;
import com.omveer.raman.dronacharyagroupofinstitutions.DataClasses.FacultyData;
import com.omveer.raman.dronacharyagroupofinstitutions.R;
import com.omveer.raman.dronacharyagroupofinstitutions.databinding.ActivityFacultyBinding;

import java.util.ArrayList;
import java.util.Objects;

public class FacultyActivity extends AppCompatActivity {
    ActivityFacultyBinding binding;
    ArrayList<FacultyData> list;
    String department;
    FirebaseDatabase database;
    FacultyAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityFacultyBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);
        Objects.requireNonNull(getSupportActionBar()).setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setDisplayShowTitleEnabled(false);
        binding.toolbar.setNavigationIcon(R.drawable.back_arrow);
        binding.toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        database = FirebaseDatabase.getInstance();
        department = getIntent().getStringExtra("department");

        binding.facultyRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        binding.progressBar.setVisibility(View.VISIBLE);
        getFacultyData();
    }

    private void getFacultyData(){
        database.getReference().child("Faculty").child(department).addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                list = new ArrayList<>();
                for(DataSnapshot snapshot1: snapshot.getChildren()){
                    FacultyData data = snapshot1.getValue(FacultyData.class);
                    list.add(data);
                }
                if(list.isEmpty()){
                    binding.progressBar.setVisibility(View.GONE);
                    binding.facultyRecyclerView.setVisibility(View.GONE);
                    binding.noDataFound.setVisibility(View.VISIBLE);

                }
                else {
                    adapter = new FacultyAdapter(FacultyActivity.this, list);
                    adapter.notifyDataSetChanged();
                    binding.noDataFound.setVisibility(View.GONE);
                    binding.progressBar.setVisibility(View.GONE);
                    binding.facultyRecyclerView.setVisibility(View.VISIBLE);
                    binding.facultyRecyclerView.setAdapter(adapter);
                }
            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                binding.progressBar.setVisibility(View.GONE);
                Toast.makeText(FacultyActivity.this, error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
    }