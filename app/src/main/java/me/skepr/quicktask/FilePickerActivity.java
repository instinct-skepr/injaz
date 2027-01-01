package me.skepr.quicktask;

import android.content.Intent;
import android.database.Cursor;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* compiled from: FilePickerActivity.kt */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0000\u0018\u0000 )2\u00020\u0001:\u0001)B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0014J\b\u0010\u0016\u001a\u00020\u0013H\u0016J\b\u0010\u0017\u001a\u00020\u0013H\u0002J&\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00130\u001eH\u0002J\u0010\u0010\u001f\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u0019H\u0002J\u0010\u0010!\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\u000fH\u0002J\b\u0010#\u001a\u00020\u0013H\u0002J\b\u0010$\u001a\u00020\u000fH\u0002J\b\u0010%\u001a\u00020\u0013H\u0002J\b\u0010&\u001a\u00020\u0013H\u0002J\u0010\u0010'\u001a\u00020(2\u0006\u0010 \u001a\u00020(H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u000ej\b\u0012\u0004\u0012\u00020\u000f`\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u000ej\b\u0012\u0004\u0012\u00020\u000f`\u0010X\u0082\u0004¢\u0006\u0002\n\u0000"}, d2 = {"Lme/skepr/quicktask/FilePickerActivity;", "Lme/skepr/quicktask/BaseActivity;", "<init>", "()V", "prefs", "Lme/skepr/quicktask/Prefs;", "titleView", "Landroid/widget/TextView;", "subView", "rows", "Landroid/widget/LinearLayout;", FilePickerActivity.EXTRA_TREE, "Landroid/net/Uri;", "stack", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "names", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onBackPressed", "render", "entryRow", "Landroid/view/View;", "name", "isDir", "", "onClick", "Lkotlin/Function0;", "addRow", "v", "emptyState", "text", "renderSaf", "folderName", "createHere", "renderFiles", "dp", "", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final class FilePickerActivity extends BaseActivity {
    public static final String EXTRA_CATEGORY = "category";
    public static final String EXTRA_PATH = "path";
    public static final String EXTRA_TREE = "tree";
    public static final String RES_NAME = "res_name";
    public static final String RES_PATH = "res_path";
    public static final String RES_REL = "res_rel";
    public static final String RES_URI = "res_uri";
    private Prefs prefs;
    private LinearLayout rows;
    private TextView subView;
    private TextView titleView;
    private Uri tree;
    private final ArrayList<String> stack = new ArrayList<>();
    private final ArrayList<String> names = new ArrayList<>();

    @Override // me.skepr.quicktask.BaseActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.prefs = new Prefs(this);
        setContentView(R.layout.activity_picker);
        this.titleView = (TextView) findViewById(R.id.picker_title);
        this.subView = (TextView) findViewById(R.id.picker_sub);
        this.rows = (LinearLayout) findViewById(R.id.picker_rows);
        String stringExtra = getIntent().getStringExtra(EXTRA_TREE);
        this.tree = stringExtra != null ? Uri.parse(stringExtra) : null;
        String stringExtra2 = getIntent().getStringExtra(EXTRA_PATH);
        findViewById(R.id.picker_back).setOnClickListener(new View.OnClickListener() { // from class: me.skepr.quicktask.FilePickerActivity$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FilePickerActivity.onCreate$lambda$1(FilePickerActivity.this, view);
            }
        });
        if (this.tree != null) {
            this.stack.clear();
            ArrayList<String> arrayList = this.stack;
            Uri uri = this.tree;
            Intrinsics.checkNotNull(uri);
            arrayList.add(DocumentsContract.getTreeDocumentId(uri));
        } else {
            this.stack.clear();
            ArrayList<String> arrayList2 = this.stack;
            if (stringExtra2 == null) {
                stringExtra2 = Environment.getExternalStorageDirectory().getAbsolutePath();
            }
            arrayList2.add(stringExtra2);
        }
        render();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$1(FilePickerActivity filePickerActivity, View view) {
        if (filePickerActivity.stack.size() > 1) {
            ArrayList<String> arrayList = filePickerActivity.stack;
            arrayList.remove(arrayList.size() - 1);
            if (!filePickerActivity.names.isEmpty()) {
                ArrayList<String> arrayList2 = filePickerActivity.names;
                arrayList2.remove(arrayList2.size() - 1);
            }
            filePickerActivity.render();
            return;
        }
        filePickerActivity.finish();
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (this.stack.size() > 1) {
            ArrayList<String> arrayList = this.stack;
            arrayList.remove(arrayList.size() - 1);
            if (!this.names.isEmpty()) {
                ArrayList<String> arrayList2 = this.names;
                arrayList2.remove(arrayList2.size() - 1);
            }
            render();
            return;
        }
        super.onBackPressed();
    }

    private final void render() {
        if (this.tree != null) {
            renderSaf();
        } else {
            renderFiles();
        }
    }

    private final View entryRow(String name, boolean isDir, final Function0<Unit> onClick) {
        FilePickerActivity filePickerActivity = this;
        LinearLayout linearLayout = new LinearLayout(filePickerActivity);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setBackgroundResource(R.drawable.bg_row);
        linearLayout.setPadding(dp(14), dp(14), dp(14), dp(14));
        linearLayout.setClickable(true);
        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: me.skepr.quicktask.FilePickerActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                onClick.invoke();
            }
        });
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = dp(2);
        linearLayout.setLayoutParams(layoutParams);
        ImageView imageView = new ImageView(filePickerActivity);
        int dp = dp(22);
        imageView.setLayoutParams(new LinearLayout.LayoutParams(dp, dp));
        imageView.setImageResource(isDir ? R.drawable.ic_folder_lucide : R.drawable.ic_file_lucide);
        linearLayout.addView(imageView);
        TextView textView = new TextView(filePickerActivity);
        textView.setText(name);
        textView.setTextSize(15.0f);
        textView.setTextColor(getColor(isDir ? R.color.text : R.color.text_muted));
        if (isDir) {
            textView.setTypeface(Typeface.DEFAULT_BOLD);
        }
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams2.setMarginStart(dp(14));
        textView.setLayoutParams(layoutParams2);
        linearLayout.addView(textView);
        return linearLayout;
    }

    private final void addRow(View v) {
        LinearLayout linearLayout = this.rows;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rows");
            linearLayout = null;
        }
        linearLayout.addView(v);
    }

    private final void emptyState(String text) {
        TextView textView = new TextView(this);
        textView.setText(text);
        textView.setTextSize(13.0f);
        textView.setTextColor(getColor(R.color.text_muted));
        textView.setPadding(dp(14), dp(18), dp(14), dp(18));
        LinearLayout linearLayout = this.rows;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rows");
            linearLayout = null;
        }
        linearLayout.addView(textView);
    }

    private final void renderSaf() {
        Uri uri = this.tree;
        if (uri == null) {
            return;
        }
        String str = (String) CollectionsKt.last((List) this.stack);
        LinearLayout linearLayout = this.rows;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rows");
            linearLayout = null;
        }
        linearLayout.removeAllViews();
        TextView textView = this.titleView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleView");
            textView = null;
        }
        textView.setText(folderName());
        TextView textView2 = this.subView;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subView");
            textView2 = null;
        }
        textView2.setText(getString(R.string.pick_note_hint));
        ArrayList<Pair> arrayList = new ArrayList();
        ArrayList<Pair> arrayList2 = new ArrayList();
        try {
            Cursor query = getContentResolver().query(DocumentsContract.buildChildDocumentsUriUsingTree(uri, str), new String[]{"document_id", "_display_name", "mime_type"}, null, null, null);
            if (query != null) {
                Cursor cursor = query;
                try {
                    Cursor cursor2 = cursor;
                    while (cursor2.moveToNext()) {
                        String string = cursor2.getString(0);
                        String string2 = cursor2.getString(1);
                        if (string2 != null) {
                            String string3 = cursor2.getString(2);
                            if (string3 == null) {
                                string3 = "";
                            }
                            Prefs prefs = this.prefs;
                            if (prefs == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("prefs");
                                prefs = null;
                            }
                            if (prefs.getShowHidden() || !StringsKt.startsWith(string2, ".", false)) {
                                if (Intrinsics.areEqual(string3, "vnd.android.document/directory")) {
                                    arrayList.add(TuplesKt.to(string2, string));
                                } else if (StringsKt.endsWith(string2, ".md", true) || StringsKt.endsWith(string2, ".txt", true)) {
                                    arrayList2.add(TuplesKt.to(string2, DocumentsContract.buildDocumentUriUsingTree(uri, string)));
                                }
                            }
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(cursor, null);
                } finally {
                }
            }
            ArrayList arrayList3 = arrayList;
            if (arrayList3.size() > 1) {
                CollectionsKt.sortWith(arrayList3, new Comparator() { // from class: me.skepr.quicktask.FilePickerActivity$renderSaf$$inlined$sortBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(Object t, Object t2) {
                        String lowerCase = ((String) ((Pair) t).getFirst()).toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        String lowerCase2 = ((String) ((Pair) t2).getFirst()).toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                        return ComparisonsKt.compareValues(lowerCase, lowerCase2);
                    }
                });
            }
            ArrayList arrayList4 = arrayList2;
            if (arrayList4.size() > 1) {
                CollectionsKt.sortWith(arrayList4, new Comparator() { // from class: me.skepr.quicktask.FilePickerActivity$renderSaf$$inlined$sortBy$2
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(Object t, Object t2) {
                        String lowerCase = ((String) ((Pair) t).getFirst()).toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        String lowerCase2 = ((String) ((Pair) t2).getFirst()).toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                        return ComparisonsKt.compareValues(lowerCase, lowerCase2);
                    }
                });
            }
            for (Pair pair : arrayList) {
                final String str2 = (String) pair.component1();
                final String str3 = (String) pair.component2();
                addRow(entryRow(str2, true, new Function0() { // from class: me.skepr.quicktask.FilePickerActivity$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit renderSaf$lambda$7$lambda$6;
                        renderSaf$lambda$7$lambda$6 = FilePickerActivity.renderSaf$lambda$7$lambda$6(FilePickerActivity.this, str3, str2);
                        return renderSaf$lambda$7$lambda$6;
                    }
                }));
            }
            for (Pair pair2 : arrayList2) {
                final String str4 = (String) pair2.component1();
                final Uri uri2 = (Uri) pair2.component2();
                addRow(entryRow(str4, false, new Function0() { // from class: me.skepr.quicktask.FilePickerActivity$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit renderSaf$lambda$9$lambda$8;
                        renderSaf$lambda$9$lambda$8 = FilePickerActivity.renderSaf$lambda$9$lambda$8(uri2, FilePickerActivity.this, str4);
                        return renderSaf$lambda$9$lambda$8;
                    }
                }));
            }
            if (arrayList.isEmpty() && arrayList2.isEmpty()) {
                String string4 = getString(R.string.folder_empty);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                emptyState(string4);
            }
            String string5 = getString(R.string.new_file_here);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            addRow(entryRow(string5, false, new Function0() { // from class: me.skepr.quicktask.FilePickerActivity$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit renderSaf$lambda$10;
                    renderSaf$lambda$10 = FilePickerActivity.renderSaf$lambda$10(FilePickerActivity.this);
                    return renderSaf$lambda$10;
                }
            }));
        } catch (Exception e) {
            emptyState("مش قادر أقرا المجلد: " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit renderSaf$lambda$7$lambda$6(FilePickerActivity filePickerActivity, String str, String str2) {
        filePickerActivity.stack.add(str);
        filePickerActivity.names.add(str2);
        filePickerActivity.render();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit renderSaf$lambda$9$lambda$8(Uri uri, FilePickerActivity filePickerActivity, String str) {
        Intent intent = new Intent();
        intent.putExtra(RES_URI, uri.toString());
        intent.putExtra(RES_REL, CollectionsKt.joinToString(CollectionsKt.plus((Collection<? extends String>) filePickerActivity.names, str), "/", null, null, 0, null, null));
        intent.putExtra(RES_NAME, str);
        filePickerActivity.setResult(-1, intent);
        filePickerActivity.finish();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit renderSaf$lambda$10(FilePickerActivity filePickerActivity) {
        filePickerActivity.createHere();
        return Unit.INSTANCE;
    }

    private final String folderName() {
        String str = (String) CollectionsKt.last((List) this.stack);
        if (this.stack.size() == 1) {
            String string = getString(R.string.vault_root);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        String substringAfterLast$default = StringsKt.substringAfterLast(StringsKt.substringAfterLast(str, '/', str), ':', StringsKt.substringAfterLast(str, '/', str));
        if (substringAfterLast$default.length() == 0) {
            substringAfterLast$default = getString(R.string.vault_root);
            Intrinsics.checkNotNullExpressionValue(substringAfterLast$default, "getString(...)");
        }
        return substringAfterLast$default;
    }

    private final void createHere() {
        Uri uri = this.tree;
        if (uri == null) {
            return;
        }
        String stringExtra = getIntent().getStringExtra(EXTRA_CATEGORY);
        if (stringExtra == null) {
            stringExtra = BottomBar.TASKS;
        }
        String str = new Regex("[^\\p{L}\\p{N}_-]").replace(stringExtra, "_") + ".md";
        try {
            Uri createDocument = DocumentsContract.createDocument(getContentResolver(), DocumentsContract.buildDocumentUriUsingTree(uri, (String) CollectionsKt.last((List) this.stack)), "text/markdown", str);
            if (createDocument != null) {
                Intent intent = new Intent();
                intent.putExtra(RES_URI, createDocument.toString());
                intent.putExtra(RES_REL, CollectionsKt.joinToString(CollectionsKt.plus((Collection<? extends String>) this.names, str), "/", null, null, 0, null, null));
                intent.putExtra(RES_NAME, str);
                setResult(-1, intent);
                finish();
            }
        } catch (Exception e) {
            Toast.makeText(this, "مش قادر أنشئ الملف: " + e.getMessage(), 1).show();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00ac, code lost:
    
        if (kotlin.text.StringsKt.startsWith$default(r9, ".", false, 2, (java.lang.Object) null) == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00ee, code lost:
    
        if (kotlin.text.StringsKt.startsWith$default(r13, ".", false, 2, (java.lang.Object) null) == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x010c, code lost:
    
        if (kotlin.text.StringsKt.endsWith(r12, ".txt", true) != false) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0113 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c2 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void renderFiles() {
        List emptyList;
        boolean z;
        final File file = new File((String) CollectionsKt.last((List) this.stack));
        LinearLayout linearLayout = this.rows;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rows");
            linearLayout = null;
        }
        linearLayout.removeAllViews();
        TextView textView = this.titleView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleView");
            textView = null;
        }
        textView.setText(this.stack.size() == 1 ? getString(R.string.vault_root) : file.getName());
        TextView textView2 = this.subView;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subView");
            textView2 = null;
        }
        textView2.setText(file.getAbsolutePath());
        File[] listFiles = file.listFiles();
        if (listFiles == null || (emptyList = ArraysKt.sortedWith(listFiles, new Comparator() { // from class: me.skepr.quicktask.FilePickerActivity$renderFiles$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(Object t, Object t2) {
                String name = ((File) t).getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                String lowerCase = name.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                String name2 = ((File) t2).getName();
                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                String lowerCase2 = name2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                return ComparisonsKt.compareValues(lowerCase, lowerCase2);
            }
        })) == null) {
            emptyList = CollectionsKt.emptyList();
        }
        List list = emptyList;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            boolean z2 = false;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            File file2 = (File) next;
            if (file2.isDirectory()) {
                Prefs prefs = this.prefs;
                if (prefs == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("prefs");
                    prefs = null;
                }
                if (!prefs.getShowHidden()) {
                    String name = file2.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                }
                z2 = true;
            }
            if (z2) {
                arrayList.add(next);
            }
        }
        ArrayList<File> arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : list) {
            File file3 = (File) obj;
            if (file3.isFile()) {
                Prefs prefs2 = this.prefs;
                if (prefs2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("prefs");
                    prefs2 = null;
                }
                if (!prefs2.getShowHidden()) {
                    String name2 = file3.getName();
                    Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                }
                String name3 = file3.getName();
                Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                if (!StringsKt.endsWith(name3, ".md", true)) {
                    String name4 = file3.getName();
                    Intrinsics.checkNotNullExpressionValue(name4, "getName(...)");
                }
                z = true;
                if (!z) {
                    arrayList3.add(obj);
                }
            }
            z = false;
            if (!z) {
            }
        }
        ArrayList<File> arrayList4 = arrayList3;
        for (final File file4 : arrayList2) {
            String name5 = file4.getName();
            Intrinsics.checkNotNullExpressionValue(name5, "getName(...)");
            addRow(entryRow(name5, true, new Function0() { // from class: me.skepr.quicktask.FilePickerActivity$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit renderFiles$lambda$16$lambda$15;
                    renderFiles$lambda$16$lambda$15 = FilePickerActivity.renderFiles$lambda$16$lambda$15(FilePickerActivity.this, file4);
                    return renderFiles$lambda$16$lambda$15;
                }
            }));
        }
        for (final File file5 : arrayList4) {
            String name6 = file5.getName();
            Intrinsics.checkNotNullExpressionValue(name6, "getName(...)");
            addRow(entryRow(name6, false, new Function0() { // from class: me.skepr.quicktask.FilePickerActivity$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit renderFiles$lambda$18$lambda$17;
                    renderFiles$lambda$18$lambda$17 = FilePickerActivity.renderFiles$lambda$18$lambda$17(file5, FilePickerActivity.this);
                    return renderFiles$lambda$18$lambda$17;
                }
            }));
        }
        if (arrayList2.isEmpty() && arrayList4.isEmpty()) {
            String string = getString(R.string.folder_empty);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            emptyState(string);
        }
        String string2 = getString(R.string.new_file_here);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        addRow(entryRow(string2, false, new Function0() { // from class: me.skepr.quicktask.FilePickerActivity$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit renderFiles$lambda$19;
                renderFiles$lambda$19 = FilePickerActivity.renderFiles$lambda$19(FilePickerActivity.this, file);
                return renderFiles$lambda$19;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit renderFiles$lambda$16$lambda$15(FilePickerActivity filePickerActivity, File file) {
        filePickerActivity.stack.add(file.getAbsolutePath());
        filePickerActivity.render();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit renderFiles$lambda$18$lambda$17(File file, FilePickerActivity filePickerActivity) {
        Intent intent = new Intent();
        intent.putExtra(RES_PATH, file.getAbsolutePath());
        String absolutePath = file.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        intent.putExtra(RES_REL, StringsKt.trimStart(StringsKt.removePrefix(absolutePath, (CharSequence) CollectionsKt.first((List) filePickerActivity.stack)), '/'));
        intent.putExtra(RES_NAME, file.getName());
        filePickerActivity.setResult(-1, intent);
        filePickerActivity.finish();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit renderFiles$lambda$19(FilePickerActivity filePickerActivity, File file) {
        String stringExtra = filePickerActivity.getIntent().getStringExtra(EXTRA_CATEGORY);
        if (stringExtra == null) {
            stringExtra = BottomBar.TASKS;
        }
        try {
            File file2 = new File(file, new Regex("[^\\p{L}\\p{N}_-]").replace(stringExtra, "_") + ".md");
            if (!file2.exists()) {
                file2.createNewFile();
            }
            Intent intent = new Intent();
            intent.putExtra(RES_PATH, file2.getAbsolutePath());
            intent.putExtra(RES_NAME, file2.getName());
            filePickerActivity.setResult(-1, intent);
            filePickerActivity.finish();
        } catch (Exception e) {
            Toast.makeText(filePickerActivity, "مش قادر أنشئ الملف: " + e.getMessage(), 1).show();
        }
        return Unit.INSTANCE;
    }

    private final int dp(int v) {
        return (int) (v * getResources().getDisplayMetrics().density);
    }
}
