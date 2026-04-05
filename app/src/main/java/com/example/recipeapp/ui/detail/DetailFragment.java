package com.example.recipeapp.ui.detail;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.example.recipeapp.R;
import com.example.recipeapp.databinding.FragmentDetailBinding;
import com.example.recipeapp.models.MealModel;


public class DetailFragment extends Fragment {
    private FragmentDetailBinding binding;
    private DetailViewModel viewModel;
   private String id ;
  MealModel currentMeal;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
       binding = FragmentDetailBinding.inflate(inflater,container,false);
       return binding.getRoot();
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState){
        super.onViewCreated(view,savedInstanceState);
        viewModel = new ViewModelProvider(this).get(DetailViewModel.class);
        if(getArguments()!= null){
            id = getArguments().getString("mealId");
            viewModel.fetchMealById(id);
        }
        viewModel.getMealDetail().observe(getViewLifecycleOwner(),meal -> {
            Glide.with(requireContext())
                    .load(meal.getMealThumbnail())
                    .into(binding.imgMealDetail);
            binding.tvMealName.setText(meal.getMealName());
            binding.tvMealNameArea.setText(meal.getCategory() +"|" + meal.getOriginArea());
            binding.tvInstructions.setText(meal.getInstructions());
            currentMeal = meal;


        });

        binding.btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (currentMeal != null) {
                    viewModel.saveMeal(currentMeal);
                    Toast.makeText(getContext(), "Meal Saved ", Toast.LENGTH_SHORT).show();
                }
            }
        });

        binding.btnPlay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (currentMeal != null && currentMeal.getYoutubeLink() != null && !currentMeal.getYoutubeLink().isEmpty()) {
                    openLinkInBrowser(currentMeal.getYoutubeLink());
                }
                else {
                    binding.btnPlay.setEnabled(false);
                }
            }
        });
    }



    private void openLinkInBrowser(String url){
        Intent intent = new Intent(Intent.ACTION_VIEW);
        intent.setData(Uri.parse(url));
        startActivity(intent);



    }
    @Override
    public void onDestroyView(){
        super.onDestroyView();
        binding = null;
    }
}