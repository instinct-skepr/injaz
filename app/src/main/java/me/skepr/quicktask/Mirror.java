package me.skepr.quicktask;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import me.skepr.quicktask.MarkdownAppender;

/* compiled from: Mirror.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tJX\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00112\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00050\u0016JB\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00172\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00050\u0016J$\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u001cJ$\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u001c"}, d2 = {"Lme/skepr/quicktask/Mirror;", "", "<init>", "()V", BottomBar.HABITS, "", "ctx", "Landroid/content/Context;", "list", "", "Lme/skepr/quicktask/Habit;", "writeTask", "prefs", "Lme/skepr/quicktask/Prefs;", FilePickerActivity.EXTRA_CATEGORY, "Lme/skepr/quicktask/Category;", "name", "", "date", "time", "audio", "onResult", "Lkotlin/Function1;", "", "writeDone", "done", "syncAll", "onDone", "Lkotlin/Function0;", "importHabits"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final class Mirror {
    public static final Mirror INSTANCE = new Mirror();

    private Mirror() {
    }

    public final void habits(final Context ctx, final List<Habit> list) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(list, "list");
        new Thread(new Runnable() { // from class: me.skepr.quicktask.Mirror$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                Mirror.habits$lambda$0(ctx, list);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void habits$lambda$0(Context context, List list) {
        try {
            Uri tree = Vault.INSTANCE.tree(context);
            if (tree == null) {
                return;
            }
            String read = Vault.INSTANCE.read(context, tree, Vault.HABITS_FILE);
            if (read == null) {
                read = "";
            }
            Vault.INSTANCE.write(context, tree, Vault.HABITS_FILE, HabitsFile.INSTANCE.render(read, list));
        } catch (Throwable th) {
            Log.w("Injaz", "habits mirror failed", th);
        }
    }

    public final void writeTask(final Context ctx, Prefs prefs, final Category category, final String name, final String date, final String time, final String audio, final Function1<? super Boolean, Unit> onResult) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        new Thread(new Runnable() { // from class: me.skepr.quicktask.Mirror$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                Mirror.writeTask$lambda$2(ctx, category, name, date, time, audio, onResult);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void writeTask$lambda$2(Context context, Category category, String str, String str2, String str3, String str4, final Function1 function1) {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        try {
            booleanRef.element = VaultStore.INSTANCE.writeText(context, category, MarkdownAppender.INSTANCE.appendTask(VaultStore.INSTANCE.readText(context, category), category.getName(), str, str2, str3, str4));
        } catch (Throwable unused) {
            booleanRef.element = false;
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: me.skepr.quicktask.Mirror$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                Mirror.writeTask$lambda$2$lambda$1(function1, booleanRef);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void writeTask$lambda$2$lambda$1(Function1 function1, Ref.BooleanRef booleanRef) {
        function1.invoke(Boolean.valueOf(booleanRef.element));
    }

    public final void writeDone(final Context ctx, Prefs prefs, final Category category, final String name, boolean done, final Function1<? super Boolean, Unit> onResult) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        new Thread(new Runnable() { // from class: me.skepr.quicktask.Mirror$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                Mirror.writeDone$lambda$4(ctx, category, name, onResult);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void writeDone$lambda$4(Context context, Category category, String str, final Function1 function1) {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        try {
            Pair<String, Boolean> pair = MarkdownAppender.INSTANCE.toggleTask(VaultStore.INSTANCE.readText(context, category), str);
            booleanRef.element = pair == null ? true : VaultStore.INSTANCE.writeText(context, category, pair.getFirst());
        } catch (Throwable unused) {
            booleanRef.element = false;
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: me.skepr.quicktask.Mirror$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                Mirror.writeDone$lambda$4$lambda$3(function1, booleanRef);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void writeDone$lambda$4$lambda$3(Function1 function1, Ref.BooleanRef booleanRef) {
        function1.invoke(Boolean.valueOf(booleanRef.element));
    }

    public final void syncAll(final Context ctx, final Prefs prefs, final Function0<Unit> onDone) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        Intrinsics.checkNotNullParameter(onDone, "onDone");
        new Thread(new Runnable() { // from class: me.skepr.quicktask.Mirror$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                Mirror.syncAll$lambda$8(ctx, prefs, onDone);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void syncAll$lambda$8(Context context, Prefs prefs, final Function0 function0) {
        Object obj;
        String str;
        String read;
        try {
            Uri tree = Vault.INSTANCE.tree(context);
            if (tree == null) {
                Log.w("Injaz", "sync: no vault tree");
            } else {
                if (prefs.categories().isEmpty() && (read = Vault.INSTANCE.read(context, tree, Vault.SETTINGS_FILE)) != null) {
                    SettingsData parse = SettingsFile.INSTANCE.parse(read);
                    if (!parse.getCategories().isEmpty()) {
                        List<Category> categories = parse.getCategories();
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(categories, 10));
                        for (Category category : categories) {
                            String actualRelPath = Vault.INSTANCE.actualRelPath(context, tree, category.getPath());
                            if (actualRelPath != null) {
                                category = Category.copy$default(category, null, actualRelPath, 1, null);
                            }
                            arrayList.add(category);
                        }
                        prefs.setCategories(arrayList);
                    }
                }
                for (Category category2 : prefs.categories()) {
                    if (category2.getHasFile()) {
                        Pair<Long, Long> fileMeta = Vault.INSTANCE.fileMeta(context, tree, category2.getPath());
                        String read2 = Vault.INSTANCE.read(context, tree, category2.getPath());
                        if (read2 == null) {
                            Log.w("Injaz", "sync: cannot read " + category2.getPath() + " meta=" + fileMeta);
                        } else {
                            List<MarkdownAppender.TaskLine> parseTaskLines = MarkdownAppender.INSTANCE.parseTaskLines(read2);
                            List<LocalTask> tasks = prefs.tasks(category2.getName());
                            ArrayList arrayList2 = new ArrayList();
                            for (MarkdownAppender.TaskLine taskLine : parseTaskLines) {
                                Iterator it = tasks.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        obj = it.next();
                                        if (Intrinsics.areEqual(((LocalTask) obj).getName(), taskLine.getName())) {
                                            break;
                                        }
                                    } else {
                                        obj = null;
                                        break;
                                    }
                                }
                                LocalTask localTask = (LocalTask) obj;
                                String name = category2.getName();
                                String name2 = taskLine.getName();
                                boolean done = taskLine.getDone();
                                String date = taskLine.getDate();
                                String time = taskLine.getTime();
                                String audio = taskLine.getAudio();
                                if (audio == null) {
                                    if (localTask != null) {
                                        audio = localTask.getAudio();
                                    } else {
                                        str = null;
                                        arrayList2.add(new LocalTask(name, name2, done, date, time, str));
                                    }
                                }
                                str = audio;
                                arrayList2.add(new LocalTask(name, name2, done, date, time, str));
                            }
                            if (!Intrinsics.areEqual(arrayList2, tasks)) {
                                prefs.setTasks(category2.getName(), arrayList2);
                            }
                        }
                    }
                }
                String read3 = Vault.INSTANCE.read(context, tree, Vault.HABITS_FILE);
                if (read3 != null) {
                    List<Habit> parse2 = HabitsFile.INSTANCE.parse(read3);
                    if ((!parse2.isEmpty()) && !Intrinsics.areEqual(parse2, prefs.habits())) {
                        prefs.setHabits(parse2);
                    }
                }
            }
        } catch (Throwable th) {
            Log.w("Injaz", "sync failed", th);
            try {
                CrashLog.INSTANCE.write(context, th);
            } catch (Throwable unused) {
            }
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: me.skepr.quicktask.Mirror$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                function0.invoke();
            }
        });
    }

    public final void importHabits(final Context ctx, final Prefs prefs, final Function0<Unit> onDone) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        Intrinsics.checkNotNullParameter(onDone, "onDone");
        new Thread(new Runnable() { // from class: me.skepr.quicktask.Mirror$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                Mirror.importHabits$lambda$10(ctx, prefs, onDone);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void importHabits$lambda$10(Context context, Prefs prefs, final Function0 function0) {
        String read;
        try {
            Uri tree = Vault.INSTANCE.tree(context);
            if (tree != null && (read = Vault.INSTANCE.read(context, tree, Vault.HABITS_FILE)) != null) {
                List<Habit> parse = HabitsFile.INSTANCE.parse(read);
                if ((!parse.isEmpty()) && !Intrinsics.areEqual(parse, prefs.habits())) {
                    prefs.setHabits(parse);
                }
            }
        } catch (Throwable th) {
            Log.w("Injaz", "habits import failed", th);
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: me.skepr.quicktask.Mirror$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                function0.invoke();
            }
        });
    }
}
