package com.example.recipeapp.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.recipeapp.models.MealModel;



@Database(entities = {MealModel.class},version = 1)

public abstract class MealDataBase extends RoomDatabase {

    public abstract MealDao mealDao();
    private static MealDataBase instance;
public static synchronized MealDataBase getInstance(Context context){
    if(instance== null){
        instance = Room.databaseBuilder(context.getApplicationContext(), MealDataBase.class,"MealDataBase")
                .allowMainThreadQueries()
                .build();
    }
    return instance;

    }

}
