package com.example.recipeapp.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.recipeapp.R;
import com.example.recipeapp.models.MealCategory;

import com.google.android.material.imageview.ShapeableImageView;

import java.util.List;

public class CategoryAdapter extends RecyclerView.Adapter<CategoryAdapter.ViewHolder> {


    private List<MealCategory> categories;
    Context context;
    private onCategoryClickListener listener;

    public interface onCategoryClickListener{
       void onCategoryClick(MealCategory category);

    }

    public CategoryAdapter(Context context,List<MealCategory> categories,onCategoryClickListener listener){
        this.categories = categories;
        this.context = context;
        this.listener = listener;

    }
    public void setCategories(List<MealCategory> categories){
        this.categories= categories;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context).inflate(R.layout.item_category,parent,false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        MealCategory category = categories.get(position);
        holder.txtCategory.setText(category.getCategoryName());
        if (category.getCategoryThumbnail()!=null){
           Glide.with(context)
                   .load(category.getCategoryThumbnail())
                   .into(holder.img_category);
        }
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(listener!=null){
                    listener.onCategoryClick(category);
                }
            }
        });



    }

    @Override
    public int getItemCount() {
        return categories == null ? 0:categories.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        ShapeableImageView img_category;
        TextView txtCategory;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            img_category = itemView.findViewById(R.id.img_category);
            txtCategory = itemView.findViewById(R.id.tv_category_name);

        }
    }
}
