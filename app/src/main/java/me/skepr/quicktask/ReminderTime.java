package me.skepr.quicktask;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: ReminderTime.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bJ\u001e\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010J\u0016\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010J\u0014\u0010\u0013\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0015J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u0018\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000"}, d2 = {"Lme/skepr/quicktask/ReminderTime;", "", "<init>", "()V", "dayFmt", "Ljava/text/SimpleDateFormat;", "timeFmt", "todayKey", "", "key", "millis", "", "time", "atDate", "dateKey", "hour", "", "minute", "atToday", "streak", "days", "", "isToday", "", "dayLabel"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ReminderTime {
    public static final ReminderTime INSTANCE = new ReminderTime();
    private static final SimpleDateFormat dayFmt = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
    private static final SimpleDateFormat timeFmt = new SimpleDateFormat("HH:mm", Locale.US);

    private ReminderTime() {
    }

    public final String todayKey() {
        String format = dayFmt.format(new Date());
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    public final String key(long millis) {
        String format = dayFmt.format(new Date(millis));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    public final String time(long millis) {
        String format = timeFmt.format(new Date(millis));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    public final long atDate(String dateKey, int hour, int minute) {
        Intrinsics.checkNotNullParameter(dateKey, "dateKey");
        Calendar calendar = Calendar.getInstance();
        try {
            List split$default = StringsKt.split((CharSequence) dateKey, new String[]{"-"}, false, 0);
            int parseInt = Integer.parseInt((String) split$default.get(0));
            int parseInt2 = Integer.parseInt((String) split$default.get(1)) - 1;
            int parseInt3 = Integer.parseInt((String) split$default.get(2));
            if (hour < 0) {
                hour = 9;
            }
            calendar.set(parseInt, parseInt2, parseInt3, hour, minute >= 0 ? minute : 0, 0);
            calendar.set(14, 0);
        } catch (Exception unused) {
        }
        return calendar.getTimeInMillis();
    }

    public final long atToday(int hour, int minute) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, hour);
        calendar.set(12, minute);
        calendar.set(13, 0);
        calendar.set(14, 0);
        if (calendar.getTimeInMillis() <= System.currentTimeMillis()) {
            calendar.add(6, 1);
        }
        return calendar.getTimeInMillis();
    }

    public final int streak(List<String> days) {
        Intrinsics.checkNotNullParameter(days, "days");
        int i = 0;
        if (days.isEmpty()) {
            return 0;
        }
        HashSet hashSet = CollectionsKt.toHashSet(days);
        Calendar calendar = Calendar.getInstance();
        if (!hashSet.contains(dayFmt.format(calendar.getTime()))) {
            calendar.add(6, -1);
        }
        while (hashSet.contains(dayFmt.format(calendar.getTime()))) {
            i++;
            calendar.add(6, -1);
        }
        return i;
    }

    public final boolean isToday(long millis) {
        return Intrinsics.areEqual(key(millis), todayKey());
    }

    public final String dayLabel(long millis) {
        String format = new SimpleDateFormat("d MMM", new Locale("ar")).format(new Date(millis));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }
}
