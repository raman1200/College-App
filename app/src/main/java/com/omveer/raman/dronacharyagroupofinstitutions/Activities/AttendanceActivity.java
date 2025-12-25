package com.omveer.raman.dronacharyagroupofinstitutions.Activities;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Toast;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.omveer.raman.dronacharyagroupofinstitutions.Adapters.AttendanceAdapter;
import com.omveer.raman.dronacharyagroupofinstitutions.DataClasses.ATT;
import com.omveer.raman.dronacharyagroupofinstitutions.DataClasses.AttendData;
import com.omveer.raman.dronacharyagroupofinstitutions.DataClasses.AttendanceData;
import com.omveer.raman.dronacharyagroupofinstitutions.R;
import com.omveer.raman.dronacharyagroupofinstitutions.databinding.ActivityAttendanceBinding;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Objects;

public class AttendanceActivity extends AppCompatActivity {
    ActivityAttendanceBinding binding;
    FirebaseAuth auth;
    FirebaseDatabase database;
    String year;
    String section;
    ArrayList<AttendData> list;
    HashMap<String, ArrayList<ATT> >map;
    SharedPreferences sharedPreferences;
    String sub1 = "";
    String sub2 = "";
    String sub3 = "";
    String sub4 = "";
    String rollNo;
    ArrayList<String> subjectList;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAttendanceBinding.inflate(getLayoutInflater());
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

        initial();

