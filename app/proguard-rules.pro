# Add project specific ProGuard rules here.
# You can control the set of applied configuration files using the
# proguardFiles setting in build.gradle.
#
# For more details, see
#   http://developer.android.com/guide/developing/tools/proguard.html

# If your project uses WebView with JS, uncomment the following
# and specify the fully qualified class name to the JavaScript interface
# class:
#-keepclassmembers class fqcn.of.javascript.interface.for.webview {
#   public *;
#}

# Uncomment this to preserve the line number information for
# debugging stack traces.
#-keepattributes SourceFile,LineNumberTable

# If you keep the line number information, uncomment this to
# hide the original source file name.
#-renamesourcefileattribute SourceFile

# ---------- GENERAL RULES ----------

# Keep your app's main and login activities
-keep class com.natpac.myapp.MainActivity { *; }
-keep class com.natpac.myapp.LoginActivity { *; }

# Keep your custom root detection utility class
-keep class com.natpac.myapp.RootCheckUtil { *; }

-keep class android.Manifest$permission { *; }

########## XMLBEANS FIX ##########
# Keep XMLBeans classes
-keep class org.apache.xmlbeans.** { *; }

# Keep obfuscated XMLBeans-generated code packages
-keep class e9.** { *; }
-keep class o8.** { *; }
-keep class t9.** { *; }
-keep class a9.** { *; }

# Keep XMLBeans compiled schema resources
-keepresourcefiles **/*.xsb
-keepresourcefiles **/index.xsb
-keepresourcefiles **/schema/**.xsb

# Keep XMLBeans runtime-required attributes
-keepattributes *Annotation*
-keepattributes EnclosingMethod
-keepattributes Signature
-keepattributes InnerClasses
##################################

# Keep native method references (important for RootBeer and NDK)
-keepclasseswithmembernames class * {
    native <methods>;
}

# Keep all classes from the RootBeer library
-keep class com.scottyab.rootbeer.** { *; }

# Keep all classes from Google Play Integrity API
-keep class com.google.android.play.core.integrity.** { *; }

# Keep class members annotated with @JavascriptInterface (if using WebView JS)
-keepclassmembers class * {
    @android.webkit.JavascriptInterface <methods>;
}

# Optional: Keep Firebase (if you're using Firebase)
-keep class com.google.firebase.** { *; }

# Keep classes that use annotations or reflection
-keepattributes *Annotation*

# Optional: Keep logging methods (remove this if you want to strip logs)
-assumenosideeffects class android.util.Log {
    public static *** d(...);
    public static *** v(...);
    public static *** i(...);
    public static *** w(...);
    public static *** e(...);
}

# ---------- OPTIONAL / SAFE DEFAULTS ----------

# Don't warn about third-party libraries
-dontwarn org.jetbrains.**
-dontwarn com.google.firebase.**
-dontwarn com.scottyab.rootbeer.**

# Preserve line numbers for crash reporting
-keepattributes SourceFile,LineNumberTable
