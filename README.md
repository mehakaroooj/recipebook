# RecipeBook
Android recipe book app (Java + XML) with common authentication and dashboard screens.

## Features
- Splash, Login, Register, Forgot Password, Reset Password, Dashboard and Profile screens
- Input validation (email format, password length, password match)
- Dashboard grid with Recipes, Categories, Favorites, Shopping List, Meal Planner and Profile
- Light and dark mode using values-night resources
- LinearLayout, GridLayout and ConstraintLayout
- Simulated authentication (test login: chef@test.com / 123456)

## Navigation Flow
Splash -> Login -> Dashboard -> Profile -> Logout (back to Login)
Login -> Register -> Login
Login -> Forgo
## Assignment 3 Features
- **Data source:** SQLite database (`RecipeDb`) with 8 pre-loaded recipes
- **Adapter:** Custom `RecipeAdapter` (extends ArrayAdapter) displaying recipes in a ListView
- **Tabs:** All Recipes and Favorites (TabLayout)
- **Navigation Drawer:** Dashboard, Recipes, Favorites, Profile, Logout
- **Options Menu:** Refresh list, About, Logout
- **Context Menu:** long press a recipe to Edit title or Delete
- **Popup Menu:** the ⋮ button on each recipe to Add/Remove favorite or Share

## Navigation Flow (Assignment 3)
Dashboard -> Recipes card -> Recipes screen (drawer + tabs + list)
Drawer -> Dashboard / Recipes / Favorites / Profile / Logoutt Password -> Reset Password -> Login

## Assignment 4 Features
- **Offline support (SharedPreferences):** "Remember me" on the Login screen saves the email locally
- **Offline support (SQLite):** recipes are stored in a local SQLite database and shown even without internet
- **Web service:** recipes are fetched from the TheMealDB REST API (tested first in Postman) using HttpURLConnection and JSON parsing
- **Cloud/external sync:** Options menu -> "Sync online recipes" downloads recipes from the API and saves them into SQLite
- **WebView:** mini browser screen (address bar + Go button) opened from the navigation drawer

## Navigation Flow (Assignment 4)
Recipes screen -> Options menu -> Sync online recipes (API -> SQLite -> list)
Recipes screen -> Drawer -> Web Browser (WebView)
Login -> Remember me (SharedPreferences) -> Dashboard