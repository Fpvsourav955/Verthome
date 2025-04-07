package com.sourav.verthome;

import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.WindowInsetsController;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class Feedback extends AppCompatActivity {
    private EditText etFeedback;
    private RatingBar ratingBar;
    private DatabaseReference databaseReference;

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

        setContentView(R.layout.activity_feedback);

        etFeedback = findViewById(R.id.etFeedback);
        ratingBar = findViewById(R.id.ratingBar);
        ImageView aboutback11 = findViewById(R.id.aboutback11);
        Button btnSendFeedback = findViewById(R.id.btnSendFeedback);
        databaseReference = FirebaseDatabase.getInstance().getReference("feedbacks");

        btnSendFeedback.setOnClickListener(v -> sendFeedback());
        aboutback11.setOnClickListener(v -> finish());
    }

    private void sendFeedback() {
        FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();

        if (currentUser == null) {
            Toast.makeText(this, "Please login to send feedback", Toast.LENGTH_SHORT).show();
            return;
        }

        String userEmail = currentUser.getEmail();
        String feedbackText = etFeedback.getText().toString().trim();
        float ratingValue = ratingBar.getRating();

        if (feedbackText.isEmpty()) {
            Toast.makeText(this, "Please enter your feedback!", Toast.LENGTH_SHORT).show();
            return;
        }

        String feedbackId = databaseReference.push().getKey();

        if (feedbackId == null) {
            Toast.makeText(this, "Error generating feedback ID", Toast.LENGTH_SHORT).show();
            return;
        }

        FeedbackModel feedback = new FeedbackModel(userEmail, feedbackText, ratingValue);

        databaseReference.child(feedbackId).setValue(feedback)
                .addOnSuccessListener(aVoid -> {
                    Toast.makeText(Feedback.this, "Feedback sent successfully!", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(Intent.ACTION_VIEW,
                            Uri.parse("https://play.google.com/store/apps/details?id=com.sourav.verthome"));
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    startActivity(intent);
                })
                .addOnFailureListener(e ->
                        Toast.makeText(Feedback.this, "Failed to send feedback! " + e.getMessage(), Toast.LENGTH_SHORT).show()
                );
    }

    public static class FeedbackModel {
        private String userEmail;
        private String feedback;
        private float rating;

        public FeedbackModel() {
        }

        public FeedbackModel(String userEmail, String feedback, float rating) {
            this.userEmail = userEmail;
            this.feedback = feedback;
            this.rating = rating;
        }

        public String getUserEmail() {
            return userEmail;
        }

        public void setUserEmail(String userEmail) {
            this.userEmail = userEmail;
        }

        public String getFeedback() {
            return feedback;
        }

        public void setFeedback(String feedback) {
            this.feedback = feedback;
        }

        public float getRating() {
            return rating;
        }

        public void setRating(float rating) {
            this.rating = rating;
        }
    }
}
