# Keep model/data classes used by Gson, Room and persisted profile serialization.
-keep class com.example.vpn.model.** { *; }
-keep class com.example.vpn.data.** { *; }

# Keep tunnel engines and service bridge classes that may be accessed indirectly.
-keep class com.example.vpn.tunnel.** { *; }
-keep class hev.htproxy.** { *; }

# Preserve native method names and members used through JNI.
-keepclasseswithmembernames,includedescriptorclasses class * {
    native <methods>;
}

# Preserve runtime annotations/signatures used by Android and libraries.
-keepattributes *Annotation*,Signature,InnerClasses,EnclosingMethod

# Gson may use generic signatures and annotated fields during JSON parsing.
-keepclassmembers class * {
    @com.google.gson.annotations.SerializedName <fields>;
}
