package me.skepr.quicktask;

import android.content.Context;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import me.skepr.quicktask.MarkdownAppender;

/* compiled from: VaultStore.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0005J>\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005J\u001e\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0005J\u001c\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u001c\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u00152\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t"}, d2 = {"Lme/skepr/quicktask/VaultStore;", "", "<init>", "()V", "readText", "", "ctx", "Landroid/content/Context;", FilePickerActivity.EXTRA_CATEGORY, "Lme/skepr/quicktask/Category;", "writeText", "", "text", "addTask", "", "task", "date", "time", "audio", "setTaskDone", "openTasks", "", "Lme/skepr/quicktask/MarkdownAppender$TaskLine;", "doneTasks"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final class VaultStore {
    public static final VaultStore INSTANCE = new VaultStore();

    private VaultStore() {
    }

    public final String readText(Context ctx, Category category) {
        String read;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(category, "category");
        Uri tree = Vault.INSTANCE.tree(ctx);
        return (tree == null || (read = Vault.INSTANCE.read(ctx, tree, category.getPath())) == null) ? "" : read;
    }

    public final boolean writeText(Context ctx, Category category, String text) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(text, "text");
        Uri tree = Vault.INSTANCE.tree(ctx);
        if (tree == null) {
            return false;
        }
        return Vault.INSTANCE.write(ctx, tree, category.getPath(), text);
    }

    public static /* synthetic */ void addTask$default(VaultStore vaultStore, Context context, Category category, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 32) != 0) {
            str4 = null;
        }
        vaultStore.addTask(context, category, str, str2, str3, str4);
    }

    public final void addTask(Context ctx, Category category, String task, String date, String time, String audio) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(task, "task");
        String readText = readText(ctx, category);
        String appendTask = MarkdownAppender.INSTANCE.appendTask(readText, category.getName(), task, date, time, audio);
        if (Intrinsics.areEqual(appendTask, readText)) {
            return;
        }
        writeText(ctx, category, appendTask);
    }

    public final void setTaskDone(Context ctx, Category category, String task) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(task, "task");
        String readText = readText(ctx, category);
        Pair<String, Boolean> pair = MarkdownAppender.INSTANCE.toggleTask(readText, task);
        if (pair == null || Intrinsics.areEqual(pair.getFirst(), readText)) {
            return;
        }
        writeText(ctx, category, pair.getFirst());
    }

    public final List<MarkdownAppender.TaskLine> openTasks(Context ctx, Category category) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(category, "category");
        String readText = readText(ctx, category);
        List<MarkdownAppender.TaskLine> parseTaskLines = MarkdownAppender.INSTANCE.parseTaskLines(readText);
        ArrayList arrayList = new ArrayList();
        for (Object obj : parseTaskLines) {
            if (!((MarkdownAppender.TaskLine) obj).getDone()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        if ((!arrayList2.isEmpty()) || StringsKt.isBlank(readText)) {
            return arrayList2;
        }
        List split$default = StringsKt.split((CharSequence) StringsKt.replace(readText, "\r\n", "\n", false), new String[]{"\n"}, false, 0);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : split$default) {
            if (StringsKt.contains((CharSequence) obj2, (CharSequence) "[ ]", false)) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = arrayList3;
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
        Iterator it = arrayList4.iterator();
        while (it.hasNext()) {
            arrayList5.add(new MarkdownAppender.TaskLine(StringsKt.trim((CharSequence) StringsKt.removePrefix(StringsKt.removePrefix(StringsKt.trim((CharSequence) StringsKt.replace((String) it.next(), "[ ]", "", false)).toString(), (CharSequence) "-"), (CharSequence) "*")).toString(), false, null, -1, 0, null, 32, null));
        }
        ArrayList arrayList6 = new ArrayList();
        for (Object obj3 : arrayList5) {
            if (((MarkdownAppender.TaskLine) obj3).getName().length() > 0) {
                arrayList6.add(obj3);
            }
        }
        return arrayList6;
    }

    public final List<String> doneTasks(Context ctx, Category category) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(category, "category");
        List<MarkdownAppender.TaskLine> parseTaskLines = MarkdownAppender.INSTANCE.parseTaskLines(readText(ctx, category));
        ArrayList arrayList = new ArrayList();
        for (Object obj : parseTaskLines) {
            if (((MarkdownAppender.TaskLine) obj).getDone()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((MarkdownAppender.TaskLine) it.next()).getName());
        }
        return arrayList3;
    }
}
