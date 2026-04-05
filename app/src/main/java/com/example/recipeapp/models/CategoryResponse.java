package com.example.recipeapp.models;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class CategoryResponse {
   @SerializedName("categories")
    private List<MealCategory> categories;

    public List<MealCategory> getCategories(){
        return categories;
    }
}
