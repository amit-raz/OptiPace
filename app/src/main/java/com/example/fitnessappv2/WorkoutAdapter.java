package com.example.fitnessappv2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.fitnessappv2.databinding.ItemWorkoutBinding;
import com.example.fitnessappv2.model.Workout;

import java.util.List;

public class WorkoutAdapter extends ArrayAdapter<Workout> {

    public WorkoutAdapter(@NonNull Context context, @NonNull List<Workout> workouts) {
        super(context, 0, workouts);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        ItemWorkoutBinding itemBinding;

        if (convertView == null) {
            itemBinding = ItemWorkoutBinding.inflate(LayoutInflater.from(getContext()), parent, false);
            convertView = itemBinding.getRoot();
            convertView.setTag(itemBinding);
        } else {
            itemBinding = (ItemWorkoutBinding) convertView.getTag();
        }

        Workout workout = getItem(position);
        if (workout != null) {
            itemBinding.tvItemName.setText(workout.getName());
            itemBinding.tvItemCategory.setText(workout.getCategory());
            itemBinding.tvItemDuration.setText(workout.getDuration() + " min");
            itemBinding.tvItemDifficulty.setText(workout.getDifficulty() + " / 10");
        }

        return convertView;
    }
}