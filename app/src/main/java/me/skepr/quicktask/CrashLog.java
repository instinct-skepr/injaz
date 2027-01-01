package me.skepr.quicktask;

import android.content.Context;
import android.net.Uri;
import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: CrashLog.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u0010\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\u0011\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000"}, d2 = {"Lme/skepr/quicktask/CrashLog;", "", "<init>", "()V", "FILE", "", "fmt", "Ljava/text/SimpleDateFormat;", "install", "", "ctx", "Landroid/content/Context;", "write", "error", "", "last", "clear", "exportToVault", "text"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final class CrashLog {
    private static final String FILE = "last_crash.txt";
    public static final CrashLog INSTANCE = new CrashLog();
    private static final SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);

    private CrashLog() {
    }

    public final void install(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        final Context applicationContext = ctx.getApplicationContext();
        final Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: me.skepr.quicktask.CrashLog$$ExternalSyntheticLambda0
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public final void uncaughtException(Thread thread, Throwable th) {
                CrashLog.install$lambda$0(applicationContext, defaultUncaughtExceptionHandler, thread, th);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void install$lambda$0(Context context, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, Thread thread, Throwable th) {
        try {
            CrashLog crashLog = INSTANCE;
            Intrinsics.checkNotNull(context);
            Intrinsics.checkNotNull(th);
            crashLog.write(context, th);
        } catch (Throwable unused) {
        }
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }

    public final void write(Context ctx, Throwable error) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(error, "error");
        StringWriter stringWriter = new StringWriter();
        error.printStackTrace(new PrintWriter(stringWriter));
        try {
            FilesKt.writeText(new File(ctx.getFilesDir(), FILE), fmt.format(new Date()) + '\n' + stringWriter, kotlin.text.Charsets.UTF_8);
        } catch (Throwable unused) {
        }
    }

    public final String last(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        try {
            File file = new File(ctx.getFilesDir(), FILE);
            if (file.exists()) {
                return FilesKt.readText(file, kotlin.text.Charsets.UTF_8);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public final void clear(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        try {
            new File(ctx.getFilesDir(), FILE).delete();
        } catch (Throwable unused) {
        }
    }

    public final void exportToVault(Context ctx, String text) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(text, "text");
        try {
            Uri tree = Vault.INSTANCE.tree(ctx);
            if (tree == null) {
                return;
            }
            Vault.INSTANCE.write(ctx, tree, "سجل الإنجاز.md", "# سجل الإنجاز\n\n```\n" + CollectionsKt.joinToString(CollectionsKt.take(StringsKt.lines(text), 60), "\n", null, null, 0, null, null) + "\n```\n");
        } catch (Throwable unused) {
        }
    }
}
