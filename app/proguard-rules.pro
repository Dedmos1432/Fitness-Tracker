# Правила ProGuard/R8 для release-сборки.

# Сохраняем имена полей сериализуемых data-классов, которые читает Room через reflection-подобные
# обращения (generated-код использует их по имени) — иначе R8 может переименовать колонки.
-keepclassmembers class ru.dedmos.fitnesstracker.data.local.entity.** { *; }

# Enum'ы конвертируются по имени константы, а `valueOf` работает по строке — имена должны сохраниться.
-keepclassmembers enum ru.dedmos.fitnesstracker.domain.** {
    public static **[] values();
    public static ** valueOf(java.lang.String);
}

# Hilt/Dagger генерирует код, который R8 обычно разбирает сам, но предупреждения лучше отключить.
-dontwarn dagger.hilt.**

# MapLibre использует JNI и reflection — без этого карта падает в release.
-keep class org.maplibre.** { *; }
-dontwarn org.maplibre.**

# Play Services Location обращается к классам через reflection.
-keep class com.google.android.gms.location.** { *; }
-dontwarn com.google.android.gms.**

# Информация для читаемых стектрейсов из отчётов о падениях.
-keepattributes SourceFile,LineNumberTable
-renamesourcefileattribute SourceFile
