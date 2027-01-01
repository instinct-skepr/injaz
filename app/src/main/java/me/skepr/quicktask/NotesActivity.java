package me.skepr.quicktask;

import android.content.Intent;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.random.Random;
import kotlin.text.StringsKt;
import me.skepr.quicktask.NotesIndex;
import me.skepr.quicktask.SearchEngine;

/* compiled from: NotesActivity.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0014J\u0012\u0010\u0015\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u0014H\u0002J\b\u0010\u0017\u001a\u00020\u0012H\u0014J\u0010\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0014H\u0014J\u0010\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u000eH\u0002J\b\u0010\u001c\u001a\u00020\u0012H\u0002J\b\u0010\u001d\u001a\u00020\u0012H\u0002J\b\u0010\u001e\u001a\u00020\u0012H\u0002J\u0010\u0010\u001f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\fH\u0002J\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0002J\u0010\u0010%\u001a\u00020\u00122\u0006\u0010#\u001a\u00020$H\u0002J\u0010\u0010&\u001a\u00020\u00122\u0006\u0010#\u001a\u00020$H\u0002J\b\u0010'\u001a\u00020\u0012H\u0002J\b\u0010(\u001a\u00020\u0012H\u0002J\b\u0010)\u001a\u00020\u0012H\u0002J\b\u0010*\u001a\u00020\u0012H\u0002J\b\u0010+\u001a\u00020\u0012H\u0002J\b\u0010,\u001a\u00020\u0012H\u0002J\b\u0010-\u001a\u00020\u0012H\u0002J\b\u0010.\u001a\u00020\u0012H\u0002J&\u0010/\u001a\u00020\u00122\u0006\u00100\u001a\u00020\f2\u0006\u00101\u001a\u00020\f2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u001203H\u0002J\u0010\u00104\u001a\u00020\u00122\u0006\u00100\u001a\u00020\fH\u0002J\u0010\u00105\u001a\u00020\u00102\u0006\u00106\u001a\u00020\u0010H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000"}, d2 = {"Lme/skepr/quicktask/NotesActivity;", "Lme/skepr/quicktask/BaseActivity;", "<init>", "()V", "rows", "Landroid/widget/LinearLayout;", "status", "Landroid/widget/TextView;", "back", "index", "Lme/skepr/quicktask/NotesIndex;", "dir", "", "scanning", "", "files", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "build", "state", "onResume", "onSaveInstanceState", "outState", "startScan", "force", "up", "render", "addBookmarks", "isText", "name", "row", "Landroid/view/View;", "n", "Lme/skepr/quicktask/NotesIndex$Node;", "noteActions", "rename", "askSearch", "quickSwitch", "palette", "newNote", "dailyNote", "uniqueNote", "tagsView", "insertTemplate", "create", FilePickerActivity.EXTRA_PATH, "body", "then", "Lkotlin/Function0;", "openPath", "dp", "v"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final class NotesActivity extends BaseActivity {
    private TextView back;
    private String dir = "";
    private int files;
    private NotesIndex index;
    private LinearLayout rows;
    private boolean scanning;
    private TextView status;

    @Override // me.skepr.quicktask.BaseActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            build(savedInstanceState);
        } catch (Throwable th) {
            NotesActivity notesActivity = this;
            CrashLog.INSTANCE.write(notesActivity, th);
            TextView textView = new TextView(notesActivity);
            StringBuilder sb = new StringBuilder("شاشة الملاحظات وقعت: ");
            String message = th.getMessage();
            if (message == null) {
                message = th.toString();
            }
            sb.append(message);
            sb.append("\n\nالسجل محفوظ في files/last_crash.txt، وبيتبعت من شاشة المهام.");
            textView.setText(sb.toString());
            textView.setPadding(48, 96, 48, 48);
            textView.setTextColor(getColor(R.color.text));
            setContentView(textView);
        }
    }

    private final void build(Bundle state) {
        String str;
        setContentView(R.layout.activity_notes);
        NotesActivity notesActivity = this;
        this.index = new NotesIndex(notesActivity);
        this.rows = (LinearLayout) findViewById(R.id.notes_rows);
        this.status = (TextView) findViewById(R.id.notes_status);
        this.back = (TextView) findViewById(R.id.notes_back);
        BottomBar.INSTANCE.wire(this, BottomBar.NOTES);
        if (state == null || (str = state.getString("dir")) == null) {
            str = "";
        }
        this.dir = str;
        TextView textView = this.back;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("back");
            textView = null;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: me.skepr.quicktask.NotesActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NotesActivity.this.up();
            }
        });
        findViewById(R.id.notes_rescan).setOnClickListener(new View.OnClickListener() { // from class: me.skepr.quicktask.NotesActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NotesActivity.this.startScan(true);
            }
        });
        findViewById(R.id.notes_search).setOnClickListener(new View.OnClickListener() { // from class: me.skepr.quicktask.NotesActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NotesActivity.this.askSearch();
            }
        });
        findViewById(R.id.notes_palette).setOnClickListener(new View.OnClickListener() { // from class: me.skepr.quicktask.NotesActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NotesActivity.this.palette();
            }
        });
        findViewById(R.id.notes_new).setOnClickListener(new View.OnClickListener() { // from class: me.skepr.quicktask.NotesActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NotesActivity.this.newNote();
            }
        });
        render();
        if (Vault.INSTANCE.tree(notesActivity) == null) {
            TextView textView3 = this.status;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("status");
            } else {
                textView2 = textView3;
            }
            textView2.setText(getString(R.string.notes_no_vault));
            return;
        }
        new Thread(new Runnable() { // from class: me.skepr.quicktask.NotesActivity$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                NotesActivity.build$lambda$6(NotesActivity.this);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void build$lambda$6(final NotesActivity notesActivity) {
        NotesIndex notesIndex = notesActivity.index;
        if (notesIndex == null) {
            Intrinsics.throwUninitializedPropertyAccessException("index");
            notesIndex = null;
        }
        final int count = notesIndex.count();
        notesActivity.runOnUiThread(new Runnable() { // from class: me.skepr.quicktask.NotesActivity$$ExternalSyntheticLambda32
            @Override // java.lang.Runnable
            public final void run() {
                NotesActivity.build$lambda$6$lambda$5(notesActivity, count);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void build$lambda$6$lambda$5(NotesActivity notesActivity, int i) {
        notesActivity.files = i;
        if (i == 0) {
            notesActivity.startScan(true);
        } else {
            notesActivity.render();
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        if (!this.scanning && Vault.INSTANCE.tree(this) != null) {
            startScan(false);
        }
        render();
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putString("dir", this.dir);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startScan(boolean force) {
        if (this.scanning) {
            return;
        }
        NotesActivity notesActivity = this;
        NotesIndex notesIndex = null;
        TextView textView = null;
        if (Vault.INSTANCE.tree(notesActivity) == null) {
            TextView textView2 = this.status;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("status");
            } else {
                textView = textView2;
            }
            textView.setText(getString(R.string.notes_no_vault));
            return;
        }
        this.scanning = true;
        TextView textView3 = this.status;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("status");
            textView3 = null;
        }
        textView3.setText(getString(R.string.notes_indexing));
        Scanner scanner = Scanner.INSTANCE;
        NotesIndex notesIndex2 = this.index;
        if (notesIndex2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("index");
        } else {
            notesIndex = notesIndex2;
        }
        scanner.scan(notesActivity, notesIndex, new Function1() { // from class: me.skepr.quicktask.NotesActivity$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit startScan$lambda$7;
                startScan$lambda$7 = NotesActivity.startScan$lambda$7(NotesActivity.this, ((Integer) obj).intValue());
                return startScan$lambda$7;
            }
        }, new Function1() { // from class: me.skepr.quicktask.NotesActivity$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit startScan$lambda$8;
                startScan$lambda$8 = NotesActivity.startScan$lambda$8(NotesActivity.this, ((Integer) obj).intValue());
                return startScan$lambda$8;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startScan$lambda$7(NotesActivity notesActivity, int i) {
        notesActivity.files = i;
        TextView textView = notesActivity.status;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("status");
            textView = null;
        }
        textView.setText(notesActivity.getString(R.string.notes_indexing) + ' ' + i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startScan$lambda$8(NotesActivity notesActivity, int i) {
        notesActivity.scanning = false;
        notesActivity.files = i;
        notesActivity.render();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void up() {
        this.dir = StringsKt.contains((CharSequence) this.dir, (CharSequence) "/", false) ? StringsKt.substringBeforeLast(this.dir, "/", this.dir) : "";
        render();
    }

    private final void render() {
        String sb;
        LinearLayout linearLayout = this.rows;
        LinearLayout linearLayout2 = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rows");
            linearLayout = null;
        }
        linearLayout.removeAllViews();
        TextView textView = this.back;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("back");
            textView = null;
        }
        textView.setVisibility(this.dir.length() == 0 ? 8 : 0);
        if (!this.scanning) {
            TextView textView2 = this.status;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("status");
                textView2 = null;
            }
            if (Vault.INSTANCE.tree(this) == null) {
                sb = getString(R.string.notes_no_vault);
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.files);
                sb2.append(' ');
                sb2.append(getString(R.string.notes_files));
                sb2.append(" · ");
                sb2.append(this.dir.length() == 0 ? "الڤولت" : this.dir);
                sb = sb2.toString();
            }
            textView2.setText(sb);
        }
        if (this.dir.length() == 0) {
            addBookmarks();
        }
        NotesIndex notesIndex = this.index;
        if (notesIndex == null) {
            Intrinsics.throwUninitializedPropertyAccessException("index");
            notesIndex = null;
        }
        int i = 0;
        for (NotesIndex.Node node : notesIndex.children(this.dir)) {
            if (node.getDir() || isText(node.getName())) {
                LinearLayout linearLayout3 = this.rows;
                if (linearLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rows");
                    linearLayout3 = null;
                }
                linearLayout3.addView(row(node));
                i++;
            }
        }
        if (i == 0) {
            TextView textView3 = new TextView(this);
            textView3.setText(getString(this.scanning ? R.string.notes_indexing : R.string.notes_empty));
            textView3.setTextSize(13.0f);
            textView3.setTextColor(getColor(R.color.text_muted));
            textView3.setPadding(0, dp(16), 0, 0);
            LinearLayout linearLayout4 = this.rows;
            if (linearLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rows");
            } else {
                linearLayout2 = linearLayout4;
            }
            linearLayout2.addView(textView3);
        }
    }

    private final void addBookmarks() {
        NotesActivity notesActivity = this;
        List<String> bookmarks = new Prefs(notesActivity).bookmarks();
        if (bookmarks.isEmpty()) {
            return;
        }
        TextView textView = new TextView(notesActivity);
        textView.setText("★ المفضلة");
        textView.setTextSize(12.0f);
        textView.setTextColor(getColor(R.color.text_muted));
        textView.setPadding(0, 0, 0, dp(4));
        LinearLayout linearLayout = this.rows;
        LinearLayout linearLayout2 = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rows");
            linearLayout = null;
        }
        linearLayout.addView(textView);
        for (final String str : bookmarks) {
            TextView textView2 = new TextView(notesActivity);
            textView2.setText("  " + StringsKt.removeSuffix(StringsKt.substringAfterLast(str, "/", str), (CharSequence) ".md"));
            textView2.setTextSize(14.0f);
            textView2.setTextColor(getColor(R.color.accent));
            textView2.setPadding(0, dp(8), 0, dp(8));
            textView2.setOnClickListener(new View.OnClickListener() { // from class: me.skepr.quicktask.NotesActivity$$ExternalSyntheticLambda18
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    NotesActivity.this.openPath(str);
                }
            });
            LinearLayout linearLayout3 = this.rows;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rows");
                linearLayout3 = null;
            }
            linearLayout3.addView(textView2);
        }
        View view = new View(notesActivity);
        view.setLayoutParams(new LinearLayout.LayoutParams(1, dp(10)));
        LinearLayout linearLayout4 = this.rows;
        if (linearLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rows");
        } else {
            linearLayout2 = linearLayout4;
        }
        linearLayout2.addView(view);
    }

    private final boolean isText(String name) {
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = name.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return StringsKt.endsWith(lowerCase, ".md", false) || StringsKt.endsWith(lowerCase, ".markdown", false) || StringsKt.endsWith(lowerCase, ".txt", false) || StringsKt.endsWith(lowerCase, ".canvas", false);
    }

    private final View row(final NotesIndex.Node n) {
        String str;
        NotesActivity notesActivity = this;
        LinearLayout linearLayout = new LinearLayout(notesActivity);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(dp(4), dp(12), dp(4), dp(12));
        linearLayout.setClickable(true);
        linearLayout.setBackgroundResource(R.drawable.bg_row_touch);
        TextView textView = new TextView(notesActivity);
        textView.setText(n.getDir() ? "📁" : StringsKt.endsWith(n.getName(), ".canvas", false) ? "🗺" : "📄");
        textView.setTextSize(15.0f);
        textView.setPadding(0, 0, dp(12), 0);
        linearLayout.addView(textView);
        LinearLayout linearLayout2 = new LinearLayout(notesActivity);
        linearLayout2.setOrientation(1);
        linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textView2 = new TextView(notesActivity);
        textView2.setText(n.getDir() ? n.getName() : StringsKt.removeSuffix(n.getName(), (CharSequence) ".md"));
        textView2.setTextSize(15.0f);
        textView2.setTextColor(getColor(R.color.text));
        if (n.getDir()) {
            textView2.setTypeface(Typeface.DEFAULT_BOLD);
        }
        linearLayout2.addView(textView2);
        if (!n.getDir()) {
            TextView textView3 = new TextView(notesActivity);
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("d MMM yyyy · HH:mm", new Locale("ar"));
            StringBuilder sb = new StringBuilder();
            sb.append(simpleDateFormat.format(new Date(n.getMtime() > 0 ? n.getMtime() : System.currentTimeMillis())));
            sb.append(" · ");
            if (n.getSize() > 0) {
                str = (n.getSize() / 1024) + " ك.ب";
            } else {
                str = "—";
            }
            sb.append(str);
            textView3.setText(sb.toString());
            textView3.setTextSize(11.0f);
            textView3.setTextColor(getColor(R.color.text_muted));
            textView3.setLayoutDirection(0);
            textView3.setGravity(8388611);
            linearLayout2.addView(textView3);
        }
        linearLayout.addView(linearLayout2);
        if (n.getDir()) {
            TextView textView4 = new TextView(notesActivity);
            textView4.setText("‹");
            textView4.setTextSize(20.0f);
            textView4.setTextColor(getColor(R.color.text_muted));
            linearLayout.addView(textView4);
        }
        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: me.skepr.quicktask.NotesActivity$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NotesActivity.row$lambda$10(n, notesActivity, view);
            }
        });
        linearLayout.setOnLongClickListener(new View.OnLongClickListener() { // from class: me.skepr.quicktask.NotesActivity$$ExternalSyntheticLambda8
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                boolean row$lambda$11;
                row$lambda$11 = NotesActivity.row$lambda$11(n, notesActivity, view);
                return row$lambda$11;
            }
        });
        return linearLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void row$lambda$10(NotesIndex.Node node, NotesActivity notesActivity, View view) {
        boolean dir = node.getDir();
        String path = node.getPath();
        if (!dir) {
            notesActivity.openPath(path);
        } else {
            notesActivity.dir = path;
            notesActivity.render();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean row$lambda$11(NotesIndex.Node node, NotesActivity notesActivity, View view) {
        if (node.getDir()) {
            return false;
        }
        notesActivity.noteActions(node);
        return true;
    }

    private final void noteActions(final NotesIndex.Node n) {
        NotesActivity notesActivity = this;
        boolean contains = new Prefs(notesActivity).bookmarks().contains(n.getPath());
        AppDialog appDialog = AppDialog.INSTANCE;
        String name = n.getName();
        String[] strArr = new String[3];
        strArr[0] = contains ? "شيل من المفضلة" : "أضف للمفضلة";
        strArr[1] = "إعادة تسمية";
        strArr[2] = "مسار الملف";
        appDialog.list(notesActivity, name, CollectionsKt.listOf(strArr), new Function1() { // from class: me.skepr.quicktask.NotesActivity$$ExternalSyntheticLambda21
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit noteActions$lambda$12;
                noteActions$lambda$12 = NotesActivity.noteActions$lambda$12(NotesActivity.this, n, ((Integer) obj).intValue());
                return noteActions$lambda$12;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit noteActions$lambda$12(NotesActivity notesActivity, NotesIndex.Node node, int i) {
        if (i == 0) {
            new Prefs(notesActivity).toggleBookmark(node.getPath());
            notesActivity.render();
        } else if (i == 1) {
            notesActivity.rename(node);
        } else if (i == 2) {
            AppDialog.INSTANCE.message(notesActivity, node.getName(), node.getPath());
        }
        return Unit.INSTANCE;
    }

    private final void rename(final NotesIndex.Node n) {
        AppDialog.INSTANCE.input(this, "اسم جديد", StringsKt.removeSuffix(n.getName(), (CharSequence) ".md"), new Function1() { // from class: me.skepr.quicktask.NotesActivity$$ExternalSyntheticLambda24
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit rename$lambda$16;
                rename$lambda$16 = NotesActivity.rename$lambda$16(NotesActivity.this, n, (String) obj);
                return rename$lambda$16;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit rename$lambda$16(final NotesActivity notesActivity, final NotesIndex.Node node, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        String str = name;
        if (StringsKt.isBlank(str)) {
            return Unit.INSTANCE;
        }
        String obj = StringsKt.trim((CharSequence) str).toString();
        TextView textView = null;
        if (!StringsKt.endsWith(obj, ".md", false)) {
            obj = obj + ".md";
        }
        TextView textView2 = notesActivity.status;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("status");
        } else {
            textView = textView2;
        }
        textView.setText("بيغيّر الاسم…");
        final String objFinal = obj;
        new Thread(new Runnable() { // from class: me.skepr.quicktask.NotesActivity$$ExternalSyntheticLambda13
            @Override // java.lang.Runnable
            public final void run() {
                NotesActivity.rename$lambda$16$lambda$15(notesActivity, node, objFinal);
            }
        }).start();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rename$lambda$16$lambda$15(final NotesActivity notesActivity, NotesIndex.Node node, String str) {
        NotesActivity notesActivity2 = notesActivity;
        Uri tree = Vault.INSTANCE.tree(notesActivity2);
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (tree != null) {
            booleanRef.element = Vault.INSTANCE.rename(notesActivity2, tree, node.getPath(), str);
            if (booleanRef.element) {
                LinkUpdater linkUpdater = LinkUpdater.INSTANCE;
                String removeSuffix = StringsKt.removeSuffix(node.getName(), (CharSequence) ".md");
                String removeSuffix2 = StringsKt.removeSuffix(str, (CharSequence) ".md");
                String path = node.getPath();
                NotesIndex notesIndex = notesActivity.index;
                if (notesIndex == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("index");
                    notesIndex = null;
                }
                linkUpdater.rewrite(notesActivity2, tree, removeSuffix, removeSuffix2, path, notesIndex);
            }
        }
        notesActivity.runOnUiThread(new Runnable() { // from class: me.skepr.quicktask.NotesActivity$$ExternalSyntheticLambda31
            @Override // java.lang.Runnable
            public final void run() {
                NotesActivity.rename$lambda$16$lambda$15$lambda$14(notesActivity, booleanRef);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rename$lambda$16$lambda$15$lambda$14(NotesActivity notesActivity, Ref.BooleanRef booleanRef) {
        TextView textView = notesActivity.status;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("status");
            textView = null;
        }
        textView.setText(booleanRef.element ? "اتغيّر الاسم" : "مش قادر أغيّر الاسم");
        notesActivity.startScan(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void askSearch() {
        AppDialog.INSTANCE.input(this, "بحث في الڤولت", "كلمة", new Function1() { // from class: me.skepr.quicktask.NotesActivity$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit askSearch$lambda$20;
                askSearch$lambda$20 = NotesActivity.askSearch$lambda$20(NotesActivity.this, (String) obj);
                return askSearch$lambda$20;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit askSearch$lambda$20(final NotesActivity notesActivity, final String q) {
        NotesIndex notesIndex;
        Intrinsics.checkNotNullParameter(q, "q");
        if (StringsKt.isBlank(q)) {
            return Unit.INSTANCE;
        }
        TextView textView = notesActivity.status;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("status");
            textView = null;
        }
        textView.setText("بيدوّر…");
        SearchEngine searchEngine = SearchEngine.INSTANCE;
        NotesActivity notesActivity2 = notesActivity;
        NotesIndex notesIndex2 = notesActivity.index;
        if (notesIndex2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("index");
            notesIndex = null;
        } else {
            notesIndex = notesIndex2;
        }
        searchEngine.search(notesActivity2, notesIndex, q, 40, new Function1() { // from class: me.skepr.quicktask.NotesActivity$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit askSearch$lambda$20$lambda$19;
                askSearch$lambda$20$lambda$19 = NotesActivity.askSearch$lambda$20$lambda$19(notesActivity, q, (List) obj);
                return askSearch$lambda$20$lambda$19;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit askSearch$lambda$20$lambda$19(final NotesActivity notesActivity, String str, final List hits) {
        Intrinsics.checkNotNullParameter(hits, "hits");
        TextView textView = notesActivity.status;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("status");
            textView = null;
        }
        textView.setText(hits.size() + " نتيجة");
        if (hits.isEmpty()) {
            AppDialog.INSTANCE.message(notesActivity, "بحث", "مفيش نتائج لكلمة «" + str + (char) 187);
        } else {
            List<SearchEngine.Hit> list = hits;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (SearchEngine.Hit hit : list) {
                arrayList.add(StringsKt.removeSuffix(StringsKt.substringAfterLast(hit.getPath(), "/", hit.getPath()), (CharSequence) ".md") + " — " + StringsKt.take(hit.getLine(), 70));
            }
            AppDialog.INSTANCE.list(notesActivity, "نتائج: " + str, arrayList, new Function1() { // from class: me.skepr.quicktask.NotesActivity$$ExternalSyntheticLambda34
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit askSearch$lambda$20$lambda$19$lambda$18;
                    askSearch$lambda$20$lambda$19$lambda$18 = NotesActivity.askSearch$lambda$20$lambda$19$lambda$18(notesActivity, hits, ((Integer) obj).intValue());
                    return askSearch$lambda$20$lambda$19$lambda$18;
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit askSearch$lambda$20$lambda$19$lambda$18(NotesActivity notesActivity, List list, int i) {
        notesActivity.openPath(((SearchEngine.Hit) list.get(i)).getPath());
        return Unit.INSTANCE;
    }

    private final void quickSwitch() {
        NotesIndex notesIndex = this.index;
        if (notesIndex == null) {
            Intrinsics.throwUninitializedPropertyAccessException("index");
            notesIndex = null;
        }
        final List<NotesIndex.Node> allFiles = notesIndex.allFiles(400);
        if (allFiles.isEmpty()) {
            AppDialog.INSTANCE.message(this, "تبديل سريع", "الفهرس لسه فاضي. استنى الفهرسة تخلص.");
        } else {
            AppDialog.INSTANCE.input(this, "تبديل سريع", "اكتب جزء من اسم الملاحظة", new Function1() { // from class: me.skepr.quicktask.NotesActivity$$ExternalSyntheticLambda28
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit quickSwitch$lambda$24;
                    quickSwitch$lambda$24 = NotesActivity.quickSwitch$lambda$24(allFiles, NotesActivity.this, (String) obj);
                    return quickSwitch$lambda$24;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit quickSwitch$lambda$24(List list, final NotesActivity notesActivity, String q) {
        final List take;
        Intrinsics.checkNotNullParameter(q, "q");
        List list2 = list;
        if (StringsKt.isBlank(q)) {
            take = CollectionsKt.take(list2, 40);
        } else {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                if (StringsKt.contains((CharSequence) SearchEngine.INSTANCE.normalize(((NotesIndex.Node) obj).getName()), (CharSequence) SearchEngine.INSTANCE.normalize(q), false)) {
                    arrayList.add(obj);
                }
            }
            take = CollectionsKt.take(arrayList, 40);
        }
        AppDialog appDialog = AppDialog.INSTANCE;
        NotesActivity notesActivity2 = notesActivity;
        List list3 = take;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        Iterator it = list3.iterator();
        while (it.hasNext()) {
            arrayList2.add(StringsKt.removeSuffix(((NotesIndex.Node) it.next()).getName(), (CharSequence) ".md"));
        }
        appDialog.list(notesActivity2, "الملاحظات", arrayList2, new Function1() { // from class: me.skepr.quicktask.NotesActivity$$ExternalSyntheticLambda29
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                Unit quickSwitch$lambda$24$lambda$23;
                quickSwitch$lambda$24$lambda$23 = NotesActivity.quickSwitch$lambda$24$lambda$23(notesActivity, take, ((Integer) obj2).intValue());
                return quickSwitch$lambda$24$lambda$23;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit quickSwitch$lambda$24$lambda$23(NotesActivity notesActivity, List list, int i) {
        notesActivity.openPath(((NotesIndex.Node) list.get(i)).getPath());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void palette() {
        AppDialog.INSTANCE.list(this, "لوحة الأوامر", CollectionsKt.listOf(new String[]{"ملاحظة جديدة", "ملاحظة اليوم", "ملاحظة فريدة", "تبديل سريع", "بحث", "ملاحظة عشوائية", "الوسوم في الڤولت", "إدراج قالب", "إعادة فهرسة الڤولت"}), new Function1() { // from class: me.skepr.quicktask.NotesActivity$$ExternalSyntheticLambda33
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit palette$lambda$25;
                palette$lambda$25 = NotesActivity.palette$lambda$25(NotesActivity.this, ((Integer) obj).intValue());
                return palette$lambda$25;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit palette$lambda$25(NotesActivity notesActivity, int i) {
        switch (i) {
            case 0:
                notesActivity.newNote();
                break;
            case 1:
                notesActivity.dailyNote();
                break;
            case 2:
                notesActivity.uniqueNote();
                break;
            case 3:
                notesActivity.quickSwitch();
                break;
            case 4:
                notesActivity.askSearch();
                break;
            case 5:
                NotesIndex notesIndex = notesActivity.index;
                if (notesIndex == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("index");
                    notesIndex = null;
                }
                List<NotesIndex.Node> allFiles = notesIndex.allFiles(500);
                if (!allFiles.isEmpty()) {
                    notesActivity.openPath(((NotesIndex.Node) CollectionsKt.random(allFiles, Random.Default)).getPath());
                    break;
                } else {
                    AppDialog.INSTANCE.message(notesActivity, "عشوائي", "مفيش ملفات في الفهرس");
                    break;
                }
            case 6:
                notesActivity.tagsView();
                break;
            case 7:
                notesActivity.insertTemplate();
                break;
            case 8:
                notesActivity.startScan(true);
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void newNote() {
        AppDialog.INSTANCE.input(this, "ملاحظة جديدة", "الاسم", new Function1() { // from class: me.skepr.quicktask.NotesActivity$$ExternalSyntheticLambda23
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit newNote$lambda$27;
                newNote$lambda$27 = NotesActivity.newNote$lambda$27(NotesActivity.this, (String) obj);
                return newNote$lambda$27;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit newNote$lambda$27(final NotesActivity notesActivity, String name) {
        String str;
        Intrinsics.checkNotNullParameter(name, "name");
        String str2 = name;
        if (StringsKt.isBlank(str2)) {
            return Unit.INSTANCE;
        }
        StringBuilder sb = new StringBuilder();
        if (notesActivity.dir.length() == 0) {
            str = "";
        } else {
            str = notesActivity.dir + '/';
        }
        sb.append(str);
        sb.append(StringsKt.removeSuffix(StringsKt.trim((CharSequence) str2).toString(), (CharSequence) ".md"));
        sb.append(".md");
        final String sb2 = sb.toString();
        notesActivity.create(sb2, "# " + StringsKt.trim((CharSequence) str2).toString() + "\n\n", new Function0() { // from class: me.skepr.quicktask.NotesActivity$$ExternalSyntheticLambda20
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit newNote$lambda$27$lambda$26;
                newNote$lambda$27$lambda$26 = NotesActivity.newNote$lambda$27$lambda$26(notesActivity, sb2);
                return newNote$lambda$27$lambda$26;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit newNote$lambda$27$lambda$26(NotesActivity notesActivity, String str) {
        notesActivity.openPath(str);
        return Unit.INSTANCE;
    }

    private final void dailyNote() {
        String str = ReminderTime.INSTANCE.todayKey();
        final String str2 = "يوميات/" + str + ".md";
        create(str2, "# " + str + "\n\n", new Function0() { // from class: me.skepr.quicktask.NotesActivity$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit dailyNote$lambda$28;
                dailyNote$lambda$28 = NotesActivity.dailyNote$lambda$28(NotesActivity.this, str2);
                return dailyNote$lambda$28;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit dailyNote$lambda$28(NotesActivity notesActivity, String str) {
        notesActivity.openPath(str);
        return Unit.INSTANCE;
    }

    private final void uniqueNote() {
        String format = new SimpleDateFormat("yyyyMMdd-HHmmss", Locale.US).format(new Date());
        final String str = format + ".md";
        create(str, "# " + format + "\n\n", new Function0() { // from class: me.skepr.quicktask.NotesActivity$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit uniqueNote$lambda$29;
                uniqueNote$lambda$29 = NotesActivity.uniqueNote$lambda$29(NotesActivity.this, str);
                return uniqueNote$lambda$29;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit uniqueNote$lambda$29(NotesActivity notesActivity, String str) {
        notesActivity.openPath(str);
        return Unit.INSTANCE;
    }

    private final void tagsView() {
        TextView textView = this.status;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("status");
            textView = null;
        }
        textView.setText("بجمع الوسوم…");
        new Thread(new Runnable() { // from class: me.skepr.quicktask.NotesActivity$$ExternalSyntheticLambda11
            @Override // java.lang.Runnable
            public final void run() {
                NotesActivity.tagsView$lambda$36(NotesActivity.this);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void tagsView$lambda$36(final NotesActivity notesActivity) {
        String read;
        NotesActivity notesActivity2 = notesActivity;
        Uri tree = Vault.INSTANCE.tree(notesActivity2);
        final HashMap hashMap = new HashMap();
        if (tree != null) {
            NotesIndex notesIndex = notesActivity.index;
            if (notesIndex == null) {
                Intrinsics.throwUninitializedPropertyAccessException("index");
                notesIndex = null;
            }
            for (NotesIndex.Node node : notesIndex.allFiles(500)) {
                if (node.getSize() <= 600000 && (read = Vault.INSTANCE.read(notesActivity2, tree, node.getPath())) != null) {
                    for (String str : Links.INSTANCE.tags(Frontmatter.INSTANCE.split(read).getBody())) {
                        HashMap hashMap2 = hashMap;
                        Object obj = hashMap2.get(str);
                        if (obj == null) {
                            obj = (List) new ArrayList();
                            hashMap2.put(str, obj);
                        }
                        ((List) obj).add(node.getPath());
                    }
                }
            }
        }
        notesActivity.runOnUiThread(new Runnable() { // from class: me.skepr.quicktask.NotesActivity$$ExternalSyntheticLambda16
            @Override // java.lang.Runnable
            public final void run() {
                NotesActivity.tagsView$lambda$36$lambda$35(notesActivity, hashMap);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void tagsView$lambda$36$lambda$35(final NotesActivity notesActivity, final HashMap hashMap) {
        TextView textView = notesActivity.status;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("status");
            textView = null;
        }
        textView.setText("");
        if (hashMap.isEmpty()) {
            AppDialog.INSTANCE.message(notesActivity, "الوسوم", "مفيش وسوم في الڤولت");
            return;
        }
        Set keySet = hashMap.keySet();
        Intrinsics.checkNotNullExpressionValue(keySet, "<get-keys>(...)");
        final List sorted = CollectionsKt.sorted(keySet);
        AppDialog appDialog = AppDialog.INSTANCE;
        NotesActivity notesActivity2 = notesActivity;
        List<String> list = sorted;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (String str : list) {
            StringBuilder sb = new StringBuilder("#");
            sb.append(str);
            sb.append("  (");
            Object obj = hashMap.get(str);
            Intrinsics.checkNotNull(obj);
            sb.append(((List) obj).size());
            sb.append(')');
            arrayList.add(sb.toString());
        }
        appDialog.list(notesActivity2, "الوسوم", arrayList, new Function1() { // from class: me.skepr.quicktask.NotesActivity$$ExternalSyntheticLambda30
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                Unit tagsView$lambda$36$lambda$35$lambda$34;
                tagsView$lambda$36$lambda$35$lambda$34 = NotesActivity.tagsView$lambda$36$lambda$35$lambda$34(hashMap, sorted, notesActivity, ((Integer) obj2).intValue());
                return tagsView$lambda$36$lambda$35$lambda$34;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tagsView$lambda$36$lambda$35$lambda$34(HashMap hashMap, List list, final NotesActivity notesActivity, int i) {
        Object obj = hashMap.get(list.get(i));
        Intrinsics.checkNotNull(obj);
        final List distinct = CollectionsKt.distinct((Iterable) obj);
        AppDialog appDialog = AppDialog.INSTANCE;
        NotesActivity notesActivity2 = notesActivity;
        String str = "#" + ((String) list.get(i));
        List list2 = distinct;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.removeSuffix(StringsKt.substringAfterLast((String) it.next(), "/", (String) it.next()), (CharSequence) ".md"));
        }
        appDialog.list(notesActivity2, str, arrayList, new Function1() { // from class: me.skepr.quicktask.NotesActivity$$ExternalSyntheticLambda26
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                Unit tagsView$lambda$36$lambda$35$lambda$34$lambda$33;
                tagsView$lambda$36$lambda$35$lambda$34$lambda$33 = NotesActivity.tagsView$lambda$36$lambda$35$lambda$34$lambda$33(notesActivity, distinct, ((Integer) obj2).intValue());
                return tagsView$lambda$36$lambda$35$lambda$34$lambda$33;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tagsView$lambda$36$lambda$35$lambda$34$lambda$33(NotesActivity notesActivity, List list, int i) {
        notesActivity.openPath((String) list.get(i));
        return Unit.INSTANCE;
    }

    private final void insertTemplate() {
        NotesIndex notesIndex = this.index;
        if (notesIndex == null) {
            Intrinsics.throwUninitializedPropertyAccessException("index");
            notesIndex = null;
        }
        List<NotesIndex.Node> allFiles = notesIndex.allFiles(400);
        ArrayList arrayList = new ArrayList();
        for (Object obj : allFiles) {
            NotesIndex.Node node = (NotesIndex.Node) obj;
            if (StringsKt.contains((CharSequence) node.getPath(), (CharSequence) "قوالب", false) || StringsKt.contains((CharSequence) node.getPath(), (CharSequence) "templates", true)) {
                arrayList.add(obj);
            }
        }
        final ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            AppDialog.INSTANCE.message(this, "قوالب", "مفيش قوالب. اعمل مجلد «قوالب» وحط فيه ملفات مارك داون.");
            return;
        }
        AppDialog appDialog = AppDialog.INSTANCE;
        NotesActivity notesActivity = this;
        ArrayList arrayList3 = arrayList2;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            arrayList4.add(StringsKt.removeSuffix(((NotesIndex.Node) it.next()).getName(), (CharSequence) ".md"));
        }
        appDialog.list(notesActivity, "قالب جديد من", arrayList4, new Function1() { // from class: me.skepr.quicktask.NotesActivity$$ExternalSyntheticLambda25
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                Unit insertTemplate$lambda$41;
                insertTemplate$lambda$41 = NotesActivity.insertTemplate$lambda$41(arrayList2, NotesActivity.this, ((Integer) obj2).intValue());
                return insertTemplate$lambda$41;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit insertTemplate$lambda$41(List list, final NotesActivity notesActivity, int i) {
        final NotesIndex.Node node = (NotesIndex.Node) list.get(i);
        new Thread(new Runnable() { // from class: me.skepr.quicktask.NotesActivity$$ExternalSyntheticLambda17
            @Override // java.lang.Runnable
            public final void run() {
                NotesActivity.insertTemplate$lambda$41$lambda$40(notesActivity, node);
            }
        }).start();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void insertTemplate$lambda$41$lambda$40(final NotesActivity notesActivity, NotesIndex.Node node) {
        String read;
        NotesActivity notesActivity2 = notesActivity;
        Uri tree = Vault.INSTANCE.tree(notesActivity2);
        if (tree == null || (read = Vault.INSTANCE.read(notesActivity2, tree, node.getPath())) == null) {
            return;
        }
        final String str = StringsKt.removeSuffix(node.getName(), (CharSequence) ".md") + ' ' + new SimpleDateFormat("d-M", Locale.US).format(new Date()) + ".md";
        final boolean write = Vault.INSTANCE.write(notesActivity2, tree, str, read);
        notesActivity.runOnUiThread(new Runnable() { // from class: me.skepr.quicktask.NotesActivity$$ExternalSyntheticLambda27
            @Override // java.lang.Runnable
            public final void run() {
                NotesActivity.insertTemplate$lambda$41$lambda$40$lambda$39(write, notesActivity, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void insertTemplate$lambda$41$lambda$40$lambda$39(boolean z, NotesActivity notesActivity, String str) {
        if (!z) {
            AppDialog.INSTANCE.message(notesActivity, "قالب", "مش قادر أكتب الملف");
        } else {
            notesActivity.startScan(true);
            notesActivity.openPath(str);
        }
    }

    private final void create(final String path, final String body, final Function0<Unit> then) {
        new Thread(new Runnable() { // from class: me.skepr.quicktask.NotesActivity$$ExternalSyntheticLambda22
            @Override // java.lang.Runnable
            public final void run() {
                NotesActivity.create$lambda$43(NotesActivity.this, path, body, then);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void create$lambda$43(final NotesActivity notesActivity, String str, String str2, final Function0 function0) {
        NotesActivity notesActivity2 = notesActivity;
        Uri tree = Vault.INSTANCE.tree(notesActivity2);
        final boolean z = tree != null && Vault.INSTANCE.write(notesActivity2, tree, str, str2);
        notesActivity.runOnUiThread(new Runnable() { // from class: me.skepr.quicktask.NotesActivity$$ExternalSyntheticLambda19
            @Override // java.lang.Runnable
            public final void run() {
                NotesActivity.create$lambda$43$lambda$42(z, notesActivity, function0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void create$lambda$43$lambda$42(boolean z, NotesActivity notesActivity, Function0 function0) {
        if (!z) {
            AppDialog.INSTANCE.message(notesActivity, "ملاحظة", "مش قادر أكتب الملف في الڤولت");
        } else {
            notesActivity.startScan(false);
            function0.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openPath(String path) {
        if (StringsKt.endsWith(path, ".canvas", false)) {
            CanvasViewer.INSTANCE.open(this, path);
        } else {
            startActivity(new Intent(this, (Class<?>) NoteActivity.class).putExtra(FilePickerActivity.EXTRA_PATH, path));
        }
    }

    private final int dp(int v) {
        return (int) (v * getResources().getDisplayMetrics().density);
    }
}
