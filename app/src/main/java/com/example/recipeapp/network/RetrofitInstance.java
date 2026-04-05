package com.example.recipeapp.network;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitInstance {
    private static final String BASE_URL = "https://www.themealdb.com/api/json/v1/1/";
    private static ApiService apiService;

    private RetrofitInstance(){

    }

    public static ApiService getInstance(){
        if(apiService == null){
            Retrofit retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();

            apiService = retrofit.create(ApiService.class);

        }
        return apiService;

    }
}
