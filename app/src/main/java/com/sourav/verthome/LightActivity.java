package com.sourav.verthome;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsetsController;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;

import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.MobileAds;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class LightActivity extends AppCompatActivity {
    ImageView aboutback3;
    private DatabaseReference database;
    private TextView lightstatus;
    TextView hostIdview;
    private AdView adView;
    private  SwitchCompat lightSwitch1;
    private SwitchCompat lightSwitch2;


    private TextView Lighton;
    private int lightOnCount = 0;
    @SuppressLint("SetTextI18n")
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

        setContentView(R.layout.activity_light);
        MobileAds.initialize(this, initializationStatus -> loadBanner());
        hostIdview=findViewById(R.id.hostIdview);
        aboutback3=findViewById(R.id.aboutback3);
        Intent intent2 = getIntent();
        String host_id=intent2.getStringExtra("host_id1");
        hostIdview.setText("Host_ID:"+host_id);

        if (host_id == null) {
            Toast.makeText(this, "Error: Host ID is missing!", Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        database = FirebaseDatabase.getInstance("https://verthome-f7b0d-default-rtdb.firebaseio.com")
                .getReference("devices").child(host_id).child("relays");

         lightSwitch1 = findViewById(R.id.lightSwitch1);
         lightSwitch2 = findViewById(R.id.lightSwitch2);
        SwitchCompat lightSwitch3 = findViewById(R.id.lightSwitch3);
        SwitchCompat lightSwitch4 = findViewById(R.id.lightSwitch4);
        Lighton= findViewById(R.id.Lighton);
        lightSwitch1.setOnCheckedChangeListener((buttonView, isChecked) -> updateLightCount(isChecked));
        lightSwitch2.setOnCheckedChangeListener((buttonView, isChecked) -> updateLightCount(isChecked));
        lightSwitch3.setOnCheckedChangeListener((buttonView, isChecked) -> updateLightCount(isChecked));
        lightSwitch4.setOnCheckedChangeListener((buttonView, isChecked) -> updateLightCount(isChecked));
        setupSwitch(lightSwitch1, "relay1");
        setupSwitch(lightSwitch2, "relay2");
        fetchRelayState();

        aboutback3.setOnClickListener(v -> finish());

    }
    private void setupSwitch(SwitchCompat lightSwitch, String relayKey) {
        lightSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            database.child(relayKey).setValue(isChecked);
            updateLightCount(isChecked);
        });
    }
    private void fetchRelayState() {
        database.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()) {
                    Boolean relay1State = snapshot.child("relay1").getValue(Boolean.class);
                    Boolean relay2State = snapshot.child("relay2").getValue(Boolean.class);
                    if (relay1State != null) {
                        lightSwitch1.setChecked(relay1State);
                    }
                    if (relay2State != null) {
                        lightSwitch2.setChecked(relay2State);
                    }
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Log.e("LightActivity", "Failed to read relay state", error.toException());
            }
        });
    }
    @SuppressLint("SetTextI18n")
    private void updateLightCount(boolean isChecked) {
        if (isChecked) {
            lightOnCount++;
        } else {
            lightOnCount--;
        }
        Lighton.setText("Light On:" + lightOnCount);
    }
    private void loadBanner() {
        if (adView == null) {
            adView = new AdView(this);
            adView.setAdSize(AdSize.BANNER);
            String AD_UNIT_ID_BANNER = "ca-app-pub-9627213745473270/8602186731";
            adView.setAdUnitId(AD_UNIT_ID_BANNER); // Set only once
            ((ViewGroup) findViewById(R.id.adView)).addView(adView);
        }
        AdRequest adRequest = new AdRequest.Builder().build();
        adView.loadAd(adRequest);
    }
}