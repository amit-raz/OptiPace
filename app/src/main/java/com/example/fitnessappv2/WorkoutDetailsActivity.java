package com.example.fitnessappv2;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.fitnessappv2.model.Workout;

public class WorkoutDetailsActivity extends AppCompatActivity {

    private TextView tvWorkoutName;
    private TextView tvWorkoutCategory;
    private TextView tvWorkoutDifficulty;
    private TextView tvWorkoutDuration;
    private TextView tvWorkoutStatus;
    private TextView tvStatusDot;
    private LinearLayout layoutStatusBadge;
    private Button btnToggleComplete;
    private ImageButton btnBack;

    private Workout currentWorkout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_workout_details);

        tvWorkoutName = findViewById(R.id.tvWorkoutName);
        tvWorkoutCategory = findViewById(R.id.tvWorkoutCategory);
        tvWorkoutDifficulty = findViewById(R.id.tvWorkoutDifficulty);
        tvWorkoutDuration = findViewById(R.id.tvWorkoutDuration);
        tvWorkoutStatus = findViewById(R.id.tvWorkoutStatus);
        tvStatusDot = findViewById(R.id.tvStatusDot);
        layoutStatusBadge = findViewById(R.id.layoutStatusBadge);
        btnToggleComplete = findViewById(R.id.btnToggleComplete);
        btnBack = findViewById(R.id.btnBack);

        currentWorkout = new Workout("Full Body Strength", "Strength", 7, 45, true);

        displayWorkoutDetails();

        btnToggleComplete.setOnClickListener(v -> {
            currentWorkout.setCompleted(!currentWorkout.isCompleted());
            displayWorkoutDetails();
        });

        btnBack.setOnClickListener(v -> finish());
    }

    private void displayWorkoutDetails() {
        tvWorkoutName.setText(currentWorkout.getName());
        tvWorkoutCategory.setText(currentWorkout.getCategory());
        tvWorkoutDifficulty.setText(currentWorkout.getDifficulty() + " / 10");
        tvWorkoutDuration.setText(currentWorkout.getDuration() + " min");

        if (currentWorkout.isCompleted()) {
            tvWorkoutStatus.setText("Completed");
            tvWorkoutStatus.setTextColor(Color.parseColor("#15803D"));
            tvStatusDot.setTextColor(Color.parseColor("#16A34A"));
            layoutStatusBadge.setBackgroundColor(Color.parseColor("#DCFCE7"));
            btnToggleComplete.setText("Completed ✓");
        } else {
            tvWorkoutStatus.setText("Not Completed");
            tvWorkoutStatus.setTextColor(Color.parseColor("#B91C1C"));
            tvStatusDot.setTextColor(Color.parseColor("#DC2626"));
            layoutStatusBadge.setBackgroundColor(Color.parseColor("#FEE2E2"));
            btnToggleComplete.setText("Mark as Completed");
        }
    }
}