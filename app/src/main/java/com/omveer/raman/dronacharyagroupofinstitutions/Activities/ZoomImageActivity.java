package com.omveer.raman.dronacharyagroupofinstitutions.Activities;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;

import com.bumptech.glide.Glide;
import com.omveer.raman.dronacharyagroupofinstitutions.R;
import com.omveer.raman.dronacharyagroupofinstitutions.databinding.ActivityZoomImageBinding;

import java.util.Objects;

public class ZoomImageActivity extends AppCompatActivity {
    ActivityZoomImageBinding binding;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityZoomImageBinding.inflate(getLayoutInflater());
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

        String imageUrl = getIntent().getStringExtra("image");
        Glide.with(this).load(imageUrl).into(binding.imageView);
    }
}