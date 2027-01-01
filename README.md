# انجاز 3.2 — مشروع أندرويد معاد بناؤه

اتبنى من جديد من ملف `injaz-3.2-7491ad08.apk` (تطبيق «انجاز»). الحزمة `me.skepr.quicktask`، versionName 3.2، versionCode 23.

**ده إعادة بناء، مش الكود الأصلي.** الكود الأصلي كان مكتوب بـKotlin واترجّم (compile)، واللي موجود هنا Java طالعة من مفكّك أكواد (decompiler) واتصلحت لحد ما بقت تترجم وتتبني، مع موارد (resources) اتفكّت من الملف التنفيذي.

المشروع بيتبني وبيطلع APK يتركب على الجهاز. **بس متجربش على جهاز أو محاكي**، فسلوكه وقت التشغيل غير متحقق منه إلا من اللي البايت كود بيقوله.

## البناء

المتطلبات: JDK 17، وAndroid SDK فيه platform 34 وbuild-tools 34.0.0.

```bash
./gradlew assembleDebug          # أو: gradle assembleDebug
# الناتج: app/build/outputs/apk/debug/app-debug.apk
```

ملف `local.properties` بيشاور على الـSDK اللي اتبنى بيه (`sdk.dir=/tmp/android-sdk`)؛ غيّره لمكان الـSDK عندك. الـAPK بتاع الديبج بيتوقّع بمفتاح الديبج، يعني يتركب على الجهاز، بس **مش هيعرف يستبدل نسخة متثبتة من متجر Play** لأن مفتاح التوقيع مختلف.

إعدادات البناء (مأخوذة من الـAPK نفسه، من `apktool.yml` في `sdkInfo` و`versionInfo`):

| الإعداد | القيمة |
| --- | --- |
| applicationId / namespace | `me.skepr.quicktask` |
| compileSdk | 34 |
| minSdk | 26 |
| targetSdk | 34 |
| versionCode / versionName | 23 / 3.2 |

الأدوات: AGP 8.1.4، Gradle 8.4، Java 11 source/target. الاعتماد الوحيد `org.jetbrains.kotlin:kotlin-stdlib:2.0.21`، لأنه الكود المفكوك لسه بينادي مساعدات Kotlin runtime (`Intrinsics` و`RangesKt` و`CollectionsKt` وغيرها). مفيش AndroidX: التطبيق الأصلي بيستخدم كلاسات framework بس.

## إيه اللي جه من فين

| الجزء | مصدره |
| --- | --- |
| `app/src/main/res/**` | فك بـapktool 2.9.3 من الـAPK. القيم المترجمة مطابقة للأصل بايت ببايت (فرق `aapt2 dump resources` فاضي). |
| `app/src/main/assets/editor.html` | منقول حرفياً من الـAPK. |
| `app/src/main/AndroidManifest.xml` | ناتج apktool، اتشالت منه بس خصائص `package=` و`compileSdkVersion*` و`platformBuildVersion*` (AGP 8 بياخدها من Gradle). |
| `app/src/main/java/**` | فك بـjadx 1.5.1 (`--show-bad-code`) لـ`classes.dex`، وبعدين اتصحح (شوف تحت). CFR 0.152 اتستخدم كرأي تاني في الدوال اللي jadx خربها. |

الـ46 ملف Java في `me.skepr.quicktask` هما التطبيق كله. كلاسات Kotlin stdlib اللي كانت متحزمة في الـdex اتشالت، والstdlib بقى اعتماد Gradle.

## التصحيحات اللي اتعملت على ناتج المفكك

دي المواضع اللي الـJava فيها مش نقل حرفي. كل واحد منها ميكانيكي وقابل للمراجعة، بس كله إعادة بناء:

1. **Kotlin `Result` (inline class).** jadx بيطلع `Result.m4constructorimpl(...)` و`Result.INSTANCE`، ودي رموز Java مش حقيقية. كل المواضع دي بقت `try/catch` عادي بيبلع الفشل، وده اللي `runCatching { }.getOrNull()` كان بيعمله. المتأثر: `BubbleService` (معالج الحركة في `onTouch`، `animateX`، `snapToEdge`، `onDestroy`).
2. **دوال `$default` الصناعية في Kotlin.** الـdex بينادي مثلاً `StringsKt.contains$default(...)`، ودي دوال صناعية مش ظاهرة لـjavac. 206 مواضع اتعادت كتابتها للـoverloads الحقيقية (`contains(cs, other, false)`، `substringAfterLast(s, d, s)`، `FilesKt.readText(f, UTF_8)`، إلخ).
3. **getters كلاسات البيانات.** jadx سمّى `component1()` بـ`getName()` لما شاف الـgetter، فبقى بيتعارض مع الـgetter الحقيقي. رجعت لـ`componentN()`.
4. **`X.this` جوه اللامبدا.** jadx كتب `Function1.this` و`NoteActivity.this` و`Ref.BooleanRef.this` جوه كلاسات مجهولة والمثيل المحيط فيها باراميتر متقبض. كل واحد اتعاد كتابته للمتغير المتقبض (`onChoice`، `noteActivity`، `booleanRef`، إلخ).
5. **الاستثناءات المفحوصة (checked).** Kotlin بيتجاهلها وJava لأ. `Prefs` خد مساعد صغير `jput()` حوالين `JSONObject.put`، و`NoteActivity` بيلف `URLDecoder.decode` في try/catch.
6. **`Random.INSTANCE`** مش موجود؛ الكائن في Kotlin هو `kotlin.random.Random.Default`.
7. **آثار مفكك اتصلحت بإيدي** (معلّمة `RECONSTRUCTED` في الكود):
   - `NoteActivity` سطر ~949: jadx طلع `?? r1 = noteActivity.status;` (توكن غير قانوني).
   - `NoteActivity` في `toggleRecord$lambda$70`: jadx عرّف متغير محلي `final boolean z` وأعاد تعيينه؛ وبلوك `post(...)` ميت مكرر اتشال.
   - `Md.java` في switch الـcallout: jadx ساب بس فرع `important` والافتراضي، والباقي `break` فاضية. اللابل بقى افتراضي `ℹ ملاحظة` (شوف الفجوات تحت).
   - `Scanner.scan`: jadx ضيّع الـregister اللي فيه عدد الجيران في سطر log، وشال تعريف `Throwable`، وقبض عدادات اللوب في كلاسات داخلية؛ كله اتصحح.
   - `Vault.write`: متغير محلي متعرّف `OutputStream` بس مستخدم كـ`Cursor` في فرع البحث؛ اتفصل لـ`cursorRoot`.
   - `GraphView.draw`: jadx ضيّع register القائمة في حساب الزاوية؛ دلوقتي بيقسم على `neighbors.size()`.
   - `CalendarActivity.insertEvent`: الـ`long r2` اللي فيه معرّف التقويم كان ضايع.
   - `SettingsFile.render`: `break` غير قابل للوصول اتشال؛ وباراميتر `isBlank` رجع.
   - `TasksActivity` و`NotesActivity` و`QuickAddActivity` و`HabitsFile`: متغيرات محلية من غير تهيئة ومتغيرات متقبضة مش final اتصححت.

