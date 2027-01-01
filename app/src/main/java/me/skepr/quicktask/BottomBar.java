package me.skepr.quicktask;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BottomBar.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000"}, d2 = {"Lme/skepr/quicktask/BottomBar;", "", "<init>", "()V", "TASKS", "", "HABITS", "CALENDAR", "NOTES", "wire", "", "a", "Landroid/app/Activity;", "current"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final class BottomBar {
    public static final String CALENDAR = "calendar";
    public static final String HABITS = "habits";
    public static final BottomBar INSTANCE = new BottomBar();
    public static final String NOTES = "notes";
    public static final String TASKS = "tasks";

    private BottomBar() {
    }

    public final void wire(final Activity a, final String current) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(current, "current");
        for (Triple triple : CollectionsKt.listOf(new Triple[]{new Triple(Integer.valueOf(R.id.nav_tasks_btn), TuplesKt.to(Integer.valueOf(R.id.nav_tasks_icon), Integer.valueOf(R.id.nav_tasks_label)), TASKS), new Triple(Integer.valueOf(R.id.nav_habits_btn), TuplesKt.to(Integer.valueOf(R.id.nav_habits_icon), Integer.valueOf(R.id.nav_habits_label)), HABITS), new Triple(Integer.valueOf(R.id.nav_calendar_btn), TuplesKt.to(Integer.valueOf(R.id.nav_calendar_icon), Integer.valueOf(R.id.nav_calendar_label)), CALENDAR), new Triple(Integer.valueOf(R.id.nav_notes_btn), TuplesKt.to(Integer.valueOf(R.id.nav_notes_icon), Integer.valueOf(R.id.nav_notes_label)), NOTES)})) {
            int intValue = ((Number) triple.component1()).intValue();
            Pair pair = (Pair) triple.component2();
            final String str = (String) triple.component3();
            int color = a.getColor(Intrinsics.areEqual(str, current) ? R.color.accent : R.color.text_muted);
            View findViewById = a.findViewById(((Number) pair.getFirst()).intValue());
            ImageView imageView = findViewById instanceof ImageView ? (ImageView) findViewById : null;
            if (imageView != null) {
                imageView.setColorFilter(color);
            }
            ((TextView) a.findViewById(((Number) pair.getSecond()).intValue())).setTextColor(color);
            a.findViewById(intValue).setOnClickListener(new View.OnClickListener() { // from class: me.skepr.quicktask.BottomBar$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BottomBar.wire$lambda$0(str, current, a, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wire$lambda$0(String str, String str2, Activity activity, View view) {
        Class cls;
        if (Intrinsics.areEqual(str, str2)) {
            return;
        }
        int hashCode = str.hashCode();
        if (hashCode == -1224929921) {
            if (str.equals(HABITS)) {
                cls = HabitsActivity.class;
            }
            cls = TasksActivity.class;
        } else if (hashCode == -178324674) {
            if (str.equals(CALENDAR)) {
                cls = CalendarActivity.class;
            }
            cls = TasksActivity.class;
        } else {
            if (hashCode == 105008833 && str.equals(NOTES)) {
                cls = NotesActivity.class;
            }
            cls = TasksActivity.class;
        }
        Map mapOf = MapsKt.mapOf(TuplesKt.to(TASKS, 0), TuplesKt.to(NOTES, 1), TuplesKt.to(HABITS, 2), TuplesKt.to(CALENDAR, 3));
        Integer num = (Integer) mapOf.get(str);
        if (num != null) {
            num.intValue();
        }
        Integer num2 = (Integer) mapOf.get(str2);
        if (num2 != null) {
            num2.intValue();
        }
        Intent addFlags = new Intent(activity, (Class<?>) cls).addFlags(131072);
        Intrinsics.checkNotNullExpressionValue(addFlags, "addFlags(...)");
        activity.startActivity(addFlags);
        activity.overridePendingTransition(0, 0);
    }
}
