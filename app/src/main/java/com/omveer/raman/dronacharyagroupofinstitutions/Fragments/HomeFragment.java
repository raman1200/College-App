package com.omveer.raman.dronacharyagroupofinstitutions.Fragments;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.GravityCompat;
import androidx.fragment.app.Fragment;

import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.navigation.NavigationView;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.omveer.raman.dronacharyagroupofinstitutions.Activities.AttendanceActivity;
import com.omveer.raman.dronacharyagroupofinstitutions.Activities.DevelopersActivity;
import com.omveer.raman.dronacharyagroupofinstitutions.Activities.LoginActivity;
import com.omveer.raman.dronacharyagroupofinstitutions.Activities.MainActivity;
import com.omveer.raman.dronacharyagroupofinstitutions.Activities.VirtualTourActivity;
import com.omveer.raman.dronacharyagroupofinstitutions.DataClasses.StudentData;
import com.omveer.raman.dronacharyagroupofinstitutions.R;
import com.omveer.raman.dronacharyagroupofinstitutions.databinding.FragmentHomeBinding;

import org.imaginativeworld.whynotimagecarousel.model.CarouselItem;

import java.util.ArrayList;
import java.util.Objects;

import kotlinx.coroutines.internal.AtomicOp;

public class HomeFragment extends Fragment {

    FragmentHomeBinding binding;
    ArrayList<CarouselItem> sliderList;
    FirebaseAuth auth;
    FirebaseDatabase database;
    StudentData data;
    SharedPreferences sharedPreferences;
    SharedPreferences.Editor editor;
    String EMAIL;
    String rollNo;

    private void slider(){
        sliderList = new ArrayList<>();
        sliderList.add(new CarouselItem(R.drawable.dgi111));
        sliderList.add(new CarouselItem(R.drawable.dgi6));
        sliderList.add(new CarouselItem(R.drawable.dgi12));
        sliderList.add(new CarouselItem(R.drawable.dgi9));
        sliderList.add(new CarouselItem(R.drawable.dgi5));
        binding.slider.addData(sliderList);

    }


    private void drawerOpen(){
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(requireActivity(), binding.drawerLayout, binding.actionbar, R.string.Open_Drawer, R.string.Close_Drawer);
        toggle.getDrawerArrowDrawable().setColor(getResources().getColor(R.color.black));

        binding.drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        toggle.setToolbarNavigationClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (binding.drawerLayout.isDrawerVisible(GravityCompat.START)) {
                    binding.drawerLayout.closeDrawer(GravityCompat.START);
                } else {
                    binding.drawerLayout.openDrawer(GravityCompat.START);
                }
            }
        });
    }

    private void setStudentData(){


        String NAME = sharedPreferences.getString("NAME", "");

        binding.displayName.setText("Hi, "+ NAME);
        View headerView = binding.navigationView.getHeaderView(0);
        TextView name =headerView.findViewById(R.id.student_name);
        TextView email =headerView.findViewById(R.id.student_email);
        name.setText(NAME);
        email.setText(EMAIL.toString());

    }

    private void getdata() {

        new Thread(new Runnable() {
            @Override
            public void run() {
                database.getReference().child("Student").addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        for(DataSnapshot snap : snapshot.getChildren()){
                            String year = snap.getKey();
                            for(DataSnapshot sn : snap.getChildren()){
                                String section = sn.getKey();
                                for (DataSnapshot s : sn.getChildren()){
                                    String key = s.getKey();
                                    assert key != null;
                                    if(key.equals(rollNo)){
                                        data = s.getValue(StudentData.class);
                                        editor = sharedPreferences.edit();
                                        editor.putString("NAME", data.getName());
                                        editor.putString("YEAR", year);
                                        editor.putString("SECTION", section);
                                        editor.putString("ROLLNO", data.getCollegeRollNo());
                                        editor.apply();
                                        setStudentData();
                                        break;

                                    }
                                }

                            }
                        }
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                        getActivity().runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                Toast.makeText(getActivity(), error.getMessage(), Toast.LENGTH_SHORT).show();
                            }
                        });

                    }
                });
            }
        }).start();

    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentHomeBinding.inflate(getLayoutInflater(), container, false);


        sharedPreferences = getContext().getSharedPreferences("MyPrefs", Context.MODE_PRIVATE);
        EMAIL = sharedPreferences.getString("EMAIL", "");
        rollNo = EMAIL.substring(EMAIL.indexOf(".")+1, EMAIL.indexOf(".")+6);

        setStudentData();
        auth = FirebaseAuth.getInstance();
        database = FirebaseDatabase.getInstance();
        data = new StudentData();
        slider();
        drawerOpen();
        getdata();




        binding.navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                switch (item.getItemId()){
                    case R.id.nav_attendance:
                        startActivity(new Intent(getContext(), AttendanceActivity.class));
                        break;
                    case R.id.nav_settings:
                        Toast.makeText(requireActivity(), "Setting Clicked", Toast.LENGTH_SHORT).show();
                        break;
                    case R.id.nav_developer:
                        startActivity(new Intent(getActivity(), DevelopersActivity.class));
                        break;
                    case R.id.nav_logout:
                        auth.signOut();
                        startActivity(new Intent(getActivity(), LoginActivity.class));
                        getActivity().finishAffinity();
                        Toast.makeText(requireActivity(), "Logout Successfully", Toast.LENGTH_SHORT).show();
                        break;
                }
                binding.drawerLayout.closeDrawer(GravityCompat.START);
                return true;
            }
        });


        binding.campusReach.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String url = "https://www.google.com/maps/place/Dronacharya+Group+of+Institutions/@28.476137,77.4787361,17z/data=!3m1!4b1!4m6!3m5!1s0x390cea052e4af691:0x16e3e3e82a7dbd8a!8m2!3d28.476137!4d77.4787361!16s%2Fg%2F11c74yqgmm";
                Intent intent = new Intent(android.content.Intent.ACTION_VIEW, Uri.parse(url));
                startActivity(intent);
            }
        });
        binding.officeReach.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String url = "https://www.google.com/maps/place/Dronacharya+Corporate+Office/@28.4816246,77.0158848,17z/data=!3m1!4b1!4m5!3m4!1s0x390d19d9624f6581:0x41f403edaa80aa5b!8m2!3d28.4816246!4d77.0158848";
                Intent intent = new Intent(android.content.Intent.ACTION_VIEW, Uri.parse(url));
                startActivity(intent);
            }
        });
        binding.campusEmail.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("QueryPermissionsNeeded")
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Intent.ACTION_SEND);
                intent.putExtra(Intent.EXTRA_EMAIL, new String[]{"registrar@gnindia.dronacharya.info"});
                intent.setType("message/rfc822");
                if (intent.resolveActivity(requireActivity().getPackageManager()) != null) {
                    startActivity(intent);
                }
            }
        });
        binding.officeEmail.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("QueryPermissionsNeeded")
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Intent.ACTION_SEND);
                intent.putExtra(Intent.EXTRA_EMAIL, new String[]{"info@dronacharya.info"});
                intent.setType("message/rfc822");
                if (intent.resolveActivity(requireActivity().getPackageManager()) != null) {
                    startActivity(intent);
                }
            }
        });
        binding.virtual.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getContext(), VirtualTourActivity.class);
                startActivity(intent);
            }
        });


        return binding.getRoot();
    }
}