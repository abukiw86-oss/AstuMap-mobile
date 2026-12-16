# ============================================
# ASTU Campus Map — R8 / ProGuard rules
# ============================================

# --- App data models (kotlinx.serialization) ---
# Keep model classes & their generated serializers intact.
-keep class com.astu.map.model.** { *; }
-keepclassmembers class com.astu.map.model.** { *; }
-keep,includedescriptorclasses class com.astu.map.**$$serializer { *; }

# --- Kotlinx Serialization runtime ---
-keepattributes *Annotation*, InnerClasses, Signature, RuntimeVisibleAnnotations, RuntimeVisibleParameterAnnotations, AnnotationDefault
-dontnote kotlinx.serialization.**
-dontwarn kotlinx.serialization.**

# --- Kotlin ---
-dontwarn kotlin.**
-dontwarn kotlinx.coroutines.**

# --- OSMDroid map engine (full keep: large but critical for rendering) ---
-keep class org.osmdroid.** { *; }
-dontwarn org.osmdroid.**

# --- OkHttp / Okio ---
-dontwarn okhttp3.**
-dontwarn okio.**
-keepnames class okhttp3.internal.publicsuffix.PublicSuffixDatabase

# --- Google Play Services Location ---
-dontwarn com.google.android.gms.**

# --- Misc library warnings that are safe to ignore ---
-dontwarn javax.annotation.**
-dontwarn org.bouncycastle.**
-dontwarn org.conscrypt.**
-dontwarn org.slf4j.**

# --- Preserve line numbers for readable crash reports ---
-keepattributes SourceFile, LineNumberTable
-renamesourcefileattribute SourceFile
