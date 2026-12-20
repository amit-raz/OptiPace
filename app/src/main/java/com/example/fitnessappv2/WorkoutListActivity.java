package com.example.fitnessappv2;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.fitnessappv2.databinding.ActivityWorkoutListBinding;
import com.example.fitnessappv2.model.Workout;

import java.util.ArrayList;
import java.util.List;

public class WorkoutListActivity extends AppCompatActivity {

    private ActivityWorkoutListBinding binding;
    private List<Workout> workoutsList;
    private WorkoutAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // הפעלת View Binding למסך
        binding = ActivityWorkoutListBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // יצירת רשימת אימונים לדוגמה
        workoutsList = new ArrayList<>();
        workoutsList.add(new Workout("Full Body Strength", "Strength", 7, 45, true));
        workoutsList.add(new Workout("Morning Run", "Cardio", 5, 30, false));
        workoutsList.add(new Workout("Evening Yoga", "Yoga", 3, 25, true));
        workoutsList.add(new Workout("CrossFit WOD", "CrossFit", 9, 50, false));
        workoutsList.add(new Workout("Street Workout", "Calisthenics", 8, 40, true));

        // חיבור המתאם הנפרד ל-ListView
        adapter = new WorkoutAdapter(this, workoutsList);
        binding.lvWorkouts.setAdapter(adapter);

        // לחיצה על שורה ברשימה
        binding.lvWorkouts.setOnItemClickListener((parent, view, position, id) -> {
            Workout clickedWorkout = workoutsList.get(position);
            Toast.makeText(this, "Clicked: " + clickedWorkout.getName(), Toast.LENGTH_SHORT).show();
        });
    }
}