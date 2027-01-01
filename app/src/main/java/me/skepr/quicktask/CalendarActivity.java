package me.skepr.quicktask;

import android.content.ContentValues;
import android.database.Cursor;
import android.graphics.Typeface;
import android.os.Bundle;
import android.provider.CalendarContract;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Comparator;
import java.util.List;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CalendarActivity.kt */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 *2\u00020\u0001:\u0001*B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014J\b\u0010\u0011\u001a\u00020\u000eH\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0002J\b\u0010\u0014\u001a\u00020\u000eH\u0002J-\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00172\u000e\u0010\u0018\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001a0\u00192\u0006\u0010\u001b\u001a\u00020\u001cH\u0016¢\u0006\u0002\u0010\u001dJ\b\u0010\u001e\u001a\u00020\u000eH\u0002J*\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\u00132\b\u0010$\u001a\u0004\u0018\u00010%H\u0002J\u0010\u0010&\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020%H\u0002J\u0010\u0010(\u001a\u00020\u00172\u0006\u0010)\u001a\u00020\u0017H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000"}, d2 = {"Lme/skepr/quicktask/CalendarActivity;", "Lme/skepr/quicktask/BaseActivity;", "<init>", "()V", "prefs", "Lme/skepr/quicktask/Prefs;", "strip", "Landroid/widget/LinearLayout;", "dayList", "hint", "Landroid/widget/TextView;", "selectedDayStart", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "buildStrip", "hasCalendar", "", "ensureCalendar", "onRequestPermissionsResult", "requestCode", "", "permissions", "", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "renderDay", "row", "Landroid/view/View;", "time", "title", "isTask", "reminder", "Lme/skepr/quicktask/Reminder;", "insertEvent", "r", "dp", "v", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final class CalendarActivity extends BaseActivity {
    private static final int REQ_CAL = 2001;
    private LinearLayout dayList;
    private TextView hint;
    private Prefs prefs;
    private long selectedDayStart;
    private LinearLayout strip;

    @Override // me.skepr.quicktask.BaseActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        CalendarActivity calendarActivity = this;
        this.prefs = new Prefs(calendarActivity);
        setContentView(R.layout.activity_calendar);
        View findViewById = findViewById(R.id.scroll_main);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        Prefs prefs = null;
        BaseActivity.padBottomForBar$default(this, findViewById, 0, 2, null);
        this.strip = (LinearLayout) findViewById(R.id.day_strip);
        this.dayList = (LinearLayout) findViewById(R.id.day_list);
        this.hint = (TextView) findViewById(R.id.calendar_hint);
        BottomBar.INSTANCE.wire(this, BottomBar.CALENDAR);
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        this.selectedDayStart = calendar.getTimeInMillis();
        buildStrip();
        renderDay();
        ensureCalendar();
        Mirror mirror = Mirror.INSTANCE;
        Prefs prefs2 = this.prefs;
        if (prefs2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
        } else {
            prefs = prefs2;
        }
        mirror.importHabits(calendarActivity, prefs, new Function0() { // from class: me.skepr.quicktask.CalendarActivity$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit onCreate$lambda$0;
                onCreate$lambda$0 = CalendarActivity.onCreate$lambda$0(CalendarActivity.this);
                return onCreate$lambda$0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0(CalendarActivity calendarActivity) {
        calendarActivity.renderDay();
        return Unit.INSTANCE;
    }

    private final void buildStrip() {
        LinearLayout linearLayout = this.strip;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("strip");
            linearLayout = null;
        }
        linearLayout.removeAllViews();
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        for (int i = 0; i < 14; i++) {
            final Calendar calendar2 = Calendar.getInstance();
            calendar2.setTimeInMillis(calendar.getTimeInMillis());
            calendar2.add(6, i);
            TextView textView = new TextView(this);
            boolean z = calendar2.getTimeInMillis() == this.selectedDayStart;
            textView.setText(String.valueOf(calendar2.get(5)));
            textView.setTextSize(15.0f);
            textView.setGravity(17);
            textView.setWidth(dp(44));
            textView.setHeight(dp(44));
            textView.setSelected(z);
            textView.setBackgroundResource(R.drawable.bg_pill);
            textView.setTextColor(z ? -1 : getColor(R.color.text));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(dp(44), dp(44));
            layoutParams.setMarginEnd(dp(8));
            textView.setLayoutParams(layoutParams);
            textView.setOnClickListener(new View.OnClickListener() { // from class: me.skepr.quicktask.CalendarActivity$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CalendarActivity.buildStrip$lambda$2(CalendarActivity.this, calendar2, view);
                }
            });
            LinearLayout linearLayout2 = this.strip;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("strip");
                linearLayout2 = null;
            }
            linearLayout2.addView(textView);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStrip$lambda$2(CalendarActivity calendarActivity, Calendar calendar, View view) {
        calendarActivity.selectedDayStart = calendar.getTimeInMillis();
        calendarActivity.buildStrip();
        calendarActivity.renderDay();
    }

    private final boolean hasCalendar() {
        return checkSelfPermission("android.permission.READ_CALENDAR") == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ensureCalendar() {
        if (hasCalendar()) {
            return;
        }
        requestPermissions(new String[]{"android.permission.READ_CALENDAR", "android.permission.WRITE_CALENDAR"}, REQ_CAL);
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == REQ_CAL) {
            renderDay();
        }
    }

    private final void renderDay() {
        LinearLayout linearLayout = this.dayList;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dayList");
            linearLayout = null;
        }
        linearLayout.removeAllViews();
        TextView textView = this.hint;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hint");
            textView = null;
        }
        textView.setVisibility(8);
        if (!hasCalendar()) {
            TextView textView2 = this.hint;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hint");
                textView2 = null;
            }
            textView2.setVisibility(0);
            TextView textView3 = this.hint;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hint");
                textView3 = null;
            }
            textView3.setText(getString(R.string.calendar_permission_needed));
            TextView textView4 = this.hint;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hint");
                textView4 = null;
            }
            textView4.setOnClickListener(new View.OnClickListener() { // from class: me.skepr.quicktask.CalendarActivity$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CalendarActivity.this.ensureCalendar();
                }
            });
        }
        if (hasCalendar()) {
            long j = this.selectedDayStart;
            try {
                Cursor query = getContentResolver().query(CalendarContract.Instances.CONTENT_URI.buildUpon().appendPath(String.valueOf(j)).appendPath(String.valueOf(86400000 + j)).build(), new String[]{"title", "begin"}, null, null, "begin ASC");
                if (query != null) {
                    Cursor cursor = query;
                    try {
                        Cursor cursor2 = cursor;
                        while (cursor2.moveToNext()) {
                            String string = cursor2.getString(0);
                            if (string != null) {
                                long j2 = cursor2.getLong(1);
                                LinearLayout linearLayout2 = this.dayList;
                                if (linearLayout2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("dayList");
                                    linearLayout2 = null;
                                }
                                linearLayout2.addView(row(ReminderTime.INSTANCE.time(j2), string, false, null));
                            }
                        }
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(cursor, null);
                        Unit unit2 = Unit.INSTANCE;
                    } finally {
                    }
                }
            } catch (Exception unused) {
                Unit unit3 = Unit.INSTANCE;
            }
        }
        String key = ReminderTime.INSTANCE.key(this.selectedDayStart);
        Prefs prefs = this.prefs;
        if (prefs == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            prefs = null;
        }
        List<Reminder> reminders = prefs.reminders();
        ArrayList arrayList = new ArrayList();
        for (Object obj : reminders) {
            if (Intrinsics.areEqual(((Reminder) obj).getDateKey(), key)) {
                arrayList.add(obj);
            }
        }
        List<Reminder> sortedWith = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: me.skepr.quicktask.CalendarActivity$renderDay$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(Object t, Object t2) {
                return ComparisonsKt.compareValues(Long.valueOf(((Reminder) t).getAtMillis()), Long.valueOf(((Reminder) t2).getAtMillis()));
            }
        });
        if (sortedWith.isEmpty()) {
            LinearLayout linearLayout3 = this.dayList;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dayList");
                linearLayout3 = null;
            }
            if (linearLayout3.getChildCount() == 0) {
                LinearLayout linearLayout4 = this.dayList;
                if (linearLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dayList");
                    linearLayout4 = null;
                }
                String string2 = getString(R.string.no_events);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                linearLayout4.addView(row("", string2, false, null));
            }
        }
        for (Reminder reminder : sortedWith) {
            LinearLayout linearLayout5 = this.dayList;
            if (linearLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dayList");
                linearLayout5 = null;
            }
            linearLayout5.addView(row(reminder.getAtMillis() > 0 ? ReminderTime.INSTANCE.time(reminder.getAtMillis()) : "", reminder.getTask(), true, reminder));
        }
    }

    private final View row(String time, String title, boolean isTask, final Reminder reminder) {
        CalendarActivity calendarActivity = this;
        LinearLayout linearLayout = new LinearLayout(calendarActivity);
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundResource(R.drawable.bg_card);
        linearLayout.setElevation(dp(3));
        linearLayout.setPadding(dp(16), dp(12), dp(16), dp(12));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = dp(10);
        linearLayout.setLayoutParams(layoutParams);
        LinearLayout linearLayout2 = new LinearLayout(calendarActivity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        String str = time;
        if (str.length() > 0) {
            TextView textView = new TextView(calendarActivity);
            textView.setText(str);
            textView.setTextSize(12.0f);
            textView.setTextColor(getColor(R.color.accent));
            textView.setBackgroundResource(R.drawable.bg_dot);
            textView.setPadding(dp(8), dp(4), dp(8), dp(4));
            linearLayout2.addView(textView);
        }
        TextView textView2 = new TextView(calendarActivity);
        textView2.setText(title);
        textView2.setTextSize(15.0f);
        if (isTask) {
            textView2.setTypeface(Typeface.DEFAULT_BOLD);
        }
        textView2.setTextColor(getColor(R.color.text));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams2.setMarginStart(dp(10));
        textView2.setLayoutParams(layoutParams2);
        linearLayout2.addView(textView2);
        linearLayout.addView(linearLayout2);
        if (isTask && reminder != null) {
            TextView textView3 = new TextView(calendarActivity);
            textView3.setText(getString(R.string.add_to_device_calendar));
            textView3.setTextSize(12.0f);
            textView3.setTextColor(getColor(R.color.accent));
            textView3.setPadding(0, dp(8), 0, 0);
            textView3.setOnClickListener(new View.OnClickListener() { // from class: me.skepr.quicktask.CalendarActivity$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CalendarActivity.this.insertEvent(reminder);
                }
            });
            linearLayout.addView(textView3);
        }
        return linearLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void insertEvent(Reminder r) {
        if (checkSelfPermission("android.permission.WRITE_CALENDAR") != 0) {
            ensureCalendar();
            return;
        }
        long r2 = -1L;
        try {
            Cursor query = getContentResolver().query(CalendarContract.Calendars.CONTENT_URI, new String[]{"_id", "calendar_displayName"}, null, null, null);
            if (query != null) {
                Cursor cursor = query;
                try {
                    Cursor cursor2 = cursor;
                    r2 = cursor2.moveToNext() ? cursor2.getLong(0) : -1L;
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(cursor, null);
                } finally {
                }
            }
            if (r2 < 0) {
                Toast.makeText(this, "مفيش تقويم على الجهاز", 1).show();
                return;
            }
            ContentValues contentValues = new ContentValues();
            long atMillis = r.getAtMillis() > 0 ? r.getAtMillis() : ReminderTime.INSTANCE.atDate(r.getDateKey(), 9, 0);
            contentValues.put("dtstart", Long.valueOf(atMillis));
            contentValues.put("dtend", Long.valueOf(atMillis + 1800000));
            contentValues.put("title", r.getTask());
            contentValues.put("calendar_id", Long.valueOf(r2));
            contentValues.put("eventTimezone", TimeZone.getDefault().getID());
            if (getContentResolver().insert(CalendarContract.Events.CONTENT_URI, contentValues) != null) {
                Toast.makeText(this, "اتضافت في تقويم الجهاز", 0).show();
                renderDay();
            }
        } catch (Exception e) {
            Toast.makeText(this, "مش قادر أضيف الحدث: " + e.getMessage(), 1).show();
        }
    }

    private final int dp(int v) {
        return (int) (v * getResources().getDisplayMetrics().density);
    }
}