        getData();


        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                setMap();

            }
        },5000);


    }

    private void setAdapter() {
        binding.progressBar.setVisibility(View.GONE);
        AttendanceAdapter adapter = new AttendanceAdapter(this, list, map, subjectList);
        binding.recyclerView.setLayoutManager(new LinearLayoutManager(this));
        binding.recyclerView.setAdapter(adapter);
//        int present = adapter.getPresent();
//        int absent = adapter.getAbsent();
//        new Handler().postDelayed(new Runnable() {
//            @Override
//            public void run() {
//                binding.present.setText("Total Present \n"+present);
//                binding.absent.setText("Total Present \n"+absent);
//                binding.total.setText("Total Attendance \n"+(present+absent));
//            }
//        },3000);



        if(map.isEmpty()){
            binding.noDraft.setVisibility(View.VISIBLE);
        }

    }

    private void setMap() {
        map = new HashMap<>();
        for(AttendData data: list){
            if (map.containsKey(data.getDate()))
            {
                ArrayList<ATT> att= map.get(data.getDate());
                ATT attt = new ATT(data.getSub(), data.getIsPresent());
                att.add(attt);
                map.put(data.getDate(), att);
            }
            else
            {
                ArrayList<ATT> a = new ArrayList<>();
                a.add(new ATT(data.getSub(), data.getIsPresent()));

                map.put(data.getDate(), a);
            }


        }

        setAdapter();



    }


    private void setFirstSub() {
        binding.sub1.setText("Maths-1");
        binding.sub2.setText("Physics");
        binding.sub3.setText("Chemistry");
        binding.sub4.setText("PPS");
    }
    private void setSecondSub() {
        binding.sub1.setText("DE");
        binding.sub2.setText( "TAFL");
        binding.sub3.setText("Maths-4");
        binding.sub4.setText("DSTL");
    }
    private void setThirdSub() {
        binding.sub1.setText("DBMS");
        binding.sub2.setText("Compiler Design");
        binding.sub3.setText("DAA");
        binding.sub4.setText("Web Designing");

    }
    private void setForthSub() {
        binding.sub1.setText("Artificial Intelligence");
        binding.sub2.setText("Cloud Computing");
        binding.sub3.setText("Quantum Computing");
        binding.sub4.setText("Internet Of Things");
    }

    private void initial() {
        sharedPreferences = getSharedPreferences("MyPrefs", Context.MODE_PRIVATE);
        year = sharedPreferences.getString("YEAR", "");
        section = sharedPreferences.getString("SECTION", "");
        rollNo = sharedPreferences.getString("ROLLNO", "");


        auth = FirebaseAuth.getInstance();
        database = FirebaseDatabase.getInstance();


        setInitialData();
    }

    private void setInitialData() {
        switch (year) {
            case "1st Year":
                setFirstSub();
                break;
            case "2nd Year":
                setSecondSub();
                break;
            case "3rd Year":
                setThirdSub();
                break;
            case "4th Year":
                setForthSub();
                break;

        }
    }

    private void getData() {
        binding.progressBar.setVisibility(View.VISIBLE);
        list = new ArrayList<>();
        subjectList = new ArrayList<>();
        sub1 = binding.sub1.getText().toString();
        sub2 = binding.sub2.getText().toString();
        sub3 = binding.sub3.getText().toString();
        sub4 = binding.sub4.getText().toString();

        subjectList.add(sub1);
        subjectList.add(sub2);
        subjectList.add(sub3);
        subjectList.add(sub4);







        new Thread(new Runnable() {
            @Override
            public void run() {

            database.getReference().child("Attendance").child(year).child(section).addValueEventListener(new ValueEventListener() {
                @Override
                public void onDataChange(@NonNull DataSnapshot snapshot) {

                    for(DataSnapshot snap : snapshot.getChildren()){

                        for(DataSnapshot sn : snap.getChildren()){
                            String date = snap.getKey();
                            AttendanceData data = sn.getValue(AttendanceData.class);
                            if(data!= null){
                                if(data.getRollNo().equals(rollNo)){
                                    list.add(new AttendData(date, sub1, data.getPresent()));
                                }
                            }
                        }
                }
                }
                @Override
                public void onCancelled(@NonNull DatabaseError error) {
                    Toast.makeText(AttendanceActivity.this, error.getMessage(), Toast.LENGTH_SHORT).show();

                }
            });

            }
        }).start();

        new Thread(new Runnable() {
            @Override
            public void run() {
            database.getReference().child("Attendance").child(year).child(section).child(sub2).addValueEventListener(new ValueEventListener() {
                @Override
                public void onDataChange(@NonNull DataSnapshot snapshot) {

                    for(DataSnapshot snap : snapshot.getChildren()){
                        String date = snap.getKey();
                        for(DataSnapshot sn : snap.getChildren()){
                            AttendanceData data = sn.getValue(AttendanceData.class);
                            if(data!= null){
                                if(data.getRollNo().equals(rollNo)){
                                    list.add(new AttendData(date, sub2, data.getPresent()));
                                }
                            }
                        }
                }
                }
                @Override
                public void onCancelled(@NonNull DatabaseError error) {

                }
            });
            }
        }).start();

        new Thread(new Runnable() {
            @Override
            public void run() {
            database.getReference().child("Attendance").child(year).child(section).child(sub3).addValueEventListener(new ValueEventListener() {
                @Override
                public void onDataChange(@NonNull DataSnapshot snapshot) {

                    for(DataSnapshot snap : snapshot.getChildren()){
                        String date = snap.getKey();
                        for(DataSnapshot sn : snap.getChildren()){
                            AttendanceData data = sn.getValue(AttendanceData.class);
                            if(data!= null){
                                if(data.getRollNo().equals(rollNo)){
                                    list.add(new AttendData(date, sub3, data.getPresent()));
                                }
                            }
                        }
                }
                }
                @Override
                public void onCancelled(@NonNull DatabaseError error) {

                }
            });
            }
        }).start();


        new Thread(new Runnable() {
            @Override
            public void run() {
                database.getReference().child("Attendance").child(year).child(section).child(sub4).addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {

                        for(DataSnapshot snap : snapshot.getChildren()){
                            String date = snap.getKey();
                            for(DataSnapshot sn : snap.getChildren()){
                                AttendanceData data = sn.getValue(AttendanceData.class);
                                if(data!= null){
                                    if(data.getRollNo().equals(rollNo)){
                                        list.add(new AttendData(date, sub4, data.getPresent()));
                                    }
                                }
                            }
                        }
                    }
                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {

                    }
                });
            }
        }).start();

    }

}