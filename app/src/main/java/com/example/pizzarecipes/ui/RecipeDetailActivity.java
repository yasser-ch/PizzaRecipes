package com.example.pizzarecipes.ui;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import com.example.pizzarecipes.R;
import com.example.pizzarecipes.classes.Produit;
import com.example.pizzarecipes.service.ProduitService;

public class RecipeDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recipe_detail);

        long recipeId = getIntent().getLongExtra("recipe_id", -1);
        Produit p = ProduitService.getInstance().findById(recipeId);

        ImageView imgDetail    = findViewById(R.id.imgRecipeDetail);
        TextView tvName        = findViewById(R.id.tvDetailName);
        TextView tvPrice       = findViewById(R.id.tvDetailPrice);
        TextView tvDuration    = findViewById(R.id.tvDetailDuration);
        TextView tvIngredients = findViewById(R.id.tvDetailIngredients);
        TextView tvDescription = findViewById(R.id.tvDetailDescription);
        TextView tvSteps       = findViewById(R.id.tvDetailSteps);

        if (p != null) {
            imgDetail.setImageResource(p.getImageRes());
            tvName.setText(p.getNom());
            tvPrice.setText(String.format("%.2f €", p.getPrix()));
            tvDuration.setText("⏱  " + p.getDuree());
            tvIngredients.setText(p.getIngredients());
            tvDescription.setText(p.getDescription());
            tvSteps.setText(p.getEtapes());
        } else {
            tvName.setText("Recette introuvable");
        }
    }
}