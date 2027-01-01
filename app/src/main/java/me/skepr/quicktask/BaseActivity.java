package me.skepr.quicktask;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseActivity.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0014J\u0012\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0014J\u001a\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0004J\b\u0010\u0010\u001a\u00020\u000fH\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0004"}, d2 = {"Lme/skepr/quicktask/BaseActivity;", "Landroid/app/Activity;", "<init>", "()V", "attachBaseContext", "", "newBase", "Landroid/content/Context;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "padBottomForBar", "scroll", "Landroid/view/View;", "extraDp", "", "navigationBarHeight", "isDark", ""}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public class BaseActivity extends Activity {
    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        String theme = UiPrefs.INSTANCE.theme(newBase);
        Configuration configuration = new Configuration(newBase.getResources().getConfiguration());
        Locale locale = new Locale("ar");
        configuration.setLocale(locale);
        configuration.setLayoutDirection(locale);
        if (!Intrinsics.areEqual(theme, "system")) {
            configuration.uiMode = (Intrinsics.areEqual(theme, "dark") ? 32 : 16) | (configuration.uiMode & (-49));
        }
        super.attachBaseContext(newBase.createConfigurationContext(configuration));
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        boolean isDark = isDark();
        int systemUiVisibility = getWindow().getDecorView().getSystemUiVisibility();
        getWindow().getDecorView().setSystemUiVisibility(isDark ? systemUiVisibility & (-8193) : systemUiVisibility | ConstantsKt.DEFAULT_BUFFER_SIZE);
        getWindow().addFlags(IntCompanionObject.MIN_VALUE);
    }

    public static /* synthetic */ void padBottomForBar$default(BaseActivity baseActivity, View view, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: padBottomForBar");
        }
        if ((i2 & 2) != 0) {
            i = 0;
        }
        baseActivity.padBottomForBar(view, i);
    }

    protected final void padBottomForBar(View scroll, int extraDp) {
        Intrinsics.checkNotNullParameter(scroll, "scroll");
        scroll.setPadding(scroll.getPaddingLeft(), scroll.getPaddingTop(), scroll.getPaddingRight(), ((int) ((extraDp + 92) * getResources().getDisplayMetrics().density)) + navigationBarHeight());
        ViewGroup viewGroup = scroll instanceof ViewGroup ? (ViewGroup) scroll : null;
        if (viewGroup != null) {
            viewGroup.setClipToPadding(false);
        }
    }

    private final int navigationBarHeight() {
        int identifier = getResources().getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier > 0) {
            return getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    protected final boolean isDark() {
        return (getResources().getConfiguration().uiMode & 48) == 32;
    }
}
