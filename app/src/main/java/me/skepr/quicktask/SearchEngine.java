package me.skepr.quicktask;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import me.skepr.quicktask.NotesIndex;

/* compiled from: SearchEngine.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0014B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J@\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000f2\u0018\u0010\u0010\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\u0004\u0012\u00020\b0\u0011"}, d2 = {"Lme/skepr/quicktask/SearchEngine;", "", "<init>", "()V", "normalize", "", "s", "search", "", "ctx", "Landroid/content/Context;", "index", "Lme/skepr/quicktask/NotesIndex;", "query", "limit", "", "onDone", "Lkotlin/Function1;", "", "Lme/skepr/quicktask/SearchEngine$Hit;", "Hit"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final class SearchEngine {
    public static final SearchEngine INSTANCE = new SearchEngine();

    private SearchEngine() {
    }

    /* compiled from: SearchEngine.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r"}, d2 = {"Lme/skepr/quicktask/SearchEngine$Hit;", "", FilePickerActivity.EXTRA_PATH, "", "line", "lineNo", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "getPath", "()Ljava/lang/String;", "getLine", "getLineNo", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Hit {
        private final String line;
        private final int lineNo;
        private final String path;

        public static /* synthetic */ Hit copy$default(Hit hit, String str, String str2, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = hit.path;
            }
            if ((i2 & 2) != 0) {
                str2 = hit.line;
            }
            if ((i2 & 4) != 0) {
                i = hit.lineNo;
            }
            return hit.copy(str, str2, i);
        }

        /* renamed from: component1, reason: from getter */
        public final String component1() {
            return this.path;
        }

        /* renamed from: component2, reason: from getter */
        public final String component2() {
            return this.line;
        }

        /* renamed from: component3, reason: from getter */
        public final int component3() {
            return this.lineNo;
        }

        public final Hit copy(String path, String line, int lineNo) {
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(line, "line");
            return new Hit(path, line, lineNo);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Hit)) {
                return false;
            }
            Hit hit = (Hit) other;
            return Intrinsics.areEqual(this.path, hit.path) && Intrinsics.areEqual(this.line, hit.line) && this.lineNo == hit.lineNo;
        }

        public int hashCode() {
            return (((this.path.hashCode() * 31) + this.line.hashCode()) * 31) + Integer.hashCode(this.lineNo);
        }

        public String toString() {
            return "Hit(path=" + this.path + ", line=" + this.line + ", lineNo=" + this.lineNo + ')';
        }

        public Hit(String path, String line, int i) {
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(line, "line");
            this.path = path;
            this.line = line;
            this.lineNo = i;
        }

        public final String getLine() {
            return this.line;
        }

        public final int getLineNo() {
            return this.lineNo;
        }

        public final String getPath() {
            return this.path;
        }
    }

    public final String normalize(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        StringBuilder sb = new StringBuilder();
        int length = s.length();
        for (int i = 0; i < length; i++) {
            char charAt = s.charAt(i);
            if ((1611 <= charAt && charAt < 1632) || charAt == 1648 || charAt == 1600) {
                Unit unit = Unit.INSTANCE;
            } else if (charAt == 1571 || charAt == 1573 || charAt == 1570 || charAt == 1649) {
                sb.append((char) 1575);
            } else if (charAt == 1577) {
                sb.append((char) 1607);
            } else if (charAt == 1609) {
                sb.append((char) 1610);
            } else if (charAt == 1572) {
                sb.append((char) 1608);
            } else if (charAt == 1574) {
                sb.append((char) 1610);
            } else {
                sb.append(Character.toLowerCase(charAt));
            }
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    public final void search(final Context ctx, final NotesIndex index, String query, final int limit, final Function1<? super List<Hit>, Unit> onDone) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(index, "index");
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(onDone, "onDone");
        final String normalize = normalize(StringsKt.trim((CharSequence) query).toString());
        final Handler handler = new Handler(Looper.getMainLooper());
        if (normalize.length() < 2) {
            handler.post(new Runnable() { // from class: me.skepr.quicktask.SearchEngine$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    SearchEngine.search$lambda$0(onDone);
                }
            });
        } else {
            new Thread(new Runnable() { // from class: me.skepr.quicktask.SearchEngine$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    SearchEngine.search$lambda$2(ctx, index, limit, normalize, handler, onDone);
                }
            }).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void search$lambda$0(Function1 function1) {
        function1.invoke(CollectionsKt.emptyList());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void search$lambda$2(Context context, NotesIndex notesIndex, int i, String str, Handler handler, final Function1 function1) {
        String read;
        final ArrayList arrayList = new ArrayList();
        try {
            Uri tree = Vault.INSTANCE.tree(context);
            if (tree != null) {
                for (NotesIndex.Node node : notesIndex.allFiles(600)) {
                    if (arrayList.size() >= i) {
                        break;
                    }
                    if (node.getSize() <= 600000 && (read = Vault.INSTANCE.read(context, tree, node.getPath())) != null) {
                        Iterator it = StringsKt.split((CharSequence) read, new String[]{"\n"}, false, 0).iterator();
                        int i2 = 0;
                        while (true) {
                            if (it.hasNext()) {
                                String str2 = (String) it.next();
                                i2++;
                                if (StringsKt.contains((CharSequence) INSTANCE.normalize(str2), (CharSequence) str, false)) {
                                    arrayList.add(new Hit(node.getPath(), StringsKt.take(StringsKt.trim((CharSequence) str2).toString(), 160), i2));
                                    break;
                                }
                            }
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        handler.post(new Runnable() { // from class: me.skepr.quicktask.SearchEngine$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                function1.invoke(arrayList);
            }
        });
    }
}
