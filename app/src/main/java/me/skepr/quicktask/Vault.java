package me.skepr.quicktask;

import android.content.ContentResolver;
import android.content.Context;
import android.content.UriPermission;
import android.database.Cursor;
import android.net.Uri;
import android.provider.DocumentsContract;
import android.util.Log;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* compiled from: Vault.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nJ \u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0005H\u0002J \u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0005J2\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J \u0010\u0014\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0005J \u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0005J \u0010\u0017\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0005J \u0010\u0018\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0005J,\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0005J \u0010\u001c\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0005J&\u0010\u001d\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u0005J(\u0010\u001f\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u0005H\u0002J&\u0010 \u001a\u00020\f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\"J(\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u001a0$2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\bJ&\u0010%\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000"}, d2 = {"Lme/skepr/quicktask/Vault;", "", "<init>", "()V", "SETTINGS_FILE", "", "HABITS_FILE", FilePickerActivity.EXTRA_TREE, "Landroid/net/Uri;", "ctx", "Landroid/content/Context;", "hasChild", "", "name", "resolve", "relPath", "findByFileName", "parentId", "depth", "", "actualRelPath", "pathOfId", "targetId", "docId", "uriFor", "fileMeta", "Lkotlin/Pair;", "", "read", "write", "text", "createAndWrite", "writeBytes", "bytes", "", "rootFiles", "", "rename", "newName"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final class Vault {
    public static final String HABITS_FILE = "العادات.md";
    public static final Vault INSTANCE = new Vault();
    public static final String SETTINGS_FILE = ".الاعدادات.md";

    private Vault() {
    }

    public final Uri tree(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        List<UriPermission> persistedUriPermissions = ctx.getContentResolver().getPersistedUriPermissions();
        Intrinsics.checkNotNullExpressionValue(persistedUriPermissions, "getPersistedUriPermissions(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : persistedUriPermissions) {
            UriPermission uriPermission = (UriPermission) obj;
            if (uriPermission.isReadPermission() && uriPermission.isWritePermission()) {
                arrayList.add(obj);
            }
        }
        ArrayList<UriPermission> arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            return null;
        }
        for (UriPermission uriPermission2 : arrayList2) {
            Uri uri = uriPermission2.getUri();
            Intrinsics.checkNotNullExpressionValue(uri, "getUri(...)");
            if (hasChild(ctx, uri, SETTINGS_FILE)) {
                return uriPermission2.getUri();
            }
        }
        return ((UriPermission) CollectionsKt.first((List) arrayList2)).getUri();
    }

    private final boolean hasChild(Context ctx, Uri tree, String name) {
        try {
            Uri buildChildDocumentsUriUsingTree = DocumentsContract.buildChildDocumentsUriUsingTree(tree, DocumentsContract.getTreeDocumentId(tree));
            ContentResolver contentResolver = ctx.getContentResolver();
            boolean z = true;
            Cursor query = contentResolver.query(buildChildDocumentsUriUsingTree, new String[]{"_display_name"}, null, null, null);
            if (query == null) {
                return false;
            }
            Cursor cursor = query;
            try {
                Cursor cursor2 = cursor;
                while (true) {
                    if (!cursor2.moveToNext()) {
                        z = false;
                        break;
                    }
                    if (Intrinsics.areEqual(cursor2.getString(0), name)) {
                        break;
                    }
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor, null);
                return z;
            } finally {
            }
        } catch (Exception unused) {
            return false;
        }
    }

    public final String resolve(Context ctx, Uri tree, String relPath) {
        String docId;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(tree, "tree");
        Intrinsics.checkNotNullParameter(relPath, "relPath");
        String trimStart = StringsKt.trimStart(StringsKt.trim((CharSequence) relPath).toString(), '/');
        if (trimStart.length() == 0) {
            return null;
        }
        String docId2 = docId(ctx, tree, trimStart);
        if (docId2 != null) {
            return docId2;
        }
        String substringAfter = StringsKt.substringAfter(trimStart, '/', "");
        if ((substringAfter.length() > 0) && (docId = docId(ctx, tree, substringAfter)) != null) {
            return docId;
        }
        String substringAfterLast$default = StringsKt.substringAfterLast(trimStart, '/', trimStart);
        String treeDocumentId = DocumentsContract.getTreeDocumentId(tree);
        Intrinsics.checkNotNullExpressionValue(treeDocumentId, "getTreeDocumentId(...)");
        return findByFileName(ctx, tree, substringAfterLast$default, treeDocumentId, 0);
    }

    private final String findByFileName(Context ctx, Uri tree, String name, String parentId, int depth) {
        if (depth <= 4) {
            if (!(name.length() == 0)) {
                Uri buildChildDocumentsUriUsingTree = DocumentsContract.buildChildDocumentsUriUsingTree(tree, parentId);
                ArrayList arrayList = new ArrayList();
                try {
                    Cursor query = ctx.getContentResolver().query(buildChildDocumentsUriUsingTree, new String[]{"document_id", "_display_name", "mime_type"}, null, null, null);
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
                                    if (Intrinsics.areEqual(string3, "vnd.android.document/directory")) {
                                        arrayList.add(string);
                                    } else if (Intrinsics.areEqual(string2, name)) {
                                        CloseableKt.closeFinally(cursor, null);
                                        return string;
                                    }
                                }
                            }
                            Unit unit = Unit.INSTANCE;
                            CloseableKt.closeFinally(cursor, null);
                        } finally {
                        }
                    }
                    Iterator it = arrayList.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        Object next = it.next();
                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                        String findByFileName = findByFileName(ctx, tree, name, (String) next, depth + 1);
                        if (findByFileName != null) {
                            return findByFileName;
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
        return null;
    }

    public final String actualRelPath(Context ctx, Uri tree, String relPath) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(tree, "tree");
        Intrinsics.checkNotNullParameter(relPath, "relPath");
        String str = relPath;
        if (docId(ctx, tree, StringsKt.trimStart(StringsKt.trim((CharSequence) str).toString(), '/')) != null) {
            return StringsKt.trimStart(StringsKt.trim((CharSequence) str).toString(), '/');
        }
        String resolve = resolve(ctx, tree, relPath);
        if (resolve == null) {
            return null;
        }
        return pathOfId(ctx, tree, resolve);
    }

    private static final String pathOfId$walk(Uri uri, Context context, String str, String str2, String str3, int i) {
        if (i > 5) {
            return null;
        }
        Uri buildChildDocumentsUriUsingTree = DocumentsContract.buildChildDocumentsUriUsingTree(uri, str2);
        ArrayList arrayList = new ArrayList();
        try {
            Cursor query = context.getContentResolver().query(buildChildDocumentsUriUsingTree, new String[]{"document_id", "_display_name", "mime_type"}, null, null, null);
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
                            if (!(str3.length() == 0)) {
                                string2 = str3 + '/' + string2;
                            }
                            if (Intrinsics.areEqual(string, str)) {
                                CloseableKt.closeFinally(cursor, null);
                                return string2;
                            }
                            if (Intrinsics.areEqual(string3, "vnd.android.document/directory")) {
                                arrayList.add(TuplesKt.to(string, string2));
                            }
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(cursor, null);
                } finally {
                }
            }
            Iterator it = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                Object next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                Pair pair = (Pair) next;
                String pathOfId$walk = pathOfId$walk(uri, context, str, (String) pair.component1(), (String) pair.component2(), i + 1);
                if (pathOfId$walk != null) {
                    return pathOfId$walk;
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public final String pathOfId(Context ctx, Uri tree, String targetId) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(tree, "tree");
        Intrinsics.checkNotNullParameter(targetId, "targetId");
        String treeDocumentId = DocumentsContract.getTreeDocumentId(tree);
        Intrinsics.checkNotNullExpressionValue(treeDocumentId, "getTreeDocumentId(...)");
        return pathOfId$walk(tree, ctx, targetId, treeDocumentId, "", 0);
    }

    public final String docId(Context ctx, Uri tree, String relPath) {
        String str;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(tree, "tree");
        Intrinsics.checkNotNullParameter(relPath, "relPath");
        String treeDocumentId = DocumentsContract.getTreeDocumentId(tree);
        List split$default = StringsKt.split((CharSequence) relPath, new String[]{"/"}, false, 0);
        ArrayList arrayList = new ArrayList();
        for (Object obj : split$default) {
            if (true ^ StringsKt.isBlank((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            String str2 = (String) arrayList2.get(i);
            Uri buildChildDocumentsUriUsingTree = DocumentsContract.buildChildDocumentsUriUsingTree(tree, treeDocumentId);
            treeDocumentId = null;
            try {
                Cursor query = ctx.getContentResolver().query(buildChildDocumentsUriUsingTree, new String[]{"document_id", "_display_name"}, null, null, null);
                if (query != null) {
                    Cursor cursor = query;
                    try {
                        Cursor cursor2 = cursor;
                        while (true) {
                            if (!cursor2.moveToNext()) {
                                str = null;
                                break;
                            }
                            if (Intrinsics.areEqual(cursor2.getString(1), str2)) {
                                str = cursor2.getString(0);
                                break;
                            }
                        }
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(cursor, null);
                    } finally {
                    }
                } else {
                    str = null;
                }
                if (str == null) {
                    return null;
                }
                i++;
                treeDocumentId = str;
            } catch (Exception unused) {
            }
        }
        return treeDocumentId;
    }

    public final Uri uriFor(Context ctx, Uri tree, String relPath) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(tree, "tree");
        Intrinsics.checkNotNullParameter(relPath, "relPath");
        String resolve = resolve(ctx, tree, relPath);
        if (resolve == null) {
            return null;
        }
        return DocumentsContract.buildDocumentUriUsingTree(tree, resolve);
    }

    public final Pair<Long, Long> fileMeta(Context ctx, Uri tree, String relPath) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(tree, "tree");
        Intrinsics.checkNotNullParameter(relPath, "relPath");
        Uri uriFor = uriFor(ctx, tree, relPath);
        if (uriFor == null) {
            return null;
        }
        try {
            Cursor query = ctx.getContentResolver().query(uriFor, new String[]{"last_modified", "_size"}, null, null, null);
            if (query == null) {
                return null;
            }
            Cursor cursor = query;
            try {
                Cursor cursor2 = cursor;
                Pair<Long, Long> pair = cursor2.moveToNext() ? TuplesKt.to(Long.valueOf(cursor2.getLong(0)), Long.valueOf(cursor2.getLong(1))) : null;
                CloseableKt.closeFinally(cursor, null);
                return pair;
            } finally {
            }
        } catch (Exception unused) {
            return null;
        }
    }

    public final String read(Context ctx, Uri tree, String relPath) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(tree, "tree");
        Intrinsics.checkNotNullParameter(relPath, "relPath");
        Uri uriFor = uriFor(ctx, tree, relPath);
        if (uriFor == null) {
            return null;
        }
        try {
            InputStream openInputStream = ctx.getContentResolver().openInputStream(uriFor);
            if (openInputStream == null) {
                return null;
            }
            InputStream inputStream = openInputStream;
            try {
                String str = new String(ByteStreamsKt.readBytes(inputStream), Charsets.UTF_8);
                CloseableKt.closeFinally(inputStream, null);
                return str;
            } finally {
            }
        } catch (Exception unused) {
            return null;
        }
    }

    public final boolean write(Context ctx, Uri tree, String relPath, String text) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(tree, "tree");
        Intrinsics.checkNotNullParameter(relPath, "relPath");
        Intrinsics.checkNotNullParameter(text, "text");
        Uri uriFor = uriFor(ctx, tree, relPath);
        if (uriFor == null) {
            return createAndWrite(ctx, tree, relPath, text);
        }
        try {
            OutputStream openOutputStream = ctx.getContentResolver().openOutputStream(uriFor, "wt");
            if (openOutputStream != null) {
                OutputStream outputStream = openOutputStream;
                try {
                    OutputStream outputStream2 = outputStream;
                    byte[] bytes = text.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    outputStream2.write(bytes);
                    outputStream2.flush();
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(outputStream, null);
                } finally {
                }
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private final boolean createAndWrite(Context ctx, Uri tree, String relPath, String text) {
        String docId;
        try {
            String substringBeforeLast = StringsKt.substringBeforeLast(relPath, '/', "");
            String substringAfterLast$default = StringsKt.substringAfterLast(relPath, '/', relPath);
            if (substringBeforeLast.length() == 0) {
                docId = DocumentsContract.getTreeDocumentId(tree);
            } else {
                docId = docId(ctx, tree, substringBeforeLast);
                if (docId == null) {
                    return false;
                }
            }
            Uri createDocument = DocumentsContract.createDocument(ctx.getContentResolver(), DocumentsContract.buildDocumentUriUsingTree(tree, docId), StringsKt.endsWith(substringAfterLast$default, ".md", true) ? "text/markdown" : "text/plain", substringAfterLast$default);
            if (createDocument == null) {
                return false;
            }
            OutputStream openOutputStream = ctx.getContentResolver().openOutputStream(createDocument, "wt");
            if (openOutputStream != null) {
                OutputStream outputStream = openOutputStream;
                try {
                    OutputStream outputStream2 = outputStream;
                    byte[] bytes = text.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    outputStream2.write(bytes);
                    outputStream2.flush();
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(outputStream, null);
                } finally {
                }
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public final boolean writeBytes(Context ctx, Uri tree, String relPath, byte[] bytes) {
        OutputStream outputStream;
        String str;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(tree, "tree");
        Intrinsics.checkNotNullParameter(relPath, "relPath");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        try {
            String treeDocumentId = DocumentsContract.getTreeDocumentId(tree);
            List split$default = StringsKt.split((CharSequence) relPath, new String[]{"/"}, false, 0);
            int size = split$default.size() - 1;
            for (int i = 0; i < size; i++) {
                String str2 = (String) split$default.get(i);
                Cursor query = ctx.getContentResolver().query(DocumentsContract.buildChildDocumentsUriUsingTree(tree, treeDocumentId), new String[]{"document_id", "_display_name", "mime_type"}, null, null, null);
                if (query != null) {
                    Cursor cursorRoot = query;
                    try {
                        Cursor cursor = cursorRoot;
                        while (true) {
                            if (!cursor.moveToNext()) {
                                str = null;
                                break;
                            }
                            if (Intrinsics.areEqual(cursor.getString(1), str2) && Intrinsics.areEqual(cursor.getString(2), "vnd.android.document/directory")) {
                                str = cursor.getString(0);
                                break;
                            }
                        }
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(cursorRoot, null);
                    } finally {
                    }
                } else {
                    str = null;
                }
                if (str == null) {
                    Vault vault = this;
                    Uri createDocument = DocumentsContract.createDocument(ctx.getContentResolver(), DocumentsContract.buildDocumentUriUsingTree(tree, treeDocumentId), "vnd.android.document/directory", str2);
                    if (createDocument == null) {
                        return false;
                    }
                    treeDocumentId = DocumentsContract.getDocumentId(createDocument);
                } else {
                    treeDocumentId = str;
                }
            }
            Uri createDocument2 = DocumentsContract.createDocument(ctx.getContentResolver(), DocumentsContract.buildDocumentUriUsingTree(tree, treeDocumentId), "audio/mp4", (String) CollectionsKt.last(split$default));
            if (createDocument2 == null) {
                return false;
            }
            OutputStream openOutputStream = ctx.getContentResolver().openOutputStream(createDocument2, "wt");
            if (openOutputStream != null) {
                outputStream = openOutputStream;
                try {
                    OutputStream outputStream2 = outputStream;
                    outputStream2.write(bytes);
                    outputStream2.flush();
                    Unit unit2 = Unit.INSTANCE;
                    CloseableKt.closeFinally(outputStream, null);
                } finally {
                }
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public final List<Pair<String, Uri>> rootFiles(Context ctx, Uri tree) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(tree, "tree");
        ArrayList arrayList = new ArrayList();
        try {
            Cursor query = ctx.getContentResolver().query(DocumentsContract.buildChildDocumentsUriUsingTree(tree, DocumentsContract.getTreeDocumentId(tree)), new String[]{"document_id", "_display_name", "mime_type"}, null, null, null);
            if (query != null) {
                Cursor cursor = query;
                try {
                    Cursor cursor2 = cursor;
                    while (cursor2.moveToNext()) {
                        String string = cursor2.getString(1);
                        if (string != null) {
                            String string2 = cursor2.getString(2);
                            if (string2 == null) {
                                string2 = "";
                            }
                            if (!Intrinsics.areEqual(string2, "vnd.android.document/directory") && StringsKt.endsWith(string, ".md", true)) {
                                arrayList.add(TuplesKt.to(string, DocumentsContract.buildDocumentUriUsingTree(tree, cursor2.getString(0))));
                            }
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(cursor, null);
                } finally {
                }
            }
        } catch (Exception unused) {
        }
        return arrayList;
    }

    public final boolean rename(Context ctx, Uri tree, String relPath, String newName) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(tree, "tree");
        Intrinsics.checkNotNullParameter(relPath, "relPath");
        Intrinsics.checkNotNullParameter(newName, "newName");
        try {
            Uri uriFor = uriFor(ctx, tree, relPath);
            if (uriFor == null) {
                return false;
            }
            return DocumentsContract.renameDocument(ctx.getContentResolver(), uriFor, newName) != null;
        } catch (Throwable th) {
            Log.w("Injaz", "rename failed", th);
            return false;
        }
    }
}
