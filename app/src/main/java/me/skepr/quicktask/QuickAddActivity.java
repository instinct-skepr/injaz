package me.skepr.quicktask;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.DecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.NumberPicker;
import android.widget.TextView;
import android.widget.Toast;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;

/* compiled from: QuickAddActivity.kt */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0015\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 H2\u00020\u0001:\u0001HB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0014J\u0010\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\rH\u0002J+\u0010 \u001a\u00020!2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\r0#2\u0006\u0010$\u001a\u00020\t2\u0006\u0010%\u001a\u00020\tH\u0002¢\u0006\u0002\u0010&J\u0010\u0010'\u001a\u00020\u001b2\u0006\u0010(\u001a\u00020!H\u0002J \u0010)\u001a\u00020\u001b2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/H\u0002J\b\u00100\u001a\u00020\u0015H\u0002J\b\u00101\u001a\u00020\u001bH\u0002J\b\u00102\u001a\u00020\u001bH\u0002J\u0010\u00103\u001a\u00020\u001b2\u0006\u0010,\u001a\u00020-H\u0002J \u00104\u001a\u00020\u001b2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/H\u0002J-\u00105\u001a\u00020\u001b2\u0006\u00106\u001a\u00020\t2\u000e\u00107\u001a\n\u0012\u0006\b\u0001\u0012\u00020\r0#2\u0006\u00108\u001a\u000209H\u0016¢\u0006\u0002\u0010:J\n\u0010;\u001a\u0004\u0018\u00010\rH\u0002J\u0010\u0010<\u001a\u00020\u001b2\u0006\u0010=\u001a\u00020-H\u0002J\u0010\u0010>\u001a\u00020\u001b2\u0006\u0010=\u001a\u00020-H\u0002J\u0010\u0010?\u001a\u00020\t2\u0006\u0010@\u001a\u00020\tH\u0002J&\u0010A\u001a\u00020\u001b2\u0006\u0010B\u001a\u00020C2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020F0E2\u0006\u0010*\u001a\u00020+H\u0002J\b\u0010G\u001a\u00020\u001bH\u0014R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000"}, d2 = {"Lme/skepr/quicktask/QuickAddActivity;", "Lme/skepr/quicktask/BaseActivity;", "<init>", "()V", "io", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "Ljava/util/concurrent/ExecutorService;", "selected", "", "hour", "minute", "dateKey", "", "recorder", "Lme/skepr/quicktask/VoiceRecorder;", "speech", "Lme/skepr/quicktask/LiveSpeech;", "audioFile", "Ljava/io/File;", "recording", "", "spokenText", "timer", "Landroid/os/Handler;", "seconds", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "postUi", "text", "numberPicker", "Landroid/widget/NumberPicker;", "values", "", "index", "width", "([Ljava/lang/String;II)Landroid/widget/NumberPicker;", "tintPicker", "p", "startRecording", "input", "Landroid/widget/EditText;", "status", "Landroid/widget/TextView;", "mic", "Landroid/widget/ImageView;", "hasMic", "askMic", "openAppSettings", "tick", "stopRecording", "onRequestPermissionsResult", "requestCode", "permissions", "grantResults", "", "(I[Ljava/lang/String;[I)V", "saveAudio", "pickDate", "chip", "pickTime", "dp", "v", "save", "prefs", "Lme/skepr/quicktask/Prefs;", "cats", "", "Lme/skepr/quicktask/Category;", "onDestroy", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final class QuickAddActivity extends BaseActivity {
    private static final int REQ_AUDIO = 3001;
    private File audioFile;
    private int minute;
    private VoiceRecorder recorder;
    private boolean recording;
    private int seconds;
    private int selected;
    private LiveSpeech speech;
    private final ExecutorService io = Executors.newSingleThreadExecutor();
    private int hour = -1;
    private String dateKey = ReminderTime.INSTANCE.todayKey();
    private String spokenText = "";
    private final Handler timer = new Handler(Looper.getMainLooper());

    @Override // me.skepr.quicktask.BaseActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        QuickAddActivity quickAddActivity = this;
        final Prefs prefs = new Prefs(quickAddActivity);
        List<Category> categories = prefs.categories();
        ArrayList arrayList = new ArrayList();
        for (Object obj : categories) {
            if (((Category) obj).getHasFile()) {
                arrayList.add(obj);
            }
        }
        final ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            Toast.makeText(quickAddActivity, R.string.not_configured, 1).show();
            startActivity(new Intent(quickAddActivity, (Class<?>) SettingsActivity.class));
            finish();
            return;
        }
        setContentView(R.layout.activity_quick_add);
        getWindow().setLayout(-1, -1);
        getWindow().setSoftInputMode(4);
        final EditText editText = (EditText) findViewById(R.id.task_input);
        final LinearLayout linearLayout = (LinearLayout) findViewById(R.id.pills);
        View findViewById = findViewById(R.id.sheet_root);
        findViewById(R.id.sheet_scrim).setOnClickListener(new View.OnClickListener() { // from class: me.skepr.quicktask.QuickAddActivity$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QuickAddActivity.this.finish();
            }
        });
        findViewById.setClickable(true);
        if (Build.VERSION.SDK_INT >= 31) {
            getWindow().addFlags(4);
            getWindow().setBackgroundBlurRadius(dp(28));
        }
        findViewById.setTranslationY(getResources().getDisplayMetrics().density * 40.0f);
        findViewById.setAlpha(0.0f);
        findViewById.animate().translationY(0.0f).alpha(1.0f).setDuration(150L).setInterpolator(new DecelerateInterpolator()).start();
        int i = 0;
        for (Object obj2 : arrayList2) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            TextView textView = new TextView(quickAddActivity);
            textView.setText(((Category) obj2).getName());
            textView.setTextSize(14.0f);
            textView.setPadding(dp(16), dp(10), dp(16), dp(10));
            textView.setBackgroundResource(R.drawable.bg_pill);
            textView.setSelected(i == 0);
            textView.setTextColor(i == 0 ? -1 : getColor(R.color.text));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.setMarginEnd(dp(8));
            textView.setLayoutParams(layoutParams);
            final int pillIndex = i;
            textView.setOnClickListener(new View.OnClickListener() { // from class: me.skepr.quicktask.QuickAddActivity$$ExternalSyntheticLambda9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    QuickAddActivity.onCreate$lambda$3$lambda$2(QuickAddActivity.this, pillIndex, linearLayout, view);
                }
            });
            linearLayout.addView(textView);
            i = i2;
        }
        final View findViewById2 = findViewById(R.id.sheet_scrim);
        final View findViewById3 = findViewById(R.id.sheet_root);
        findViewById2.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: me.skepr.quicktask.QuickAddActivity$$ExternalSyntheticLambda10
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                QuickAddActivity.onCreate$lambda$4(findViewById2, QuickAddActivity.this, findViewById3);
            }
        });
        editText.requestFocus();
        editText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: me.skepr.quicktask.QuickAddActivity$$ExternalSyntheticLambda11
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView2, int i3, KeyEvent keyEvent) {
                boolean onCreate$lambda$5;
                onCreate$lambda$5 = QuickAddActivity.onCreate$lambda$5(QuickAddActivity.this, prefs, arrayList2, editText, textView2, i3, keyEvent);
                return onCreate$lambda$5;
            }
        });
        editText.postDelayed(new Runnable() { // from class: me.skepr.quicktask.QuickAddActivity$$ExternalSyntheticLambda12
            @Override // java.lang.Runnable
            public final void run() {
                QuickAddActivity.onCreate$lambda$6(QuickAddActivity.this, editText);
            }
        }, 80L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$3$lambda$2(QuickAddActivity quickAddActivity, int i, LinearLayout linearLayout, View view) {
        quickAddActivity.selected = i;
        int childCount = linearLayout.getChildCount();
        int i2 = 0;
        while (i2 < childCount) {
            View childAt = linearLayout.getChildAt(i2);
            Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.widget.TextView");
            TextView textView = (TextView) childAt;
            textView.setSelected(i2 == i);
            textView.setTextColor(i2 == i ? -1 : quickAddActivity.getColor(R.color.text));
            i2++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$4(View view, QuickAddActivity quickAddActivity, View view2) {
        Rect rect = new Rect();
        view.getWindowVisibleDisplayFrame(rect);
        int height = view.getRootView().getHeight() - rect.bottom;
        if (height <= quickAddActivity.dp(120)) {
            height = 0;
        }
        float f = -height;
        if (view2.getTranslationY() == f) {
            return;
        }
        view2.setTranslationY(f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onCreate$lambda$5(QuickAddActivity quickAddActivity, Prefs prefs, List list, EditText editText, TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        Intrinsics.checkNotNull(editText);
        quickAddActivity.save(prefs, list, editText);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$6(QuickAddActivity quickAddActivity, EditText editText) {
        Object systemService = quickAddActivity.getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).showSoftInput(editText, 1);
    }

    private final void postUi(final String text) {
        runOnUiThread(new Runnable() { // from class: me.skepr.quicktask.QuickAddActivity$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                QuickAddActivity.postUi$lambda$7(QuickAddActivity.this, text);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void postUi$lambda$7(QuickAddActivity quickAddActivity, String str) {
        Toast.makeText(quickAddActivity, str, 1).show();
    }

    private final NumberPicker numberPicker(String[] values, int index, int width) {
        NumberPicker numberPicker = new NumberPicker(this);
        numberPicker.setMinValue(0);
        numberPicker.setMaxValue(values.length - 1);
        numberPicker.setDisplayedValues(values);
        numberPicker.setValue(index);
        numberPicker.setDescendantFocusability(393216);
        numberPicker.setLayoutParams(new LinearLayout.LayoutParams(width, -2));
        return numberPicker;
    }

    private final void tintPicker(NumberPicker p) {
        tintPicker$walk(getColor(R.color.text), p);
    }

    private static final void tintPicker$walk(int i, View view) {
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(i);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = viewGroup.getChildAt(i2);
                Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                tintPicker$walk(i, childAt);
            }
        }
    }

    private final void startRecording(EditText input, final TextView status, ImageView mic) {
        LiveSpeech liveSpeech;
        if (!hasMic()) {
            askMic();
            return;
        }
        status.setVisibility(0);
        status.setText("بيجهز التسجيل…");
        this.seconds = 0;
        QuickAddActivity quickAddActivity = this;
        VoiceRecorder voiceRecorder = new VoiceRecorder(quickAddActivity);
        boolean start = voiceRecorder.start();
        this.recorder = start ? voiceRecorder : null;
        Log.i("Injaz", "recorder start = " + start);
        LiveSpeech liveSpeech2 = new LiveSpeech(quickAddActivity, new Function1() { // from class: me.skepr.quicktask.QuickAddActivity$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit startRecording$lambda$8;
                startRecording$lambda$8 = QuickAddActivity.startRecording$lambda$8(QuickAddActivity.this, status, (String) obj);
                return startRecording$lambda$8;
            }
        }, new Function1() { // from class: me.skepr.quicktask.QuickAddActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit startRecording$lambda$9;
                startRecording$lambda$9 = QuickAddActivity.startRecording$lambda$9(status, (String) obj);
                return startRecording$lambda$9;
            }
        });
        this.speech = liveSpeech2;
        boolean z = liveSpeech2.isAvailable();
        if (z && (liveSpeech = this.speech) != null) {
            liveSpeech.start();
        }
        if (!start && !z) {
            status.setVisibility(0);
            StringBuilder sb = new StringBuilder("التسجيل مش شغال على الجهاز ده: ");
            String lastError = voiceRecorder.getLastError();
            sb.append(lastError != null ? lastError : "سبب غير معروف");
            status.setText(sb.toString());
            mic.setImageResource(R.drawable.ic_mic);
            mic.setColorFilter(getColor(R.color.text));
            this.recording = false;
            return;
        }
        if (!start) {
            status.setVisibility(0);
            StringBuilder sb2 = new StringBuilder("الصوت مش شغال: ");
            String lastError2 = voiceRecorder.getLastError();
            sb2.append(lastError2 != null ? lastError2 : "سبب غير معروف");
            sb2.append(z ? " — بيسجل الكلام بس" : "");
            status.setText(sb2.toString());
        } else if (!z) {
            status.setVisibility(0);
            status.setText("تحويل الكلام لنص مش متاح، التسجيل الصوتي شغال");
        }
        this.recording = true;
        mic.setImageResource(R.drawable.ic_stop);
        mic.setColorFilter(-1750963);
        Log.i("Injaz", "recording started, speech=" + z);
        tick(status);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startRecording$lambda$8(QuickAddActivity quickAddActivity, TextView textView, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        quickAddActivity.spokenText = text;
        textView.setVisibility(0);
        textView.setText("🎙 " + text);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startRecording$lambda$9(TextView textView, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        textView.setVisibility(0);
        textView.setText(msg);
        return Unit.INSTANCE;
    }

    private final boolean hasMic() {
        return checkSelfPermission("android.permission.RECORD_AUDIO") == 0;
    }

    private final void askMic() {
        if (shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO")) {
            new AlertDialog.Builder(this, R.style.AppDialogTheme).setTitle("إذن المايك").setMessage("التسجيل وتحويل الكلام لنص محتاجين إذن المايك.").setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() { // from class: me.skepr.quicktask.QuickAddActivity$$ExternalSyntheticLambda5
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    QuickAddActivity.askMic$lambda$10(QuickAddActivity.this, dialogInterface, i);
                }
            }).setNegativeButton(R.string.cancel, (DialogInterface.OnClickListener) null).show();
        } else {
            new AlertDialog.Builder(this, R.style.AppDialogTheme).setTitle("الإذن مقفول").setMessage("إذن المايك مرفوض من قبل. افتح إعدادات التطبيق واسمح بالمايك، وبعدين ارجع جرّب تاني.").setPositiveButton("افتح الإعدادات", new DialogInterface.OnClickListener() { // from class: me.skepr.quicktask.QuickAddActivity$$ExternalSyntheticLambda6
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    QuickAddActivity.this.openAppSettings();
                }
            }).setNegativeButton(R.string.cancel, (DialogInterface.OnClickListener) null).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void askMic$lambda$10(QuickAddActivity quickAddActivity, DialogInterface dialogInterface, int i) {
        quickAddActivity.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, REQ_AUDIO);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openAppSettings() {
        try {
            startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + getPackageName())));
        } catch (Throwable unused) {
            Toast.makeText(this, "مش قادر أفتح الإعدادات", 1).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void tick(final TextView status) {
        if (this.recording) {
            this.seconds++;
            if (StringsKt.isBlank(this.spokenText)) {
                status.setVisibility(0);
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String format = String.format(Locale.US, "● بيسجل %02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(this.seconds / 60), Integer.valueOf(this.seconds % 60)}, 2));
                Intrinsics.checkNotNullExpressionValue(format, "format(...)");
                status.setText(format);
            }
            this.timer.postDelayed(new Runnable() { // from class: me.skepr.quicktask.QuickAddActivity$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    QuickAddActivity.this.tick(status);
                }
            }, 1000L);
        }
    }

    private final void stopRecording(EditText input, TextView status, ImageView mic) {
        CharSequence charSequence = "";
        String str;
        this.recording = false;
        this.timer.removeCallbacksAndMessages(null);
        LiveSpeech liveSpeech = this.speech;
        if (liveSpeech != null) {
            liveSpeech.stop();
        }
        LiveSpeech liveSpeech2 = this.speech;
        if (liveSpeech2 != null) {
            liveSpeech2.release();
        }
        this.speech = null;
        VoiceRecorder voiceRecorder = this.recorder;
        this.audioFile = voiceRecorder != null ? voiceRecorder.stop() : null;
        this.recorder = null;
        mic.setImageResource(R.drawable.ic_mic);
        mic.setColorFilter(getColor(R.color.text));
        status.setVisibility(0);
        status.setText("بيحفظ…");
        if (!StringsKt.isBlank(this.spokenText)) {
            String obj = StringsKt.trim((CharSequence) input.getText().toString()).toString();
            if (obj.length() == 0) {
                str = this.spokenText;
            } else {
                str = obj + ' ' + this.spokenText;
            }
            input.setText(str);
            input.setSelection(input.getText().length());
        }
        status.setVisibility(0);
        if (this.audioFile != null) {
            StringBuilder sb = new StringBuilder("✅ اتسجل (");
            File file = this.audioFile;
            Intrinsics.checkNotNull(file);
            sb.append(file.length() / 1024);
            sb.append(" KB) — هيتحفظ في الڤولت مع المهمة");
            charSequence = sb.toString();
        }
        status.setText(charSequence);
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == REQ_AUDIO) {
            if ((!(grantResults.length == 0)) && grantResults[0] == 0) {
                View findViewById = findViewById(R.id.task_input);
                Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
                View findViewById2 = findViewById(R.id.voice_status);
                Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
                View findViewById3 = findViewById(R.id.mic_button);
                Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
                startRecording((EditText) findViewById, (TextView) findViewById2, (ImageView) findViewById3);
                return;
            }
        }
        if (requestCode == REQ_AUDIO) {
            TextView textView = (TextView) findViewById(R.id.voice_status);
            textView.setVisibility(0);
            textView.setText("إذن المايك مرفوض، فالتسجيل والكلام مش هيشتغل");
            if (shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO")) {
                return;
            }
            askMic();
        }
    }

    private final String saveAudio() {
        File file = this.audioFile;
        if (file == null) {
            return null;
        }
        QuickAddActivity quickAddActivity = this;
        Uri tree = Vault.INSTANCE.tree(quickAddActivity);
        if (tree == null) {
            postUi("التسجيل مش هيتحفظ: مفيش مجلد ڤولت متسجل");
            return null;
        }
        String str = "voice_" + new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss", Locale.US).format(new Date()) + ".m4a";
        try {
            byte[] readBytes = FilesKt.readBytes(file);
            boolean writeBytes = Vault.INSTANCE.writeBytes(quickAddActivity, tree, "مرفقات الإنجاز/" + str, readBytes);
            Log.i("Injaz", "voice saved=" + writeBytes + " name=" + str + " size=" + readBytes.length);
            if (writeBytes) {
                return str;
            }
            postUi("مش قادر أحفظ التسجيل في الڤوت، المهمة هتتحفظ من غير الصوت");
            return null;
        } catch (Exception e) {
            postUi("مش قادر أقرا التسجيل: " + e.getMessage());
            return null;
        }
    }

    private final void pickDate(final TextView chip) {
        Calendar calendar = Calendar.getInstance();
        try {
            List split$default = StringsKt.split((CharSequence) this.dateKey, new String[]{"-"}, false, 0);
            calendar.set(Integer.parseInt((String) split$default.get(0)), Integer.parseInt((String) split$default.get(1)) - 1, Integer.parseInt((String) split$default.get(2)));
        } catch (Exception unused) {
        }
        IntRange intRange = new IntRange(1, 31);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
        Iterator<Integer> it = intRange.iterator();
        while (it.hasNext()) {
            int nextInt = ((IntIterator) it).nextInt();
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format(Locale.US, "%02d", Arrays.copyOf(new Object[]{Integer.valueOf(nextInt)}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            arrayList.add(format);
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        String[] strArr2 = {"يناير", "فبراير", "مارس", "أبريل", "مايو", "يونيو", "يوليو", "أغسطس", "سبتمبر", "أكتوبر", "نوفمبر", "ديسمبر"};
        int i = calendar.get(1);
        IntRange intRange2 = new IntRange(0, 5);
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange2, 10));
        Iterator<Integer> it2 = intRange2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(String.valueOf(((IntIterator) it2).nextInt() + i));
        }
        final String[] strArr3 = (String[]) arrayList2.toArray(new String[0]);
        final NumberPicker numberPicker = numberPicker(strArr, calendar.get(5) - 1, dp(64));
        final NumberPicker numberPicker2 = numberPicker(strArr2, calendar.get(2), dp(96));
        final NumberPicker numberPicker3 = numberPicker(strArr3, 0, dp(84));
        Iterator it3 = CollectionsKt.listOf(new NumberPicker[]{numberPicker, numberPicker2, numberPicker3}).iterator();
        while (it3.hasNext()) {
            tintPicker((NumberPicker) it3.next());
        }
        QuickAddActivity quickAddActivity = this;
        LinearLayout linearLayout = new LinearLayout(quickAddActivity);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        linearLayout.setPadding(dp(12), dp(8), dp(12), 0);
        linearLayout.addView(numberPicker);
        linearLayout.addView(numberPicker2);
        linearLayout.addView(numberPicker3);
        new AlertDialog.Builder(quickAddActivity, R.style.AppDialogTheme).setTitle(R.string.date_chip).setView(linearLayout).setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() { // from class: me.skepr.quicktask.QuickAddActivity$$ExternalSyntheticLambda13
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                QuickAddActivity.pickDate$lambda$16(QuickAddActivity.this, strArr3, numberPicker3, numberPicker2, numberPicker, chip, dialogInterface, i2);
            }
        }).setNegativeButton(R.string.cancel, (DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pickDate$lambda$16(QuickAddActivity quickAddActivity, String[] strArr, NumberPicker numberPicker, NumberPicker numberPicker2, NumberPicker numberPicker3, TextView textView, DialogInterface dialogInterface, int i) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format(Locale.US, "%04d-%02d-%02d", Arrays.copyOf(new Object[]{Integer.valueOf(Integer.parseInt(strArr[numberPicker.getValue()])), Integer.valueOf(numberPicker2.getValue() + 1), Integer.valueOf(numberPicker3.getValue() + 1)}, 3));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        quickAddActivity.dateKey = format;
        textView.setText(ReminderTime.INSTANCE.dayLabel(ReminderTime.INSTANCE.atDate(quickAddActivity.dateKey, 0, 0)));
    }

    private final void pickTime(final TextView chip) {
        Calendar calendar = Calendar.getInstance();
        IntRange intRange = new IntRange(0, 23);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
        Iterator<Integer> it = intRange.iterator();
        while (it.hasNext()) {
            int nextInt = ((IntIterator) it).nextInt();
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format(Locale.US, "%02d", Arrays.copyOf(new Object[]{Integer.valueOf(nextInt)}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            arrayList.add(format);
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        IntRange intRange2 = new IntRange(0, 59);
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange2, 10));
        Iterator<Integer> it2 = intRange2.iterator();
        while (it2.hasNext()) {
            int nextInt2 = ((IntIterator) it2).nextInt();
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String format2 = String.format(Locale.US, "%02d", Arrays.copyOf(new Object[]{Integer.valueOf(nextInt2)}, 1));
            Intrinsics.checkNotNullExpressionValue(format2, "format(...)");
            arrayList2.add(format2);
        }
        String[] strArr2 = (String[]) arrayList2.toArray(new String[0]);
        int i = this.hour;
        if (i < 0) {
            i = calendar.get(11);
        }
        final NumberPicker numberPicker = numberPicker(strArr, i, dp(80));
        final NumberPicker numberPicker2 = numberPicker(strArr2, this.hour >= 0 ? this.minute : calendar.get(12), dp(80));
        tintPicker(numberPicker);
        tintPicker(numberPicker2);
        QuickAddActivity quickAddActivity = this;
        LinearLayout linearLayout = new LinearLayout(quickAddActivity);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        linearLayout.setPadding(dp(12), dp(8), dp(12), 0);
        linearLayout.addView(numberPicker);
        TextView textView = new TextView(quickAddActivity);
        textView.setText(":");
        textView.setTextSize(22.0f);
        textView.setTextColor(getColor(R.color.text));
        textView.setPadding(dp(8), 0, dp(8), 0);
        linearLayout.addView(textView);
        linearLayout.addView(numberPicker2);
        new AlertDialog.Builder(quickAddActivity, R.style.AppDialogTheme).setTitle(R.string.time_chip).setView(linearLayout).setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() { // from class: me.skepr.quicktask.QuickAddActivity$$ExternalSyntheticLambda7
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                QuickAddActivity.pickTime$lambda$19(QuickAddActivity.this, numberPicker, numberPicker2, chip, dialogInterface, i2);
            }
        }).setNegativeButton(R.string.cancel, (DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pickTime$lambda$19(QuickAddActivity quickAddActivity, NumberPicker numberPicker, NumberPicker numberPicker2, TextView textView, DialogInterface dialogInterface, int i) {
        quickAddActivity.hour = numberPicker.getValue();
        quickAddActivity.minute = numberPicker2.getValue();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format(Locale.US, "%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(quickAddActivity.hour), Integer.valueOf(quickAddActivity.minute)}, 2));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        textView.setText(format);
        textView.setSelected(true);
        textView.setTextColor(-1);
    }

    private final int dp(int v) {
        return (int) (v * getResources().getDisplayMetrics().density);
    }

    private final void save(final Prefs prefs, List<Category> cats, final EditText input) {
        final String obj = StringsKt.trim((CharSequence) input.getText().toString()).toString();
        if (obj.length() == 0) {
            finish();
            return;
        }
        Category category = (Category) CollectionsKt.getOrNull(cats, this.selected);
        final Category category2 = category == null ? (Category) CollectionsKt.first((List) cats) : category;
        input.setEnabled(false);
        this.io.execute(new Runnable() { // from class: me.skepr.quicktask.QuickAddActivity$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                QuickAddActivity.save$lambda$22(QuickAddActivity.this, prefs, category2, obj, input);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void save$lambda$22(final QuickAddActivity quickAddActivity, Prefs prefs, Category category, String str, final EditText editText) {
        String str2;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        try {
            if (quickAddActivity.hour >= 0) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                str2 = String.format(Locale.US, "%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(quickAddActivity.hour), Integer.valueOf(quickAddActivity.minute)}, 2));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            } else {
                str2 = null;
            }
            String str3 = str2;
            String saveAudio = quickAddActivity.saveAudio();
            prefs.addTask(category.getName(), str, quickAddActivity.dateKey, str3, saveAudio);
            prefs.setLastCategory(category.getName());
            prefs.rescheduleReminders();
            Mirror.INSTANCE.writeTask(quickAddActivity, prefs, category, str, quickAddActivity.dateKey, str3, saveAudio, new Function1() { // from class: me.skepr.quicktask.QuickAddActivity$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit save$lambda$22$lambda$20;
                    save$lambda$22$lambda$20 = QuickAddActivity.save$lambda$22$lambda$20(quickAddActivity, ((Boolean) obj).booleanValue());
                    return save$lambda$22$lambda$20;
                }
            });
        } catch (Exception e) {
            String message = e.getMessage();
            String t = message;
            if (message == null) {
                t = e.toString();
            }
            objectRef.element = t;
        }
        quickAddActivity.runOnUiThread(new Runnable() { // from class: me.skepr.quicktask.QuickAddActivity$$ExternalSyntheticLambda15
            @Override // java.lang.Runnable
            public final void run() {
                QuickAddActivity.save$lambda$22$lambda$21(objectRef, quickAddActivity, editText);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit save$lambda$22$lambda$20(QuickAddActivity quickAddActivity, boolean z) {
        if (!z) {
            quickAddActivity.postUi("اتحفظت محليًا، بس مش قادر أكتب في ملف الڤولت");
        }
        TodayWidgetProvider.INSTANCE.refresh(quickAddActivity);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void save$lambda$22$lambda$21(Ref.ObjectRef objectRef, QuickAddActivity quickAddActivity, EditText editText) {
        if (objectRef.element == null) {
            QuickAddActivity quickAddActivity2 = quickAddActivity;
            TodayWidgetProvider.INSTANCE.refresh(quickAddActivity2);
            Toast.makeText(quickAddActivity2, R.string.saved, 0).show();
            if (quickAddActivity.hour >= 0 && Build.VERSION.SDK_INT >= 33 && quickAddActivity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
                Toast.makeText(quickAddActivity2, R.string.notifications_denied, 1).show();
            }
            quickAddActivity.setResult(-1);
            quickAddActivity.finish();
            return;
        }
        editText.setEnabled(true);
        Toast.makeText(quickAddActivity, "مشكلة في الكتابة: " + ((String) objectRef.element), 1).show();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.timer.removeCallbacksAndMessages(null);
        VoiceRecorder voiceRecorder = this.recorder;
        if (voiceRecorder != null) {
            voiceRecorder.cancel();
        }
        LiveSpeech liveSpeech = this.speech;
        if (liveSpeech != null) {
            liveSpeech.release();
        }
        this.io.shutdown();
    }
}
