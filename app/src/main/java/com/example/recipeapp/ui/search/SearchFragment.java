package com.example.recipeapp.ui.search;

import android.hardware.ConsumerIrManager;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.fragment.NavHostFragment;
import androidx.recyclerview.widget.GridLayoutManager;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.recipeapp.R;
import com.example.recipeapp.adapter.MealAdapter;
import com.example.recipeapp.databinding.FragmentSearchBinding;

import java.util.ArrayList;


public class SearchFragment extends Fragment {
private FragmentSearchBinding binding;
private MealAdapter mealAdapter;
private SearchViewModel viewModel;




    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentSearchBinding.inflate(inflater,container,false);
        return binding.getRoot();

    }
    @Override
    public void onViewCreated(@NonNull View view,
                              @Nullable Bundle savedInstanceState){
        super.onViewCreated(view,savedInstanceState);

        binding.rvSearch.setLayoutManager(new GridLayoutManager(requireContext(),2));

        viewModel = new  ViewModelProvider(this).get(SearchViewModel.class);

       mealAdapter = new MealAdapter(new ArrayList<>(),requireContext(),meal -> {
           Bundle bundle = new Bundle();
           bundle.putString("mealId",meal.getMealid());
           NavHostFragment.findNavController(SearchFragment.this).navigate(R.id.action_search_to_detail,bundle);
       },null);

       viewModel.getSearchMeals().observe(getViewLifecycleOwner(),searchMeals ->{
           mealAdapter.setMeals(searchMeals);
       });
       binding.rvSearch.setAdapter(mealAdapter);

       binding.etSearch.addTextChangedListener(new TextWatcher() {
           @Override
           public void afterTextChanged(Editable s) {

           }

           @Override
           public void beforeTextChanged(CharSequence s, int start, int count, int after) {

           }

           @Override
           public void onTextChanged(CharSequence s, int start, int before, int count) {
               String query = s.toString().trim();
               if(!query.isEmpty() && query.length()>=3){
                   viewModel.getMealByName(query);
                   binding.rvSearch.setVisibility(View.VISIBLE);

               }
               else{
                mealAdapter.setMeals(new ArrayList<>());
                binding.rvSearch.setVisibility(View.GONE);
               }

           }
       });

    }
    @Override
    public void onDestroyView(){

        super.onDestroyView();
        binding = null;
    }


}