package com.example.recipeapp.ui.search;

import android.app.Application;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.recipeapp.models.MealModel;
import com.example.recipeapp.models.MealResponse;
import com.example.recipeapp.repository.MealRepository;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class SearchViewModel extends AndroidViewModel {
    private MutableLiveData<List<MealModel>> searchMeals;
    MealRepository repository;
    public SearchViewModel(@NonNull Application application) {
        super(application);
        searchMeals = new MutableLiveData<>();
        repository = new MealRepository(application);
    }
    public LiveData<List<MealModel>> getSearchMeals(){
        return searchMeals;
    }


    public void getMealByName(String name){
        repository.getMealByName(name).enqueue(new Callback<MealResponse>() {
            @Override
            public void onResponse(Call<MealResponse> call, Response<MealResponse> response) {
                if(response.body()!= null && response.isSuccessful()){
                    if(response.body().getMeals()!=null){
                    Log.d("SearchViewModel","onSuccess"+ response.body().getMeals().size());
                    searchMeals.postValue(response.body().getMeals());}
                }
            }

            @Override
            public void onFailure(Call<MealResponse> call, Throwable t) {
                Log.d("SearchViewModel","onFailure"+t.getMessage());

            }
        });
    }
}
