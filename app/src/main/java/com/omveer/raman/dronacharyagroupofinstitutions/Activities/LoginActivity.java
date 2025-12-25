package com.omveer.raman.dronacharyagroupofinstitutions.Activities;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.omveer.raman.dronacharyagroupofinstitutions.DataClasses.StudentData;
import com.omveer.raman.dronacharyagroupofinstitutions.Fragments.HomeFragment;
import com.omveer.raman.dronacharyagroupofinstitutions.R;
import com.omveer.raman.dronacharyagroupofinstitutions.databinding.ActivityLoginBinding;

public class LoginActivity extends AppCompatActivity {
    ActivityLoginBinding binding;
    ProgressDialog progressDialog;
    FirebaseAuth auth;
    FirebaseDatabase database;
    SharedPreferences sharedPreferences;



    SharedPreferences.Editor editor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        auth = FirebaseAuth.getInstance();
        database = FirebaseDatabase.getInstance();
        progressDialog= new ProgressDialog(this);
        progressDialog.setTitle("Login");
        progressDialog.setMessage("Login to your Account");
        progressDialog.setCancelable(false);

        if(auth.getCurrentUser()!=null){
            startActivity(new Intent(this, MainActivity.class));
            finishAffinity();
        }


        binding.Continue.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String email = binding.email.getText().toString();
                String password = binding.password.getText().toString();
                if(email.isEmpty()) {
                    binding.email.setError("Enter your College Email");
                }
                else if(password.isEmpty()) {
                    binding.password.setError("Enter your Password");
                }
                else {
                    progressDialog.show();
                    auth.signInWithEmailAndPassword(email, password)
                            .addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                                @Override
                                public void onComplete(@NonNull Task<AuthResult> task) {
                                    progressDialog.dismiss();
                                    if (task.isSuccessful()) {
                                        progressDialog.dismiss();
                                        Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                                        sharedPreferences = getSharedPreferences("MyPrefs", Context.MODE_PRIVATE);
                                        editor = sharedPreferences.edit();
                                        editor.putString("EMAIL", email);
                                        editor.apply();
                                        startActivity(intent);
                                        finishAffinity();
                                    } else {
                                        progressDialog.dismiss();
                                        Toast.makeText(LoginActivity.this, task.getException().getMessage(), Toast.LENGTH_SHORT).show();
                                    }
                                }
                            });
                }}
        });
    }
}