package com.sourav.verthome;

import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.WindowInsetsController;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class AddActivity extends AppCompatActivity {
    EditText hostid,addressadd,Titleadd;
    Button saveadd;
    ImageView aboutback1;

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


        setContentView(R.layout.activity_add);
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        aboutback1=findViewById(R.id.aboutback1);
        hostid = findViewById(R.id.hostid);
        addressadd = findViewById(R.id.addressadd);
        Titleadd = findViewById(R.id.Titleadd);
        saveadd = findViewById(R.id.saveadd);
        aboutback1.setOnClickListener(v -> {
            Intent intent = new Intent(AddActivity.this,RealTime.class);
            startActivity(intent);
        });

        saveadd.setOnClickListener(v -> {
            String title = Titleadd.getText().toString().trim();
            String address = addressadd.getText().toString().trim();
            String host = hostid.getText().toString().trim();

            if (title.isEmpty() || address.isEmpty() || host.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            } else {
                try {
                    int hostId = Integer.parseInt(host);
                    DatabaseHelper vert_home1 = new DatabaseHelper(this);
                    vert_home1.addDetail(title, address, hostId);
                    Toast.makeText(this, "Data Added Successfully", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(AddActivity.this,HomeActivity.class);
                    startActivity(intent);
                } catch (NumberFormatException e) {
                    Toast.makeText(this, "Host ID must be a number", Toast.LENGTH_SHORT).show();
                }
            }
        });

    }
}