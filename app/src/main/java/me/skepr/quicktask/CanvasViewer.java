package me.skepr.quicktask;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.net.Uri;
import android.view.View;
import android.view.Window;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: CanvasViewer.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t"}, d2 = {"Lme/skepr/quicktask/CanvasViewer;", "", "<init>", "()V", "open", "", "a", "Landroid/app/Activity;", FilePickerActivity.EXTRA_PATH, "", "render", "raw"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final class CanvasViewer {
    public static final CanvasViewer INSTANCE = new CanvasViewer();

    private CanvasViewer() {
    }

    public final void open(final Activity a, final String path) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(path, "path");
        new Thread(new Runnable() { // from class: me.skepr.quicktask.CanvasViewer$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                CanvasViewer.open$lambda$2(a, path);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void open$lambda$2(final Activity activity, final String str) {
        Activity activity2 = activity;
        Uri tree = Vault.INSTANCE.tree(activity2);
        final String render = INSTANCE.render(tree == null ? null : Vault.INSTANCE.read(activity2, tree, str));
        activity.runOnUiThread(new Runnable() { // from class: me.skepr.quicktask.CanvasViewer$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                CanvasViewer.open$lambda$2$lambda$1(activity, render, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void open$lambda$2$lambda$1(Activity activity, String str, String str2) {
        View decorView;
        Activity activity2 = activity;
        ScrollView scrollView = new ScrollView(activity2);
        TextView textView = new TextView(activity2);
        textView.setText(str);
        textView.setTextSize(15.0f);
        textView.setTextColor(activity.getColor(R.color.text));
        textView.setPadding(48, 48, 48, 48);
        textView.setTextIsSelectable(true);
        scrollView.addView(textView);
        scrollView.setBackgroundColor(activity.getColor(R.color.bg));
        AlertDialog create = new AlertDialog.Builder(activity2, R.style.AppDialogTheme).setTitle(StringsKt.substringAfterLast(str2, "/", str2)).setView(scrollView).setPositiveButton("إغلاق", new DialogInterface.OnClickListener() { // from class: me.skepr.quicktask.CanvasViewer$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).create();
        create.show();
        Window window = create.getWindow();
        if (window == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        decorView.setLayoutDirection(1);
    }

    public final String render(String raw) {
        String str = raw;
        if (str == null || StringsKt.isBlank(str)) {
            return "مش قادر أقرا الملف";
        }
        try {
            JSONObject jSONObject = new JSONObject(raw);
            JSONArray optJSONArray = jSONObject.optJSONArray("nodes");
            if (optJSONArray == null) {
                return "الملف مفيهوش عُقد";
            }
            JSONArray optJSONArray2 = jSONObject.optJSONArray("edges");
            StringBuilder sb = new StringBuilder();
            sb.append("عُقد: ");
            sb.append(optJSONArray.length());
            sb.append(" · وصلات: ");
            sb.append(optJSONArray2 != null ? optJSONArray2.length() : 0);
            sb.append("\n\n");
            HashMap hashMap = new HashMap();
            int length = optJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    String optString = optJSONObject.optString("id");
                    String optString2 = optJSONObject.optString("text");
                    if (StringsKt.isBlank(optString2)) {
                        optString2 = optJSONObject.optString("url");
                    }
                    String str2 = optString2;
                    if (StringsKt.isBlank(str2)) {
                        str2 = optJSONObject.optString("file");
                    }
                    String str3 = str2;
                    Intrinsics.checkNotNull(str3);
                    hashMap.put(optString, StringsKt.take(str3, 40));
                    sb.append("▪ ");
                    String str4 = str3;
                    if (StringsKt.isBlank(str4)) {
                        str4 = "(بدون نص)";
                    }
                    sb.append(str4);
                    sb.append("\n");
                }
            }
            if (optJSONArray2 != null && optJSONArray2.length() > 0) {
                sb.append("\nالوصلات:\n");
                int length2 = optJSONArray2.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    JSONObject optJSONObject2 = optJSONArray2.optJSONObject(i2);
                    if (optJSONObject2 != null) {
                        String str5 = (String) hashMap.get(optJSONObject2.optString("fromNode"));
                        String str6 = "?";
                        if (str5 == null) {
                            str5 = "?";
                        }
                        String str7 = (String) hashMap.get(optJSONObject2.optString("toNode"));
                        if (str7 != null) {
                            str6 = str7;
                        }
                        sb.append("  ");
                        sb.append(str5);
                        sb.append(" ← ");
                        sb.append(str6);
                        if (optJSONObject2.has("label")) {
                            Intrinsics.checkNotNullExpressionValue(optJSONObject2.optString("label"), "optString(...)");
                            if (!StringsKt.isBlank(optJSONObject2.optString("label"))) {
                                sb.append(" (");
                                sb.append(optJSONObject2.optString("label"));
                                sb.append(")");
                            }
                        }
                        sb.append("\n");
                    }
                }
            }
            return sb.toString();
        } catch (Throwable th) {
            return "ملف canvas مش مقروء: " + th.getMessage();
        }
    }
}
