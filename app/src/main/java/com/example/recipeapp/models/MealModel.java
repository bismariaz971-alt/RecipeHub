package com.example.recipeapp.models;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import com.google.gson.annotations.SerializedName;

@Entity(tableName = "MealEntry")

public class MealModel {
    @NonNull
    @PrimaryKey(autoGenerate = false)
    @SerializedName("idMeal")
   private String mealid;
    @SerializedName("strMeal")
   private String mealName;
    @SerializedName("strCategory")
   private String category;
    @SerializedName("strArea")
   private String originArea;
    @SerializedName("strInstructions")
   private String instructions;
    @SerializedName("strMealThumb")
   private String mealThumbnail;
    @SerializedName("strYoutube")
   private String youtubeLink;

    @Ignore
    public MealModel(String mealid,String mealName,String category,String originArea,String instructions ,String mealThumbnail,String youtubeLink){
        this.mealid = mealid;
        this.mealName = mealName;
        this.category = category;
        this.originArea = originArea;
        this.instructions = instructions;
        this.mealThumbnail = mealThumbnail;
        this.youtubeLink = youtubeLink;
    }
public MealModel(){

}


    


    public String getMealid() {
        return mealid;
    }

    public void setMealid(@NonNull String mealid) {
        this.mealid = mealid;
    }

    public String getMealName() {
        return mealName;
    }

    public void setMealName(String mealName) {
        this.mealName = mealName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getOriginArea() {
        return originArea;
    }

    public void setOriginArea(String originArea) {
        this.originArea = originArea;
    }

    public String getInstructions() {
        return instructions;
    }

    public void setInstructions(String instructions) {
        this.instructions = instructions;
    }

    public String getMealThumbnail() {
        return mealThumbnail;
    }

    public void setMealThumbnail(String mealThumbnail) {
        this.mealThumbnail = mealThumbnail;
    }

    public String getYoutubeLink() {
        return youtubeLink;
    }

    public void setYoutubeLink(String youtubeLink) {
        this.youtubeLink = youtubeLink;
    }
}
