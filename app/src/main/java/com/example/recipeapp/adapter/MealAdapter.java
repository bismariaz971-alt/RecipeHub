package com.example.recipeapp.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.recipeapp.R;
import com.example.recipeapp.models.MealModel;
import com.example.recipeapp.models.MealResponse;

import java.util.List;

public class MealAdapter extends RecyclerView.Adapter<MealAdapter.ViewHolder> {

    private List<MealModel> meals;
    Context context;
    onMealClickListener listener;
    onMealLongClickListener longListner;

    public interface onMealClickListener{
        void onMealClick(MealModel meal);
    }
    public interface onMealLongClickListener{
        void onMealLongClick(MealModel meal);
    }

    public MealAdapter(List<MealModel> meals,Context context,onMealClickListener listener,onMealLongClickListener longListener){
        this.meals = meals;
        this.context = context;
        this.listener = listener;
        this.longListner = longListener;
    }


    public void setMeals(List<MealModel> meals){
        this.meals = meals;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_meal,parent,false);
        return new ViewHolder(view);

    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        MealModel meal = meals.get(position);
        holder.txtMealName.setText(meal.getMealName());
        if(meal.getMealThumbnail()!=null){
            Glide.with(context)
                    .load(meal.getMealThumbnail())
                    .into(holder.imgMeal);
        }
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(listener!=null){
                    listener.onMealClick(meal);
                }
            }
        });
        holder.itemView.setOnLongClickListener(new View.OnLongClickListener() {


            @Override
            public boolean onLongClick(View v) {

                if( longListner!= null){
                    longListner.onMealLongClick(meal);
                }
                return true;
            }
        });

    }

    @Override
    public int getItemCount() {
        return meals == null ? 0:meals.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imgMeal;
        TextView txtMealName;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imgMeal = itemView.findViewById(R.id.img_meal);
            txtMealName = itemView.findViewById(R.id.tv_meal);
        }
    }
}
