# injaz 3.2 — reconstructed Android project

Rebuilt from `injaz-3.2-7491ad08.apk` (the user's app «انجاز»). Package `me.skepr.quicktask`,
versionName 3.2, versionCode 23. This is a **reconstruction**, not the original source: the
original was written in Kotlin and compiled; what you have here is Java produced by a decompiler
and then repaired until it compiles, plus resources decoded from the binary.

It builds and produces an installable APK. It has **not** been run on a device or emulator, so
runtime behaviour is unverified beyond what the bytecode says.

---

## Build

Requirements: JDK 17, Android SDK with platform 34 and build-tools 34.0.0.

```
./gradlew assembleDebug          # or: gradle assembleDebug
# output: app/build/outputs/apk/debug/app-debug.apk
```

`local.properties` points at the SDK used here (`sdk.dir=/tmp/android-sdk`); change it to your own.
A debug APK is signed with the debug key, so it installs, but it cannot replace a copy of the app
installed from the Play Store (different signing key).

Build config (taken from the APK itself, `apktool.yml` `sdkInfo`/`versionInfo`):

| setting | value |
| --- | --- |
| applicationId / namespace | `me.skepr.quicktask` |
| compileSdk | 34 |
| minSdk | 26 |
| targetSdk | 34 |
| versionCode / versionName | 23 / 3.2 |

Toolchain: AGP 8.1.4, Gradle 8.4, Java 11 source/target. The only dependency is
`org.jetbrains.kotlin:kotlin-stdlib:2.0.21`, needed because the decompiled Java still calls Kotlin
runtime helpers (`Intrinsics`, `RangesKt`, `CollectionsKt`, …). There is no AndroidX: the original
app uses framework classes only.

## What came from where

| part | provenance |
| --- | --- |
| `app/src/main/res/**` | apktool 2.9.3 decode of the APK. Recompiled values are byte-identical to the original (`aapt2 dump resources` diff is empty). |
| `app/src/main/assets/editor.html` | copied verbatim from the APK. |
| `app/src/main/AndroidManifest.xml` | apktool output, with only `package=`, `compileSdkVersion*` and `platformBuildVersion*` attributes removed (AGP 8 takes those from Gradle). |
| `app/src/main/java/**` | jadx 1.5.1 (`--show-bad-code`) decompilation of `classes.dex`, then repaired (see below). CFR 0.152 was used as a second opinion on methods jadx mangled. |

The 46 Java files in `me.skepr.quicktask` are the whole app. Kotlin stdlib classes that were
bundled in the dex were dropped; the stdlib is a Gradle dependency instead.

## Repairs applied to the decompiler output

These are the places where the Java is not a straight transcription. Each is mechanical and
reviewable, but they are reconstructions.

1. **Kotlin `Result` (inline class).** jadx emits `Result.m4constructorimpl(...)` / `Result.INSTANCE`,
   which are not real Java symbols. All such sites became plain `try/catch` that swallows the
   failure, which is what `runCatching { }.getOrNull()` did. Affected: `BubbleService`
   (`onTouch` move handler, `animateX`, `snapToEdge`, `onDestroy`).
2. **Kotlin `$default` synthetic stubs.** The dex calls e.g. `StringsKt.contains$default(...)`. Those
   stubs are synthetic and invisible to javac. 206 call sites were rewritten to the real overloads
   (`contains(cs, other, false)`, `substringAfterLast(s, d, s)`, `FilesKt.readText(f, UTF_8)`, …).
3. **Data-class getters.** jadx renamed `component1()` to `getName()` when it saw the getter, which
   collided with the real getter. Renamed back to `componentN()`.
4. **`X.this` inside lambdas.** jadx wrote `Function1.this`, `NoteActivity.this`, `Ref.BooleanRef.this`
   inside anonymous classes where the enclosing instance is a captured parameter. Each was rewritten
   to the captured variable (`onChoice`, `noteActivity`, `booleanRef`, …).
5. **Checked exceptions.** Kotlin ignores them; Java does not. `Prefs` gained a small `jput()` helper
   around `JSONObject.put`, `NoteActivity` wraps `URLDecoder.decode` in try/catch.
6. **`Random.INSTANCE`** is not a thing; Kotlin's object is `kotlin.random.Random.Default`.
7. **Hand-fixed decompiler artifacts** (marked `RECONSTRUCTED` in the code):
   - `NoteActivity` line ~949: jadx emitted `?? r1 = noteActivity.status;` (illegal token).
   - `NoteActivity` `toggleRecord$lambda$70`: jadx declared a local `final boolean z` and reassigned
     it; a duplicated dead `post(...)` block was removed.
   - `Md.java` callout switch: jadx kept only the `important` arm and the default; the other arms were
     empty `break`s. The label now defaults to `ℹ ملاحظة` (see gaps below).
   - `Scanner.scan`: jadx lost the register holding the neighbour count in a log line, dropped a
     `Throwable` declaration and captured loop counters in inner classes; all patched.
   - `Vault.write`: one local was typed `OutputStream` but used as a `Cursor` in the lookup branch;
     split into `cursorRoot`.
   - `GraphView.draw`: jadx lost the list register in the angle calculation; it now divides by
     `neighbors.size()`.
   - `CalendarActivity.insertEvent`: the `long r2` holding the calendar id was dropped.
   - `SettingsFile.render`: unreachable `break` removed; `isBlank` argument restored.
   - `TasksActivity`, `NotesActivity`, `QuickAddActivity`, `HabitsFile`: uninitialised locals and
     captured-non-final locals fixed.

## Known gaps and non-faithful spots

- **It is Java, not Kotlin.** `@Metadata` annotations survive but mean nothing. Behaviour should be
  the same, but the source does not look like the original and any future work on it is on the
  decompiled shape (e.g. `$lambda$` static helpers instead of lambdas).
- **`Md.java` callout switch** lost its non-`important` arms; every callout other than `important`
  renders `ℹ ملاحظة`. If the original had other callout types (warning/tip/etc.), they are gone.
- **`GraphView.draw`** angle divisor was recovered by judgement (`neighbors.size()`); if the original
  used the capped count (`min(size, 10)`), spoke positions will differ slightly.
- **`Scanner.scan`** is the most heavily restructured method (jadx reported "code restructure failed"
  twice). The directory walk, skip list, progress reporting and index write are all present, but the
  control flow is a repaired version of the decompiler's output rather than a clean rewrite.
- **`try/finally` around `CloseableKt.closeFinally`** is approximate in several places: jadx produced
  empty `finally` blocks where the original had `use { }`. Resources are still closed on the normal
  path; an exception mid-read may leak a cursor/stream in a way the original would not.
- **Not run.** No device or emulator here. The APK installs and the manifest/resources match the
  original, but nothing has exercised the bubble, the vault sync or the widgets at runtime.
- Widgets (`TodayWidgetProvider`, `QuickAddWidgetProvider`), the WebView note editor, the SAF vault
  sync and the speech recogniser all came through the decompiler and are unverified.

## Verification performed

- `gradle assembleDebug` succeeds; `app/build/outputs/apk/debug/app-debug.apk` (~1.1 MB) is produced.
- `aapt2 dump badging` on both APKs: package, versionCode, versionName, minSdk, targetSdk,
  permissions, activities, services, receivers and features are identical. The only difference is
  `application-debuggable` (this is a debug build).
- `aapt2 dump resources`: all 273 resources present, and the compiled values are identical to the
  original APK.
- `javac` against `android.jar` 34 + kotlin-stdlib: 0 errors, 265 classes.

## Layout

```
app/src/main/AndroidManifest.xml
app/src/main/java/me/skepr/quicktask/   46 files: activities, BubbleService, Vault, widgets, …
app/src/main/res/                       drawable, layout, values, values-night, xml, mipmap, anim
app/src/main/assets/editor.html
prebuilt/app-debug.apk                  the APK produced by the build above
```
