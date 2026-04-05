package com.example.recipeapp.repository;

import android.app.Application;


import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;

import com.example.recipeapp.database.MealDataBase;
import com.example.recipeapp.models.CategoryResponse;
import com.example.recipeapp.models.MealModel;
import com.example.recipeapp.models.MealResponse;
import com.example.recipeapp.network.ApiService;
import com.example.recipeapp.network.RetrofitInstance;

import java.util.List;

import retrofit2.Call;

public class MealRepository {
    private MealDataBase dataBase;
   private ApiService apiService;
    private LiveData<List<MealModel>> meals;

    public MealRepository(@NonNull  Application application){
        dataBase = MealDataBase.getInstance(application);
        meals = dataBase.mealDao().getAllMeals();
        apiService = RetrofitInstance.getInstance();


    }
  public   Call<MealResponse> getRandomMeal(){
        return apiService.getRandomMeal();
    }
    public Call<CategoryResponse> getAllCategories(){
        return apiService.getAllCategories();
    }
    public Call<MealResponse> getMealByName(String name){
        return apiService.getMealByName(name);
    }
    public Call<MealResponse> getMealById(String id ){
        return apiService.getMealDetailsById(id);
    }
    public Call<MealResponse> getMealsByCategory(String category){
        return apiService.getMealsByCategory(category);
    }
   public void addMeal(MealModel meal){
       new Thread(()-> dataBase.mealDao().addMeal(meal)).start();
   }
   public void deleteMeal(MealModel meal){
        new Thread(()-> dataBase.mealDao().deleteMeal(meal)).start();
   }
   public LiveData<List<MealModel>> getAllMeals(){
        return meals;
   }

}
