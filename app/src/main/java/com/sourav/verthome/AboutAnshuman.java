package com.sourav.verthome;

import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.WindowInsetsController;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class AboutAnshuman extends AppCompatActivity {
    TextView anDescription;
    ImageView back1;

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


        setContentView(R.layout.activity_about_anshuman);

        anDescription = findViewById(R.id.anDescription);
        back1 = findViewById(R.id.back1);

        back1.setOnClickListener(v -> {
            Intent intent = new Intent(AboutAnshuman.this, TeamActivity.class);
            startActivity(intent);
        });

        String description = """
                ✨ Anshuman Mahanta – UI/UX Designer & Developer ✨
                
                Anshuman Mahanta is a 20-year-old UI/UX designer with a deep passion for crafting intuitive, visually appealing, and user-friendly digital experiences. \
                His expertise lies in designing modern interfaces that not only look stunning but also enhance usability and accessibility.
                
                🎨 UI/UX Design:
                - Proficient in Figma, Adobe XD, Sketch, and Photoshop
                - Strong grasp of color theory, typography, and layout principles
                - Skilled in prototyping and wireframing
                
                🖥️ Front-End Development:
                - Experience in HTML, CSS, JavaScript, and React
                - Knowledge of CSS frameworks like Tailwind, Bootstrap
                - Passionate about micro-interactions and animations
                
                🔎 User Research & Testing:
                - Conducts user research, surveys, and usability testing
                - Data-driven approach to analyzing user behavior
                
                ✅ Work Philosophy:
                - Simplicity & Clarity – Keeping designs minimal yet powerful
                - Empathy – Understanding user pain points
                - Innovation – Learning and experimenting with new trends
                
                🚀 Future Aspirations:
                Anshuman dreams of working with top tech companies or startups, building products that impact millions of lives. \
                His ultimate goal is to create digital experiences that feel effortless and intuitive.
                
                With a creative mindset and a passion for excellence, Anshuman Mahanta is set to leave his mark in UI/UX design. 🎯""";

        anDescription.setText(description);
    }
}
