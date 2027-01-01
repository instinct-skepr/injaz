package me.skepr.quicktask;

import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HabitsActivity.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0014J\b\u0010\f\u001a\u00020\tH\u0002J\b\u0010\r\u001a\u00020\u0007H\u0002J \u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000"}, d2 = {"Lme/skepr/quicktask/HabitsActivity;", "Lme/skepr/quicktask/BaseActivity;", "<init>", "()V", "prefs", "Lme/skepr/quicktask/Prefs;", "list", "Landroid/widget/LinearLayout;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "render", "card", "text", "Landroid/widget/TextView;", "value", "", "size", "", "color", "", "dp", "v"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final class HabitsActivity extends BaseActivity {
    private LinearLayout list;
    private Prefs prefs;

    @Override // me.skepr.quicktask.BaseActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        HabitsActivity habitsActivity = this;
        this.prefs = new Prefs(habitsActivity);
        setContentView(R.layout.activity_habits);
        View findViewById = findViewById(R.id.scroll_main);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        Prefs prefs = null;
        BaseActivity.padBottomForBar$default(this, findViewById, 0, 2, null);
        this.list = (LinearLayout) findViewById(R.id.habit_list);
        BottomBar.INSTANCE.wire(this, BottomBar.HABITS);
        findViewById(R.id.habit_add).setOnClickListener(new View.OnClickListener() { // from class: me.skepr.quicktask.HabitsActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HabitsActivity.onCreate$lambda$0(HabitsActivity.this, view);
            }
        });
        render();
        Mirror mirror = Mirror.INSTANCE;
        Prefs prefs2 = this.prefs;
        if (prefs2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
        } else {
            prefs = prefs2;
        }
        mirror.importHabits(habitsActivity, prefs, new Function0() { // from class: me.skepr.quicktask.HabitsActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit onCreate$lambda$1;
                onCreate$lambda$1 = HabitsActivity.onCreate$lambda$1(HabitsActivity.this);
                return onCreate$lambda$1;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(HabitsActivity habitsActivity, View view) {
        EditText editText = (EditText) habitsActivity.findViewById(R.id.habit_input);
        Prefs prefs = habitsActivity.prefs;
        if (prefs == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            prefs = null;
        }
        if (prefs.addHabit(editText.getText().toString())) {
            editText.setText("");
        }
        habitsActivity.render();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$1(HabitsActivity habitsActivity) {
        habitsActivity.render();
        return Unit.INSTANCE;
    }

    private final void render() {
        LinearLayout linearLayout;
        LinearLayout linearLayout2 = this.list;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("list");
            linearLayout2 = null;
        }
        linearLayout2.removeAllViews();
        Prefs prefs = this.prefs;
        if (prefs == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            prefs = null;
        }
        List<Habit> habits = prefs.habits();
        if (habits.isEmpty()) {
            LinearLayout linearLayout3 = this.list;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("list");
                linearLayout = null;
            } else {
                linearLayout = linearLayout3;
            }
            LinearLayout card = card();
            String string = getString(R.string.no_habits);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            card.addView(text(string, 13.0f, R.color.text_muted));
            linearLayout.addView(card);
            return;
        }
        String str = ReminderTime.INSTANCE.todayKey();
        for (final Habit habit : habits) {
            LinearLayout card2 = card();
            HabitsActivity habitsActivity = this;
            LinearLayout linearLayout4 = new LinearLayout(habitsActivity);
            linearLayout4.setOrientation(0);
            linearLayout4.setGravity(16);
            TextView textView = new TextView(habitsActivity);
            textView.setText(habit.getName());
            textView.setTextSize(16.0f);
            textView.setTypeface(Typeface.DEFAULT_BOLD);
            textView.setTextColor(getColor(R.color.text));
            textView.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
            linearLayout4.addView(textView);
            TextView textView2 = new TextView(habitsActivity);
            textView2.setText(ReminderTime.INSTANCE.streak(habit.getDays()) + ' ' + getString(R.string.streak_days));
            textView2.setTextSize(12.0f);
            textView2.setTextColor(getColor(R.color.accent));
            textView2.setBackgroundResource(R.drawable.bg_dot);
            textView2.setPadding(dp(9), dp(5), dp(9), dp(5));
            linearLayout4.addView(textView2);
            card2.addView(linearLayout4);
            boolean contains = habit.getDays().contains(str);
            TextView textView3 = new TextView(habitsActivity);
            textView3.setText(getString(contains ? R.string.today_done : R.string.mark_today));
            textView3.setTextSize(14.0f);
            textView3.setGravity(17);
            textView3.setTextColor(contains ? -1 : getColor(R.color.text));
            textView3.setBackgroundResource(contains ? R.drawable.bg_button : R.drawable.bg_field);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, dp(46));
            layoutParams.topMargin = dp(10);
            textView3.setLayoutParams(layoutParams);
            textView3.setOnClickListener(new View.OnClickListener() { // from class: me.skepr.quicktask.HabitsActivity$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HabitsActivity.render$lambda$3(HabitsActivity.this, habit, view);
                }
            });
            card2.addView(textView3);
            TextView textView4 = new TextView(habitsActivity);
            textView4.setText(getString(R.string.delete));
            textView4.setTextSize(12.0f);
            textView4.setTextColor(getColor(R.color.danger));
            textView4.setPadding(0, dp(8), 0, 0);
            textView4.setOnClickListener(new View.OnClickListener() { // from class: me.skepr.quicktask.HabitsActivity$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HabitsActivity.render$lambda$4(HabitsActivity.this, habit, view);
                }
            });
            card2.addView(textView4);
            LinearLayout linearLayout5 = this.list;
            if (linearLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("list");
                linearLayout5 = null;
            }
            linearLayout5.addView(card2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void render$lambda$3(HabitsActivity habitsActivity, Habit habit, View view) {
        Prefs prefs = habitsActivity.prefs;
        if (prefs == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            prefs = null;
        }
        prefs.toggleHabitToday(habit.getName());
        habitsActivity.render();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void render$lambda$4(HabitsActivity habitsActivity, Habit habit, View view) {
        Prefs prefs = habitsActivity.prefs;
        if (prefs == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            prefs = null;
        }
        prefs.removeHabit(habit.getName());
        habitsActivity.render();
    }

    private final LinearLayout card() {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundResource(R.drawable.bg_card);
        linearLayout.setElevation(dp(4));
        linearLayout.setPadding(dp(18), dp(16), dp(18), dp(16));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = dp(12);
        linearLayout.setLayoutParams(layoutParams);
        return linearLayout;
    }

    private final TextView text(String value, float size, int color) {
        TextView textView = new TextView(this);
        textView.setText(value);
        textView.setTextSize(size);
        textView.setTextColor(getColor(color));
        return textView;
    }

    private final int dp(int v) {
        return (int) (v * getResources().getDisplayMetrics().density);
    }
}
