package com.example.fitnessappv2;

import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.fitnessappv2.databinding.ActivityWorkoutListBinding;
import com.example.fitnessappv2.model.Workout;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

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

        // 1. אתחול הרשימה הריקה והמתאם
        workoutsList = new ArrayList<>();
        adapter = new WorkoutAdapter(this, workoutsList);
        binding.lvWorkouts.setAdapter(adapter);

        // 2. הפניה לענף workouts ב-Firebase
        FirebaseDatabase database = FirebaseDatabase.getInstance();
        DatabaseReference workoutsRef = database.getReference("workouts");

        // 3. מאזין שקורא את הנתונים אל האוסף ומודיע למתאם
        workoutsRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                workoutsList.clear();

                for (DataSnapshot workoutSnap : snapshot.getChildren()) {
                    Workout w = workoutSnap.getValue(Workout.class);
                    if (w != null) {
                        workoutsList.add(w);
                    }
                }

                adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(WorkoutListActivity.this, "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });

        // 4. לחיצה על שורה ברשימה
        binding.lvWorkouts.setOnItemClickListener((parent, view, position, id) -> {
            Workout clickedWorkout = workoutsList.get(position);
            Toast.makeText(this, "Clicked: " + clickedWorkout.getName(), Toast.LENGTH_SHORT).show();
        });
    }
}