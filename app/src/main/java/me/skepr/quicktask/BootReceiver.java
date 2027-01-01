package me.skepr.quicktask;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.provider.Settings;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BootReceiver.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016"}, d2 = {"Lme/skepr/quicktask/BootReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "onReceive", "", "ctx", "Landroid/content/Context;", "intent", "Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final class BootReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context ctx, Intent intent) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(intent, "intent");
        try {
            String action = intent.getAction();
            if (action == null) {
                return;
            }
            if (Intrinsics.areEqual(action, "android.intent.action.BOOT_COMPLETED") || Intrinsics.areEqual(action, "android.intent.action.MY_PACKAGE_REPLACED")) {
                try {
                    Prefs prefs = new Prefs(ctx);
                    if (prefs.getBubbleEnabled()) {
                        if (Settings.canDrawOverlays(ctx)) {
                            BubbleService.INSTANCE.start(ctx);
                        } else {
                            prefs.setBubbleEnabled(false);
                        }
                    }
                } catch (Exception unused) {
                }
                long currentTimeMillis = System.currentTimeMillis();
                List<Reminder> reminders = new Prefs(ctx).reminders();
                ArrayList arrayList = new ArrayList();
                for (Object obj : reminders) {
                    if (((Reminder) obj).getAtMillis() > currentTimeMillis) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Reminders.INSTANCE.schedule(ctx, (Reminder) it.next());
                }
                TodayWidgetProvider.INSTANCE.refresh(ctx);
            }
        } catch (Throwable th) {
            try {
                CrashLog.INSTANCE.write(ctx, th);
            } catch (Throwable unused2) {
            }
        }
    }
}
