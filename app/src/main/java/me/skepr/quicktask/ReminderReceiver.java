package me.skepr.quicktask;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ReminderReceiver.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002"}, d2 = {"Lme/skepr/quicktask/ReminderReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "onReceive", "", "ctx", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "handle", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ReminderReceiver extends BroadcastReceiver {
    private static final String CHANNEL = "reminders";
    public static final String EXTRA_ID = "reminder_id";
    public static final String EXTRA_TASK = "reminder_task";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context ctx, Intent intent) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(intent, "intent");
        try {
            handle(ctx, intent);
        } catch (Throwable th) {
            try {
                CrashLog.INSTANCE.write(ctx, th);
            } catch (Throwable unused) {
            }
        }
    }

    private final void handle(Context ctx, Intent intent) {
        Object obj;
        String str;
        String str2;
        long longExtra = intent.getLongExtra(EXTRA_ID, -1L);
        String stringExtra = intent.getStringExtra(EXTRA_TASK);
        if (stringExtra == null) {
            return;
        }
        Iterator it = new Prefs(ctx).reminders().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (((Reminder) obj).getId() == longExtra) {
                    break;
                }
            }
        }
        Reminder reminder = (Reminder) obj;
        if (reminder == null || (str = reminder.getCategory()) == null) {
            str = "";
        }
        Object systemService = ctx.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        notificationManager.createNotificationChannel(new NotificationChannel(CHANNEL, "تذكيرات المهام", 4));
        int i = (int) longExtra;
        PendingIntent activity = PendingIntent.getActivity(ctx, i, new Intent(ctx, (Class<?>) TasksActivity.class), 201326592);
        Notification.Builder contentTitle = new Notification.Builder(ctx, CHANNEL).setContentTitle(stringExtra);
        if (str.length() == 0) {
            str2 = "مهمة دلوقتي";
        } else {
            str2 = "مهمة دلوقتي · " + str;
        }
        Notification build = contentTitle.setContentText(str2).setSmallIcon(android.R.drawable.ic_popup_reminder).setContentIntent(activity).setAutoCancel(true).build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        notificationManager.notify(i, build);
        TodayWidgetProvider.INSTANCE.refresh(ctx);
    }
}
