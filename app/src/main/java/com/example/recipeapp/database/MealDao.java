package com.example.recipeapp.database;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.example.recipeapp.models.MealModel;

import java.util.List;
@Dao
public interface MealDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void addMeal(MealModel meal);

    @Delete
    void  deleteMeal(MealModel meal);

    @Query("SELECT * FROM MealEntry")
      LiveData<List<MealModel>> getAllMeals();
}
