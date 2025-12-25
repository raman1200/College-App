package com.omveer.raman.dronacharyagroupofinstitutions.Fragments;

import android.os.Bundle;

import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;

import androidx.recyclerview.widget.LinearLayoutManager;

import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;

import com.omveer.raman.dronacharyagroupofinstitutions.Adapters.GalleryAdapter;
import com.omveer.raman.dronacharyagroupofinstitutions.DataClasses.GalleryData;
import com.omveer.raman.dronacharyagroupofinstitutions.databinding.FragmentGalleryBinding;

import java.util.ArrayList;


public class GalleryFragment extends Fragment {
    FragmentGalleryBinding binding;

    ArrayList<GalleryData> list;
//    ArrayList<String> image;
    ArrayList<String> image1;
    ArrayList<String> image2;
    ArrayList<String> image3;
    ArrayList<String> image4;




    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentGalleryBinding.inflate(getLayoutInflater(), container, false);
        list = new ArrayList<>();
//        image = new ArrayList<>();
        image1= new ArrayList<>();
        image2= new ArrayList<>();
        image3= new ArrayList<>();
        image4= new ArrayList<>();


//
//        image.add("https://gnindia.dronacharya.info/images/Gallery/Events/25.jpg");
//        image.add("https://gnindia.dronacharya.info/images/Gallery/Events/24.jpg");
//        image.add("https://gnindia.dronacharya.info/images/Gallery/Events/26.jpg");
//        image.add("https://gnindia.dronacharya.info/images/Gallery/Events/27.jpg");
//        image.add("https://gnindia.dronacharya.info/images/Gallery/Events/28.jpg");
//        image.add("https://gnindia.dronacharya.info/images/Gallery/Events/29.jpg");
//        image.add("https://gnindia.dronacharya.info/images/Gallery/Events/30.jpg");

        image1.add("https://gnindia.dronacharya.info/images/Gallery/Events/7.jpg");
        image1.add("https://gnindia.dronacharya.info/images/Gallery/Events/8.jpg");
        image1.add("https://gnindia.dronacharya.info/images/Gallery/Events/9.jpg");

        image2.add("https://gnindia.dronacharya.info/images/Gallery/Events/DSC_3552-07102022.jpg");
        image2.add("https://gnindia.dronacharya.info/images/Gallery/Events/DSC_3552-07102022.jpg");
        image2.add("https://gnindia.dronacharya.info/images/Gallery/Events/DSC_3663-07102022.jpg");
        image2.add("https://gnindia.dronacharya.info/images/Gallery/Events/DSC_3667-07102022.jpg");

        image3.add("https://gnindia.dronacharya.info/images/Gallery/Events/4.jpg");
        image3.add("https://gnindia.dronacharya.info/images/Gallery/Events/5.jpg");
        image3.add("https://gnindia.dronacharya.info/images/Gallery/Events/6.jpg");


        image4.add("https://gnindia.dronacharya.info/images/Gallery/Events/1.jpg");
        image4.add("https://gnindia.dronacharya.info/images/Gallery/Events/2.jpg");
        image4.add("https://gnindia.dronacharya.info/images/Gallery/Events/prentation-07102022.jpg");



        list.add(new GalleryData("ICOTET 2020", image4));
        list.add(new GalleryData("National Yoga Day", image1));
        list.add(new GalleryData("Sport Fest", image2));
        list.add(new GalleryData("International Women's Day", image3));
        GalleryAdapter adapter = new GalleryAdapter(this.requireContext(), list);
        binding.galleryRecyclerView.setLayoutManager(new LinearLayoutManager(this.requireContext()));
        binding.galleryRecyclerView.setAdapter(adapter);


        return binding.getRoot();
    }
}