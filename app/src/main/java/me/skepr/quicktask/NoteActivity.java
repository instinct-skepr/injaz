package me.skepr.quicktask;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextWatcher;
import android.text.format.DateFormat;
import android.text.method.LinkMovementMethod;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.webkit.JavascriptInterface;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStream;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import me.skepr.quicktask.Links;
import me.skepr.quicktask.NoteActivity;
import me.skepr.quicktask.NotesIndex;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: NoteActivity.kt */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001iB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010/H\u0014J\b\u00100\u001a\u00020-H\u0002J\b\u00101\u001a\u00020-H\u0002J\b\u00102\u001a\u00020-H\u0002J\b\u00103\u001a\u00020-H\u0002J\b\u00104\u001a\u00020-H\u0002J\b\u00105\u001a\u00020-H\u0002J\b\u00106\u001a\u00020-H\u0002J\u0010\u00107\u001a\u00020-2\u0006\u00108\u001a\u00020\u0005H\u0002J\b\u00109\u001a\u00020\u0005H\u0002J\b\u0010:\u001a\u00020-H\u0002J\b\u0010;\u001a\u00020-H\u0002J\u0010\u0010<\u001a\u00020-2\u0006\u0010=\u001a\u00020\u0005H\u0002J\u0018\u0010>\u001a\u00020-2\u0006\u0010?\u001a\u00020@2\u0006\u0010=\u001a\u00020\u0005H\u0002J\b\u0010A\u001a\u00020-H\u0002J\b\u0010B\u001a\u00020-H\u0002J\b\u0010C\u001a\u00020-H\u0002J\b\u0010D\u001a\u00020-H\u0002J\u0010\u0010E\u001a\u00020-2\u0006\u0010F\u001a\u00020GH\u0002J\u0010\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020IH\u0002J\b\u0010K\u001a\u00020-H\u0002J\b\u0010L\u001a\u00020-H\u0002J\b\u0010M\u001a\u00020-H\u0002J\b\u0010N\u001a\u00020-H\u0002J\b\u0010O\u001a\u00020-H\u0002J\b\u0010P\u001a\u00020-H\u0002J\u0010\u0010Q\u001a\u00020-2\u0006\u0010R\u001a\u00020\u0005H\u0002J\u0010\u0010S\u001a\u00020-2\u0006\u0010T\u001a\u00020\u0005H\u0002J-\u0010U\u001a\u00020-2\u0006\u0010V\u001a\u00020I2\u000e\u0010W\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050X2\u0006\u0010Y\u001a\u00020ZH\u0016¢\u0006\u0002\u0010[J\b\u0010\\\u001a\u00020-H\u0002J\u0010\u0010]\u001a\u00020-2\u0006\u0010^\u001a\u00020\u0005H\u0002J\u0012\u0010_\u001a\u0004\u0018\u00010`2\u0006\u0010a\u001a\u00020\u0005H\u0002J\u000e\u0010b\u001a\b\u0012\u0004\u0012\u00020\u00050cH\u0002J\b\u0010d\u001a\u00020-H\u0002J\u0010\u0010e\u001a\u00020-2\u0006\u0010f\u001a\u00020\u0007H\u0002J\u0010\u0010g\u001a\u00020I2\u0006\u0010h\u001a\u00020IH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u0019\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001b0\u001aj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001b`\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082\u0004¢\u0006\u0002\n\u0000"}, d2 = {"Lme/skepr/quicktask/NoteActivity;", "Lme/skepr/quicktask/BaseActivity;", "<init>", "()V", FilePickerActivity.EXTRA_PATH, "", "title", "Landroid/widget/TextView;", "view", "editor", "Landroid/widget/EditText;", "scroll", "Landroid/widget/ScrollView;", "status", "toggle", "save", "propsRow", "Landroid/widget/LinearLayout;", "propsScroll", "Landroid/view/View;", "toolsRow", "toolsScroll", "index", "Lme/skepr/quicktask/NotesIndex;", "text", "images", "Ljava/util/HashMap;", "Landroid/graphics/drawable/Drawable;", "Lkotlin/collections/HashMap;", "recorder", "Lme/skepr/quicktask/VoiceRecorder;", "pendingRecordBtn", "web", "Landroid/webkit/WebView;", "webLoaded", "", "editorText", "autoSave", "Ljava/lang/Runnable;", "editing", "saving", "dirty", "main", "Landroid/os/Handler;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "build", "renderView", "renderProps", "updateStatus", "enterEdit", "exitEdit", "buildTools", "insertAtCursor", "snippet", "currentText", "persist", "exitEditQuiet", "askConflict", "newText", "writeOut", FilePickerActivity.EXTRA_TREE, "Landroid/net/Uri;", "reloadFromVault", "confirmLeave", "menu", "outline", "jumpTo", "h", "Lme/skepr/quicktask/Links$Heading;", "lineOffset", "", "line", "backlinks", "graph", "renameNote", "snapshots", "compose", "previewLink", "openLink", "target", "openPath", "p", "onRequestPermissionsResult", "requestCode", "permissions", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "setupWeb", "pushToWeb", "md", "serveImage", "Landroid/webkit/WebResourceResponse;", "name", "imageTargets", "", "loadImages", "toggleRecord", "btn", "dp", "v", "Bridge"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final class NoteActivity extends BaseActivity {
    private boolean dirty;
    private boolean editing;
    private EditText editor;
    private String editorText;
    private NotesIndex index;
    private String path;
    private TextView pendingRecordBtn;
    private LinearLayout propsRow;
    private View propsScroll;
    private VoiceRecorder recorder;
    private TextView save;
    private boolean saving;
    private ScrollView scroll;
    private TextView status;
    private TextView title;
    private TextView toggle;
    private LinearLayout toolsRow;
    private View toolsScroll;
    private TextView view;
    private WebView web;
    private boolean webLoaded;
    private String text = "";
    private final HashMap<String, Drawable> images = new HashMap<>();
    private final Runnable autoSave = new Runnable() { // from class: me.skepr.quicktask.NoteActivity$$ExternalSyntheticLambda46
        @Override // java.lang.Runnable
        public final void run() {
            NoteActivity.autoSave$lambda$0(NoteActivity.this);
        }
    };
    private final Handler main = new Handler(Looper.getMainLooper());

    /* JADX INFO: Access modifiers changed from: private */
    public static final void autoSave$lambda$0(NoteActivity noteActivity) {
        if (noteActivity.editing && noteActivity.dirty && !noteActivity.saving) {
            noteActivity.persist();
        }
    }

    @Override // me.skepr.quicktask.BaseActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            build();
        } catch (Throwable th) {
            NoteActivity noteActivity = this;
            CrashLog.INSTANCE.write(noteActivity, th);
            TextView textView = new TextView(noteActivity);
            StringBuilder sb = new StringBuilder("شاشة الملاحظة وقعت: ");
            String message = th.getMessage();
            if (message == null) {
                message = th.toString();
            }
            sb.append(message);
            sb.append("\n\nالسجل في files/last_crash.txt");
            textView.setText(sb.toString());
            textView.setPadding(48, 96, 48, 48);
            textView.setTextColor(getColor(R.color.text));
            setContentView(textView);
        }
    }

    private final void build() {
        setContentView(R.layout.activity_note);
        String stringExtra = getIntent().getStringExtra(FilePickerActivity.EXTRA_PATH);
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.path = stringExtra;
        this.title = (TextView) findViewById(R.id.note_title);
        this.view = (TextView) findViewById(R.id.note_view);
        this.editor = (EditText) findViewById(R.id.note_editor);
        this.scroll = (ScrollView) findViewById(R.id.note_scroll);
        this.status = (TextView) findViewById(R.id.note_status);
        this.toggle = (TextView) findViewById(R.id.note_toggle);
        this.save = (TextView) findViewById(R.id.note_save);
        this.propsRow = (LinearLayout) findViewById(R.id.note_props);
        this.propsScroll = findViewById(R.id.note_props_scroll);
        this.toolsRow = (LinearLayout) findViewById(R.id.note_tools);
        this.toolsScroll = findViewById(R.id.note_tools_scroll);
        this.index = new NotesIndex(this);
        TextView textView = this.view;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view");
            textView = null;
        }
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        TextView textView3 = this.title;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("title");
            textView3 = null;
        }
        String str = this.path;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException(FilePickerActivity.EXTRA_PATH);
            str = null;
        }
        textView3.setText(StringsKt.removeSuffix(StringsKt.substringAfterLast(str, "/", str), (CharSequence) ".md"));
        findViewById(R.id.note_back).setOnClickListener(new View.OnClickListener() { // from class: me.skepr.quicktask.NoteActivity$$ExternalSyntheticLambda19
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NoteActivity.build$lambda$1(NoteActivity.this, view);
            }
        });
        findViewById(R.id.note_menu).setOnClickListener(new View.OnClickListener() { // from class: me.skepr.quicktask.NoteActivity$$ExternalSyntheticLambda20
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NoteActivity.this.menu();
            }
        });
        TextView textView4 = this.toggle;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toggle");
            textView4 = null;
        }
        textView4.setOnClickListener(new View.OnClickListener() { // from class: me.skepr.quicktask.NoteActivity$$ExternalSyntheticLambda21
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NoteActivity.build$lambda$3(NoteActivity.this, view);
            }
        });
        TextView textView5 = this.save;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("save");
            textView5 = null;
        }
        textView5.setOnClickListener(new View.OnClickListener() { // from class: me.skepr.quicktask.NoteActivity$$ExternalSyntheticLambda22
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NoteActivity.this.persist();
            }
        });
        EditText editText = this.editor;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editor");
            editText = null;
        }
        editText.addTextChangedListener(new TextWatcher() { // from class: me.skepr.quicktask.NoteActivity$build$5
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int a, int b, int c) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int a, int b, int c) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                NoteActivity.this.dirty = true;
                NoteActivity.this.updateStatus();
            }
        });
        buildTools();
        setupWeb();
        TextView textView6 = this.status;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("status");
        } else {
            textView2 = textView6;
        }
        textView2.setText(getString(R.string.note_loading));
        new Thread(new Runnable() { // from class: me.skepr.quicktask.NoteActivity$$ExternalSyntheticLambda23
            @Override // java.lang.Runnable
            public final void run() {
                NoteActivity.build$lambda$6(NoteActivity.this);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void build$lambda$1(NoteActivity noteActivity, View view) {
        if (noteActivity.dirty) {
            noteActivity.confirmLeave();
        } else {
            noteActivity.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void build$lambda$3(NoteActivity noteActivity, View view) {
        if (noteActivity.editing) {
            noteActivity.exitEdit();
        } else {
            noteActivity.enterEdit();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void build$lambda$6(final NoteActivity noteActivity) {
        NoteActivity noteActivity2 = noteActivity;
        Uri tree = Vault.INSTANCE.tree(noteActivity2);
        String str = null;
        if (tree != null) {
            Vault vault = Vault.INSTANCE;
            String str2 = noteActivity.path;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(FilePickerActivity.EXTRA_PATH);
            } else {
                str = str2;
            }
            str = vault.read(noteActivity2, tree, str);
        }
        final String strFinal = str;
        noteActivity.main.post(new Runnable() { // from class: me.skepr.quicktask.NoteActivity$$ExternalSyntheticLambda35
            @Override // java.lang.Runnable
            public final void run() {
                NoteActivity.build$lambda$6$lambda$5(noteActivity, strFinal);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void build$lambda$6$lambda$5(NoteActivity noteActivity, String str) {
        noteActivity.text = str == null ? "" : str;
        if (str != null) {
            noteActivity.renderView();
            noteActivity.loadImages();
            return;
        }
        TextView textView = noteActivity.status;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("status");
            textView = null;
        }
        textView.setText(noteActivity.getString(R.string.note_read_failed));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void renderView() {
        TextView textView = this.view;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view");
            textView = null;
        }
        textView.setText(Md.INSTANCE.render(this.text, getColor(R.color.accent), getColor(R.color.text_muted), new Function1() { // from class: me.skepr.quicktask.NoteActivity$$ExternalSyntheticLambda39
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit renderView$lambda$7;
                renderView$lambda$7 = NoteActivity.renderView$lambda$7(NoteActivity.this, (String) obj);
                return renderView$lambda$7;
            }
        }, this.images));
        renderProps();
        updateStatus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit renderView$lambda$7(NoteActivity noteActivity, String target) {
        Intrinsics.checkNotNullParameter(target, "target");
        noteActivity.openLink(target);
        return Unit.INSTANCE;
    }

    private final void renderProps() {
        LinearLayout linearLayout = this.propsRow;
        View view = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("propsRow");
            linearLayout = null;
        }
        linearLayout.removeAllViews();
        List<Pair<String, String>> props = Frontmatter.INSTANCE.props(Frontmatter.INSTANCE.split(this.text).getYaml());
        if (props.isEmpty()) {
            View view2 = this.propsScroll;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("propsScroll");
            } else {
                view = view2;
            }
            view.setVisibility(8);
            return;
        }
        View view3 = this.propsScroll;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("propsScroll");
            view3 = null;
        }
        view3.setVisibility(0);
        for (Pair<String, String> pair : props) {
            String component1 = pair.component1();
            String component2 = pair.component2();
            TextView textView = new TextView(this);
            textView.setText(component1 + ": " + component2);
            textView.setTextSize(11.0f);
            textView.setTextColor(getColor(R.color.text));
            textView.setBackgroundResource(R.drawable.bg_pill);
            textView.setPadding(dp(10), dp(5), dp(10), dp(5));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.setMarginEnd(dp(6));
            textView.setLayoutParams(layoutParams);
            LinearLayout linearLayout2 = this.propsRow;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("propsRow");
                linearLayout2 = null;
            }
            linearLayout2.addView(textView);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateStatus() {
        String str;
        String currentText = this.editing ? currentText() : this.text;
        int wordCount = Md.INSTANCE.wordCount(currentText);
        TextView textView = this.status;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("status");
            textView = null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(wordCount);
        sb.append(' ');
        sb.append(getString(R.string.note_words));
        sb.append(" · ");
        sb.append(currentText.length());
        sb.append(' ');
        sb.append(getString(R.string.note_chars));
        if (this.dirty) {
            str = " · " + getString(R.string.note_unsaved);
        } else {
            str = "";
        }
        sb.append(str);
        textView.setText(sb.toString());
    }

    private final void enterEdit() {
        this.editing = true;
        this.editorText = this.text;
        WebView webView = this.web;
        TextView textView = null;
        if (webView != null) {
            webView.setVisibility(0);
            if (this.webLoaded) {
                pushToWeb(this.text);
            } else {
                webView.loadUrl("file:///android_asset/editor.html");
            }
        } else {
            EditText editText = this.editor;
            if (editText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editor");
                editText = null;
            }
            editText.setText(this.text);
            EditText editText2 = this.editor;
            if (editText2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editor");
                editText2 = null;
            }
            editText2.setVisibility(0);
        }
        ScrollView scrollView = this.scroll;
        if (scrollView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scroll");
            scrollView = null;
        }
        scrollView.setVisibility(8);
        TextView textView2 = this.save;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("save");
            textView2 = null;
        }
        textView2.setVisibility(0);
        View view = this.toolsScroll;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolsScroll");
            view = null;
        }
        view.setVisibility(0);
        TextView textView3 = this.toggle;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toggle");
        } else {
            textView = textView3;
        }
        textView.setText(getString(R.string.note_read));
        updateStatus();
    }

    private final void exitEdit() {
        if (this.dirty) {
            persist();
        }
        this.editing = false;
        WebView webView = this.web;
        if (webView != null) {
            webView.setVisibility(8);
        }
        EditText editText = this.editor;
        TextView textView = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editor");
            editText = null;
        }
        editText.setVisibility(8);
        ScrollView scrollView = this.scroll;
        if (scrollView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scroll");
            scrollView = null;
        }
        scrollView.setVisibility(0);
        TextView textView2 = this.save;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("save");
            textView2 = null;
        }
        textView2.setVisibility(8);
        View view = this.toolsScroll;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolsScroll");
            view = null;
        }
        view.setVisibility(8);
        TextView textView3 = this.toggle;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toggle");
        } else {
            textView = textView3;
        }
        textView.setText(getString(R.string.note_edit));
        renderView();
    }

    private final void buildTools() {
        List<Pair> listOf = CollectionsKt.listOf(new Pair[]{TuplesKt.to("H", "## "), TuplesKt.to("B", "**"), TuplesKt.to("I", "*"), TuplesKt.to("•", "- "), TuplesKt.to("☐", "- [ ] "), TuplesKt.to("‹›", "`"), TuplesKt.to("[[]]", "[[")});
        NoteActivity noteActivity = this;
        final TextView textView = new TextView(noteActivity);
        textView.setText("🎤");
        float f = 13.0f;
        textView.setTextSize(13.0f);
        int i = 17;
        textView.setGravity(17);
        textView.setTextColor(getColor(R.color.text));
        textView.setBackgroundResource(R.drawable.bg_field);
        textView.setPadding(dp(12), dp(6), dp(12), dp(6));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMarginEnd(dp(6));
        textView.setLayoutParams(layoutParams);
        textView.setOnClickListener(new View.OnClickListener() { // from class: me.skepr.quicktask.NoteActivity$$ExternalSyntheticLambda16
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NoteActivity.this.toggleRecord(textView);
            }
        });
        LinearLayout linearLayout = this.toolsRow;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolsRow");
            linearLayout = null;
        }
        linearLayout.addView(textView);
        for (Pair pair : listOf) {
            String str = (String) pair.component1();
            final String str2 = (String) pair.component2();
            TextView textView2 = new TextView(noteActivity);
            textView2.setText(str);
            textView2.setTextSize(f);
            textView2.setGravity(i);
            textView2.setTextColor(getColor(R.color.text));
            textView2.setBackgroundResource(R.drawable.bg_field);
            textView2.setPadding(dp(12), dp(6), dp(12), dp(6));
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams2.setMarginEnd(dp(6));
            textView2.setLayoutParams(layoutParams2);
            textView2.setOnClickListener(new View.OnClickListener() { // from class: me.skepr.quicktask.NoteActivity$$ExternalSyntheticLambda17
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    NoteActivity.this.insertAtCursor(str2);
                }
            });
            LinearLayout linearLayout2 = this.toolsRow;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolsRow");
                linearLayout2 = null;
            }
            linearLayout2.addView(textView2);
            f = 13.0f;
            i = 17;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void insertAtCursor(String snippet) {
        String str;
        EditText editText;
        Pair pair;
        WebView webView = this.web;
        if (webView != null && this.webLoaded) {
            int hashCode = snippet.hashCode();
            if (hashCode == 42) {
                if (snippet.equals("*")) {
                    pair = TuplesKt.to("*", "*");
                }
                pair = TuplesKt.to(snippet, "");
            } else if (hashCode == 96) {
                if (snippet.equals("`")) {
                    pair = TuplesKt.to("`", "`");
                }
                pair = TuplesKt.to(snippet, "");
            } else if (hashCode != 1344) {
                if (hashCode == 2912 && snippet.equals("[[")) {
                    pair = TuplesKt.to("[[", "]]");
                }
                pair = TuplesKt.to(snippet, "");
            } else {
                if (snippet.equals("**")) {
                    pair = TuplesKt.to("**", "**");
                }
                pair = TuplesKt.to(snippet, "");
            }
            webView.evaluateJavascript("window.Injaz.insert(" + JSONObject.quote((String) pair.getFirst()) + ',' + JSONObject.quote((String) pair.getSecond()) + ");", null);
            return;
        }
        EditText editText2 = this.editor;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editor");
            editText2 = null;
        }
        int coerceAtLeast = RangesKt.coerceAtLeast(editText2.getSelectionStart(), 0);
        EditText editText3 = this.editor;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editor");
            editText3 = null;
        }
        int coerceAtLeast2 = RangesKt.coerceAtLeast(editText3.getSelectionEnd(), 0);
        int min = Math.min(coerceAtLeast, coerceAtLeast2);
        int max = Math.max(coerceAtLeast, coerceAtLeast2);
        EditText editText4 = this.editor;
        if (editText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editor");
            editText4 = null;
        }
        Editable text = editText4.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        String obj = text.subSequence(min, max).toString();
        int hashCode2 = snippet.hashCode();
        if (hashCode2 == 42) {
            if (snippet.equals("*")) {
                str = "*" + obj + '*';
            }
            str = snippet + obj;
        } else if (hashCode2 == 96) {
            if (snippet.equals("`")) {
                str = "`" + obj + '`';
            }
            str = snippet + obj;
        } else if (hashCode2 != 1344) {
            if (hashCode2 == 2912 && snippet.equals("[[")) {
                str = "[[" + obj + "]]";
            }
            str = snippet + obj;
        } else {
            if (snippet.equals("**")) {
                str = "**" + obj + "**";
            }
            str = snippet + obj;
        }
        EditText editText5 = this.editor;
        if (editText5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editor");
            editText5 = null;
        }
        editText5.getText().replace(min, max, str);
        EditText editText6 = this.editor;
        if (editText6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editor");
            editText = null;
        } else {
            editText = editText6;
        }
        editText.setSelection(min + str.length());
    }

    private final String currentText() {
        if (this.web != null && this.webLoaded) {
            String str = this.editorText;
            return str == null ? this.text : str;
        }
        EditText editText = this.editor;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editor");
            editText = null;
        }
        return editText.getText().toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void persist() {
        if (this.saving || !this.editing) {
            return;
        }
        final String currentText = currentText();
        if (Intrinsics.areEqual(currentText, this.text)) {
            this.dirty = false;
            exitEditQuiet();
            return;
        }
        this.saving = true;
        TextView textView = this.status;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("status");
            textView = null;
        }
        textView.setText(getString(R.string.note_saving));
        new Thread(new Runnable() { // from class: me.skepr.quicktask.NoteActivity$$ExternalSyntheticLambda40
            @Override // java.lang.Runnable
            public final void run() {
                NoteActivity.persist$lambda$11(NoteActivity.this, currentText);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void persist$lambda$11(NoteActivity noteActivity, String str) {
        NotesIndex notesIndex = noteActivity.index;
        Pair<Long, Long> pair = null;
        String str2 = null;
        if (notesIndex == null) {
            Intrinsics.throwUninitializedPropertyAccessException("index");
            notesIndex = null;
        }
        String str3 = noteActivity.path;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(FilePickerActivity.EXTRA_PATH);
            str3 = null;
        }
        long mtime = notesIndex.mtime(str3);
        NoteActivity noteActivity2 = noteActivity;
        final Uri tree = Vault.INSTANCE.tree(noteActivity2);
        if (tree != null) {
            Vault vault = Vault.INSTANCE;
            String str4 = noteActivity.path;
            if (str4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(FilePickerActivity.EXTRA_PATH);
            } else {
                str2 = str4;
            }
            pair = vault.fileMeta(noteActivity2, tree, str2);
        }
        final boolean z = pair != null && mtime > 0 && pair.getFirst().longValue() > mtime + ((long) 1500);
        noteActivity.main.post(new Runnable() { // from class: me.skepr.quicktask.NoteActivity$$ExternalSyntheticLambda34
            @Override // java.lang.Runnable
            public final void run() {
                NoteActivity.persist$lambda$11$lambda$10(tree, noteActivity, z, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void persist$lambda$11$lambda$10(Uri uri, NoteActivity noteActivity, boolean z, String str) {
        if (uri != null) {
            if (!z) {
                noteActivity.writeOut(uri, str);
                return;
            } else {
                noteActivity.saving = false;
                noteActivity.askConflict(str);
                return;
            }
        }
        noteActivity.saving = false;
        TextView textView = noteActivity.status;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("status");
            textView = null;
        }
        textView.setText(noteActivity.getString(R.string.note_read_failed));
    }

    private final void exitEditQuiet() {
        this.editing = false;
        WebView webView = this.web;
        if (webView != null) {
            webView.setVisibility(8);
        }
        EditText editText = this.editor;
        TextView textView = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editor");
            editText = null;
        }
        editText.setVisibility(8);
        ScrollView scrollView = this.scroll;
        if (scrollView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scroll");
            scrollView = null;
        }
        scrollView.setVisibility(0);
        TextView textView2 = this.save;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("save");
            textView2 = null;
        }
        textView2.setVisibility(8);
        View view = this.toolsScroll;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolsScroll");
            view = null;
        }
        view.setVisibility(8);
        TextView textView3 = this.toggle;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toggle");
        } else {
            textView = textView3;
        }
        textView.setText(getString(R.string.note_edit));
        renderView();
    }

    private final void askConflict(final String newText) {
        String string = getString(R.string.note_conflict_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(R.string.note_conflict_body);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = getString(R.string.note_conflict_mine);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String string4 = getString(R.string.note_conflict_theirs);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        AppDialog.INSTANCE.confirm(this, string, string2, string3, string4, new Function1() { // from class: me.skepr.quicktask.NoteActivity$$ExternalSyntheticLambda49
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit askConflict$lambda$13;
                askConflict$lambda$13 = NoteActivity.askConflict$lambda$13(NoteActivity.this, newText, ((Boolean) obj).booleanValue());
                return askConflict$lambda$13;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Unit askConflict$lambda$13(NoteActivity noteActivity, String str, boolean z) {
        if (z) {
            final Uri tree = Vault.INSTANCE.tree(noteActivity);
            if (tree == null) {
                return Unit.INSTANCE;
            }
            new Thread(new Runnable() { // from class: me.skepr.quicktask.NoteActivity$$ExternalSyntheticLambda47
                @Override // java.lang.Runnable
                public final void run() {
                    noteActivity.writeOut(tree, str);
                }
            }).start();
        } else {
            noteActivity.reloadFromVault();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void writeOut(Uri tree, final String newText) {
        String str;
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        try {
            Snapshots snapshots = Snapshots.INSTANCE;
            NoteActivity noteActivity = this;
            String str2 = this.path;
            String str3 = null;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(FilePickerActivity.EXTRA_PATH);
                str2 = null;
            }
            snapshots.save(noteActivity, str2, this.text);
            try {
                File file = new File(getFilesDir(), "backup");
                file.mkdirs();
                StringBuilder sb = new StringBuilder();
                String str4 = this.path;
                if (str4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(FilePickerActivity.EXTRA_PATH);
                    str = null;
                } else {
                    str = str4;
                }
                sb.append(StringsKt.replace(str, '/', '_', false));
                sb.append(".bak");
                FilesKt.writeText(new File(file, sb.toString()), this.text, kotlin.text.Charsets.UTF_8);
            } catch (Throwable unused) {
            }
            Vault vault = Vault.INSTANCE;
            NoteActivity noteActivity2 = this;
            String str5 = this.path;
            if (str5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(FilePickerActivity.EXTRA_PATH);
            } else {
                str3 = str5;
            }
            booleanRef.element = vault.write(noteActivity2, tree, str3, newText);
        } catch (Throwable th) {
            Log.w("Injaz", "write failed", th);
        }
        this.main.post(new Runnable() { // from class: me.skepr.quicktask.NoteActivity$$ExternalSyntheticLambda31
            @Override // java.lang.Runnable
            public final void run() {
                NoteActivity.writeOut$lambda$14(NoteActivity.this, booleanRef, newText);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void writeOut$lambda$14(NoteActivity noteActivity, Ref.BooleanRef booleanRef, String str) {
        noteActivity.saving = false;
        TextView textView = null;
        if (booleanRef.element) {
            noteActivity.text = str;
            noteActivity.dirty = false;
            if (!noteActivity.editing) {
                noteActivity.exitEditQuiet();
            }
            TextView textView2 = noteActivity.status;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("status");
            } else {
                textView = textView2;
            }
            textView.setText(noteActivity.getString(R.string.note_saved));
            return;
        }
        TextView textView3 = noteActivity.status;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("status");
        } else {
            textView = textView3;
        }
        textView.setText(noteActivity.getString(R.string.note_save_failed));
    }

    private final void reloadFromVault() {
        TextView textView = this.status;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("status");
            textView = null;
        }
        textView.setText(getString(R.string.note_loading));
        new Thread(new Runnable() { // from class: me.skepr.quicktask.NoteActivity$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                NoteActivity.reloadFromVault$lambda$16(NoteActivity.this);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void reloadFromVault$lambda$16(final NoteActivity noteActivity) {
        NoteActivity noteActivity2 = noteActivity;
        Uri tree = Vault.INSTANCE.tree(noteActivity2);
        String str = null;
        if (tree != null) {
            Vault vault = Vault.INSTANCE;
            String str2 = noteActivity.path;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(FilePickerActivity.EXTRA_PATH);
            } else {
                str = str2;
            }
            str = vault.read(noteActivity2, tree, str);
        }
        final String strFinal2 = str;
        noteActivity.main.post(new Runnable() { // from class: me.skepr.quicktask.NoteActivity$$ExternalSyntheticLambda32
            @Override // java.lang.Runnable
            public final void run() {
                NoteActivity.reloadFromVault$lambda$16$lambda$15(strFinal2, noteActivity);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.widget.TextView] */
    public static final void reloadFromVault$lambda$16$lambda$15(String str, NoteActivity noteActivity) {
        EditText editText = null;
        if (str != null) {
            noteActivity.text = str;
            noteActivity.dirty = false;
            EditText editText2 = noteActivity.editor;
            if (editText2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editor");
            } else {
                editText = editText2;
            }
            editText.setText(noteActivity.text);
            noteActivity.renderView();
            return;
        }
        // RECONSTRUCTED: jadx emitted "?? r1" here; the smali assigns noteActivity.status (a TextView).
        TextView r1 = noteActivity.status;
        if (r1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("status");
            r1 = null;
        }
        r1.setText(noteActivity.getString(R.string.note_read_failed));
    }

    private final void confirmLeave() {
        String string = getString(R.string.note_unsaved_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(R.string.note_unsaved_body);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = getString(R.string.note_save);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String string4 = getString(R.string.note_discard);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        AppDialog.INSTANCE.confirm(this, string, string2, string3, string4, new Function1() { // from class: me.skepr.quicktask.NoteActivity$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit confirmLeave$lambda$19;
                confirmLeave$lambda$19 = NoteActivity.confirmLeave$lambda$19(NoteActivity.this, ((Boolean) obj).booleanValue());
                return confirmLeave$lambda$19;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit confirmLeave$lambda$19(final NoteActivity noteActivity, boolean z) {
        if (z) {
            final String currentText = noteActivity.currentText();
            final Uri tree = Vault.INSTANCE.tree(noteActivity);
            if (tree != null) {
                new Thread(new Runnable() { // from class: me.skepr.quicktask.NoteActivity$$ExternalSyntheticLambda24
                    @Override // java.lang.Runnable
                    public final void run() {
                        noteActivity.writeOut(tree, currentText);
                    }
                }).start();
            }
            noteActivity.main.postDelayed(new Runnable() { // from class: me.skepr.quicktask.NoteActivity$$ExternalSyntheticLambda25
                @Override // java.lang.Runnable
                public final void run() {
                    noteActivity.finish();
                }
            }, 700L);
        } else {
            noteActivity.finish();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void menu() {
        AppDialog.INSTANCE.list(this, "أدوات الملاحظة", CollectionsKt.listOf(new String[]{"المخطط", "الروابط الصادرة", "الروابط الراجعة", "الوسوم", "الحواشي", "الجراف المحلي", "إضافة للمفضلة", "إعادة تسمية", "النسخ السابقة", "نسخ محتوى ملاحظة هنا", "معاينة رابط"}), new Function1() { // from class: me.skepr.quicktask.NoteActivity$$ExternalSyntheticLambda38
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit menu$lambda$24;
                menu$lambda$24 = NoteActivity.menu$lambda$24(NoteActivity.this, ((Integer) obj).intValue());
                return menu$lambda$24;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit menu$lambda$24$lambda$20(NoteActivity noteActivity, int i) {
        noteActivity.openLink(Links.INSTANCE.wikilinks(noteActivity.text).get(i));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit menu$lambda$24$lambda$21(NoteActivity noteActivity, int i) {
        AppDialog.INSTANCE.message(noteActivity, "وسم", "#" + Links.INSTANCE.tags(noteActivity.text).get(i));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit menu$lambda$24$lambda$23(NoteActivity noteActivity, List list, int i) {
        noteActivity.jumpTo(new Links.Heading(1, (String) ((Pair) list.get(i)).getFirst(), 0));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit menu$lambda$24(final NoteActivity noteActivity, int i) {
        switch (i) {
            case 0:
                noteActivity.outline();
                break;
            case 1:
                AppDialog.INSTANCE.list(noteActivity, "روابط صادرة", Links.INSTANCE.wikilinks(noteActivity.text), new Function1() { // from class: me.skepr.quicktask.NoteActivity$$ExternalSyntheticLambda42
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit menu$lambda$24$lambda$20;
                        menu$lambda$24$lambda$20 = NoteActivity.menu$lambda$24$lambda$20(noteActivity, ((Integer) obj).intValue());
                        return menu$lambda$24$lambda$20;
                    }
                });
                break;
            case 2:
                noteActivity.backlinks();
                break;
            case 3:
                AppDialog.INSTANCE.list(noteActivity, "وسوم", Links.INSTANCE.tags(noteActivity.text), new Function1() { // from class: me.skepr.quicktask.NoteActivity$$ExternalSyntheticLambda43
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit menu$lambda$24$lambda$21;
                        menu$lambda$24$lambda$21 = NoteActivity.menu$lambda$24$lambda$21(noteActivity, ((Integer) obj).intValue());
                        return menu$lambda$24$lambda$21;
                    }
                });
                break;
            case 4:
                final List<Pair<String, String>> footnotes = Links.INSTANCE.footnotes(noteActivity.text);
                AppDialog appDialog = AppDialog.INSTANCE;
                NoteActivity noteActivity2 = noteActivity;
                List<Pair<String, String>> list = footnotes;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    arrayList.add(((String) pair.getFirst()) + ": " + ((String) pair.getSecond()));
                }
                appDialog.list(noteActivity2, "حواشي", arrayList, new Function1() { // from class: me.skepr.quicktask.NoteActivity$$ExternalSyntheticLambda44
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit menu$lambda$24$lambda$23;
                        menu$lambda$24$lambda$23 = NoteActivity.menu$lambda$24$lambda$23(noteActivity, footnotes, ((Integer) obj).intValue());
                        return menu$lambda$24$lambda$23;
                    }
                });
                break;
            case 5:
                noteActivity.graph();
                break;
            case 6:
                Prefs prefs = new Prefs(noteActivity);
                String str = noteActivity.path;
                TextView textView = null;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(FilePickerActivity.EXTRA_PATH);
                    str = null;
                }
                prefs.toggleBookmark(str);
                TextView textView2 = noteActivity.status;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("status");
                } else {
                    textView = textView2;
                }
                textView.setText("اتحدّثت المفضلة");
                break;
            case 7:
                noteActivity.renameNote();
                break;
            case 8:
                noteActivity.snapshots();
                break;
            case 9:
                noteActivity.compose();
                break;
            case 10:
                noteActivity.previewLink();
                break;
        }
        return Unit.INSTANCE;
    }

    private final void outline() {
        final List<Links.Heading> headings = Links.INSTANCE.headings(this.text);
        if (headings.isEmpty()) {
            AppDialog.INSTANCE.message(this, "المخطط", "الملاحظة مفيهاش عناوين");
            return;
        }
        AppDialog appDialog = AppDialog.INSTANCE;
        NoteActivity noteActivity = this;
        List<Links.Heading> list = headings;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (Links.Heading heading : list) {
            arrayList.add(StringsKt.repeat("  ", heading.getLevel() - 1) + heading.getText());
        }
        appDialog.list(noteActivity, "المخطط", arrayList, new Function1() { // from class: me.skepr.quicktask.NoteActivity$$ExternalSyntheticLambda53
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit outline$lambda$26;
                outline$lambda$26 = NoteActivity.outline$lambda$26(NoteActivity.this, headings, ((Integer) obj).intValue());
                return outline$lambda$26;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit outline$lambda$26(NoteActivity noteActivity, List list, int i) {
        noteActivity.jumpTo((Links.Heading) list.get(i));
        return Unit.INSTANCE;
    }

    private final void jumpTo(Links.Heading h) {
        if (this.editing) {
            int lineOffset = lineOffset(h.getLine());
            EditText editText = this.editor;
            EditText editText2 = null;
            if (editText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editor");
                editText = null;
            }
            EditText editText3 = this.editor;
            if (editText3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editor");
            } else {
                editText2 = editText3;
            }
            editText.setSelection(RangesKt.coerceIn(lineOffset, 0, editText2.getText().length()));
            return;
        }
        final float line = h.getLine() / RangesKt.coerceAtLeast(StringsKt.split((CharSequence) this.text, new String[]{"\n"}, false, 0).size(), 1);
        this.main.post(new Runnable() { // from class: me.skepr.quicktask.NoteActivity$$ExternalSyntheticLambda51
            @Override // java.lang.Runnable
            public final void run() {
                NoteActivity.jumpTo$lambda$27(NoteActivity.this, line);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void jumpTo$lambda$27(NoteActivity noteActivity, float f) {
        ScrollView scrollView = noteActivity.scroll;
        ScrollView scrollView2 = null;
        if (scrollView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scroll");
            scrollView = null;
        }
        int height = (int) ((scrollView.getChildAt(0) != null ? scrollView.getChildAt(0).getHeight() : 0) * f);
        ScrollView scrollView3 = noteActivity.scroll;
        if (scrollView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scroll");
        } else {
            scrollView2 = scrollView3;
        }
        scrollView2.smoothScrollTo(0, height);
    }

    private final int lineOffset(int line) {
        List split$default = StringsKt.split((CharSequence) this.text, new String[]{"\n"}, false, 0);
        int coerceAtMost = RangesKt.coerceAtMost(line, split$default.size());
        int i = 0;
        for (int i2 = 0; i2 < coerceAtMost; i2++) {
            i += ((String) split$default.get(i2)).length() + 1;
        }
        return i;
    }

    private final void backlinks() {
        String str = this.path;
        TextView textView = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException(FilePickerActivity.EXTRA_PATH);
            str = null;
        }
        final String removeSuffix = StringsKt.removeSuffix(StringsKt.substringAfterLast(str, "/", str), (CharSequence) ".md");
        TextView textView2 = this.status;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("status");
        } else {
            textView = textView2;
        }
        textView.setText("بيدوّر على الروابط الراجعة…");
        new Thread(new Runnable() { // from class: me.skepr.quicktask.NoteActivity$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                NoteActivity.backlinks$lambda$31(NoteActivity.this, removeSuffix);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void backlinks$lambda$31(final NoteActivity noteActivity, final String str) {
        String read;
        NoteActivity noteActivity2 = noteActivity;
        Uri tree = Vault.INSTANCE.tree(noteActivity2);
        final ArrayList arrayList = new ArrayList();
        if (tree != null) {
            NotesIndex notesIndex = noteActivity.index;
            if (notesIndex == null) {
                Intrinsics.throwUninitializedPropertyAccessException("index");
                notesIndex = null;
            }
            for (NotesIndex.Node node : notesIndex.allFiles(500)) {
                String path = node.getPath();
                String str2 = noteActivity.path;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(FilePickerActivity.EXTRA_PATH);
                    str2 = null;
                }
                if (!Intrinsics.areEqual(path, str2) && node.getSize() <= 600000 && (read = Vault.INSTANCE.read(noteActivity2, tree, node.getPath())) != null) {
                    String str3 = read;
                    if (!StringsKt.contains((CharSequence) str3, (CharSequence) ("[[" + str + "]]"), false)) {
                        if (!StringsKt.contains((CharSequence) str3, (CharSequence) ("[[" + str + '|'), false)) {
                            if (StringsKt.contains((CharSequence) str3, (CharSequence) ("[[" + str + '#'), false)) {
                            }
                        }
                    }
                    arrayList.add(node.getPath());
                }
            }
        }
        noteActivity.main.post(new Runnable() { // from class: me.skepr.quicktask.NoteActivity$$ExternalSyntheticLambda12
            @Override // java.lang.Runnable
            public final void run() {
                NoteActivity.backlinks$lambda$31$lambda$30(noteActivity, arrayList, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void backlinks$lambda$31$lambda$30(final NoteActivity noteActivity, final ArrayList arrayList, String str) {
        TextView textView = noteActivity.status;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("status");
            textView = null;
        }
        textView.setText("");
        if (arrayList.isEmpty()) {
            AppDialog.INSTANCE.message(noteActivity, "روابط راجعة", "مفيش ملاحظات بتشاور على «" + str + (char) 187);
            return;
        }
        AppDialog appDialog = AppDialog.INSTANCE;
        NoteActivity noteActivity2 = noteActivity;
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(StringsKt.removeSuffix(StringsKt.substringAfterLast((String) it.next(), "/", (String) it.next()), (CharSequence) ".md"));
        }
        appDialog.list(noteActivity2, "روابط راجعة", arrayList3, new Function1() { // from class: me.skepr.quicktask.NoteActivity$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit backlinks$lambda$31$lambda$30$lambda$29;
                backlinks$lambda$31$lambda$30$lambda$29 = NoteActivity.backlinks$lambda$31$lambda$30$lambda$29(noteActivity, arrayList, ((Integer) obj).intValue());
                return backlinks$lambda$31$lambda$30$lambda$29;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit backlinks$lambda$31$lambda$30$lambda$29(NoteActivity noteActivity, ArrayList arrayList, int i) {
        Object obj = arrayList.get(i);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        noteActivity.openPath((String) obj);
        return Unit.INSTANCE;
    }

    private final void graph() {
        String str = this.path;
        TextView textView = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException(FilePickerActivity.EXTRA_PATH);
            str = null;
        }
        final String removeSuffix = StringsKt.removeSuffix(StringsKt.substringAfterLast(str, "/", str), (CharSequence) ".md");
        TextView textView2 = this.status;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("status");
        } else {
            textView = textView2;
        }
        textView.setText("بيبني الجراف…");
        new Thread(new Runnable() { // from class: me.skepr.quicktask.NoteActivity$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                NoteActivity.graph$lambda$35(NoteActivity.this, removeSuffix);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void graph$lambda$35(final NoteActivity noteActivity, final String str) {
        String read;
        NoteActivity noteActivity2 = noteActivity;
        Uri tree = Vault.INSTANCE.tree(noteActivity2);
        final List<String> wikilinks = Links.INSTANCE.wikilinks(noteActivity.text);
        final ArrayList arrayList = new ArrayList();
        if (tree != null) {
            NotesIndex notesIndex = noteActivity.index;
            if (notesIndex == null) {
                Intrinsics.throwUninitializedPropertyAccessException("index");
                notesIndex = null;
            }
            for (NotesIndex.Node node : notesIndex.allFiles(400)) {
                String path = node.getPath();
                String str2 = noteActivity.path;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(FilePickerActivity.EXTRA_PATH);
                    str2 = null;
                }
                if (!Intrinsics.areEqual(path, str2) && node.getSize() <= 600000 && (read = Vault.INSTANCE.read(noteActivity2, tree, node.getPath())) != null) {
                    String str3 = read;
                    if (!StringsKt.contains((CharSequence) str3, (CharSequence) ("[[" + str + "]]"), false)) {
                        if (StringsKt.contains((CharSequence) str3, (CharSequence) ("[[" + str + '|'), false)) {
                        }
                    }
                    arrayList.add(StringsKt.removeSuffix(node.getName(), (CharSequence) ".md"));
                }
            }
        }
        noteActivity.main.post(new Runnable() { // from class: me.skepr.quicktask.NoteActivity$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                NoteActivity.graph$lambda$35$lambda$34(noteActivity, str, wikilinks, arrayList);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void graph$lambda$35$lambda$34(final NoteActivity noteActivity, String str, List list, ArrayList arrayList) {
        View decorView;
        TextView textView = noteActivity.status;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("status");
            textView = null;
        }
        textView.setText("");
        NoteActivity noteActivity2 = noteActivity;
        GraphView graphView = new GraphView(noteActivity2);
        graphView.setCenter(str);
        graphView.setNeighbors(CollectionsKt.take(CollectionsKt.distinct(CollectionsKt.plus((Collection) list, (Iterable) arrayList)), 10));
        graphView.setOnPick(new Function1() { // from class: me.skepr.quicktask.NoteActivity$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit graph$lambda$35$lambda$34$lambda$32;
                graph$lambda$35$lambda$34$lambda$32 = NoteActivity.graph$lambda$35$lambda$34$lambda$32(noteActivity, (String) obj);
                return graph$lambda$35$lambda$34$lambda$32;
            }
        });
        graphView.setLayoutParams(new LinearLayout.LayoutParams(-1, noteActivity.dp(320)));
        LinearLayout linearLayout = new LinearLayout(noteActivity2);
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundColor(noteActivity.getColor(R.color.bg));
        linearLayout.addView(graphView);
        AlertDialog create = new AlertDialog.Builder(noteActivity2, R.style.AppDialogTheme).setTitle("جراف محلي · " + graphView.getNeighbors().size() + " جار").setView(linearLayout).setPositiveButton("إغلاق", new DialogInterface.OnClickListener() { // from class: me.skepr.quicktask.NoteActivity$$ExternalSyntheticLambda4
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit graph$lambda$35$lambda$34$lambda$32(NoteActivity noteActivity, String target) {
        Intrinsics.checkNotNullParameter(target, "target");
        noteActivity.openLink(target);
        return Unit.INSTANCE;
    }

    private final void renameNote() {
        String str = this.path;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException(FilePickerActivity.EXTRA_PATH);
            str = null;
        }
        final String removeSuffix = StringsKt.removeSuffix(StringsKt.substringAfterLast(str, "/", str), (CharSequence) ".md");
        AppDialog.INSTANCE.input(this, "اسم جديد", removeSuffix, new Function1() { // from class: me.skepr.quicktask.NoteActivity$$ExternalSyntheticLambda26
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit renameNote$lambda$38;
                renameNote$lambda$38 = NoteActivity.renameNote$lambda$38(removeSuffix, NoteActivity.this, (String) obj);
                return renameNote$lambda$38;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit renameNote$lambda$38(final String str, final NoteActivity noteActivity, final String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (StringsKt.isBlank(name) || Intrinsics.areEqual(name, str)) {
            return Unit.INSTANCE;
        }
        TextView textView = noteActivity.status;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("status");
            textView = null;
        }
        textView.setText("بيغيّر الاسم…");
        new Thread(new Runnable() { // from class: me.skepr.quicktask.NoteActivity$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                NoteActivity.renameNote$lambda$38$lambda$37(noteActivity, name, str);
            }
        }).start();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void renameNote$lambda$38$lambda$37(final NoteActivity noteActivity, String str, String str2) {
        String str3;
        NotesIndex notesIndex;
        NoteActivity noteActivity2 = noteActivity;
        Uri tree = Vault.INSTANCE.tree(noteActivity2);
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (tree != null) {
            StringBuilder sb = new StringBuilder();
            String str4 = str;
            sb.append(StringsKt.removeSuffix(StringsKt.trim((CharSequence) str4).toString(), (CharSequence) ".md"));
            sb.append(".md");
            String sb2 = sb.toString();
            Vault vault = Vault.INSTANCE;
            String str5 = noteActivity.path;
            if (str5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(FilePickerActivity.EXTRA_PATH);
                str5 = null;
            }
            booleanRef.element = vault.rename(noteActivity2, tree, str5, sb2);
            if (booleanRef.element) {
                LinkUpdater linkUpdater = LinkUpdater.INSTANCE;
                String removeSuffix = StringsKt.removeSuffix(StringsKt.trim((CharSequence) str4).toString(), (CharSequence) ".md");
                String str6 = noteActivity.path;
                if (str6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(FilePickerActivity.EXTRA_PATH);
                    str3 = null;
                } else {
                    str3 = str6;
                }
                NotesIndex notesIndex2 = noteActivity.index;
                if (notesIndex2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("index");
                    notesIndex = null;
                } else {
                    notesIndex = notesIndex2;
                }
                linkUpdater.rewrite(noteActivity2, tree, str2, removeSuffix, str3, notesIndex);
                StringBuilder sb3 = new StringBuilder();
                String str7 = noteActivity.path;
                if (str7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(FilePickerActivity.EXTRA_PATH);
                    str7 = null;
                }
                sb3.append(StringsKt.substringBeforeLast(str7, "/", ""));
                String str8 = noteActivity.path;
                if (str8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(FilePickerActivity.EXTRA_PATH);
                    str8 = null;
                }
                sb3.append(StringsKt.contains((CharSequence) str8, (CharSequence) "/", false) ? "/" : "");
                sb3.append(sb2);
                noteActivity.path = sb3.toString();
            }
        }
        noteActivity.main.post(new Runnable() { // from class: me.skepr.quicktask.NoteActivity$$ExternalSyntheticLambda15
            @Override // java.lang.Runnable
            public final void run() {
                NoteActivity.renameNote$lambda$38$lambda$37$lambda$36(booleanRef, noteActivity);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void renameNote$lambda$38$lambda$37$lambda$36(Ref.BooleanRef booleanRef, NoteActivity noteActivity) {
        TextView textView = null;
        if (booleanRef.element) {
            TextView textView2 = noteActivity.title;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("title");
                textView2 = null;
            }
            String str = noteActivity.path;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException(FilePickerActivity.EXTRA_PATH);
                str = null;
            }
            textView2.setText(StringsKt.removeSuffix(StringsKt.substringAfterLast(str, "/", str), (CharSequence) ".md"));
            TextView textView3 = noteActivity.status;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("status");
            } else {
                textView = textView3;
            }
            textView.setText("اتغيّر الاسم");
            return;
        }
        TextView textView4 = noteActivity.status;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("status");
        } else {
            textView = textView4;
        }
        textView.setText("مش قادر أغيّر الاسم");
    }

    private final void snapshots() {
        Snapshots snapshots = Snapshots.INSTANCE;
        NoteActivity noteActivity = this;
        String str = this.path;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException(FilePickerActivity.EXTRA_PATH);
            str = null;
        }
        final List<File> list = snapshots.list(noteActivity, str);
        if (list.isEmpty()) {
            AppDialog.INSTANCE.message(noteActivity, "نسخ سابقة", "مفيش نسخ محفوظة للملاحظة دي لسه");
            return;
        }
        AppDialog appDialog = AppDialog.INSTANCE;
        List<File> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(Snapshots.INSTANCE.label((File) it.next()));
        }
        appDialog.list(noteActivity, "نسخ سابقة", arrayList, new Function1() { // from class: me.skepr.quicktask.NoteActivity$$ExternalSyntheticLambda45
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit snapshots$lambda$43;
                snapshots$lambda$43 = NoteActivity.snapshots$lambda$43(list, NoteActivity.this, ((Integer) obj).intValue());
                return snapshots$lambda$43;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit snapshots$lambda$43(List list, final NoteActivity noteActivity, int i) {
        final File file = (File) list.get(i);
        AppDialog.INSTANCE.confirm(noteActivity, "استرجاع", "ترجّع نسخة " + Snapshots.INSTANCE.label(file) + "؟ النسخة الحالية هتتحفظ في السجل الأول.", "استرجع", "إلغاء", new Function1() { // from class: me.skepr.quicktask.NoteActivity$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit snapshots$lambda$43$lambda$42;
                snapshots$lambda$43$lambda$42 = NoteActivity.snapshots$lambda$43$lambda$42(file, noteActivity, ((Boolean) obj).booleanValue());
                return snapshots$lambda$43$lambda$42;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit snapshots$lambda$43$lambda$42(File file, final NoteActivity noteActivity, boolean z) {
        String str;
        NoteActivity noteActivity2;
        final Uri tree;
        if (!z) {
            return Unit.INSTANCE;
        }
        String str2 = null;
        try {
            str = FilesKt.readText(file, kotlin.text.Charsets.UTF_8);
        } catch (Throwable unused) {
            str = null;
        }
        if (str != null && (tree = Vault.INSTANCE.tree((noteActivity2 = noteActivity))) != null) {
            Snapshots snapshots = Snapshots.INSTANCE;
            String str3 = noteActivity.path;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(FilePickerActivity.EXTRA_PATH);
            } else {
                str2 = str3;
            }
            snapshots.save(noteActivity2, str2, noteActivity.text);
            final String strFinal3 = str;
            new Thread(new Runnable() { // from class: me.skepr.quicktask.NoteActivity$$ExternalSyntheticLambda36
                @Override // java.lang.Runnable
                public final void run() {
                    NoteActivity.snapshots$lambda$43$lambda$42$lambda$41(noteActivity, tree, strFinal3);
                }
            }).start();
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void snapshots$lambda$43$lambda$42$lambda$41(final NoteActivity noteActivity, Uri uri, final String str) {
        Vault vault = Vault.INSTANCE;
        NoteActivity noteActivity2 = noteActivity;
        String str2 = noteActivity.path;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(FilePickerActivity.EXTRA_PATH);
            str2 = null;
        }
        final boolean write = vault.write(noteActivity2, uri, str2, str);
        noteActivity.main.post(new Runnable() { // from class: me.skepr.quicktask.NoteActivity$$ExternalSyntheticLambda30
            @Override // java.lang.Runnable
            public final void run() {
                NoteActivity.snapshots$lambda$43$lambda$42$lambda$41$lambda$40(write, noteActivity, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void snapshots$lambda$43$lambda$42$lambda$41$lambda$40(boolean z, NoteActivity noteActivity, String str) {
        TextView textView = null;
        if (z) {
            noteActivity.text = str;
            noteActivity.dirty = false;
            noteActivity.renderView();
            TextView textView2 = noteActivity.status;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("status");
            } else {
                textView = textView2;
            }
            textView.setText("اترجع");
            return;
        }
        TextView textView3 = noteActivity.status;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("status");
        } else {
            textView = textView3;
        }
        textView.setText("الاسترجاع فشل");
    }

    private final void compose() {
        NotesIndex notesIndex = this.index;
        if (notesIndex == null) {
            Intrinsics.throwUninitializedPropertyAccessException("index");
            notesIndex = null;
        }
        List<NotesIndex.Node> allFiles = notesIndex.allFiles(400);
        ArrayList arrayList = new ArrayList();
        for (Object obj : allFiles) {
            String path = ((NotesIndex.Node) obj).getPath();
            String str = this.path;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException(FilePickerActivity.EXTRA_PATH);
                str = null;
            }
            if (!Intrinsics.areEqual(path, str)) {
                arrayList.add(obj);
            }
        }
        final ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            AppDialog.INSTANCE.message(this, "نسخ محتوى", "مفيش ملاحظات تانية");
            return;
        }
        AppDialog appDialog = AppDialog.INSTANCE;
        NoteActivity noteActivity = this;
        ArrayList arrayList3 = arrayList2;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            arrayList4.add(StringsKt.removeSuffix(((NotesIndex.Node) it.next()).getName(), (CharSequence) ".md"));
        }
        appDialog.list(noteActivity, "انسخ محتوى من", arrayList4, new Function1() { // from class: me.skepr.quicktask.NoteActivity$$ExternalSyntheticLambda41
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                Unit compose$lambda$48;
                compose$lambda$48 = NoteActivity.compose$lambda$48(arrayList2, NoteActivity.this, ((Integer) obj2).intValue());
                return compose$lambda$48;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit compose$lambda$48(List list, final NoteActivity noteActivity, int i) {
        final String path = ((NotesIndex.Node) list.get(i)).getPath();
        new Thread(new Runnable() { // from class: me.skepr.quicktask.NoteActivity$$ExternalSyntheticLambda18
            @Override // java.lang.Runnable
            public final void run() {
                NoteActivity.compose$lambda$48$lambda$47(noteActivity, path);
            }
        }).start();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void compose$lambda$48$lambda$47(final NoteActivity noteActivity, String str) {
        NoteActivity noteActivity2 = noteActivity;
        Uri tree = Vault.INSTANCE.tree(noteActivity2);
        final String read = tree == null ? null : Vault.INSTANCE.read(noteActivity2, tree, str);
        noteActivity.main.post(new Runnable() { // from class: me.skepr.quicktask.NoteActivity$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                NoteActivity.compose$lambda$48$lambda$47$lambda$46(read, noteActivity);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void compose$lambda$48$lambda$47$lambda$46(String str, NoteActivity noteActivity) {
        TextView textView = null;
        if (str == null) {
            TextView textView2 = noteActivity.status;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("status");
            } else {
                textView = textView2;
            }
            textView.setText("مش قادر أقرا المصدر");
            return;
        }
        if (!noteActivity.editing) {
            noteActivity.enterEdit();
        }
        String str2 = "\n\n---\n" + Frontmatter.INSTANCE.split(str).getBody();
        EditText editText = noteActivity.editor;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editor");
            editText = null;
        }
        editText.getText().append((CharSequence) str2);
        EditText editText2 = noteActivity.editor;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editor");
            editText2 = null;
        }
        EditText editText3 = noteActivity.editor;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editor");
            editText3 = null;
        }
        editText2.setSelection(editText3.getText().length());
        TextView textView3 = noteActivity.status;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("status");
        } else {
            textView = textView3;
        }
        textView.setText("اتنسخ — اضغط حفظ");
    }

    private final void previewLink() {
        final List<String> wikilinks = Links.INSTANCE.wikilinks(this.text);
        if (wikilinks.isEmpty()) {
            AppDialog.INSTANCE.message(this, "معاينة رابط", "الملاحظة مفيهاش روابط");
        } else {
            AppDialog.INSTANCE.list(this, "معاينة", wikilinks, new Function1() { // from class: me.skepr.quicktask.NoteActivity$$ExternalSyntheticLambda33
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit previewLink$lambda$54;
                    previewLink$lambda$54 = NoteActivity.previewLink$lambda$54(wikilinks, NoteActivity.this, ((Integer) obj).intValue());
                    return previewLink$lambda$54;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit previewLink$lambda$54(List list, final NoteActivity noteActivity, int i) {
        final String str = (String) list.get(i);
        NotesIndex notesIndex = noteActivity.index;
        Object obj = null;
        if (notesIndex == null) {
            Intrinsics.throwUninitializedPropertyAccessException("index");
            notesIndex = null;
        }
        Iterator it = notesIndex.allFiles(800).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(StringsKt.removeSuffix(((NotesIndex.Node) next).getName(), (CharSequence) ".md"), str)) {
                obj = next;
                break;
            }
        }
        final NotesIndex.Node node = (NotesIndex.Node) obj;
        if (node == null) {
            AppDialog.INSTANCE.message(noteActivity, str, "الملاحظة مش موجودة");
            return Unit.INSTANCE;
        }
        new Thread(new Runnable() { // from class: me.skepr.quicktask.NoteActivity$$ExternalSyntheticLambda48
            @Override // java.lang.Runnable
            public final void run() {
                NoteActivity.previewLink$lambda$54$lambda$53(noteActivity, node, str);
            }
        }).start();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void previewLink$lambda$54$lambda$53(final NoteActivity noteActivity, final NotesIndex.Node node, final String str) {
        NoteActivity noteActivity2 = noteActivity;
        Uri tree = Vault.INSTANCE.tree(noteActivity2);
        final String read = tree == null ? null : Vault.INSTANCE.read(noteActivity2, tree, node.getPath());
        noteActivity.main.post(new Runnable() { // from class: me.skepr.quicktask.NoteActivity$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                NoteActivity.previewLink$lambda$54$lambda$53$lambda$52(read, noteActivity, str, node);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void previewLink$lambda$54$lambda$53$lambda$52(String str, final NoteActivity noteActivity, String str2, final NotesIndex.Node node) {
        String str3;
        if (str == null || (str3 = CollectionsKt.joinToString(CollectionsKt.take(StringsKt.lines(Frontmatter.INSTANCE.split(str).getBody()), 14), "\n", null, null, 0, null, null)) == null) {
            str3 = "مش قادر أقرا الملف";
        }
        AppDialog.INSTANCE.list(noteActivity, str2, CollectionsKt.listOf(new String[]{str3, "افتح الملاحظة"}), new Function1() { // from class: me.skepr.quicktask.NoteActivity$$ExternalSyntheticLambda37
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit previewLink$lambda$54$lambda$53$lambda$52$lambda$51;
                previewLink$lambda$54$lambda$53$lambda$52$lambda$51 = NoteActivity.previewLink$lambda$54$lambda$53$lambda$52$lambda$51(noteActivity, node, ((Integer) obj).intValue());
                return previewLink$lambda$54$lambda$53$lambda$52$lambda$51;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit previewLink$lambda$54$lambda$53$lambda$52$lambda$51(NoteActivity noteActivity, NotesIndex.Node node, int i) {
        if (i == 1) {
            noteActivity.openPath(node.getPath());
        }
        return Unit.INSTANCE;
    }

    private final void openLink(String target) {
        final String obj = StringsKt.trim((CharSequence) target).toString();
        if (obj.length() == 0) {
            return;
        }
        NotesIndex notesIndex = this.index;
        Object obj2 = null;
        if (notesIndex == null) {
            Intrinsics.throwUninitializedPropertyAccessException("index");
            notesIndex = null;
        }
        Iterator it = notesIndex.allFiles(800).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(StringsKt.removeSuffix(((NotesIndex.Node) next).getName(), (CharSequence) ".md"), obj)) {
                obj2 = next;
                break;
            }
        }
        NotesIndex.Node node = (NotesIndex.Node) obj2;
        if (node != null) {
            openPath(node.getPath());
            return;
        }
        AppDialog.INSTANCE.confirm(this, "الملاحظة مش موجودة", "«" + obj + "» مش موجودة في الڤولت. أعملها؟", "اعملها", "إلغاء", new Function1() { // from class: me.skepr.quicktask.NoteActivity$$ExternalSyntheticLambda52
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj3) {
                Unit openLink$lambda$58;
                openLink$lambda$58 = NoteActivity.openLink$lambda$58(NoteActivity.this, obj, ((Boolean) obj3).booleanValue());
                return openLink$lambda$58;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openLink$lambda$58(final NoteActivity noteActivity, final String str, boolean z) {
        if (!z) {
            return Unit.INSTANCE;
        }
        String str2 = noteActivity.path;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(FilePickerActivity.EXTRA_PATH);
            str2 = null;
        }
        String str3 = "";
        String substringBeforeLast = StringsKt.substringBeforeLast(str2, "/", "");
        StringBuilder sb = new StringBuilder();
        if (!(substringBeforeLast.length() == 0)) {
            str3 = substringBeforeLast + '/';
        }
        sb.append(str3);
        sb.append(str);
        sb.append(".md");
        final String sb2 = sb.toString();
        new Thread(new Runnable() { // from class: me.skepr.quicktask.NoteActivity$$ExternalSyntheticLambda29
            @Override // java.lang.Runnable
            public final void run() {
                NoteActivity.openLink$lambda$58$lambda$57(noteActivity, sb2, str);
            }
        }).start();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openLink$lambda$58$lambda$57(final NoteActivity noteActivity, final String str, String str2) {
        NoteActivity noteActivity2 = noteActivity;
        Uri tree = Vault.INSTANCE.tree(noteActivity2);
        if (tree == null) {
            return;
        }
        final boolean write = Vault.INSTANCE.write(noteActivity2, tree, str, "# " + str2 + "\n\n");
        noteActivity.main.post(new Runnable() { // from class: me.skepr.quicktask.NoteActivity$$ExternalSyntheticLambda11
            @Override // java.lang.Runnable
            public final void run() {
                NoteActivity.openLink$lambda$58$lambda$57$lambda$56(write, noteActivity, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openLink$lambda$58$lambda$57$lambda$56(boolean z, NoteActivity noteActivity, String str) {
        if (z) {
            noteActivity.openPath(str);
            return;
        }
        TextView textView = noteActivity.status;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("status");
            textView = null;
        }
        textView.setText("مش قادر أعمل الملاحظة");
    }

    private final void openPath(String p) {
        String str = this.path;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException(FilePickerActivity.EXTRA_PATH);
            str = null;
        }
        if (Intrinsics.areEqual(p, str)) {
            return;
        }
        startActivity(new Intent(this, (Class<?>) NoteActivity.class).putExtra(FilePickerActivity.EXTRA_PATH, p));
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 77) {
            TextView textView = this.pendingRecordBtn;
            TextView textView2 = null;
            this.pendingRecordBtn = null;
            if ((!(grantResults.length == 0)) && grantResults[0] == 0) {
                if (textView != null) {
                    toggleRecord(textView);
                }
            } else {
                TextView textView3 = this.status;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("status");
                } else {
                    textView2 = textView3;
                }
                textView2.setText("الميكروفون مرفوض — فعّله من إعدادات التطبيق عشان التسجيل يشتغل");
            }
        }
    }

    private final void setupWeb() {
        WebView webView;
        try {
            webView = (WebView) findViewById(R.id.note_web);
        } catch (Throwable unused) {
            webView = null;
        }
        if (webView == null) {
            return;
        }
        this.web = webView;
        WebSettings settings = webView.getSettings();
        Intrinsics.checkNotNullExpressionValue(settings, "getSettings(...)");
        settings.setJavaScriptEnabled(true);
        settings.setAllowFileAccess(true);
        settings.setDomStorageEnabled(true);
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        webView.setBackgroundColor(getColor(R.color.bg));
        webView.addJavascriptInterface(new Bridge(), "InjazBridge");
        webView.setWebViewClient(new WebViewClient() { // from class: me.skepr.quicktask.NoteActivity$setupWeb$1
            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView v, String url) {
                String str;
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(url, "url");
                NoteActivity.this.webLoaded = true;
                NoteActivity noteActivity = NoteActivity.this;
                str = noteActivity.text;
                noteActivity.pushToWeb(str);
            }

            @Override // android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView v, WebResourceRequest req) {
                WebResourceResponse serveImage;
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(req, "req");
                String uri = req.getUrl().toString();
                Intrinsics.checkNotNullExpressionValue(uri, "toString(...)");
                if (!StringsKt.startsWith(uri, "injaz-img://", false)) {
                    return null;
                }
                String decode;
                try {
                    decode = URLDecoder.decode(StringsKt.removePrefix(uri, (CharSequence) "injaz-img://"), "UTF-8");
                } catch (java.io.UnsupportedEncodingException e) {
                    decode = null;
                }
                NoteActivity noteActivity = NoteActivity.this;
                Intrinsics.checkNotNull(decode);
                serveImage = noteActivity.serveImage(decode);
                return serveImage;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pushToWeb(String md) {
        WebView webView = this.web;
        if (webView == null) {
            return;
        }
        NotesIndex notesIndex = this.index;
        if (notesIndex == null) {
            Intrinsics.throwUninitializedPropertyAccessException("index");
            notesIndex = null;
        }
        List<NotesIndex.Node> allFiles = notesIndex.allFiles(800);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(allFiles, 10));
        Iterator it = allFiles.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.removeSuffix(((NotesIndex.Node) it.next()).getName(), (CharSequence) ".md"));
        }
        String jSONArray = new JSONArray((Collection) arrayList).toString();
        Intrinsics.checkNotNullExpressionValue(jSONArray, "toString(...)");
        webView.evaluateJavascript("window.Injaz.setText(" + JSONObject.quote(md) + ", " + jSONArray + ");", null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[LOOP:0: B:11:0x0023->B:60:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final WebResourceResponse serveImage(String name) {
        Object obj;
        Uri uriFor;
        InputStream openInputStream;
        String str;
        boolean z;
        try {
            Uri tree = Vault.INSTANCE.tree(this);
            if (tree == null) {
                return null;
            }
            NotesIndex notesIndex = this.index;
            if (notesIndex == null) {
                Intrinsics.throwUninitializedPropertyAccessException("index");
                notesIndex = null;
            }
            Iterator it = notesIndex.allFiles(1500).iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                NotesIndex.Node node = (NotesIndex.Node) obj;
                if (!StringsKt.equals(node.getName(), name, true) && !Intrinsics.areEqual(node.getPath(), name)) {
                    z = false;
                    if (!z) {
                        break;
                    }
                }
                z = true;
                if (!z) {
                }
            }
            NotesIndex.Node node2 = (NotesIndex.Node) obj;
            if (node2 == null || (uriFor = Vault.INSTANCE.uriFor(this, tree, node2.getPath())) == null || (openInputStream = getContentResolver().openInputStream(uriFor)) == null) {
                return null;
            }
            InputStream inputStream = openInputStream;
            try {
                byte[] readBytes = ByteStreamsKt.readBytes(inputStream);
                CloseableKt.closeFinally(inputStream, null);
                if (readBytes == null) {
                    return null;
                }
                if (StringsKt.endsWith(name, ".png", true)) {
                    str = "image/png";
                } else if (StringsKt.endsWith(name, ".gif", true)) {
                    str = "image/gif";
                } else {
                    str = StringsKt.endsWith(name, ".webp", true) ? "image/webp" : "image/jpeg";
                }
                return new WebResourceResponse(str, "UTF-8", new ByteArrayInputStream(readBytes));
            } finally {
            }
        } catch (Throwable unused) {
            return null;
        }
    }

    /* compiled from: NoteActivity.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0007H\u0007"}, d2 = {"Lme/skepr/quicktask/NoteActivity$Bridge;", "", "<init>", "(Lme/skepr/quicktask/NoteActivity;)V", "onChange", "", "md", "", "openLink", "target"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class Bridge {
        public Bridge() {
        }

        @JavascriptInterface
        public final void onChange(String md) {
            Intrinsics.checkNotNullParameter(md, "md");
            NoteActivity.this.editorText = md;
            NoteActivity.this.dirty = true;
            Handler handler = NoteActivity.this.main;
            final NoteActivity noteActivity = NoteActivity.this;
            handler.post(new Runnable() { // from class: me.skepr.quicktask.NoteActivity$Bridge$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    onChange$lambda$0(NoteActivity.this);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void onChange$lambda$0(NoteActivity noteActivity) {
            noteActivity.updateStatus();
            noteActivity.main.removeCallbacks(noteActivity.autoSave);
            noteActivity.main.postDelayed(noteActivity.autoSave, 2500L);
        }

        @JavascriptInterface
        public final void openLink(final String target) {
            Intrinsics.checkNotNullParameter(target, "target");
            NoteActivity.this.main.post(new Runnable() { // from class: me.skepr.quicktask.NoteActivity$Bridge$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    NoteActivity.Bridge.this.openLink(target);
                }
            });
        }
    }

    private final List<String> imageTargets() {
        ArrayList arrayList = new ArrayList();
        Iterator it = new Regex("!\\[\\[([^\\]]+)\\]\\]").findAll(this.text, 0).iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.trim((CharSequence) ((MatchResult) it.next()).getGroupValues().get(1)).toString());
        }
        Iterator it2 = new Regex("!\\[[^\\]]*]\\(([^)]*)\\)").findAll(this.text, 0).iterator();
        while (it2.hasNext()) {
            arrayList.add(StringsKt.trim((CharSequence) ((MatchResult) it2.next()).getGroupValues().get(1)).toString());
        }
        return CollectionsKt.distinct(arrayList);
    }

    private final void loadImages() {
        List<String> imageTargets = imageTargets();
        ArrayList arrayList = new ArrayList();
        for (Object obj : imageTargets) {
            String lowerCase = ((String) obj).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (StringsKt.endsWith(lowerCase, ".png", false) || StringsKt.endsWith(lowerCase, ".jpg", false) || StringsKt.endsWith(lowerCase, ".jpeg", false) || StringsKt.endsWith(lowerCase, ".webp", false) || StringsKt.endsWith(lowerCase, ".gif", false)) {
                arrayList.add(obj);
            }
        }
        final ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            return;
        }
        new Thread(new Runnable() { // from class: me.skepr.quicktask.NoteActivity$$ExternalSyntheticLambda27
            @Override // java.lang.Runnable
            public final void run() {
                NoteActivity.loadImages$lambda$68(NoteActivity.this, arrayList2);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17, types: [java.lang.Object] */
    public static final void loadImages$lambda$68(final NoteActivity noteActivity, List list) {
        Object obj;
        Bitmap bitmap;
        InputStream inputStream;
        NotesIndex.Node node;
        Uri tree = Vault.INSTANCE.tree(noteActivity);
        if (tree == null) {
            return;
        }
        NotesIndex notesIndex = noteActivity.index;
        if (notesIndex == null) {
            Intrinsics.throwUninitializedPropertyAccessException("index");
            notesIndex = null;
        }
        List<NotesIndex.Node> allFiles = notesIndex.allFiles(1500);
        Iterator it = list.iterator();
        boolean z = false;
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!noteActivity.images.containsKey(str)) {
                List<NotesIndex.Node> list2 = allFiles;
                Iterator it2 = list2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it2.next();
                    NotesIndex.Node node2 = (NotesIndex.Node) obj;
                    if (StringsKt.equals(node2.getName(), str, true) || Intrinsics.areEqual(node2.getPath(), str)) {
                        break;
                    }
                }
                NotesIndex.Node node3 = (NotesIndex.Node) obj;
                if (node3 == null) {
                    Iterator it3 = list2.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            node = null;
                            break;
                        } else {
                            node = (NotesIndex.Node) it3.next();
                            if (StringsKt.equals(((NotesIndex.Node) node).getName(), StringsKt.substringAfterLast(str, "/", str), true)) {
                                break;
                            }
                        }
                    }
                    node3 = node;
                    if (node3 == null) {
                        continue;
                    }
                }
                try {
                    Uri uriFor = Vault.INSTANCE.uriFor(noteActivity, tree, node3.getPath());
                    if (uriFor != null) {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        InputStream openInputStream = noteActivity.getContentResolver().openInputStream(uriFor);
                        if (openInputStream != null) {
                            inputStream = openInputStream;
                            try {
                                BitmapFactory.decodeStream(inputStream, null, options);
                                CloseableKt.closeFinally(inputStream, null);
                            } finally {
                            }
                        }
                        int i = 1;
                        while (true) {
                            int i2 = i * 2;
                            if (options.outWidth / i2 < 900) {
                                break;
                            } else {
                                i = i2;
                            }
                        }
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inSampleSize = i;
                        InputStream openInputStream2 = noteActivity.getContentResolver().openInputStream(uriFor);
                        if (openInputStream2 != null) {
                            inputStream = openInputStream2;
                            try {
                                bitmap = BitmapFactory.decodeStream(inputStream, null, options2);
                                CloseableKt.closeFinally(inputStream, null);
                            } finally {
                            }
                        } else {
                            bitmap = null;
                        }
                        if (bitmap != null) {
                            noteActivity.images.put(str, new BitmapDrawable(noteActivity.getResources(), bitmap));
                            z = true;
                        }
                        Unit unit = Unit.INSTANCE;
                    }
                } catch (Throwable th) {
                    Integer.valueOf(Log.w("Injaz", "image failed: " + str, th));
                }
            }
        }
        if (z) {
            noteActivity.main.post(new Runnable() { // from class: me.skepr.quicktask.NoteActivity$$ExternalSyntheticLambda13
                @Override // java.lang.Runnable
                public final void run() {
                    noteActivity.renderView();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void toggleRecord(TextView btn) {
        VoiceRecorder voiceRecorder = this.recorder;
        TextView textView = null;
        if (voiceRecorder == null) {
            if (checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                this.pendingRecordBtn = btn;
                requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 77);
                return;
            }
            VoiceRecorder voiceRecorder2 = new VoiceRecorder(this);
            if (voiceRecorder2.start()) {
                this.recorder = voiceRecorder2;
                btn.setText("■");
                TextView textView2 = this.status;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("status");
                } else {
                    textView = textView2;
                }
                textView.setText("بيسجّل… دوس ■ عشان توقف");
                return;
            }
            TextView textView3 = this.status;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("status");
            } else {
                textView = textView3;
            }
            StringBuilder sb = new StringBuilder("الصوت مش شغال: ");
            String lastError = voiceRecorder2.getLastError();
            if (lastError == null) {
                lastError = "سبب غير معروف";
            }
            sb.append(lastError);
            textView.setText(sb.toString());
            return;
        }
        btn.setText("🎤");
        this.recorder = null;
        final File stop = voiceRecorder.stop();
        if (stop == null) {
            TextView textView4 = this.status;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("status");
            } else {
                textView = textView4;
            }
            textView.setText("التسجيل فشل");
            return;
        }
        TextView textView5 = this.status;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("status");
        } else {
            textView = textView5;
        }
        textView.setText("بيتحفظ التسجيل…");
        new Thread(new Runnable() { // from class: me.skepr.quicktask.NoteActivity$$ExternalSyntheticLambda50
            @Override // java.lang.Runnable
            public final void run() {
                NoteActivity.toggleRecord$lambda$70(NoteActivity.this, stop);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0049 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void toggleRecord$lambda$70(final NoteActivity noteActivity, File file) {
        boolean z = false; // RECONSTRUCTED: jadx declared this final then reassigned it
        NoteActivity noteActivity2 = noteActivity;
        Uri tree = Vault.INSTANCE.tree(noteActivity2);
        final String str = "تسجيل " + ((Object) DateFormat.format("yyyyMMdd-HHmmss", System.currentTimeMillis())) + ".m4a";
        if (tree != null) {
            if (Vault.INSTANCE.writeBytes(noteActivity2, tree, "مرفقات الإنجاز/" + str, FilesKt.readBytes(file))) {
                z = true;
                final boolean zf = z;
                if (zf) {
                    try {
                        file.delete();
                    } catch (Throwable unused) {
                    }
                }
                noteActivity.main.post(new Runnable() { // from class: me.skepr.quicktask.NoteActivity$$ExternalSyntheticLambda28
                    @Override // java.lang.Runnable
                    public final void run() {
                        NoteActivity.toggleRecord$lambda$70$lambda$69(zf, noteActivity, str);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void toggleRecord$lambda$70$lambda$69(boolean z, NoteActivity noteActivity, String str) {
        TextView textView = null;
        if (z) {
            if (!noteActivity.editing) {
                noteActivity.enterEdit();
            }
            WebView webView = noteActivity.web;
            if (webView != null && noteActivity.webLoaded) {
                StringBuilder sb = new StringBuilder("window.Injaz.append(");
                sb.append(JSONObject.quote("\n![[" + str + "]]\n"));
                sb.append(");");
                webView.evaluateJavascript(sb.toString(), null);
            } else {
                EditText editText = noteActivity.editor;
                if (editText == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editor");
                    editText = null;
                }
                editText.getText().append((CharSequence) ("\n![[" + str + "]]\n"));
                EditText editText2 = noteActivity.editor;
                if (editText2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editor");
                    editText2 = null;
                }
                EditText editText3 = noteActivity.editor;
                if (editText3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editor");
                    editText3 = null;
                }
                editText2.setSelection(editText3.getText().length());
            }
            TextView textView2 = noteActivity.status;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("status");
            } else {
                textView = textView2;
            }
            textView.setText("التسجيل محفوظ في مرفقات الإنجاز — اضغط حفظ");
            return;
        }
        TextView textView3 = noteActivity.status;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("status");
        } else {
            textView = textView3;
        }
        textView.setText("مش قادر أحفظ التسجيل في الڤولت");
    }

    private final int dp(int v) {
        return (int) (v * getResources().getDisplayMetrics().density);
    }
}
