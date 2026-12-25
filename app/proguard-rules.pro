# Add project specific ProGuard rules here.
# By default, the flags in this file are appended to flags specified
# in the Android SDK's proguard-android-optimize.txt file.

# The activities, views and game classes are referenced from the Android manifest
# and from XML layouts, so keep their names if minification is ever enabled.
-keep class com.example.whackamole.** { *; }
