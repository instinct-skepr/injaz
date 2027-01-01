package me.skepr.quicktask;

import android.content.Context;
import java.io.File;
import java.io.FileFilter;
import java.text.SimpleDateFormat;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: Snapshots.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0002J\u001e\u0010\r\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bJ\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u00112\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bJ\u000e\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000"}, d2 = {"Lme/skepr/quicktask/Snapshots;", "", "<init>", "()V", "KEEP", "", "dir", "Ljava/io/File;", "ctx", "Landroid/content/Context;", "key", "", FilePickerActivity.EXTRA_PATH, "save", "", "text", "list", "", "label", "f"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final class Snapshots {
    public static final Snapshots INSTANCE = new Snapshots();
    private static final int KEEP = 8;

    private Snapshots() {
    }

    private final File dir(Context ctx) {
        File file = new File(ctx.getFilesDir(), "snapshots");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    private final String key(String path) {
        return StringsKt.replace(path, '/', '_', false);
    }

    public final void save(Context ctx, String path, String text) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(text, "text");
        try {
            String format = new SimpleDateFormat("yyyyMMdd-HHmmss", Locale.US).format(new Date());
            FilesKt.writeText(new File(dir(ctx), key(path) + "__" + format + ".md"), text, kotlin.text.Charsets.UTF_8);
            Iterator it = CollectionsKt.drop(list(ctx, path), 8).iterator();
            while (it.hasNext()) {
                ((File) it.next()).delete();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean list$lambda$0(String str, File file) {
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return StringsKt.startsWith(name, INSTANCE.key(str) + "__", false);
    }

    public final List<File> list(Context ctx, final String path) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(path, "path");
        try {
            File[] listFiles = dir(ctx).listFiles(new FileFilter() { // from class: me.skepr.quicktask.Snapshots$$ExternalSyntheticLambda0
                @Override // java.io.FileFilter
                public final boolean accept(File file) {
                    boolean list$lambda$0;
                    list$lambda$0 = Snapshots.list$lambda$0(path, file);
                    return list$lambda$0;
                }
            });
            if (listFiles == null) {
                listFiles = new File[0];
            }
            return ArraysKt.sortedWith(listFiles, new Comparator() { // from class: me.skepr.quicktask.Snapshots$list$$inlined$sortedByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(Object t, Object t2) {
                    return ComparisonsKt.compareValues(((File) t2).getName(), ((File) t).getName());
                }
            });
        } catch (Throwable unused) {
            return CollectionsKt.emptyList();
        }
    }

    public final String label(File f) {
        Intrinsics.checkNotNullParameter(f, "f");
        String name = f.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        String removeSuffix = StringsKt.removeSuffix(StringsKt.substringAfter(name, "__", name), (CharSequence) ".md");
        try {
            Date parse = new SimpleDateFormat("yyyyMMdd-HHmmss", Locale.US).parse(removeSuffix);
            Intrinsics.checkNotNull(parse);
            return new SimpleDateFormat("d MMM yyyy · HH:mm", new Locale("ar")).format(parse);
        } catch (Throwable unused) {
            return removeSuffix;
        }
    }
}
