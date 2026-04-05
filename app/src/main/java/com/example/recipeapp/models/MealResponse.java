package com.example.recipeapp.models;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class MealResponse {
    @SerializedName("meals")
    private List<MealModel> meals;

    public List<MealModel> getMeals(){
        return meals;
    }
}
