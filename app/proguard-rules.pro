# ============================================================
# VerThome - R8 / ProGuard Rules
# ============================================================

# Keep generic signatures and annotations.
# Important for Retrofit/Gson and other reflection-based code.
-keepattributes Signature
-keepattributes *Annotation*

# Keep useful information for Play Console crash stack traces.
-keepattributes SourceFile,LineNumberTable


# ============================================================
# RETROFIT
# ============================================================

# Keep Retrofit API interfaces.
-keep interface com.sourav.verthome.api.** { *; }

-dontwarn retrofit2.**


# ============================================================
# GSON / MODEL CLASSES
# ============================================================

# Your Retrofit/Gson model objects may be instantiated or
# populated through reflection, so keep these models.
-keep class com.sourav.verthome.model.** { *; }

-dontwarn com.google.gson.**


# ============================================================
# FIREBASE MODELS
# ============================================================

# Keep Feedback if Firebase/Gson converts data to this class.
-keep class com.sourav.verthome.Feedback { *; }


# IMPORTANT:
# If you have OTHER Firebase Realtime Database POJO/model
# classes outside com.sourav.verthome.model, add them individually.
#
# Example:
# -keep class com.sourav.verthome.User { *; }
# -keep class com.sourav.verthome.DeviceData { *; }


# ============================================================
# GLIDE
# ============================================================

-keep public class * extends com.bumptech.glide.module.AppGlideModule
-keep public class * extends com.bumptech.glide.annotation.GlideModule

-dontwarn com.bumptech.glide.**


# ============================================================
# GOOGLE PLAY SERVICES
# ============================================================

-dontwarn com.google.android.gms.internal.location.zze


# ============================================================
# REMOVE DEBUG LOGGING FROM RELEASE
# ============================================================

-assumenosideeffects class android.util.Log {
    public static *** d(...);
    public static *** v(...);
}


# ============================================================
# OPTIONAL - HIDE ORIGINAL SOURCE FILE NAME
# ============================================================

-renamesourcefileattribute SourceFile