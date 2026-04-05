package com.example.recipeapp.ui.home;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.NavigationUI;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.example.recipeapp.R;
import com.example.recipeapp.adapter.CategoryAdapter;
import com.example.recipeapp.adapter.MealAdapter;
import com.example.recipeapp.databinding.FragmentHomeBinding;
import com.example.recipeapp.models.MealModel;

import java.util.ArrayList;


public class HomeFragment extends Fragment {

   private FragmentHomeBinding  binding;

   private HomeViewModel viewModel;

  private MealAdapter mealAdapter;
  private CategoryAdapter categoryAdapter;




    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
       binding = FragmentHomeBinding.inflate(inflater,container,false);
       return binding.getRoot();
    }
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState){
        super.onViewCreated(view,savedInstanceState);

        viewModel = new ViewModelProvider(this).get(HomeViewModel.class);


     mealAdapter = new MealAdapter(new ArrayList<>(),requireContext(), meal->{
         Bundle bundle = new Bundle();
         bundle.putString("mealId",meal.getMealid());
         NavHostFragment.findNavController(HomeFragment.this).navigate(R.id.action_home_to_detail,bundle);


     },null );



     categoryAdapter = new CategoryAdapter(requireContext(),new ArrayList<>(),category ->{
         viewModel.fetchPopularMeals(category.getCategoryName());

     });



    binding. rvPopularMeals.setLayoutManager(new GridLayoutManager(requireContext(),2));
     binding.rvPopularMeals.setAdapter(mealAdapter);

     binding.rvCategories.setLayoutManager(new LinearLayoutManager(requireContext(),LinearLayoutManager.HORIZONTAL,false));
    binding.rvCategories.setAdapter(categoryAdapter);

     viewModel.getPopularMeals().observe(getViewLifecycleOwner(),meals->{
        mealAdapter.setMeals(meals);
     });

     viewModel.getCategories().observe(getViewLifecycleOwner(),mealCategories -> {
         categoryAdapter.setCategories(mealCategories);
     });
     viewModel.getRandomMeal().observe(getViewLifecycleOwner(),meal -> {
         binding.tvRandomMeal.setText(meal.getMealName());
         Glide.with(requireContext())
                 .load(meal.getMealThumbnail())
                 .into(binding.imgRandomFood);

     });








    }




}