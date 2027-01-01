package me.skepr.quicktask;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.DocumentsContract;
import android.util.Log;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.SetsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import me.skepr.quicktask.NotesIndex;

/* compiled from: Scanner.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J>\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\b0\u000e2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\b0\u000eR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000"}, d2 = {"Lme/skepr/quicktask/Scanner;", "", "<init>", "()V", "SKIP", "", "", "scan", "", "ctx", "Landroid/content/Context;", "index", "Lme/skepr/quicktask/NotesIndex;", "onProgress", "Lkotlin/Function1;", "", "onDone"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final class Scanner {
    public static final Scanner INSTANCE = new Scanner();
    private static final Set<String> SKIP = new java.util.LinkedHashSet<>(java.util.Arrays.asList(".obsidian", ".git", ".trash", ".stfolder", ".stversions", ".trashbin"));

    private Scanner() {
    }

    public final void scan(final Context ctx, final NotesIndex index, final Function1<? super Integer, Unit> onProgress, final Function1<? super Integer, Unit> onDone) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(index, "index");
        Intrinsics.checkNotNullParameter(onProgress, "onProgress");
        Intrinsics.checkNotNullParameter(onDone, "onDone");
        new Thread(new Runnable() { // from class: me.skepr.quicktask.Scanner$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                Scanner.scan$lambda$4(ctx, index, onDone, onProgress);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0161, code lost:
    
        r28.clear();
        r28.putAll(r7);
     */
    /* JADX WARN: Removed duplicated region for block: B:75:0x015d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0148 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void scan$lambda$4(Context context, NotesIndex notesIndex, final Function1 function1, final Function1 function12) {
        Uri tree = null;
        Throwable th = null;
        char c;
        String str;
        int i = 0;
        try {
            tree = Vault.INSTANCE.tree(context);
        } catch (Throwable th0) {
            th = th0;
        }
        if (tree == null) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: me.skepr.quicktask.Scanner$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    Scanner.scan$lambda$4$lambda$0(function1);
                }
            });
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(TuplesKt.to(DocumentsContract.getTreeDocumentId(tree), ""));
        int i2 = 0;
        while (true) {
            try {
                int i3 = 1;
                if (!(!arrayDeque.isEmpty())) {
                    break;
                }
                Pair pair = (Pair) arrayDeque.removeFirst();
                String str2 = (String) pair.component1();
                String str3 = (String) pair.component2();
                Uri buildChildDocumentsUriUsingTree = DocumentsContract.buildChildDocumentsUriUsingTree(tree, str2);
                try {
                    ContentResolver contentResolver = context.getContentResolver();
                    String[] strArr = new String[5];
                    strArr[i] = "document_id";
                    strArr[1] = "_display_name";
                    int i4 = 2;
                    strArr[2] = "mime_type";
                    try {
                        strArr[3] = "last_modified";
                        char c2 = 4;
                        strArr[4] = "_size";
                        Cursor query = contentResolver.query(buildChildDocumentsUriUsingTree, strArr, null, null, null);
                        if (query != null) {
                            Cursor cursor = query;
                            try {
                                Cursor cursor2 = cursor;
                                while (cursor2.moveToNext()) {
                                    String string = cursor2.getString(i3);
                                    if (string == null) {
                                        c = c2;
                                    } else {
                                        i = 0;
                                        try {
                                            if (!StringsKt.startsWith(string, ".", false) && !SKIP.contains(string)) {
                                                String string2 = cursor2.getString(i4);
                                                if (string2 == null) {
                                                    string2 = "";
                                                }
                                                boolean areEqual = Intrinsics.areEqual(string2, "vnd.android.document/directory");
                                                if (str3.length() == 0) {
                                                    str = string;
                                                } else {
                                                    str = str3 + '/' + string;
                                                }
                                                c = 4;
                                                arrayList.add(new NotesIndex.Node(str, string, areEqual, cursor2.getLong(3), cursor2.getLong(4)));
                                                if (areEqual) {
                                                    arrayDeque.add(TuplesKt.to(cursor2.getString(0), str));
                                                } else {
                                                    i2++;
                                                }
                                            }
                                            c = 4;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            Throwable th3 = th;
                                            try {
                                                throw th3;
                                            } catch (Throwable th4) {
                                                CloseableKt.closeFinally(cursor, th3);
                                                throw th4;
                                            }
                                        }
                                    }
                                    c2 = c;
                                    i3 = 1;
                                    i4 = 2;
                                }
                                i = 0;
                                Unit unit = Unit.INSTANCE;
                                CloseableKt.closeFinally(cursor, null);
                            } catch (Throwable th5) {
                                th = th5;
                                i = 0;
                            }
                        } else {
                            i = 0;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        i = 0;
                        Log.w("Injaz", "scan folder failed: " + str3, th);
                        if (arrayList.size() % 100 == 0) {
                        }
                    }
                } catch (Throwable th7) {
                    th = th7;
                    Log.w("Injaz", "scan folder failed: " + str3, th);
                    if (arrayList.size() % 100 == 0) {
                    }
                }
                if (arrayList.size() % 100 == 0) {
                    final int progress = i2;
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: me.skepr.quicktask.Scanner$$ExternalSyntheticLambda2
                        @Override // java.lang.Runnable
                        public final void run() {
                            Scanner.scan$lambda$4$lambda$2(function1, progress);
                        }
                    });
                }
            } catch (Throwable th8) {
                th = th8;
                i = i2;
                Log.w("Injaz", "scan failed", th);
                i2 = i;
                final int failedCount = i2;
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: me.skepr.quicktask.Scanner$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        Scanner.scan$lambda$4$lambda$3(function1, failedCount);
                    }
                });
            }
        }
        final int doneCount = i2;
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: me.skepr.quicktask.Scanner$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                Scanner.scan$lambda$4$lambda$3(function1, doneCount);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scan$lambda$4$lambda$0(Function1 function1) {
        function1.invoke(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scan$lambda$4$lambda$2(Function1 function1, int i) {
        function1.invoke(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scan$lambda$4$lambda$3(Function1 function1, int i) {
        function1.invoke(Integer.valueOf(i));
    }
}
