package com.example.recipeapp.ui.saved;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;


import com.example.recipeapp.models.MealModel;
import com.example.recipeapp.repository.MealRepository;

import java.util.List;

public class SavedViewModel extends AndroidViewModel {
    private LiveData<List<MealModel>> savedMeals;
    private MealRepository repository;
    public SavedViewModel(@NonNull Application application) {
        super(application);
        repository = new MealRepository(application);
        savedMeals = repository.getAllMeals();
    }
    public void deleteMeal(MealModel meal){
        repository.deleteMeal(meal);
    }

    public LiveData<List<MealModel>> getSavedMeals() {
        return savedMeals;
    }
}
