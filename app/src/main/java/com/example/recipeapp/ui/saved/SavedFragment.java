package com.example.recipeapp.ui.saved;

import android.app.AlertDialog;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.fragment.NavHostFragment;
import androidx.recyclerview.widget.GridLayoutManager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.example.recipeapp.R;
import com.example.recipeapp.adapter.MealAdapter;
import com.example.recipeapp.databinding.FragmentSavedBinding;
import com.example.recipeapp.models.MealModel;
import com.example.recipeapp.ui.detail.DetailFragment;

import java.util.ArrayList;


public class SavedFragment extends Fragment {
    private FragmentSavedBinding binding;
   private SavedViewModel viewModel;
   private MealAdapter adapter;






    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentSavedBinding.inflate(inflater,container,false);
        return binding.getRoot();
    }
    @Override
    public void  onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState){
        super.onViewCreated(view,savedInstanceState);

        viewModel = new ViewModelProvider(this).get(SavedViewModel.class);
        adapter = new MealAdapter(new ArrayList<>(),requireContext(),meal -> {
            Bundle bundle = new Bundle();
            bundle.putString("mealId",meal.getMealid());
            NavHostFragment.findNavController(SavedFragment.this).navigate(R.id.action_saved_to_detail,bundle);
        },deleteMeal -> {
            showDeleteDialogue(deleteMeal);


        });


        binding.rvSaved.setLayoutManager(new GridLayoutManager(requireContext(),2));
        binding.rvSaved.setAdapter(adapter);

        viewModel.getSavedMeals().observe(getViewLifecycleOwner(),savedMeals -> {
            adapter.setMeals(savedMeals);
        });


    }
    public void showDeleteDialogue(MealModel meal){
        new AlertDialog.Builder(requireContext())
                .setTitle("Delete Meal")
                .setMessage("Are you sure you want to delete this meal?")
                .setPositiveButton("Delete", (dialog, which) -> {
                    viewModel.deleteMeal(meal);
                    Toast.makeText(requireContext(), "Meal Deleted", Toast.LENGTH_SHORT).show();

                })
                .setNegativeButton("Cancel",(dialog, which) -> {
                    dialog.dismiss();
                })
                .setCancelable(true)
                .show();

    }
    @Override
    public void onDestroyView(){
        super.onDestroyView();
        binding = null;


    }
}