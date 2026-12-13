package com.example.recipeebook;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;

public class RecipeAdapter extends ArrayAdapter<Recipe> {

    public interface MoreClickListener {
        void onMoreClick(View anchor, Recipe recipe);
    }

    private final MoreClickListener listener;

    public RecipeAdapter(Context context, List<Recipe> recipes, MoreClickListener listener) {
        super(context, 0, recipes);
        this.listener = listener;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_recipe, parent, false);
        }
        Recipe r = getItem(position);

        ((TextView) convertView.findViewById(R.id.tvTitle)).setText(r.title);
        ((TextView) convertView.findViewById(R.id.tvInfo))
                .setText(r.category + "  •  " + r.time);
        convertView.findViewById(R.id.tvFav)
                .setVisibility(r.favorite ? View.VISIBLE : View.INVISIBLE);

        convertView.findViewById(R.id.btnMore)
                .setOnClickListener(v -> listener.onMoreClick(v, r));

        return convertView;
    }
}