package me.skepr.quicktask;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: NotesIndex.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u001fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J \u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0016J\u0006\u0010\u000e\u001a\u00020\u0007J\u0014\u0010\u000f\u001a\u00020\u00072\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011J\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0014\u001a\u00020\u0015J\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0017\u001a\u00020\fJ\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011J\u0006\u0010\u0019\u001a\u00020\fJ\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0015J\u001e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u001e\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\f"}, d2 = {"Lme/skepr/quicktask/NotesIndex;", "Landroid/database/sqlite/SQLiteOpenHelper;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "onCreate", "", "db", "Landroid/database/sqlite/SQLiteDatabase;", "onUpgrade", "old", "", "new", "clear", "putAll", "list", "", "Lme/skepr/quicktask/NotesIndex$Node;", "children", "parent", "", "allFiles", "limit", "allDirs", "count", "mtime", "", FilePickerActivity.EXTRA_PATH, "search", "query", "Node"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final class NotesIndex extends SQLiteOpenHelper {
    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase db, int old, int r3) {
        Intrinsics.checkNotNullParameter(db, "db");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotesIndex(Context context) {
        super(InjazApp.INSTANCE.ctx(context), "injaz_notes.db", (SQLiteDatabase.CursorFactory) null, 1);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase db) {
        Intrinsics.checkNotNullParameter(db, "db");
        db.execSQL("CREATE TABLE IF NOT EXISTS nodes (path TEXT PRIMARY KEY, name TEXT, dir INTEGER, mtime INTEGER, size INTEGER)");
        db.execSQL("CREATE INDEX IF NOT EXISTS idx_nodes_dir ON nodes(dir)");
    }

    /* compiled from: NotesIndex.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\b\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012"}, d2 = {"Lme/skepr/quicktask/NotesIndex$Node;", "", FilePickerActivity.EXTRA_PATH, "", "name", "dir", "", "mtime", "", "size", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZJJ)V", "getPath", "()Ljava/lang/String;", "getName", "getDir", "()Z", "getMtime", "()J", "getSize", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Node {
        private final boolean dir;
        private final long mtime;
        private final String name;
        private final String path;
        private final long size;

        public static /* synthetic */ Node copy$default(Node node, String str, String str2, boolean z, long j, long j2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = node.path;
            }
            if ((i & 2) != 0) {
                str2 = node.name;
            }
            String str3 = str2;
            if ((i & 4) != 0) {
                z = node.dir;
            }
            boolean z2 = z;
            if ((i & 8) != 0) {
                j = node.mtime;
            }
            long j3 = j;
            if ((i & 16) != 0) {
                j2 = node.size;
            }
            return node.copy(str, str3, z2, j3, j2);
        }

        /* renamed from: component1, reason: from getter */
        public final String component1() {
            return this.path;
        }

        /* renamed from: component2, reason: from getter */
        public final String component2() {
            return this.name;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean component3() {
            return this.dir;
        }

        /* renamed from: component4, reason: from getter */
        public final long component4() {
            return this.mtime;
        }

        /* renamed from: component5, reason: from getter */
        public final long component5() {
            return this.size;
        }

        public final Node copy(String path, String name, boolean dir, long mtime, long size) {
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(name, "name");
            return new Node(path, name, dir, mtime, size);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Node)) {
                return false;
            }
            Node node = (Node) other;
            return Intrinsics.areEqual(this.path, node.path) && Intrinsics.areEqual(this.name, node.name) && this.dir == node.dir && this.mtime == node.mtime && this.size == node.size;
        }

        public int hashCode() {
            return (((((((this.path.hashCode() * 31) + this.name.hashCode()) * 31) + Boolean.hashCode(this.dir)) * 31) + Long.hashCode(this.mtime)) * 31) + Long.hashCode(this.size);
        }

        public String toString() {
            return "Node(path=" + this.path + ", name=" + this.name + ", dir=" + this.dir + ", mtime=" + this.mtime + ", size=" + this.size + ')';
        }

        public Node(String path, String name, boolean z, long j, long j2) {
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(name, "name");
            this.path = path;
            this.name = name;
            this.dir = z;
            this.mtime = j;
            this.size = j2;
        }

        public final boolean getDir() {
            return this.dir;
        }

        public final long getMtime() {
            return this.mtime;
        }

        public final String getName() {
            return this.name;
        }

        public final String getPath() {
            return this.path;
        }

        public final long getSize() {
            return this.size;
        }
    }

    public final void clear() {
        try {
            getWritableDatabase().execSQL("DELETE FROM nodes");
        } catch (Throwable unused) {
        }
    }

    public final void putAll(List<Node> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        SQLiteDatabase writableDatabase = getWritableDatabase();
        writableDatabase.beginTransaction();
        try {
            for (Node node : list) {
                Object[] objArr = new Object[5];
                int i = 0;
                objArr[0] = node.getPath();
                objArr[1] = node.getName();
                if (node.getDir()) {
                    i = 1;
                }
                objArr[2] = Integer.valueOf(i);
                objArr[3] = Long.valueOf(node.getMtime());
                objArr[4] = Long.valueOf(node.getSize());
                writableDatabase.execSQL("INSERT OR REPLACE INTO nodes (path,name,dir,mtime,size) VALUES (?,?,?,?,?)", objArr);
            }
            writableDatabase.setTransactionSuccessful();
        } finally {
            writableDatabase.endTransaction();
        }
    }

    public final List<Node> children(String parent) {
        String str;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (parent.length() == 0) {
            str = "";
        } else {
            str = parent + '/';
        }
        ArrayList arrayList = new ArrayList();
        try {
            Cursor rawQuery = getReadableDatabase().rawQuery("SELECT path,name,dir,mtime,size FROM nodes WHERE path LIKE ? ORDER BY dir DESC, name COLLATE NOCASE", new String[]{str + '%'});
            try {
                Cursor cursor = rawQuery;
                while (cursor.moveToNext()) {
                    String string = cursor.getString(0);
                    Intrinsics.checkNotNull(string);
                    if (!StringsKt.contains((CharSequence) StringsKt.removePrefix(string, (CharSequence) str), (CharSequence) "/", false)) {
                        String string2 = cursor.getString(1);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        arrayList.add(new Node(string, string2, cursor.getInt(2) == 1, cursor.getLong(3), cursor.getLong(4)));
                    }
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(rawQuery, null);
            } finally {
            }
        } catch (Throwable unused) {
        }
        return arrayList;
    }

    public final List<Node> allFiles(int limit) {
        ArrayList arrayList = new ArrayList();
        try {
            Cursor rawQuery = getReadableDatabase().rawQuery("SELECT path,name,dir,mtime,size FROM nodes WHERE dir=0 ORDER BY mtime DESC LIMIT ?", new String[]{String.valueOf(limit)});
            try {
                Cursor cursor = rawQuery;
                while (cursor.moveToNext()) {
                    String string = cursor.getString(0);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String string2 = cursor.getString(1);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    arrayList.add(new Node(string, string2, false, cursor.getLong(3), cursor.getLong(4)));
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(rawQuery, null);
            } finally {
            }
        } catch (Throwable unused) {
        }
        return arrayList;
    }

    public final List<Node> allDirs() {
        ArrayList arrayList = new ArrayList();
        try {
            Cursor rawQuery = getReadableDatabase().rawQuery("SELECT path,name,dir,mtime,size FROM nodes WHERE dir=1 ORDER BY name COLLATE NOCASE", null);
            try {
                Cursor cursor = rawQuery;
                while (cursor.moveToNext()) {
                    String string = cursor.getString(0);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String string2 = cursor.getString(1);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    arrayList.add(new Node(string, string2, true, cursor.getLong(3), cursor.getLong(4)));
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(rawQuery, null);
            } finally {
            }
        } catch (Throwable unused) {
        }
        return arrayList;
    }

    public final int count() {
        try {
            Cursor rawQuery = getReadableDatabase().rawQuery("SELECT COUNT(*) FROM nodes WHERE dir=0", null);
            try {
                Cursor cursor = rawQuery;
                int i = cursor.moveToFirst() ? cursor.getInt(0) : 0;
                CloseableKt.closeFinally(rawQuery, null);
                return i;
            } finally {
            }
        } catch (Throwable unused) {
            return 0;
        }
    }

    public final long mtime(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        try {
            Cursor rawQuery = getReadableDatabase().rawQuery("SELECT mtime FROM nodes WHERE path=?", new String[]{path});
            try {
                Cursor cursor = rawQuery;
                long j = cursor.moveToFirst() ? cursor.getLong(0) : -1L;
                CloseableKt.closeFinally(rawQuery, null);
                return j;
            } finally {
            }
        } catch (Throwable unused) {
            return -1L;
        }
    }

    public static /* synthetic */ List search$default(NotesIndex notesIndex, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 50;
        }
        return notesIndex.search(str, i);
    }

    public final List<Node> search(String query, int limit) {
        Intrinsics.checkNotNullParameter(query, "query");
        ArrayList arrayList = new ArrayList();
        try {
            Cursor rawQuery = getReadableDatabase().rawQuery("SELECT path,name,dir,mtime,size FROM nodes WHERE dir=0 AND name LIKE ? ORDER BY mtime DESC LIMIT ?", new String[]{"%" + query + '%', String.valueOf(limit)});
            try {
                Cursor cursor = rawQuery;
                while (cursor.moveToNext()) {
                    String string = cursor.getString(0);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String string2 = cursor.getString(1);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    arrayList.add(new Node(string, string2, false, cursor.getLong(3), cursor.getLong(4)));
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(rawQuery, null);
            } finally {
            }
        } catch (Throwable unused) {
        }
        return arrayList;
    }
}
