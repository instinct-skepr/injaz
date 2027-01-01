package me.skepr.quicktask;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: QuickAddWidgetProvider.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016"}, d2 = {"Lme/skepr/quicktask/QuickAddWidgetProvider;", "Landroid/appwidget/AppWidgetProvider;", "<init>", "()V", "onUpdate", "", "ctx", "Landroid/content/Context;", "manager", "Landroid/appwidget/AppWidgetManager;", "ids", "", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final class QuickAddWidgetProvider extends AppWidgetProvider {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Override // android.appwidget.AppWidgetProvider
    public void onUpdate(Context ctx, AppWidgetManager manager, int[] ids) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(ids, "ids");
        try {
            for (int i : ids) {
                manager.updateAppWidget(i, INSTANCE.buildViews(ctx));
            }
        } catch (Throwable th) {
            try {
                CrashLog.INSTANCE.write(ctx, th);
            } catch (Throwable unused) {
            }
        }
    }

    /* compiled from: QuickAddWidgetProvider.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002"}, d2 = {"Lme/skepr/quicktask/QuickAddWidgetProvider$Companion;", "", "<init>", "()V", "isDark", "", "ctx", "Landroid/content/Context;", "refresh", "", "buildViews", "Landroid/widget/RemoteViews;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean isDark(Context ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            try {
                String themeMode = new Prefs(ctx).getThemeMode();
                if (!Intrinsics.areEqual(themeMode, "dark")) {
                    if (Intrinsics.areEqual(themeMode, "light")) {
                        return false;
                    }
                    if ((ctx.getResources().getConfiguration().uiMode & 48) != 32) {
                        return false;
                    }
                }
                return true;
            } catch (Throwable unused) {
                return false;
            }
        }

        public final void refresh(Context ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(ctx);
            if (appWidgetManager == null) {
                return;
            }
            for (int i : appWidgetManager.getAppWidgetIds(new ComponentName(ctx, (Class<?>) QuickAddWidgetProvider.class))) {
                appWidgetManager.updateAppWidget(i, buildViews(ctx));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final RemoteViews buildViews(Context ctx) {
            boolean isDark = isDark(ctx);
            RemoteViews remoteViews = new RemoteViews(ctx.getPackageName(), R.layout.widget_layout);
            remoteViews.setInt(R.id.widget_root, "setBackgroundResource", isDark ? R.drawable.widget_bg_dark : R.drawable.widget_bg_light);
            remoteViews.setTextColor(R.id.widget_label, ctx.getColor(isDark ? R.color.w_text_dark : R.color.w_text_light));
            Intent intent = new Intent(ctx, (Class<?>) QuickAddActivity.class);
            intent.addFlags(335544320);
            remoteViews.setOnClickPendingIntent(R.id.widget_root, PendingIntent.getActivity(ctx, 1, intent, 201326592));
            return remoteViews;
        }
    }
}
