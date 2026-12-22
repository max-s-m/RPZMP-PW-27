# Збереження моделей даних, позначених анотацією @Keep, при обфускації R8
-keep @androidx.annotation.Keep class * { *; }

# Видалення викликів Log.d/Log.v у release-збірці для безпеки та зменшення розміру
-assumenosideeffects class android.util.Log {
    public static int v(...);
    public static int d(...);
}