## الفجوات والمواضع غير المطابقة للأصل

- **دي Java مش Kotlin.** تعليقات `@Metadata` لسه موجودة بس مالها معنى. السلوك المفروض زي الأصل، بس الكود مش شبه الأصل، وأي شغل مستقبلي عليه هيكون على الشكل المفكوك (مثلاً دوال `$lambda$` ثابتة بدل اللامبدا).
- **switch الـcallout في `Md.java`** ضاع منه كل الفروع غير `important`؛ أي callout غير `important` بيظهر `ℹ ملاحظة`. لو الأصل كان فيه أنواع تانية (تحذير/تنبيه/إلخ) فهي ضاعت.
- **`GraphView.draw`**: مقسوم الزاوية اترجع بالحكم (`neighbors.size()`)؛ لو الأصل كان بيستخدم العدد المحدود (`min(size, 10)`) فأماكن الأذرع هتختلف شوية.
- **`Scanner.scan`** أكتر دالة اتعادت هيكلتها (jadx قال "code restructure failed" مرتين). المشي على المجلدات وقائمة التخطي وتقرير التقدم وكتابة الفهرس كلهم موجودين، بس مسار التحكم نسخة مصححة من ناتج المفكك مش إعادة كتابة نضيفة.
- **`try/finally` حوالين `CloseableKt.closeFinally`** تقريبي في كذا مكان: jadx طلع بلوكات `finally` فاضية في مواضع الأصل كان فيها `use { }`. الموارد لسه بتتقفل في المسار العادي، لكن استثناء في نص القراءة ممكن يسيب cursor أو stream مفتوح بطريقة الأصل ما كانش بيعملها.
- **متجربش.** مفيش جهاز ولا محاكي هنا. الـAPK بيتركب والmanifest والموارد مطابقين للأصل، بس مفيش حاجة جرّبت الفقاعة أو مزامنة الخزنة أو الودجات وقت التشغيل.
- الودجات (`TodayWidgetProvider` و`QuickAddWidgetProvider`)، ومحرر الملاحظات بالـWebView، ومزامنة الخزنة عبر SAF، والتعرّف على الكلام، كلهم عدوّا من المفكك وغير متحقق منهم.

## التحقق اللي اتعمل

- `gradle assembleDebug` بينجح وبيطلع `app/build/outputs/apk/debug/app-debug.apk` (حوالي 1.1 ميجا).
- `aapt2 dump badging` على الـAPK الأصلي والمبني: الحزمة وversionCode وversionName وminSdk وtargetSdk والأذونات والأنشطة والخدمات والمستقبلات والميزات كلهم متطابقين. الفرق الوحيد `application-debuggable` (لأن ده build ديبج).
- `aapt2 dump resources`: كل الـ273 مورد موجودين، والقيم المترجمة مطابقة للأصل.
- `javac` على `android.jar` 34 مع kotlin-stdlib: صفر أخطاء، 265 كلاس.

## الإصدارات (GitHub Actions)

- كل push على الفرع الافتراضي **بيبني بس** (`./gradlew assembleRelease`) ومش بينشر أي إصدار.
- الإصدار بيتعمل بس لما تطلبه بنفسك: تشغيل يدوي من تبويب Actions (`workflow_dispatch`)، أو push لـtag بيبدأ بـ`v`.
- قيم التوقيع اختيارية كـsecrets: `INJAZ_STORE_FILE` (base64)، `INJAZ_STORE_PASSWORD`، `INJAZ_KEY_ALIAS`، `INJAZ_KEY_PASSWORD`. لو موجودة بيتوقّع الـAPK بـ`apksigner`، ولو مش موجودة بيطلع غير موقّع والـworkflow بيفضل أخضر.
- مفيش رفع نسخة تلقائي عند أي تعديل، ومفيش تغيير لرقم النسخة من الـworkflow.

## التخطيط

```
app/src/main/AndroidManifest.xml
app/src/main/java/me/skepr/quicktask/   46 ملف: أنشطة، BubbleService، Vault، ودجات، …
app/src/main/res/                       drawable, layout, values, values-night, xml, mipmap, anim
app/src/main/assets/editor.html
prebuilt/app-debug.apk                  الـAPK اللي طلع من البناء اللي فوق
```
