package com.sourav.verthome;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.database.Cursor;
import android.os.Build;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsetsController;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.ActivityCompat;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.navigation.NavigationView;
import com.google.firebase.auth.FirebaseAuth;

import java.util.ArrayList;

public class   RealTime extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {

    private DrawerLayout drawerLayout;
    private CustomAdapter customAdapter;
    private DatabaseHelper vert_home1;
    private AdView adView;
    private TextView Titleadd, addressadd, hostid;
    private ArrayList<String> title, address, host_id, id;
    private  static  String TEST_AD_UNIT_ID_BANNER= "ca-app-pub-3940256099942544/9214589741";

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

        setContentView(R.layout.activity_real_time);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            ActivityCompat.requestPermissions(this, new String[]{"android.permission.POST_NOTIFICATIONS"}, 101);
        }
        loadBanner();



        FloatingActionButton fab = findViewById(R.id.fab);
        drawerLayout = findViewById(R.id.drawer_layout);
        NavigationView navigationView = findViewById(R.id.nav_view1);
        Toolbar toolbar = findViewById(R.id.toolbar);
        RecyclerView recyclerView = findViewById(R.id.recycleView);

        vert_home1 = new DatabaseHelper(RealTime.this);
        title = new ArrayList<>();
        address = new ArrayList<>();
        host_id = new ArrayList<>();
        id = new ArrayList<>();

        storeDataInArrays();
        customAdapter = new CustomAdapter(RealTime.this, this, id, title, address, host_id);
        recyclerView.setAdapter(customAdapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));


        setSupportActionBar(toolbar);


        fab.setOnClickListener(v -> {
            Intent intent = new Intent(RealTime.this, AddActivity.class);
            startActivity(intent);
        });

        navigationView.bringToFront();
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawerLayout, toolbar,
                R.string.navigation_drawer_open,
                R.string.navigation_drawer_close
        );
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();
        navigationView.setNavigationItemSelectedListener(this);

    }

    @SuppressLint("NonConstantResourceId")
    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {

        int id = menuItem.getItemId();

        if (id == R.id.nav_home1) {

            Intent intent1 = new Intent(RealTime.this, HomeActivity.class);
            startActivity(intent1);
            finish();

        } else if (id == R.id.logout) {

            FirebaseAuth.getInstance().signOut();
            Intent intent = new Intent(RealTime.this, LoginActivity.class);
            startActivity(intent);
            finish();

        } else if (id == R.id.nav_profile) {

            Intent profileIntent = new Intent(RealTime.this, ProfileActivity.class);
            startActivity(profileIntent);

        } else if (id == R.id.Devteam) {

            Intent teamIntent = new Intent(RealTime.this, TeamActivity.class);
            startActivity(teamIntent);

        } else if (id == R.id.Feedback) {

            Intent feedbackIntent = new Intent(RealTime.this, Feedback.class);
            startActivity(feedbackIntent);

        } else if (id == R.id.nav_email) {

            Intent emailIntent = new Intent(RealTime.this, EmailPhone.class);
            startActivity(emailIntent);

        } else if (id == R.id.AboutVerthome) {

            Intent aboutIntent = new Intent(RealTime.this, AboutUs.class);
            startActivity(aboutIntent);
        }

        drawerLayout.closeDrawer(GravityCompat.START);
        return true;
    }




    @Override
    public void onBackPressed() {
        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
            drawerLayout.closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }
    @SuppressLint("NotifyDataSetChanged")
    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1) {

            storeDataInArrays();
            customAdapter.notifyDataSetChanged();
        }
    }


    private void storeDataInArrays() {

        Cursor cursor = vert_home1.readAllData();
        if (cursor != null && cursor.moveToFirst()) {
            do {

                id.add(cursor.getString(0));
                title.add(cursor.getString(1));
                address.add(cursor.getString(2));
                host_id.add(cursor.getString(3));
            } while (cursor.moveToNext());

            cursor.close();
        }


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
