# Fix Hilt Annotation Error in MainActivity

The build error `[Hilt] @EntryPoint com.example.subscriptionshield.MainActivity must also be annotated with @InstallIn` was caused by using the wrong Hilt annotation on `MainActivity`.

In Hilt, Android components like Activities, Fragments, and Services should be annotated with `@AndroidEntryPoint` to enable dependency injection. `@EntryPoint` is reserved for classes where Hilt cannot inject dependencies directly (like non-Hilt classes).

## Changes Made

### [MainActivity.kt](file:///C:/All App/SubscriptionShield/app/src/main/java/com/example/subscriptionshield/MainActivity.kt)

- Replaced `import dagger.hilt.EntryPoint` with `import dagger.hilt.android.AndroidEntryPoint`.
- Replaced the `@EntryPoint` annotation on `MainActivity` with `@AndroidEntryPoint`.

```diff
-import dagger.hilt.EntryPoint
+import dagger.hilt.android.AndroidEntryPoint

-@EntryPoint
+@AndroidEntryPoint
 class MainActivity : ComponentActivity() {
```

## Verification Results

### Automated Tests
- Successfully ran `./gradlew :app:kspDebugKotlin`, which previously failed with the reported error.

> [!TIP]
> Always use `@AndroidEntryPoint` for standard Android components (Activity, Fragment, View, Service, BroadcastReceiver) when using Hilt. Use `@EntryPoint` only when you need to access dependencies in a non-standard Hilt class.
