package com.omveer.raman.dronacharyagroupofinstitutions.Activities;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import android.annotation.SuppressLint;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.os.Build;
import android.os.Bundle;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.omveer.raman.dronacharyagroupofinstitutions.DataClasses.AnnouncementData;
import com.omveer.raman.dronacharyagroupofinstitutions.Fragments.AnnouncementFragment;
import com.omveer.raman.dronacharyagroupofinstitutions.Fragments.DepartmentFragment;
import com.omveer.raman.dronacharyagroupofinstitutions.Fragments.GalleryFragment;
import com.omveer.raman.dronacharyagroupofinstitutions.Fragments.HomeFragment;
import com.omveer.raman.dronacharyagroupofinstitutions.Fragments.UpcomingEventsFragment;
import com.omveer.raman.dronacharyagroupofinstitutions.R;
import com.omveer.raman.dronacharyagroupofinstitutions.databinding.ActivityMainBinding;

import java.text.SimpleDateFormat;
import java.util.Date;

import io.ak1.OnBubbleClickListener;

public class MainActivity extends AppCompatActivity {
    ActivityMainBinding binding;
    public static final String NOTIFICATION_CHANNEL_ID = "10001";
    private final static String default_notification_channel_id = "default";

    public void createNotificationChannel(String title, String desc) {
        NotificationManager mNotificationManager = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
        NotificationCompat.Builder mBuilder = new NotificationCompat.Builder(getApplicationContext(), default_notification_channel_id);
        mBuilder.setContentTitle(title);
        mBuilder.setContentText(desc);
        mBuilder.setSmallIcon(R.drawable.logo_dgi);
        mBuilder.setAutoCancel(true);
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
            int importance = NotificationManager.IMPORTANCE_HIGH;
            NotificationChannel notificationChannel = new NotificationChannel(NOTIFICATION_CHANNEL_ID, "NOTIFICATION_CHANNEL_NAME", importance);
            mBuilder.setChannelId(NOTIFICATION_CHANNEL_ID);
            assert mNotificationManager != null;
            mNotificationManager.createNotificationChannel(notificationChannel);
        }
        assert mNotificationManager != null;
        mNotificationManager.notify((int) System.currentTimeMillis(), mBuilder.build());
    }





    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        replaceFragment(new HomeFragment());
       binding.nav.addBubbleListener(new OnBubbleClickListener() {
           @Override
           public void onBubbleClick(int i) {
               switch (i){
                   case R.id.home:
                       replaceFragment(new HomeFragment());
                        break;
                   case R.id.announcement:
                       replaceFragment(new AnnouncementFragment());
                        break;
                   case R.id.department:
                       replaceFragment(new DepartmentFragment());
                        break;
                   case R.id.event:
                       replaceFragment(new UpcomingEventsFragment());
                        break;
                   case R.id.gallery:
                       replaceFragment(new GalleryFragment());
                        break;
                   default:
                       replaceFragment(new HomeFragment());
                       break;
               }
           }
       });
    }

    private void checkForNotification() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                FirebaseDatabase.getInstance().getReference().child("Upcoming Events").addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        for(DataSnapshot snap : snapshot.getChildren()){
                            AnnouncementData data = snap.getValue(AnnouncementData.class);
                            if(data!=null){
                                if(true){
                                    createNotificationChannel("IMPORTANT", "LAST DATE to submit the form");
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

    private void replaceFragment(Fragment fragment){
        FragmentTransaction fragmentTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransaction.replace(R.id.frame_layout, fragment);
        fragmentTransaction.commit();
    }
    String getCurrentDate(){
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        return sdf.format(new Date());
    }

}