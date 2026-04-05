package com.example.recipeapp.ui.detail;

import android.app.Application;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.recipeapp.database.MealDao;
import com.example.recipeapp.models.MealModel;
import com.example.recipeapp.models.MealResponse;
import com.example.recipeapp.repository.MealRepository;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DetailViewModel extends AndroidViewModel {

    private MutableLiveData<MealModel> mealDetail;

    private MealRepository repository;
    String id;

    public DetailViewModel(@NonNull Application application){
        super(application);
        mealDetail = new MutableLiveData<>();
        repository = new MealRepository(application);

    }



    public LiveData<MealModel> getMealDetail(){
        return mealDetail;
    }
    public void fetchMealById(String id){
        repository.getMealById(id).enqueue(new Callback<MealResponse>() {
            @Override
            public void onResponse(Call<MealResponse> call, Response<MealResponse> response) {
                if(response.body()!=null && response.isSuccessful()){
                    mealDetail.setValue(response.body().getMeals().get(0));
                }
            }

            @Override
            public void onFailure(Call<MealResponse> call, Throwable t) {

                Log.d("DetailViewModel"+"getMealById",t.getMessage());

            }
        });

    }
    public void saveMeal(MealModel meal){
        repository.addMeal(meal);

    }

}
