-keepattributes *Annotation*
-keep,includedescriptorclasses class com.cyberdunker.**$$serializer { *; }
-keepclassmembers class com.cyberdunker.** {
    *** Companion;
}
-keepclasseswithmembers class com.cyberdunker.** {
    kotlinx.serialization.KSerializer serializer(...);
}
