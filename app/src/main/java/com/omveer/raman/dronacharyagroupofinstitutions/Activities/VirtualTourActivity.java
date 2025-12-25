package com.omveer.raman.dronacharyagroupofinstitutions.Activities;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import com.omveer.raman.dronacharyagroupofinstitutions.R;
import com.omveer.raman.dronacharyagroupofinstitutions.databinding.ActivityVirtualTourBinding;

import java.util.Objects;

public class VirtualTourActivity extends AppCompatActivity {

    ActivityVirtualTourBinding binding;
    WebViewClient webViewClient = new WebViewClient();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityVirtualTourBinding.inflate(getLayoutInflater());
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
        binding.webView.getSettings().setJavaScriptEnabled(true);
        binding.webView.setWebViewClient(webViewClient);
        binding.webView.loadUrl("https://gnindia.dronacharya.info/vtour_DGI/index.html");
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        finish();
    }
    @Override
    protected void onPause() {
        super.onPause();
        binding.webView.reload();
        Intent i = new Intent(getApplicationContext(), MainActivity.class);
        i.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK);
        i.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        startActivity(i);
    }

}