package com.example.recipeebook;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class ApiSync {

    public interface Callback {
        void onDone(int added, String error);
    }

    public static void sync(Context context, Callback callback) {
        Handler main = new Handler(Looper.getMainLooper());
        new Thread(() -> {
            try {
                URL url = new URL("https://www.themealdb.com/api/json/v1/1/search.php?s=chicken");
                HttpURLConnection con = (HttpURLConnection) url.openConnection();
                con.setConnectTimeout(8000);
                con.setReadTimeout(8000);

                BufferedReader br = new BufferedReader(new InputStreamReader(con.getInputStream()));
                StringBuilder sb = new StringBuilder();
                String line;
                while ((line = br.readLine()) != null) {
                    sb.append(line);
                }
                br.close();

                JSONArray meals = new JSONObject(sb.toString()).getJSONArray("meals");
                RecipeDb db = new RecipeDb(context);
                int added = 0;
                for (int i = 0; i < meals.length() && i < 10; i++) {
                    JSONObject m = meals.getJSONObject(i);
                    String instructions = m.getString("strInstructions");
                    if (instructions.length() > 120) {
                        instructions = instructions.substring(0, 120) + "...";
                    }
                    db.insertOnline(m.getString("strMeal"),
                            m.getString("strCategory"),
                            m.getString("strArea"),
                            instructions);
                    added++;
                }
                int total = added;
                main.post(() -> callback.onDone(total, null));
            } catch (Exception e) {
                main.post(() -> callback.onDone(0, "No internet or API error"));
            }
        }).start();
    }
}
