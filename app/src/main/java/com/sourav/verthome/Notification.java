package com.sourav.verthome;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.WindowInsetsController;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.MobileAds;

public class Notification extends AppCompatActivity {
    ImageView notificationback;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            getWindow().setDecorFitsSystemWindows(false);
            WindowInsetsController insetsController = getWindow().getInsetsController();
            if (insetsController != null) {
                insetsController.setSystemBarsAppearance(
                        WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS,
                        WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS
                );
            }
        } else {
            getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        }

        setContentView(R.layout.activity_notification);



        new Thread(()-> MobileAds.initialize(this, initializationStatus -> {})).start();


        notificationback=findViewById(R.id.notificationback);
        notificationback.setOnClickListener( v->{
            Intent intent = new Intent(Notification.this, ProfileActivity.class);
            startActivity(intent);

        });loadBanner();
    }
    private void loadBanner(){
        AdView adView = new AdView(this);
        adView.setAdSize(AdSize.BANNER);
        String TEST_ADD_BANNER = "ca-app-pub-3940256099942544/9214589741";
        adView.setAdUnitId(TEST_ADD_BANNER);
        adView.loadAd(new AdRequest.Builder().build());
        AdView adContainer = findViewById(R.id.bannerAdView);
        adContainer.removeAllViews();
        adContainer.addView(adView);
        AdRequest adRequest = new AdRequest.Builder().build();
        adView.loadAd(adRequest);
    }
}