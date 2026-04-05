# 🍽️ RecipeHub

A fully functional Android Recipe App built with **Java** and **MVVM Architecture**, powered by [TheMealDB API](https://www.themealdb.com/api.php).

---

## 📱 Screenshots

| Home Screen | Detail Screen | Search Screen | Saved Screen |
|---|---|---|---|
| Random meal, categories, popular meals | Full meal details + YouTube | Search meals by name | Saved meals with delete |

---

## ✨ Features

- 🎲 **Random Meal of the Day** — discover a new recipe every time you open the app
- 🗂️ **Browse by Category** — horizontal scrollable category list
- 🍳 **Popular Meals Grid** — meals filtered by selected category
- 🔍 **Search Meals** — real-time search by meal name
- ❤️ **Save Recipes** — save your favourite meals for offline access
- 🗑️ **Delete Saved Meals** — long press to delete with confirmation dialog
- ▶️ **Watch on YouTube** — open recipe tutorial directly in YouTube
- 📵 **Offline Support** — saved meals available without internet

---

## 🏗️ Architecture

This app follows **MVVM (Model-View-ViewModel)** architecture pattern:

```
UI (Fragment)
     ↕  observes LiveData
ViewModel
     ↕  calls methods
Repository  ←——— Single Source of Truth
    ↙           ↘
Network          Database
(Retrofit)       (Room)
```

---

## 📁 Project Structure

```
com.example.recipeapp
│
├── model/
│   ├── MealModel.java           ← single meal object (Room Entity)
│   ├── MealResponse.java        ← API wrapper for meals list
│   ├── MealCategory.java        ← single category object
│   └── CategoryResponse.java   ← API wrapper for categories list
│
├── network/
│   ├── ApiService.java          ← Retrofit endpoints
│   └── RetrofitInstance.java   ← Retrofit singleton
│
├── database/
│   ├── MealDao.java             ← Room DAO (insert, delete, getAll)
│   └── MealDatabase.java       ← Room database singleton
│
├── repository/
│   └── MealRepository.java     ← single source of truth
│
├── ui/
│   ├── home/
│   │   ├── HomeFragment.java
│   │   └── HomeViewModel.java
│   ├── search/
│   │   ├── SearchFragment.java
│   │   └── SearchViewModel.java
│   ├── detail/
│   │   ├── DetailFragment.java
│   │   └── DetailViewModel.java
│   └── saved/
│       ├── SavedFragment.java
│       └── SavedViewModel.java
│
├── adapter/
│   ├── MealAdapter.java         ← grid meal list (reused everywhere)
│   └── CategoryAdapter.java    ← horizontal category list
│
└── MainActivity.java
```

---

## 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| **Java** | Primary programming language |
| **MVVM** | Architecture pattern |
| **Retrofit** | Network calls to TheMealDB API |
| **Gson** | JSON to Java object conversion |
| **Room** | Local database for saved meals |
| **LiveData** | Reactive data observation |
| **ViewModel** | Survive configuration changes |
| **Glide** | Image loading from URLs |
| **Navigation Component** | Fragment navigation + back stack |
| **ViewBinding** | Safe view access without findViewById |
| **Material Components** | Professional UI components |

---

## 🌐 API Endpoints

Base URL: `https://www.themealdb.com/api/json/v1/1/`

| Endpoint | Description |
|---|---|
| `random.php` | Get a random meal |
| `search.php?s={name}` | Search meals by name |
| `lookup.php?i={id}` | Get meal details by ID |
| `categories.php` | Get all categories |
| `filter.php?c={category}` | Get meals by category |

---

## 📦 Dependencies

```gradle
// Retrofit
implementation 'com.squareup.retrofit2:retrofit:2.9.0'
implementation 'com.squareup.retrofit2:converter-gson:2.9.0'

// Room
implementation 'androidx.room:room-runtime:2.6.1'
annotationProcessor 'androidx.room:room-compiler:2.6.1'

// ViewModel + LiveData
implementation 'androidx.lifecycle:lifecycle-viewmodel:2.7.0'
implementation 'androidx.lifecycle:lifecycle-livedata:2.7.0'

// Glide
implementation 'com.github.bumptech.glide:glide:4.16.0'

// Navigation Component
implementation 'androidx.navigation:navigation-fragment:2.7.6'
implementation 'androidx.navigation:navigation-ui:2.7.6'
```

---

## 🚀 Getting Started

1. Clone the repository
```bash
git clone https://github.com/yourusername/RecipeHub.git
```

2. Open in **Android Studio**

3. Add internet permission in `AndroidManifest.xml`:
```xml
<uses-permission android:name="android.permission.INTERNET"/>
```

4. Build and run on emulator or physical device (min SDK 21)

---

## 🎨 Color Scheme

| Color | Hex | Usage |
|---|---|---|
| Primary | `#FF6B35` | Toolbar, buttons, accents |
| Secondary | `#FFB347` | Highlights |
| Background | `#FFF8F0` | App background |
| Text | `#1A1A1A` | Primary text |
| Gray | `#888888` | Subtitle text |

---

## 🧠 Concepts Learned

This project was built step by step as a learning journey. Here are the key concepts learned through questions and exploration:

### 1. MVVM Architecture
- Understood why each layer exists and what single responsibility each one has
- Learned why UI should never directly fetch data
- Understood how data flows from API → Repository → ViewModel → Fragment

### 2. Room Database Internals
- Learned why `MealDatabase` is `abstract` — Room generates the implementation at compile time
- Understood why `mealDao()` is an abstract method — Room connects DAO to Database automatically
- Learned why DAO needs the Database object — DAO uses the database connection internally to run SQL
- Discovered generated files like `MealDatabase_Impl` and `MealDao_Impl`

### 3. Retrofit and Gson
- Learned that Gson does NOT use constructors — it uses reflection to fill fields
- Understood why `@SerializedName` is needed to map JSON keys to Java field names
- Learned difference between `@Entity` classes (stored in Room) vs plain model classes

### 4. LiveData and Observers
- Understood why `MutableLiveData` is kept private and `LiveData` is exposed publicly
- Learned that `getViewLifecycleOwner()` prevents memory leaks in Fragments
- Understood how Room returns `LiveData` directly — no manual `setValue()` needed

### 5. RecyclerView and Adapters
- Learned why adapters start with empty lists — data arrives asynchronously
- Understood the role of `notifyDataSetChanged()` when data updates
- Learned difference between click listener and long click listener

### 6. Lambda Expressions
- Understood that lambda parameters are NOT class names — just variable names
- Learned that lambda code runs LATER when triggered, not immediately
- Understood how click listener lambdas work as callbacks

### 7. Navigation Component
- Learned how `nav_graph.xml` acts as a map of the app with IDs as addresses
- Understood why bottom nav IDs must match fragment IDs in nav_graph
- Learned how `popUpTo` cleans back stack before navigating
- Understood difference between `popUpToInclusive = true` and `false`
- Learned modern back press handling with `OnBackPressedCallback`

### 8. Singleton Pattern
- Understood why RetrofitInstance and MealDatabase use Singleton
- Learned that one instance saves memory and ensures consistency

### 9. Package Structure
- Learned to group by feature not by type
- Understood why `HomeFragment` and `HomeViewModel` belong in same package

### 10. Room Conflict Strategy
- Learned `OnConflictStrategy.REPLACE` prevents crashes on duplicate inserts
- Understood why saving an already saved meal caused crashes

---

## 👨‍💻 Author

Built with ❤️ as a learning project to master Android MVVM Architecture in Java.

---

## 📄 License

This project is open source and available under the [MIT License](LICENSE).
