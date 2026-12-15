package com.example.recipeebook;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

public class RecipeDb extends SQLiteOpenHelper {

    public RecipeDb(Context context) {
        super(context, "recipes.db", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE recipes (id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "title TEXT, category TEXT, time TEXT, description TEXT, favorite INTEGER)");
        seed(db, "Chicken Biryani", "Main Course", "60 min", "Rice layered with spiced chicken.");
        seed(db, "Pancakes", "Breakfast", "20 min", "Fluffy pancakes with honey.");
        seed(db, "Chocolate Cake", "Dessert", "45 min", "Soft and rich chocolate cake.");
        seed(db, "Caesar Salad", "Salad", "15 min", "Lettuce, croutons and Caesar dressing.");
        seed(db, "Pasta Alfredo", "Main Course", "30 min", "Creamy white sauce pasta.");
        seed(db, "Mango Lassi", "Drinks", "5 min", "Chilled yogurt and mango drink.");
        seed(db, "Vegetable Soup", "Soup", "25 min", "Warm soup with fresh vegetables.");
        seed(db, "Fruit Chaat", "Dessert", "10 min", "Mixed fruits with chaat masala.");
    }

    private void seed(SQLiteDatabase db, String t, String c, String time, String d) {
        ContentValues v = new ContentValues();
        v.put("title", t);
        v.put("category", c);
        v.put("time", time);
        v.put("description", d);
        v.put("favorite", 0);
        db.insert("recipes", null, v);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldV, int newV) {
        db.execSQL("DROP TABLE IF EXISTS recipes");
        onCreate(db);
    }

    public List<Recipe> getAll() {
        return query("SELECT * FROM recipes ORDER BY id");
    }

    public List<Recipe> getFavorites() {
        return query("SELECT * FROM recipes WHERE favorite = 1 ORDER BY id");
    }

    private List<Recipe> query(String sql) {
        List<Recipe> list = new ArrayList<>();
        Cursor c = getReadableDatabase().rawQuery(sql, null);
        while (c.moveToNext()) {
            list.add(new Recipe(
                    c.getInt(c.getColumnIndexOrThrow("id")),
                    c.getString(c.getColumnIndexOrThrow("title")),
                    c.getString(c.getColumnIndexOrThrow("category")),
                    c.getString(c.getColumnIndexOrThrow("time")),
                    c.getString(c.getColumnIndexOrThrow("description")),
                    c.getInt(c.getColumnIndexOrThrow("favorite")) == 1));
        }
        c.close();
        return list;
    }

    public void setFavorite(int id, boolean fav) {
        ContentValues v = new ContentValues();
        v.put("favorite", fav ? 1 : 0);
        getWritableDatabase().update("recipes", v, "id=?", new String[]{String.valueOf(id)});
    }

    public void updateTitle(int id, String title) {
        ContentValues v = new ContentValues();
        v.put("title", title);
        getWritableDatabase().update("recipes", v, "id=?", new String[]{String.valueOf(id)});
    }

    public void delete(int id) {
        getWritableDatabase().delete("recipes", "id=?", new String[]{String.valueOf(id)});
    }
    public int count() {
        Cursor c = getReadableDatabase().rawQuery("SELECT COUNT(*) FROM recipes", null);
        c.moveToFirst();
        int n = c.getInt(0);
        c.close();
        return n;
    }

    public void insertOnline(String title, String category, String time, String desc) {
        ContentValues v = new ContentValues();
        v.put("title", title);
        v.put("category", category);
        v.put("time", time);
        v.put("description", desc);
        v.put("favorite", 0);
        getWritableDatabase().insert("recipes", null, v);
    }
}