## 1.0.1

- Added fallback detection via native library presence (libpaxapijni.so) when PAX classes are not found.
- Updated Class.forName to disable class initialization

```kotlin
Class.forName("com.pax.dal.IDAL", false, classLoader)
```

Prevents unintended JNI loading and `UnsatisfiedLinkError` in multi-ClassLoader environments

**Native Library Check**

- Introduced filesystem-based detection without loading libraries.
- Scans standard paths: app libs, `/system/lib`, `/system_ext/lib`, `/vendor/lib`.

## 1.0.0

- Initial release
- Allows PAX SDK detection

