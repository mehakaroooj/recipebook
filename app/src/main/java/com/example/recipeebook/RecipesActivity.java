package com.example.recipeebook;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.navigation.NavigationView;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.List;

public class RecipesActivity extends AppCompatActivity {

    DrawerLayout drawer;
    TabLayout tabs;
    ListView listView;
    RecipeDb db;
    RecipeAdapter adapter;
    List<Recipe> data = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recipes);

        db = new RecipeDb(this);

        // Toolbar + drawer toggle (hamburger icon)
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        drawer = findViewById(R.id.drawer);
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawer, toolbar, R.string.nav_open, R.string.nav_close);
        toggle.getDrawerArrowDrawable().setColor(Color.WHITE);
        drawer.addDrawerListener(toggle);
        toggle.syncState();

        // Navigation drawer
        NavigationView navView = findViewById(R.id.navView);
        View header = navView.getHeaderView(0);
        ((TextView) header.findViewById(R.id.tvHeaderName)).setText(Session.name);
        ((TextView) header.findViewById(R.id.tvHeaderEmail)).setText(Session.email);
        navView.setNavigationItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_dashboard) {
                finish();
            } else if (id == R.id.nav_recipes) {
                tabs.getTabAt(0).select();
            } else if (id == R.id.nav_favorites) {
                tabs.getTabAt(1).select();
            } else if (id == R.id.nav_browser) {
                startActivity(new Intent(this, WebActivity.class));
            } else if (id == R.id.nav_profile) {
                startActivity(new Intent(this, ProfileActivity.class));
            } else if (id == R.id.nav_logout) {
                logout();
            }
            drawer.closeDrawer(GravityCompat.START);
            return true;
        });

        // List + custom adapter
        listView = findViewById(R.id.listRecipes);
        listView.setEmptyView(findViewById(R.id.tvEmpty));
        adapter = new RecipeAdapter(this, data, this::showPopup);
        listView.setAdapter(adapter);
        listView.setOnItemClickListener((parent, view, position, id) ->
                Toast.makeText(this, data.get(position).description, Toast.LENGTH_SHORT).show());
        registerForContextMenu(listView);

        // Tabs
        tabs = findViewById(R.id.tabs);
        tabs.addTab(tabs.newTab().setText("All Recipes"));
        tabs.addTab(tabs.newTab().setText("Favorites"));
        tabs.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                loadData();
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {
            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {
            }
        });

        // Back button closes the drawer first
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (drawer.isDrawerOpen(GravityCompat.START)) {
                    drawer.closeDrawer(GravityCompat.START);
                } else {
                    setEnabled(false);
                    getOnBackPressedDispatcher().onBackPressed();
                }
            }
        });

        loadData();
    }

    private void loadData() {
        List<Recipe> list = tabs.getSelectedTabPosition() == 1
                ? db.getFavorites() : db.getAll();
        data.clear();
        data.addAll(list);
        adapter.notifyDataSetChanged();
    }

    // ---------- Options menu ----------
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.options_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_sync) {
            Toast.makeText(this, "Syncing...", Toast.LENGTH_SHORT).show();
            ApiSync.sync(this, (added, error) -> {
                if (error != null) {
                    Toast.makeText(this, error + ". Showing saved recipes.", Toast.LENGTH_LONG).show();
                } else {
                    loadData();
                    Toast.makeText(this, added + " recipes synced from TheMealDB", Toast.LENGTH_LONG).show();
                }
            });
            return true;
        }
        if (id == R.id.action_refresh) {
            loadData();
            Toast.makeText(this, "List refreshed", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.action_about) {
            new AlertDialog.Builder(this)
                    .setTitle("About")
                    .setMessage("RecipeBook v1.0\nAssignment 3 - Android Application Development")
                    .setPositiveButton("OK", null)
                    .show();
            return true;
        } else if (id == R.id.action_logout) {
            logout();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    // ---------- Context menu (long press on an item) ----------
    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo info) {
        super.onCreateContextMenu(menu, v, info);
        menu.setHeaderTitle("Recipe options");
        getMenuInflater().inflate(R.menu.context_menu, menu);
    }

    @Override
    public boolean onContextItemSelected(MenuItem item) {
        AdapterView.AdapterContextMenuInfo info =
                (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();
        Recipe r = data.get(info.position);
        int id = item.getItemId();
        if (id == R.id.ctx_edit) {
            showEditDialog(r);
            return true;
        } else if (id == R.id.ctx_delete) {
            db.delete(r.id);
            loadData();
            Toast.makeText(this, "Deleted: " + r.title, Toast.LENGTH_SHORT).show();
            return true;
        }
        return super.onContextItemSelected(item);
    }

    private void showEditDialog(Recipe r) {
        EditText input = new EditText(this);
        input.setText(r.title);
        new AlertDialog.Builder(this)
                .setTitle("Edit title")
                .setView(input)
                .setPositiveButton("Save", (d, w) -> {
                    String t = input.getText().toString().trim();
                    if (!t.isEmpty()) {
                        db.updateTitle(r.id, t);
                        loadData();
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    // ---------- Popup menu (the ⋮ button on each row) ----------
    private void showPopup(View anchor, Recipe r) {
        PopupMenu pm = new PopupMenu(this, anchor);
        pm.getMenuInflater().inflate(R.menu.popup_menu, pm.getMenu());
        pm.setOnMenuItemClickListener(item -> {
            int id = item.getItemId();
            if (id == R.id.pop_favorite) {
                db.setFavorite(r.id, !r.favorite);
                loadData();
                Toast.makeText(this, r.favorite ? "Removed from favorites"
                        : "Added to favorites", Toast.LENGTH_SHORT).show();
                return true;
            } else if (id == R.id.pop_share) {
                Intent send = new Intent(Intent.ACTION_SEND);
                send.setType("text/plain");
                send.putExtra(Intent.EXTRA_TEXT, r.title + " - " + r.description);
                startActivity(Intent.createChooser(send, "Share recipe"));
                return true;
            }
            return false;
        });
        pm.show();
    }

    private void logout() {
        Intent i = new Intent(this, LoginActivity.class);
        i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(i);
    }
}