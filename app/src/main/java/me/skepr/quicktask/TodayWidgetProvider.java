package me.skepr.quicktask;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import me.skepr.quicktask.TodayWidgetProvider;

/* compiled from: TodayWidgetProvider.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016"}, d2 = {"Lme/skepr/quicktask/TodayWidgetProvider;", "Landroid/appwidget/AppWidgetProvider;", "<init>", "()V", "onUpdate", "", "ctx", "Landroid/content/Context;", "manager", "Landroid/appwidget/AppWidgetManager;", "ids", "", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final class TodayWidgetProvider extends AppWidgetProvider {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Override // android.appwidget.AppWidgetProvider
    public void onUpdate(Context ctx, AppWidgetManager manager, int[] ids) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(ids, "ids");
        try {
            for (int i : ids) {
                manager.updateAppWidget(i, INSTANCE.build(ctx));
            }
        } catch (Throwable th) {
            try {
                CrashLog.INSTANCE.write(ctx, th);
            } catch (Throwable unused) {
            }
        }
    }

    /* compiled from: TodayWidgetProvider.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002"}, d2 = {"Lme/skepr/quicktask/TodayWidgetProvider$Companion;", "", "<init>", "()V", "refresh", "", "ctx", "Landroid/content/Context;", "build", "Landroid/widget/RemoteViews;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void refresh(Context ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            try {
                AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(ctx);
                if (appWidgetManager == null) {
                    return;
                }
                for (int i : appWidgetManager.getAppWidgetIds(new ComponentName(ctx, (Class<?>) TodayWidgetProvider.class))) {
                    appWidgetManager.updateAppWidget(i, build(ctx));
                }
            } catch (Throwable unused) {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final RemoteViews build(Context ctx) {
            int i;
            int i2;
            Iterator it;
            String str;
            Prefs prefs = new Prefs(ctx);
            RemoteViews remoteViews = new RemoteViews(ctx.getPackageName(), R.layout.widget_today_layout);
            boolean isDark = QuickAddWidgetProvider.INSTANCE.isDark(ctx);
            remoteViews.setInt(R.id.w_today_root, "setBackgroundResource", isDark ? R.drawable.widget_bg_dark : R.drawable.widget_bg_light);
            int color = ctx.getColor(isDark ? R.color.w_text_dark : R.color.w_text_light);
            remoteViews.setTextColor(R.id.w_today_header, color);
            System.currentTimeMillis();
            String str2 = ReminderTime.INSTANCE.todayKey();
            List<Reminder> reminders = prefs.reminders();
            ArrayList arrayList = new ArrayList();
            Iterator it2 = reminders.iterator();
            while (true) {
                i = 1;
                i2 = 0;
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                Reminder reminder = (Reminder) next;
                if (!Intrinsics.areEqual(reminder.getDateKey(), str2) && reminder.getDateKey().compareTo(str2) >= 0) {
                    i = 0;
                }
                if (i != 0) {
                    arrayList.add(next);
                }
            }
            List take = CollectionsKt.take(CollectionsKt.sortedWith(arrayList, ComparisonsKt.compareBy(new Function1() { // from class: me.skepr.quicktask.TodayWidgetProvider$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Comparable build$lambda$1;
                    build$lambda$1 = TodayWidgetProvider.Companion.build$lambda$1((Reminder) obj);
                    return build$lambda$1;
                }
            }, new Function1() { // from class: me.skepr.quicktask.TodayWidgetProvider$Companion$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Comparable build$lambda$2;
                    build$lambda$2 = TodayWidgetProvider.Companion.build$lambda$2((Reminder) obj);
                    return build$lambda$2;
                }
            })), 4);
            int[] iArr = {R.id.w_today_1, R.id.w_today_2, R.id.w_today_3, R.id.w_today_4};
            if (take.isEmpty()) {
                remoteViews.setViewVisibility(iArr[0], 0);
                remoteViews.setTextViewText(iArr[0], ctx.getString(R.string.no_tasks));
                remoteViews.setTextColor(iArr[0], color);
                while (i < 4) {
                    remoteViews.setViewVisibility(iArr[i], 8);
                    i++;
                }
            } else {
                Iterator it3 = take.iterator();
                int i3 = 0;
                while (it3.hasNext()) {
                    Object next2 = it3.next();
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    Reminder reminder2 = (Reminder) next2;
                    int i5 = reminder2.getDateKey().compareTo(str2) < 0 ? i : i2;
                    if (i5 != 0) {
                        it = it3;
                        str = "متأخرة · ";
                    } else if (reminder2.getAtMillis() > 0) {
                        StringBuilder sb = new StringBuilder();
                        it = it3;
                        sb.append(ReminderTime.INSTANCE.time(reminder2.getAtMillis()));
                        sb.append(" · ");
                        str = sb.toString();
                    } else {
                        it = it3;
                        str = "";
                    }
                    i2 = 0;
                    remoteViews.setViewVisibility(iArr[i3], 0);
                    remoteViews.setTextViewText(iArr[i3], str + reminder2.getTask());
                    remoteViews.setTextColor(iArr[i3], i5 != 0 ? -1750963 : color);
                    i3 = i4;
                    it3 = it;
                    i = 1;
                }
                for (int size = take.size(); size < 4; size++) {
                    remoteViews.setViewVisibility(iArr[size], 8);
                }
            }
            remoteViews.setOnClickPendingIntent(R.id.w_today_root, PendingIntent.getActivity(ctx, 3, new Intent(ctx, (Class<?>) TasksActivity.class), 201326592));
            return remoteViews;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Comparable build$lambda$1(Reminder it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getDateKey();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Comparable build$lambda$2(Reminder it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Long.valueOf(it.getAtMillis());
        }
    }
}
