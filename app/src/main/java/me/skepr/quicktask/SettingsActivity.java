package me.skepr.quicktask;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.PowerManager;
import android.provider.Settings;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: SettingsActivity.kt */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 52\u00020\u0001:\u00015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0014J\b\u0010\u0014\u001a\u00020\u0011H\u0014J\b\u0010\u0015\u001a\u00020\u0011H\u0002J\b\u0010\u0016\u001a\u00020\u0011H\u0002J-\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00192\u000e\u0010\u001a\u001a\n\u0012\u0006\b\u0001\u0012\u00020\f0\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016¢\u0006\u0002\u0010\u001eJ\b\u0010\u001f\u001a\u00020\u0011H\u0002J\b\u0010 \u001a\u00020\u0011H\u0002J\b\u0010!\u001a\u00020\u0011H\u0002J\b\u0010\"\u001a\u00020\u0011H\u0002J\b\u0010#\u001a\u00020\u0011H\u0002J\b\u0010$\u001a\u00020\u0011H\u0002J\b\u0010%\u001a\u00020\u0011H\u0002J\u0010\u0010&\u001a\u00020\u00112\u0006\u0010'\u001a\u00020\fH\u0002J$\u0010(\u001a\u00020\u00112\u0006\u0010'\u001a\u00020\f2\b\u0010)\u001a\u0004\u0018\u00010\f2\b\u0010*\u001a\u0004\u0018\u00010\fH\u0002J\b\u0010+\u001a\u00020\u0011H\u0002J\"\u0010,\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010-\u001a\u00020\u00192\b\u0010.\u001a\u0004\u0018\u00010/H\u0014J\b\u00100\u001a\u000201H\u0002J\b\u00102\u001a\u00020\u0011H\u0002J\u0010\u00103\u001a\u00020\u00192\u0006\u00104\u001a\u00020\u0019H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000ej\b\u0012\u0004\u0012\u00020\f`\u000fX\u0082\u0004¢\u0006\u0002\n\u0000"}, d2 = {"Lme/skepr/quicktask/SettingsActivity;", "Lme/skepr/quicktask/BaseActivity;", "<init>", "()V", "prefs", "Lme/skepr/quicktask/Prefs;", "routeStatus", "Landroid/widget/TextView;", "categoryList", "Landroid/widget/LinearLayout;", "themeRow", "pendingCategory", "", "docStack", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "renderStatus", "openMicPermission", "onRequestPermissionsResult", "requestCode", "", "permissions", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "renderMic", "openBatterySettings", "renderBubble", "toggleBubble", "renderHidden", "renderTheme", "renderCategories", "pickFileFor", "categoryName", "launchPicker", FilePickerActivity.EXTRA_TREE, FilePickerActivity.EXTRA_PATH, "pickFolder", "onActivityResult", "resultCode", "data", "Landroid/content/Intent;", "hasAllFiles", "", "openAllFilesRoute", "dp", "v", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final class SettingsActivity extends BaseActivity {
    private static final int REQ_NOTIF = 1004;
    private static final int REQ_OVERLAY = 1003;
    private static final int REQ_PICK = 1002;
    private static final int REQ_TREE = 1001;
    private LinearLayout categoryList;
    private final ArrayList<String> docStack = new ArrayList<>();
    private String pendingCategory;
    private Prefs prefs;
    private TextView routeStatus;
    private LinearLayout themeRow;

    @Override // me.skepr.quicktask.BaseActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.prefs = new Prefs(this);
        setContentView(R.layout.activity_settings);
        this.routeStatus = (TextView) findViewById(R.id.route_status);
        this.categoryList = (LinearLayout) findViewById(R.id.category_list);
        this.themeRow = (LinearLayout) findViewById(R.id.theme_row);
        findViewById(R.id.pick_folder).setOnClickListener(new View.OnClickListener() { // from class: me.skepr.quicktask.SettingsActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingsActivity.this.pickFolder();
            }
        });
        findViewById(R.id.all_files).setOnClickListener(new View.OnClickListener() { // from class: me.skepr.quicktask.SettingsActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingsActivity.this.openAllFilesRoute();
            }
        });
        findViewById(R.id.add_category).setOnClickListener(new View.OnClickListener() { // from class: me.skepr.quicktask.SettingsActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingsActivity.onCreate$lambda$2(SettingsActivity.this, view);
            }
        });
        findViewById(R.id.show_hidden).setOnClickListener(new View.OnClickListener() { // from class: me.skepr.quicktask.SettingsActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingsActivity.onCreate$lambda$3(SettingsActivity.this, view);
            }
        });
        findViewById(R.id.bubble_toggle).setOnClickListener(new View.OnClickListener() { // from class: me.skepr.quicktask.SettingsActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingsActivity.this.toggleBubble();
            }
        });
        findViewById(R.id.battery_btn).setOnClickListener(new View.OnClickListener() { // from class: me.skepr.quicktask.SettingsActivity$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingsActivity.this.openBatterySettings();
            }
        });
        findViewById(R.id.mic_btn).setOnClickListener(new View.OnClickListener() { // from class: me.skepr.quicktask.SettingsActivity$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingsActivity.this.openMicPermission();
            }
        });
        renderStatus();
        renderCategories();
        renderTheme();
        renderHidden();
        renderBubble();
        renderMic();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$2(SettingsActivity settingsActivity, View view) {
        EditText editText = (EditText) settingsActivity.findViewById(R.id.category_input);
        String obj = StringsKt.trim((CharSequence) editText.getText().toString()).toString();
        Prefs prefs = settingsActivity.prefs;
        if (prefs == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            prefs = null;
        }
        if (prefs.addCategory(obj)) {
            editText.setText("");
            settingsActivity.renderCategories();
            settingsActivity.pickFileFor(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$3(SettingsActivity settingsActivity, View view) {
        Prefs prefs = settingsActivity.prefs;
        Prefs prefs2 = null;
        if (prefs == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            prefs = null;
        }
        Prefs prefs3 = settingsActivity.prefs;
        if (prefs3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
        } else {
            prefs2 = prefs3;
        }
        prefs.setShowHidden(!prefs2.getShowHidden());
        settingsActivity.renderHidden();
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        renderStatus();
        renderCategories();
        renderBubble();
        Prefs prefs = this.prefs;
        Prefs prefs2 = null;
        if (prefs == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            prefs = null;
        }
        if (prefs.getBubbleEnabled()) {
            SettingsActivity settingsActivity = this;
            if (Settings.canDrawOverlays(settingsActivity)) {
                return;
            }
            Prefs prefs3 = this.prefs;
            if (prefs3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("prefs");
            } else {
                prefs2 = prefs3;
            }
            prefs2.setBubbleEnabled(false);
            BubbleService.INSTANCE.stop(settingsActivity);
        }
    }

    private final void renderStatus() {
        String string;
        StringBuilder sb = new StringBuilder();
        sb.append(getString(R.string.route_label));
        sb.append(": ");
        Prefs prefs = this.prefs;
        TextView textView = null;
        if (prefs == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            prefs = null;
        }
        String mode = prefs.getMode();
        if (Intrinsics.areEqual(mode, "saf")) {
            string = getString(R.string.route_saf);
        } else {
            string = Intrinsics.areEqual(mode, "files") ? getString(R.string.route_files) : getString(R.string.route_none);
        }
        sb.append(string);
        String sb2 = sb.toString();
        TextView textView2 = this.routeStatus;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("routeStatus");
        } else {
            textView = textView2;
        }
        textView.setText(sb2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openMicPermission() {
        if (checkSelfPermission("android.permission.RECORD_AUDIO") == 0) {
            Toast.makeText(this, "إذن المايك ممنوح", 0).show();
            return;
        }
        if (shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO")) {
            requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 3002);
            return;
        }
        try {
            startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + getPackageName())));
        } catch (Throwable unused) {
            Toast.makeText(this, "مش قادر أفتح الإعدادات", 1).show();
        }
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 3002) {
            renderMic();
        }
    }

    private final void renderMic() {
        ((TextView) findViewById(R.id.mic_btn)).setText(getString(checkSelfPermission("android.permission.RECORD_AUDIO") == 0 ? R.string.mic_granted : R.string.mic_denied));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openBatterySettings() {
        try {
            PowerManager powerManager = (PowerManager) getSystemService(PowerManager.class);
            if (powerManager != null && powerManager.isIgnoringBatteryOptimizations(getPackageName())) {
                Toast.makeText(this, "التطبيق مستثنى بالفعل من توفير الطاقة", 0).show();
                return;
            }
        } catch (Throwable unused) {
        }
        try {
            try {
                startActivity(new Intent("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS", Uri.parse("package:" + getPackageName())));
            } catch (Throwable unused2) {
                Toast.makeText(this, "مش قادر أفتح إعدادات البطارية", 1).show();
            }
        } catch (Throwable unused3) {
            startActivity(new Intent("android.settings.IGNORE_BATTERY_OPTIMIZATION_SETTINGS"));
        }
    }

    private final void renderBubble() {
        Prefs prefs = this.prefs;
        if (prefs == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            prefs = null;
        }
        ((TextView) findViewById(R.id.bubble_toggle)).setText(getString(prefs.getBubbleEnabled() && Settings.canDrawOverlays(this) ? R.string.bubble_on : R.string.bubble_off));
        ((TextView) findViewById(R.id.bubble_hint)).setText(getString(Settings.canDrawOverlays(this) ? R.string.bubble_notification : R.string.bubble_need_permission));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void toggleBubble() {
        SettingsActivity settingsActivity = this;
        Prefs prefs = null;
        if (!Settings.canDrawOverlays(settingsActivity)) {
            new AlertDialog.Builder(settingsActivity, R.style.AppDialogTheme).setTitle(R.string.bubble_permission_title).setMessage(R.string.bubble_permission_body).setPositiveButton(R.string.bubble_permission_ok, new DialogInterface.OnClickListener() { // from class: me.skepr.quicktask.SettingsActivity$$ExternalSyntheticLambda8
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    SettingsActivity.toggleBubble$lambda$7(SettingsActivity.this, dialogInterface, i);
                }
            }).setNegativeButton(R.string.cancel, (DialogInterface.OnClickListener) null).show();
            return;
        }
        Prefs prefs2 = this.prefs;
        if (prefs2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            prefs2 = null;
        }
        if (prefs2.getBubbleEnabled()) {
            Prefs prefs3 = this.prefs;
            if (prefs3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("prefs");
            } else {
                prefs = prefs3;
            }
            prefs.setBubbleEnabled(false);
            BubbleService.INSTANCE.stop(settingsActivity);
        } else {
            Prefs prefs4 = this.prefs;
            if (prefs4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("prefs");
            } else {
                prefs = prefs4;
            }
            prefs.setBubbleEnabled(true);
            if (Build.VERSION.SDK_INT >= 33 && checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
                requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, REQ_NOTIF);
            }
            BubbleService.INSTANCE.start(settingsActivity);
        }
        renderBubble();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void toggleBubble$lambda$7(SettingsActivity settingsActivity, DialogInterface dialogInterface, int i) {
        try {
            settingsActivity.startActivityForResult(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + settingsActivity.getPackageName())), REQ_OVERLAY);
        } catch (Exception unused) {
            settingsActivity.startActivity(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION"));
        }
    }

    private final void renderHidden() {
        TextView textView = (TextView) findViewById(R.id.show_hidden);
        Prefs prefs = this.prefs;
        if (prefs == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            prefs = null;
        }
        textView.setText(getString(prefs.getShowHidden() ? R.string.show_hidden_on : R.string.show_hidden_off));
    }

    private final void renderTheme() {
        LinearLayout linearLayout = this.themeRow;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("themeRow");
            linearLayout = null;
        }
        linearLayout.removeAllViews();
        List<Pair> listOf = CollectionsKt.listOf(new Pair[]{TuplesKt.to("system", Integer.valueOf(R.string.theme_system)), TuplesKt.to("light", Integer.valueOf(R.string.theme_light)), TuplesKt.to("dark", Integer.valueOf(R.string.theme_dark))});
        Prefs prefs = this.prefs;
        if (prefs == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            prefs = null;
        }
        String themeMode = prefs.getThemeMode();
        for (Pair pair : listOf) {
            final String str = (String) pair.component1();
            int intValue = ((Number) pair.component2()).intValue();
            TextView textView = new TextView(this);
            textView.setText(getString(intValue));
            textView.setTextSize(13.0f);
            textView.setPadding(dp(16), dp(10), dp(16), dp(10));
            textView.setBackgroundResource(R.drawable.bg_pill);
            textView.setSelected(Intrinsics.areEqual(str, themeMode));
            textView.setTextColor(Intrinsics.areEqual(str, themeMode) ? -1 : getColor(R.color.text));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.setMarginEnd(dp(8));
            textView.setLayoutParams(layoutParams);
            textView.setOnClickListener(new View.OnClickListener() { // from class: me.skepr.quicktask.SettingsActivity$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SettingsActivity.renderTheme$lambda$8(SettingsActivity.this, str, view);
                }
            });
            LinearLayout linearLayout2 = this.themeRow;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("themeRow");
                linearLayout2 = null;
            }
            linearLayout2.addView(textView);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void renderTheme$lambda$8(SettingsActivity settingsActivity, String str, View view) {
        Prefs prefs = settingsActivity.prefs;
        if (prefs == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            prefs = null;
        }
        prefs.setThemeMode(str);
        QuickAddWidgetProvider.INSTANCE.refresh(settingsActivity);
        settingsActivity.recreate();
    }

    private final void renderCategories() {
        LinearLayout linearLayout;
        LinearLayout linearLayout2 = this.categoryList;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("categoryList");
            linearLayout2 = null;
        }
        linearLayout2.removeAllViews();
        Prefs prefs = this.prefs;
        if (prefs == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            prefs = null;
        }
        List<Category> categories = prefs.categories();
        int i = 12;
        int i2 = 0;
        if (categories.isEmpty()) {
            TextView textView = new TextView(this);
            textView.setText(getString(R.string.empty_categories));
            textView.setTextSize(13.0f);
            textView.setTextColor(getColor(R.color.text_muted));
            textView.setPadding(0, dp(12), 0, 0);
            LinearLayout linearLayout3 = this.categoryList;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("categoryList");
                linearLayout = null;
            } else {
                linearLayout = linearLayout3;
            }
            linearLayout.addView(textView);
            return;
        }
        for (final Category category : categories) {
            SettingsActivity settingsActivity = this;
            LinearLayout linearLayout4 = new LinearLayout(settingsActivity);
            linearLayout4.setOrientation(1);
            linearLayout4.setPadding(i2, dp(14), i2, dp(i));
            LinearLayout linearLayout5 = new LinearLayout(settingsActivity);
            linearLayout5.setOrientation(i2);
            linearLayout5.setGravity(16);
            TextView textView2 = new TextView(settingsActivity);
            textView2.setText(category.getName());
            textView2.setTextSize(15.0f);
            textView2.setTypeface(Typeface.DEFAULT_BOLD);
            textView2.setTextColor(getColor(R.color.text));
            textView2.setLayoutParams(new LinearLayout.LayoutParams(i2, -2, 1.0f));
            linearLayout5.addView(textView2);
            TextView textView3 = new TextView(settingsActivity);
            textView3.setText(getString(R.string.pick_file));
            textView3.setTextSize(13.0f);
            textView3.setTextColor(getColor(R.color.accent));
            textView3.setPadding(dp(10), dp(6), dp(10), dp(6));
            textView3.setOnClickListener(new View.OnClickListener() { // from class: me.skepr.quicktask.SettingsActivity$$ExternalSyntheticLambda9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SettingsActivity.renderCategories$lambda$9(SettingsActivity.this, category, view);
                }
            });
            linearLayout5.addView(textView3);
            TextView textView4 = new TextView(settingsActivity);
            textView4.setText(getString(R.string.delete));
            textView4.setTextSize(13.0f);
            textView4.setTextColor(getColor(R.color.danger));
            textView4.setPadding(dp(10), dp(6), dp(4), dp(6));
            textView4.setOnClickListener(new View.OnClickListener() { // from class: me.skepr.quicktask.SettingsActivity$$ExternalSyntheticLambda10
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SettingsActivity.renderCategories$lambda$10(SettingsActivity.this, category, view);
                }
            });
            linearLayout5.addView(textView4);
            linearLayout4.addView(linearLayout5);
            TextView textView5 = new TextView(settingsActivity);
            String fileName = category.getFileName();
            if (fileName == null) {
                fileName = getString(R.string.no_file);
                Intrinsics.checkNotNullExpressionValue(fileName, "getString(...)");
            }
            textView5.setText(fileName);
            textView5.setTextSize(12.0f);
            textView5.setTextColor(getColor(R.color.text_muted));
            linearLayout4.addView(textView5);
            LinearLayout linearLayout6 = this.categoryList;
            if (linearLayout6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("categoryList");
                linearLayout6 = null;
            }
            linearLayout6.addView(linearLayout4);
            i = 12;
            i2 = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void renderCategories$lambda$9(SettingsActivity settingsActivity, Category category, View view) {
        settingsActivity.pickFileFor(category.getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void renderCategories$lambda$10(SettingsActivity settingsActivity, Category category, View view) {
        Prefs prefs = settingsActivity.prefs;
        if (prefs == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            prefs = null;
        }
        prefs.removeCategory(category.getName());
        settingsActivity.renderCategories();
        settingsActivity.renderStatus();
    }

    private final void pickFileFor(String categoryName) {
        this.pendingCategory = categoryName;
        SettingsActivity settingsActivity = this;
        Uri tree = Vault.INSTANCE.tree(settingsActivity);
        if (tree != null) {
            launchPicker(categoryName, tree.toString(), null);
        } else {
            Toast.makeText(settingsActivity, "اختار مجلد الڤولت الأول", 1).show();
        }
    }

    private final void launchPicker(String categoryName, String tree, String path) {
        Intent intent = new Intent(this, (Class<?>) FilePickerActivity.class);
        if (tree != null) {
            intent.putExtra(FilePickerActivity.EXTRA_TREE, tree);
        }
        if (path != null) {
            intent.putExtra(FilePickerActivity.EXTRA_PATH, path);
        }
        intent.putExtra(FilePickerActivity.EXTRA_CATEGORY, categoryName);
        startActivityForResult(intent, REQ_PICK);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pickFolder() {
        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
        intent.addFlags(195);
        try {
            startActivityForResult(intent, REQ_TREE);
        } catch (Exception unused) {
            Toast.makeText(this, "المنتقي مش متاح", 1).show();
        }
    }

    @Override // android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        Prefs prefs = null;
        if (requestCode == REQ_TREE && resultCode == -1) {
            if ((data != null ? data.getData() : null) != null) {
                Uri data2 = data.getData();
                Intrinsics.checkNotNull(data2);
                try {
                    getContentResolver().takePersistableUriPermission(data2, 3);
                } catch (Exception unused) {
                }
                renderStatus();
                String str = this.pendingCategory;
                if (str != null) {
                    launchPicker(str, data2.toString(), null);
                } else {
                    Toast.makeText(this, "دلوقتي اختار ملف لكل تصنيف", 1).show();
                }
            }
        }
        if (requestCode == REQ_OVERLAY) {
            SettingsActivity settingsActivity = this;
            if (Settings.canDrawOverlays(settingsActivity)) {
                Prefs prefs2 = this.prefs;
                if (prefs2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("prefs");
                    prefs2 = null;
                }
                prefs2.setBubbleEnabled(true);
                BubbleService.INSTANCE.start(settingsActivity);
            }
            renderBubble();
        }
        if (requestCode == REQ_PICK && resultCode == -1 && data != null) {
            String str2 = this.pendingCategory;
            this.pendingCategory = null;
            if (str2 == null) {
                return;
            }
            String stringExtra = data.getStringExtra(FilePickerActivity.RES_REL);
            if (stringExtra == null && (stringExtra = data.getStringExtra(FilePickerActivity.RES_NAME)) == null) {
                return;
            }
            Prefs prefs3 = this.prefs;
            if (prefs3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("prefs");
            } else {
                prefs = prefs3;
            }
            prefs.setCategoryFile(str2, stringExtra);
            renderCategories();
            renderStatus();
        }
    }

    private final boolean hasAllFiles() {
        if (Build.VERSION.SDK_INT >= 30) {
            return Environment.isExternalStorageManager();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openAllFilesRoute() {
        Toast.makeText(this, "البيانات كلها في ملفات جوه الڤولت، فاختار مجلد الڤولت من المنتقي الأول", 1).show();
        pickFolder();
    }

    private final int dp(int v) {
        return (int) (v * getResources().getDisplayMetrics().density);
    }
}
