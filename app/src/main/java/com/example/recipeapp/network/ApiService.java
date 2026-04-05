package com.example.recipeapp.network;

import com.example.recipeapp.models.CategoryResponse;
import com.example.recipeapp.models.MealResponse;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;


public interface ApiService {

    @GET("random.php")
   Call<MealResponse> getRandomMeal();
    @GET("search.php")
    Call<MealResponse> getMealByName(@Query("s")String name);

    @GET("lookup.php")
    Call<MealResponse> getMealDetailsById(@Query("i")String id);

    @GET("categories.php")
    Call<CategoryResponse> getAllCategories();

    @GET("filter.php")
    Call<MealResponse> getMealsByCategory(@Query("c")String category);
}
