package com.example.recipeebook;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        ((TextView) findViewById(R.id.tvWelcome)).setText("Welcome, " + Session.name + "!");

        findViewById(R.id.cardRecipes).setOnClickListener(v ->
                startActivity(new Intent(this, RecipesActivity.class)));
        findViewById(R.id.cardCategories).setOnClickListener(v -> toast("Categories"));
        findViewById(R.id.cardFavorites).setOnClickListener(v -> toast("Favorites"));
        findViewById(R.id.cardShopping).setOnClickListener(v -> toast("Shopping List"));
        findViewById(R.id.cardPlanner).setOnClickListener(v -> toast("Meal Planner"));
        findViewById(R.id.cardProfile).setOnClickListener(v ->
                startActivity(new Intent(this, ProfileActivity.class)));
    }

    private void toast(String module) {
        Toast.makeText(this, module + " module coming soon", Toast.LENGTH_SHORT).show();
    }
}