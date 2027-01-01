package me.skepr.quicktask;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UiPrefs.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000"}, d2 = {"Lme/skepr/quicktask/UiPrefs;", "", "<init>", "()V", "FILE", "", "KEY", UiPrefs.KEY, "ctx", "Landroid/content/Context;", "setTheme", "", "value"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final class UiPrefs {
    private static final String FILE = "ui_cache";
    public static final UiPrefs INSTANCE = new UiPrefs();
    static final String KEY = "theme";

    private UiPrefs() {
    }

    public final String theme(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        try {
            String string = ctx.getApplicationContext().getSharedPreferences(FILE, 0).getString(KEY, "system");
            return string == null ? "system" : string;
        } catch (Throwable unused) {
            return "system";
        }
    }

    public final void setTheme(Context ctx, String value) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            ctx.getApplicationContext().getSharedPreferences(FILE, 0).edit().putString(KEY, value).apply();
        } catch (Throwable unused) {
        }
    }
}
