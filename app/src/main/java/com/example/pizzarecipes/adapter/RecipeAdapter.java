package com.example.pizzarecipes.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.pizzarecipes.R;
import com.example.pizzarecipes.classes.Produit;

import java.util.List;

public class RecipeAdapter extends BaseAdapter {

    private final Context ctx;
    private final List<Produit> catalogue;

    public RecipeAdapter(Context ctx, List<Produit> catalogue) {
        this.ctx       = ctx;
        this.catalogue = catalogue;
    }

    @Override public int getCount()        { return catalogue.size(); }
    @Override public Object getItem(int i) { return catalogue.get(i); }
    @Override public long getItemId(int i) { return catalogue.get(i).getId(); }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null)
            convertView = LayoutInflater.from(ctx)
                    .inflate(R.layout.row_recipe, parent, false);

        ImageView imgRecipe       = convertView.findViewById(R.id.imgRecipe);
        TextView tvRecipeName     = convertView.findViewById(R.id.tvRecipeName);
        TextView tvRecipePrice    = convertView.findViewById(R.id.tvRecipePrice);
        TextView tvRecipeDuration = convertView.findViewById(R.id.tvRecipeDuration);

        Produit p = catalogue.get(position);
        imgRecipe.setImageResource(p.getImageRes());
        tvRecipeName.setText(p.getNom());
        tvRecipePrice.setText(String.format("%.2f €", p.getPrix()));
        tvRecipeDuration.setText("⏱ " + p.getDuree());

        return convertView;
    }
}