package com.example.recipeapp.ui.home;

import android.app.Application;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;

import com.example.recipeapp.models.CategoryResponse;
import com.example.recipeapp.models.MealCategory;
import com.example.recipeapp.models.MealModel;
import com.example.recipeapp.models.MealResponse;
import com.example.recipeapp.repository.MealRepository;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class HomeViewModel extends AndroidViewModel {
   private MutableLiveData<List<MealModel>> popularMeal;
   private MutableLiveData<List<MealCategory>> categories;
   private MutableLiveData<MealModel> randomMeal;

  private  MealRepository repository;


   public  HomeViewModel(@NonNull  Application application){
       super(application);

       popularMeal = new MutableLiveData<>();
       categories = new MutableLiveData<>();
       randomMeal = new MutableLiveData<>();
       repository = new MealRepository(application);
       fetchCategories();
       fetchRandomMeal();




    }

    public LiveData<List<MealModel>> getPopularMeals(){
       return popularMeal;
    }
    public LiveData<List<MealCategory>> getCategories(){
       return categories;
    }
    public LiveData<MealModel> getRandomMeal(){
       return randomMeal;
    }


    public  void fetchPopularMeals(String category){

   repository.getMealsByCategory(category).enqueue(new Callback<MealResponse>() {
       @Override
       public void onResponse(Call<MealResponse> call, Response<MealResponse> response) {
           if(response.body()!=null && response.isSuccessful()){
               popularMeal.setValue(response.body().getMeals());
           }
       }

       @Override
       public void onFailure(Call<MealResponse> call, Throwable t) {
           Log.d("HomeViewModel"+"fetchPopularMeals",t.getMessage());
       }
   });
    }
    private  void fetchCategories(){
       repository.getAllCategories().enqueue(new Callback<CategoryResponse>() {
           @Override
           public void onResponse(Call<CategoryResponse> call, Response<CategoryResponse> response) {
               if(response!=null && response.isSuccessful()){
                    List<MealCategory> list = response.body().getCategories();
                   categories.setValue(list);
                   fetchPopularMeals(list.get(0).getCategoryName());
               }
           }

           @Override
           public void onFailure(Call<CategoryResponse> call, Throwable t) {
               Log.d("HomeViewModel"+"fetchCategories",t.getMessage());

           }
       });
    }
    private void fetchRandomMeal(){
       repository.getRandomMeal().enqueue(new Callback<MealResponse>() {
           @Override
           public void onResponse(Call<MealResponse> call, Response<MealResponse> response) {
               if(response!=null && response.isSuccessful()){
                   randomMeal.setValue(response.body().getMeals().get(0));
               }
           }

           @Override
           public void onFailure(Call<MealResponse> call, Throwable t) {
               Log.d("HomeViewModel"+"fetchRandomMeal",t.getMessage());
           }
       });

    }

}
