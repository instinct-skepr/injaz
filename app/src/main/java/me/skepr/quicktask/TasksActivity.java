package me.skepr.quicktask;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.provider.Settings;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: TasksActivity.kt */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0014J\u0010\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\b\u0010\u001a\u001a\u00020\u0014H\u0014J\b\u0010\u001b\u001a\u00020\u0014H\u0002J\b\u0010\u001c\u001a\u00020\u0014H\u0002J\b\u0010\u001d\u001a\u00020\u0014H\u0002J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u000eH\u0002J \u0010!\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010#\u001a\u00020$H\u0002J \u0010%\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010&\u001a\u00020$H\u0002J\b\u0010'\u001a\u00020\u001fH\u0002J\u0010\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020)H\u0002J\b\u0010+\u001a\u00020\u0014H\u0014R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u0012X\u0082\u0004¢\u0006\u0002\n\u0000"}, d2 = {"Lme/skepr/quicktask/TasksActivity;", "Lme/skepr/quicktask/BaseActivity;", "<init>", "()V", "io", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "Ljava/util/concurrent/ExecutorService;", "prefs", "Lme/skepr/quicktask/Prefs;", "cards", "Landroid/widget/LinearLayout;", "data", "", "Lme/skepr/quicktask/TasksActivity$CatData;", "expanded", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "showStartupError", "e", "", "onResume", "refresh", "renderFromCache", "render", "card", "Landroid/view/View;", "cd", "taskRow", "task", "done", "", "toggle", "wasDone", "emptyState", "dp", "", "v", "onDestroy", "CatData"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final class TasksActivity extends BaseActivity {
    private LinearLayout cards;
    private Prefs prefs;
    private final ExecutorService io = Executors.newSingleThreadExecutor();
    private List<CatData> data = CollectionsKt.emptyList();
    private final HashSet<String> expanded = new HashSet<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TasksActivity.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003J?\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011"}, d2 = {"Lme/skepr/quicktask/TasksActivity$CatData;", "", "cat", "Lme/skepr/quicktask/Category;", "open", "", "", "done", "error", "<init>", "(Lme/skepr/quicktask/Category;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "getCat", "()Lme/skepr/quicktask/Category;", "getOpen", "()Ljava/util/List;", "getDone", "getError", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final /* data */ class CatData {
        private final Category cat;
        private final List<String> done;
        private final String error;
        private final List<String> open;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CatData copy$default(CatData catData, Category category, List list, List list2, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                category = catData.cat;
            }
            if ((i & 2) != 0) {
                list = catData.open;
            }
            if ((i & 4) != 0) {
                list2 = catData.done;
            }
            if ((i & 8) != 0) {
                str = catData.error;
            }
            return catData.copy(category, list, list2, str);
        }

        /* renamed from: component1, reason: from getter */
        public final Category component1() {
            return this.cat;
        }

        public final List<String> component2() {
            return this.open;
        }

        public final List<String> component3() {
            return this.done;
        }

        /* renamed from: component4, reason: from getter */
        public final String component4() {
            return this.error;
        }

        public final CatData copy(Category cat, List<String> open, List<String> done, String error) {
            Intrinsics.checkNotNullParameter(cat, "cat");
            Intrinsics.checkNotNullParameter(open, "open");
            Intrinsics.checkNotNullParameter(done, "done");
            return new CatData(cat, open, done, error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CatData)) {
                return false;
            }
            CatData catData = (CatData) other;
            return Intrinsics.areEqual(this.cat, catData.cat) && Intrinsics.areEqual(this.open, catData.open) && Intrinsics.areEqual(this.done, catData.done) && Intrinsics.areEqual(this.error, catData.error);
        }

        public int hashCode() {
            int hashCode = ((((this.cat.hashCode() * 31) + this.open.hashCode()) * 31) + this.done.hashCode()) * 31;
            String str = this.error;
            return hashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "CatData(cat=" + this.cat + ", open=" + this.open + ", done=" + this.done + ", error=" + this.error + ')';
        }

        public CatData(Category cat, List<String> open, List<String> done, String str) {
            Intrinsics.checkNotNullParameter(cat, "cat");
            Intrinsics.checkNotNullParameter(open, "open");
            Intrinsics.checkNotNullParameter(done, "done");
            this.cat = cat;
            this.open = open;
            this.done = done;
            this.error = str;
        }

        public final Category getCat() {
            return this.cat;
        }

        public final List<String> getOpen() {
            return this.open;
        }

        public final List<String> getDone() {
            return this.done;
        }

        public final String getError() {
            return this.error;
        }
    }

    @Override // me.skepr.quicktask.BaseActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            this.prefs = new Prefs(this);
            setContentView(R.layout.activity_tasks);
            this.cards = (LinearLayout) findViewById(R.id.cards);
            BottomBar.INSTANCE.wire(this, BottomBar.TASKS);
            View findViewById = findViewById(R.id.scroll_main);
            Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
            Prefs prefs = null;
            BaseActivity.padBottomForBar$default(this, findViewById, 0, 2, null);
            findViewById(R.id.settings_button).setOnClickListener(new View.OnClickListener() { // from class: me.skepr.quicktask.TasksActivity$$ExternalSyntheticLambda11
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TasksActivity.onCreate$lambda$0(TasksActivity.this, view);
                }
            });
            try {
                Prefs prefs2 = this.prefs;
                if (prefs2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("prefs");
                    prefs2 = null;
                }
                if (prefs2.getBubbleEnabled()) {
                    if (Settings.canDrawOverlays(this)) {
                        BubbleService.INSTANCE.start(this);
                    } else {
                        Prefs prefs3 = this.prefs;
                        if (prefs3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("prefs");
                        } else {
                            prefs = prefs3;
                        }
                        prefs.setBubbleEnabled(false);
                    }
                }
            } catch (Throwable unused) {
            }
            refresh();
        } catch (Throwable th) {
            showStartupError(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(TasksActivity tasksActivity, View view) {
        tasksActivity.startActivity(new Intent(tasksActivity, (Class<?>) SettingsActivity.class));
    }

    private final void showStartupError(Throwable e) {
        try {
            try {
                CrashLog.INSTANCE.write(this, e);
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
        }
        TasksActivity tasksActivity = this;
        LinearLayout linearLayout = new LinearLayout(tasksActivity);
        boolean z = true;
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundResource(R.drawable.bg_app);
        linearLayout.setPadding(dp(22), dp(40), dp(22), dp(22));
        TextView textView = new TextView(tasksActivity);
        textView.setText("حصل خطأ والتطبيق فتح في وضع الأمان");
        textView.setTextSize(18.0f);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setTextColor(getColor(R.color.text));
        linearLayout.addView(textView);
        TextView textView2 = new TextView(tasksActivity);
        StringBuilder sb = new StringBuilder();
        sb.append(e.getClass().getSimpleName());
        sb.append(": ");
        String message = e.getMessage();
        if (message == null) {
            message = "";
        }
        sb.append(message);
        textView2.setText(StringsKt.take(sb.toString(), 300));
        textView2.setTextSize(13.0f);
        textView2.setTextColor(getColor(R.color.text_muted));
        textView2.setPadding(0, dp(8), 0, dp(8));
        linearLayout.addView(textView2);
        String last = CrashLog.INSTANCE.last(tasksActivity);
        if (last != null && !StringsKt.isBlank(last)) {
            z = false;
        }
        if (!z) {
            TextView textView3 = new TextView(tasksActivity);
            textView3.setText(CollectionsKt.joinToString(CollectionsKt.take(StringsKt.lines(last), 20), "\n", null, null, 0, null, null));
            textView3.setTextSize(11.0f);
            textView3.setTextColor(getColor(R.color.text_muted));
            textView3.setBackgroundResource(R.drawable.bg_field);
            textView3.setPadding(dp(10), dp(10), dp(10), dp(10));
            linearLayout.addView(textView3);
        }
        TextView textView4 = new TextView(tasksActivity);
        textView4.setText("إعادة المحاولة");
        textView4.setGravity(17);
        textView4.setTextColor(-1);
        textView4.setBackgroundResource(R.drawable.bg_button);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, dp(52));
        layoutParams.topMargin = dp(16);
        textView4.setLayoutParams(layoutParams);
        textView4.setOnClickListener(new View.OnClickListener() { // from class: me.skepr.quicktask.TasksActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TasksActivity.this.recreate();
            }
        });
        linearLayout.addView(textView4);
        TextView textView5 = new TextView(tasksActivity);
        textView5.setText("إعادة المحاولة من جديد");
        textView5.setGravity(17);
        textView5.setTextColor(getColor(R.color.text));
        textView5.setBackgroundResource(R.drawable.bg_field);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, dp(52));
        layoutParams2.topMargin = dp(10);
        textView5.setLayoutParams(layoutParams2);
        textView5.setOnClickListener(new View.OnClickListener() { // from class: me.skepr.quicktask.TasksActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TasksActivity.showStartupError$lambda$2(TasksActivity.this, view);
            }
        });
        linearLayout.addView(textView5);
        TextView textView6 = new TextView(tasksActivity);
        textView6.setText("احفظ السجل في الڤولت");
        textView6.setGravity(17);
        textView6.setTextColor(getColor(R.color.accent));
        textView6.setTextSize(13.0f);
        textView6.setPadding(0, dp(14), 0, 0);
        textView6.setOnClickListener(new View.OnClickListener() { // from class: me.skepr.quicktask.TasksActivity$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TasksActivity.showStartupError$lambda$4(TasksActivity.this, view);
            }
        });
        linearLayout.addView(textView6);
        setContentView(linearLayout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showStartupError$lambda$2(TasksActivity tasksActivity, View view) {
        try {
            CrashLog.INSTANCE.clear(tasksActivity);
        } catch (Throwable unused) {
        }
        tasksActivity.recreate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showStartupError$lambda$4(final TasksActivity tasksActivity, View view) {
        TasksActivity tasksActivity2 = tasksActivity;
        String last = CrashLog.INSTANCE.last(tasksActivity2);
        if (last == null) {
            last = "مفيش سجل";
        }
        final String lastFinal = last;
        new Thread(new Runnable() { // from class: me.skepr.quicktask.TasksActivity$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                TasksActivity.showStartupError$lambda$4$lambda$3(tasksActivity, lastFinal);
            }
        }).start();
        Toast.makeText(tasksActivity2, "بيتحفظ في سجل الإنجاز.md", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showStartupError$lambda$4$lambda$3(TasksActivity tasksActivity, String str) {
        CrashLog.INSTANCE.exportToVault(tasksActivity, str);
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        refresh();
    }

    private final void refresh() {
        renderFromCache();
        final TextView textView = (TextView) findViewById(R.id.sync_status);
        textView.setVisibility(0);
        textView.setText("بيقرا الملفات…");
        Mirror mirror = Mirror.INSTANCE;
        TasksActivity tasksActivity = this;
        Prefs prefs = this.prefs;
        if (prefs == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            prefs = null;
        }
        mirror.syncAll(tasksActivity, prefs, new Function0() { // from class: me.skepr.quicktask.TasksActivity$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit refresh$lambda$5;
                refresh$lambda$5 = TasksActivity.refresh$lambda$5(TasksActivity.this, textView);
                return refresh$lambda$5;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit refresh$lambda$5(TasksActivity tasksActivity, TextView textView) {
        if (!tasksActivity.isFinishing()) {
            textView.setVisibility(8);
            tasksActivity.renderFromCache();
            try {
                Prefs prefs = tasksActivity.prefs;
                if (prefs == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("prefs");
                    prefs = null;
                }
                prefs.rescheduleReminders();
            } catch (Throwable unused) {
            }
        }
        return Unit.INSTANCE;
    }

    private final void renderFromCache() {
        List<Category> emptyList;
        Map emptyMap;
        try {
            Prefs prefs = this.prefs;
            if (prefs == null) {
                Intrinsics.throwUninitializedPropertyAccessException("prefs");
                prefs = null;
            }
            emptyList = prefs.categories();
        } catch (Throwable unused) {
            emptyList = CollectionsKt.emptyList();
        }
        if (emptyList.isEmpty()) {
            this.data = CollectionsKt.emptyList();
            render();
            return;
        }
        try {
            Prefs prefs2 = this.prefs;
            if (prefs2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("prefs");
                prefs2 = null;
            }
            List<LocalTask> allTasks = prefs2.allTasks();
            emptyMap = new LinkedHashMap();
            for (Object obj : allTasks) {
                String category = ((LocalTask) obj).getCategory();
                Object obj2 = emptyMap.get(category);
                if (obj2 == null) {
                    obj2 = (List) new ArrayList();
                    emptyMap.put(category, obj2);
                }
                ((List) obj2).add(obj);
            }
        } catch (Throwable unused2) {
            emptyMap = MapsKt.emptyMap();
        }
        List<Category> list = emptyList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (Category category2 : list) {
            List list2 = (List) emptyMap.get(category2.getName());
            if (list2 == null) {
                list2 = CollectionsKt.emptyList();
            }
            List list3 = list2;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : list3) {
                if (!((LocalTask) obj3).getDone()) {
                    arrayList2.add(obj3);
                }
            }
            ArrayList arrayList3 = arrayList2;
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                arrayList4.add(((LocalTask) it.next()).getName());
            }
            List mutableList = CollectionsKt.toMutableList((Collection) arrayList4);
            ArrayList arrayList5 = new ArrayList();
            for (Object obj4 : list3) {
                if (((LocalTask) obj4).getDone()) {
                    arrayList5.add(obj4);
                }
            }
            ArrayList arrayList6 = arrayList5;
            ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList6, 10));
            Iterator it2 = arrayList6.iterator();
            while (it2.hasNext()) {
                arrayList7.add(((LocalTask) it2.next()).getName());
            }
            List mutableList2 = CollectionsKt.toMutableList((Collection) arrayList7);
            category2.getHasFile();
            arrayList.add(new CatData(category2, mutableList, mutableList2, null));
        }
        this.data = arrayList;
        render();
    }

    private final void render() {
        LinearLayout linearLayout = this.cards;
        LinearLayout linearLayout2 = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cards");
            linearLayout = null;
        }
        linearLayout.removeAllViews();
        if (this.data.isEmpty()) {
            LinearLayout linearLayout3 = this.cards;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cards");
            } else {
                linearLayout2 = linearLayout3;
            }
            linearLayout2.addView(emptyState());
            return;
        }
        for (CatData catData : this.data) {
            LinearLayout linearLayout4 = this.cards;
            if (linearLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cards");
                linearLayout4 = null;
            }
            linearLayout4.addView(card(catData));
        }
    }

    private final View card(final CatData cd) {
        TasksActivity tasksActivity = this;
        LinearLayout linearLayout = new LinearLayout(tasksActivity);
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundResource(R.drawable.bg_card);
        linearLayout.setElevation(dp(4));
        linearLayout.setPadding(dp(18), dp(16), dp(18), dp(14));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = dp(12);
        linearLayout.setLayoutParams(layoutParams);
        LinearLayout linearLayout2 = new LinearLayout(tasksActivity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        TextView textView = new TextView(tasksActivity);
        textView.setText(cd.getCat().getName());
        textView.setTextSize(16.0f);
        textView.setTextColor(getColor(R.color.text));
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout2.addView(textView);
        TextView textView2 = new TextView(tasksActivity);
        textView2.setText(cd.getError() == null ? String.valueOf(cd.getOpen().size()) : "—");
        textView2.setTextSize(12.0f);
        textView2.setTextColor(getColor(R.color.accent));
        textView2.setBackgroundResource(R.drawable.bg_dot);
        textView2.setGravity(17);
        textView2.setMinWidth(dp(30));
        textView2.setPadding(dp(9), dp(5), dp(9), dp(5));
        linearLayout2.addView(textView2);
        linearLayout.addView(linearLayout2);
        TextView textView3 = new TextView(tasksActivity);
        String fileName = cd.getCat().getFileName();
        if (fileName == null) {
            fileName = getString(R.string.no_file);
            Intrinsics.checkNotNullExpressionValue(fileName, "getString(...)");
        }
        textView3.setText(fileName);
        textView3.setTextSize(12.0f);
        textView3.setTextColor(getColor(R.color.text_muted));
        textView3.setPadding(0, dp(3), 0, 0);
        linearLayout.addView(textView3);
        if (cd.getError() != null || !cd.getCat().getHasFile()) {
            TextView textView4 = new TextView(tasksActivity);
            String error = cd.getError();
            if (error == null) {
                error = getString(R.string.no_file);
                Intrinsics.checkNotNullExpressionValue(error, "getString(...)");
            }
            textView4.setText(error);
            textView4.setTextSize(13.0f);
            textView4.setTextColor(getColor(R.color.text_muted));
            textView4.setPadding(0, dp(10), 0, 0);
            linearLayout.addView(textView4);
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: me.skepr.quicktask.TasksActivity$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TasksActivity.card$lambda$12(TasksActivity.this, view);
                }
            });
            return linearLayout;
        }
        if (cd.getOpen().isEmpty()) {
            TextView textView5 = new TextView(tasksActivity);
            textView5.setText(getString(R.string.no_tasks));
            textView5.setTextSize(13.0f);
            textView5.setTextColor(getColor(R.color.text_muted));
            textView5.setPadding(0, dp(10), 0, 0);
            linearLayout.addView(textView5);
        }
        Iterator it = CollectionsKt.toList(cd.getOpen()).iterator();
        while (it.hasNext()) {
            linearLayout.addView(taskRow(cd, (String) it.next(), false));
        }
        if (!cd.getDone().isEmpty()) {
            TextView textView6 = new TextView(tasksActivity);
            final boolean contains = this.expanded.contains(cd.getCat().getName());
            StringBuilder sb = new StringBuilder();
            sb.append(contains ? "▾ " : "▸ ");
            sb.append(getString(R.string.completed));
            sb.append(" (");
            sb.append(cd.getDone().size());
            sb.append(')');
            textView6.setText(sb.toString());
            textView6.setTextSize(12.0f);
            textView6.setTextColor(getColor(R.color.text_muted));
            textView6.setPadding(0, dp(12), 0, dp(4));
            textView6.setOnClickListener(new View.OnClickListener() { // from class: me.skepr.quicktask.TasksActivity$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TasksActivity.card$lambda$13(contains, TasksActivity.this, cd, view);
                }
            });
            linearLayout.addView(textView6);
            if (contains) {
                Iterator it2 = CollectionsKt.toList(cd.getDone()).iterator();
                while (it2.hasNext()) {
                    linearLayout.addView(taskRow(cd, (String) it2.next(), true));
                }
            }
        }
        return linearLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void card$lambda$12(TasksActivity tasksActivity, View view) {
        tasksActivity.startActivity(new Intent(tasksActivity, (Class<?>) SettingsActivity.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void card$lambda$13(boolean z, TasksActivity tasksActivity, CatData catData, View view) {
        if (z) {
            tasksActivity.expanded.remove(catData.getCat().getName());
        } else {
            tasksActivity.expanded.add(catData.getCat().getName());
        }
        tasksActivity.render();
    }

    private final View taskRow(final CatData cd, final String task, final boolean done) {
        String dayLabel = "";
        TasksActivity tasksActivity = this;
        LinearLayout linearLayout = new LinearLayout(tasksActivity);
        linearLayout.setOrientation(0);
        linearLayout.setBackgroundColor(0);
        linearLayout.setPadding(0, dp(8), 0, dp(8));
        linearLayout.setClickable(true);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = dp(6);
        linearLayout.setLayoutParams(layoutParams);
        FrameLayout frameLayout = new FrameLayout(tasksActivity);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(dp(24), dp(24));
        layoutParams2.gravity = 48;
        frameLayout.setLayoutParams(layoutParams2);
        final View view = new View(tasksActivity);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(dp(24), dp(24));
        layoutParams3.gravity = 17;
        view.setLayoutParams(layoutParams3);
        view.setBackgroundResource(done ? R.drawable.bg_checkbox_done : R.drawable.bg_checkbox);
        frameLayout.addView(view);
        ImageView imageView = new ImageView(tasksActivity);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(dp(16), dp(16));
        layoutParams4.gravity = 17;
        imageView.setLayoutParams(layoutParams4);
        imageView.setImageResource(R.drawable.ic_check_white);
        imageView.setVisibility(done ? 0 : 8);
        frameLayout.addView(imageView);
        linearLayout.addView(frameLayout);
        LinearLayout linearLayout2 = new LinearLayout(tasksActivity);
        linearLayout2.setOrientation(1);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams5.setMarginStart(dp(12));
        linearLayout2.setLayoutParams(layoutParams5);
        TextView textView = new TextView(tasksActivity);
        textView.setText(task);
        textView.setTextSize(15.5f);
        textView.setTextColor(getColor(done ? R.color.text_muted : R.color.text));
        if (done) {
            textView.setPaintFlags(textView.getPaintFlags() | 16);
        }
        linearLayout2.addView(textView);
        Prefs prefs = this.prefs;
        Object obj = null;
        if (prefs == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            prefs = null;
        }
        Iterator it = prefs.reminders().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            Reminder reminder = (Reminder) next;
            if (Intrinsics.areEqual(reminder.getCategory(), cd.getCat().getName()) && Intrinsics.areEqual(reminder.getTask(), task)) {
                obj = next;
                break;
            }
        }
        Reminder reminder2 = (Reminder) obj;
        if (reminder2 != null) {
            boolean z = reminder2.getDateKey().compareTo(ReminderTime.INSTANCE.todayKey()) < 0;
            TextView textView2 = new TextView(tasksActivity);
            if (!z) {
                if (reminder2.getAtMillis() > 0) {
                    dayLabel = ReminderTime.INSTANCE.time(reminder2.getAtMillis());
                } else {
                    dayLabel = !Intrinsics.areEqual(reminder2.getDateKey(), ReminderTime.INSTANCE.todayKey()) ? ReminderTime.INSTANCE.dayLabel(reminder2.getAtMillis()) : "";
                }
            }
            textView2.setText(dayLabel);
            textView2.setTextSize(11.0f);
            textView2.setTextColor(z ? -1750963 : getColor(R.color.accent));
            textView2.setPadding(0, dp(3), 0, 0);
            linearLayout2.addView(textView2);
        }
        linearLayout.addView(linearLayout2);
        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: me.skepr.quicktask.TasksActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TasksActivity.taskRow$lambda$16(view, TasksActivity.this, cd, task, done, view2);
            }
        });
        return linearLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void taskRow$lambda$16(final View view, final TasksActivity tasksActivity, final CatData catData, final String str, final boolean z, View view2) {
        view.animate().scaleX(1.18f).scaleY(1.18f).setDuration(80L).withEndAction(new Runnable() { // from class: me.skepr.quicktask.TasksActivity$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                TasksActivity.taskRow$lambda$16$lambda$15(view, tasksActivity, catData, str, z);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void taskRow$lambda$16$lambda$15(View view, TasksActivity tasksActivity, CatData catData, String str, boolean z) {
        view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(70L).start();
        tasksActivity.toggle(catData, str, z);
    }

    private final void toggle(final CatData cd, final String task, final boolean wasDone) {
        Prefs prefs;
        if (!wasDone) {
            Prefs prefs2 = this.prefs;
            if (prefs2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("prefs");
                prefs2 = null;
            }
            if (prefs2.getSoundEnabled()) {
                CheckSound.INSTANCE.play(this, getWindow().getDecorView());
            }
        }
        final List<String> done = wasDone ? cd.getDone() : cd.getOpen();
        List<String> open = wasDone ? cd.getOpen() : cd.getDone();
        if (done.remove(task)) {
            open.add(task);
            Prefs prefs3 = this.prefs;
            if (prefs3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("prefs");
                prefs3 = null;
            }
            prefs3.setDone(cd.getCat().getName(), task, !wasDone);
            render();
            Mirror mirror = Mirror.INSTANCE;
            TasksActivity tasksActivity = this;
            Prefs prefs4 = this.prefs;
            if (prefs4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("prefs");
                prefs = null;
            } else {
                prefs = prefs4;
            }
            final List<String> list = open;
            mirror.writeDone(tasksActivity, prefs, cd.getCat(), task, !wasDone, new Function1() { // from class: me.skepr.quicktask.TasksActivity$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit unit;
                    unit = TasksActivity.toggle$lambda$17(list, task, done, TasksActivity.this, cd, wasDone, ((Boolean) obj).booleanValue());
                    return unit;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit toggle$lambda$17(List list, String str, List list2, TasksActivity tasksActivity, CatData catData, boolean z, boolean z2) {
        if (!z2) {
            list.remove(str);
            list2.add(str);
            Prefs prefs = tasksActivity.prefs;
            if (prefs == null) {
                Intrinsics.throwUninitializedPropertyAccessException("prefs");
                prefs = null;
            }
            prefs.setDone(catData.getCat().getName(), str, z);
            tasksActivity.render();
            Toast.makeText(tasksActivity, "مش قادر أكتب في ملف الڤولت، رجعت الحالة", 1).show();
        }
        TodayWidgetProvider.INSTANCE.refresh(tasksActivity);
        return Unit.INSTANCE;
    }

    private final View emptyState() {
        TasksActivity tasksActivity = this;
        LinearLayout linearLayout = new LinearLayout(tasksActivity);
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundResource(R.drawable.bg_card);
        linearLayout.setElevation(dp(4));
        linearLayout.setPadding(dp(20), dp(22), dp(20), dp(22));
        TextView textView = new TextView(tasksActivity);
        textView.setText(getString(R.string.empty_title));
        textView.setTextSize(17.0f);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setTextColor(getColor(R.color.text));
        linearLayout.addView(textView);
        TextView textView2 = new TextView(tasksActivity);
        textView2.setText(getString(R.string.empty_categories));
        textView2.setTextSize(14.0f);
        textView2.setTextColor(getColor(R.color.text_muted));
        textView2.setPadding(0, dp(6), 0, 0);
        linearLayout.addView(textView2);
        TextView textView3 = new TextView(tasksActivity);
        textView3.setText(getString(R.string.open_settings));
        textView3.setTextSize(15.0f);
        textView3.setTypeface(Typeface.DEFAULT_BOLD);
        textView3.setTextColor(-1);
        textView3.setBackgroundResource(R.drawable.bg_button);
        textView3.setGravity(17);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, dp(52));
        layoutParams.topMargin = dp(16);
        textView3.setLayoutParams(layoutParams);
        textView3.setOnClickListener(new View.OnClickListener() { // from class: me.skepr.quicktask.TasksActivity$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TasksActivity.emptyState$lambda$18(TasksActivity.this, view);
            }
        });
        linearLayout.addView(textView3);
        return linearLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void emptyState$lambda$18(TasksActivity tasksActivity, View view) {
        tasksActivity.startActivity(new Intent(tasksActivity, (Class<?>) SettingsActivity.class));
    }

    private final int dp(int v) {
        return (int) (v * getResources().getDisplayMetrics().density);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        CheckSound.INSTANCE.release();
        this.io.shutdown();
    }
}
