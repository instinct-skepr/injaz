package me.skepr.quicktask;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: Frontmatter.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\"\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\n0\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007"}, d2 = {"Lme/skepr/quicktask/Frontmatter;", "", "<init>", "()V", "split", "Lme/skepr/quicktask/Frontmatter$Split;", "text", "", "props", "", "Lkotlin/Pair;", "yaml", "Split"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final class Frontmatter {
    public static final Frontmatter INSTANCE = new Frontmatter();

    private Frontmatter() {
    }

    /* compiled from: Frontmatter.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t"}, d2 = {"Lme/skepr/quicktask/Frontmatter$Split;", "", "yaml", "", "body", "rawPrefix", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getYaml", "()Ljava/lang/String;", "getBody", "getRawPrefix", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Split {
        private final String body;
        private final String rawPrefix;
        private final String yaml;

        public static /* synthetic */ Split copy$default(Split split, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = split.yaml;
            }
            if ((i & 2) != 0) {
                str2 = split.body;
            }
            if ((i & 4) != 0) {
                str3 = split.rawPrefix;
            }
            return split.copy(str, str2, str3);
        }

        /* renamed from: component1, reason: from getter */
        public final String component1() {
            return this.yaml;
        }

        /* renamed from: component2, reason: from getter */
        public final String component2() {
            return this.body;
        }

        /* renamed from: component3, reason: from getter */
        public final String component3() {
            return this.rawPrefix;
        }

        public final Split copy(String yaml, String body, String rawPrefix) {
            Intrinsics.checkNotNullParameter(body, "body");
            Intrinsics.checkNotNullParameter(rawPrefix, "rawPrefix");
            return new Split(yaml, body, rawPrefix);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Split)) {
                return false;
            }
            Split split = (Split) other;
            return Intrinsics.areEqual(this.yaml, split.yaml) && Intrinsics.areEqual(this.body, split.body) && Intrinsics.areEqual(this.rawPrefix, split.rawPrefix);
        }

        public int hashCode() {
            String str = this.yaml;
            return ((((str == null ? 0 : str.hashCode()) * 31) + this.body.hashCode()) * 31) + this.rawPrefix.hashCode();
        }

        public String toString() {
            return "Split(yaml=" + this.yaml + ", body=" + this.body + ", rawPrefix=" + this.rawPrefix + ')';
        }

        public Split(String str, String body, String rawPrefix) {
            Intrinsics.checkNotNullParameter(body, "body");
            Intrinsics.checkNotNullParameter(rawPrefix, "rawPrefix");
            this.yaml = str;
            this.body = body;
            this.rawPrefix = rawPrefix;
        }

        public final String getBody() {
            return this.body;
        }

        public final String getRawPrefix() {
            return this.rawPrefix;
        }

        public final String getYaml() {
            return this.yaml;
        }
    }

    public final Split split(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        String replace$default = StringsKt.replace(text, "\r\n", "\n", false);
        String str = "";
        if (!StringsKt.startsWith(replace$default, "---", false)) {
            return new Split(null, text, "");
        }
        String str2 = replace$default;
        int indexOf$default = StringsKt.indexOf((CharSequence) str2, "\n---", 3, false);
        if (indexOf$default < 0) {
            return new Split(null, text, "");
        }
        int indexOf$default2 = StringsKt.indexOf((CharSequence) str2, '\n', indexOf$default + 1, false);
        String substring = replace$default.substring(3, indexOf$default);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        String trim = StringsKt.trim(substring, '\n');
        if (indexOf$default2 >= 0) {
            str = replace$default.substring(indexOf$default2 + 1);
            Intrinsics.checkNotNullExpressionValue(str, "substring(...)");
        }
        String substring2 = replace$default.substring(0, indexOf$default2 < 0 ? replace$default.length() : indexOf$default2 + 1);
        Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
        return new Split(trim, str, substring2);
    }

    public final List<Pair<String, String>> props(String yaml) {
        int i;
        if (yaml == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        String str = null;
        for (String str2 : StringsKt.split((CharSequence) yaml, new String[]{"\n"}, false, 0)) {
            String str3 = str2;
            if (!StringsKt.isBlank(str3)) {
                if (StringsKt.startsWith(StringsKt.trimStart((CharSequence) str3).toString(), "- ", false) && str != null) {
                    ArrayList arrayList2 = arrayList;
                    ListIterator listIterator = arrayList2.listIterator(arrayList2.size());
                    while (true) {
                        if (!listIterator.hasPrevious()) {
                            i = -1;
                            break;
                        }
                        if (Intrinsics.areEqual(((Pair) listIterator.previous()).getFirst(), str)) {
                            i = listIterator.nextIndex();
                            break;
                        }
                    }
                    if (i >= 0) {
                        arrayList.set(i, TuplesKt.to(((Pair) arrayList.get(i)).getFirst(), ((String) ((Pair) arrayList.get(i)).getSecond()) + "، " + StringsKt.trim((CharSequence) StringsKt.removePrefix(StringsKt.trimStart((CharSequence) str3).toString(), (CharSequence) "- ")).toString()));
                    }
                } else {
                    int indexOf$default = StringsKt.indexOf((CharSequence) str3, ':', 0, false);
                    if (indexOf$default > 0) {
                        String substring = str2.substring(0, indexOf$default);
                        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                        str = StringsKt.trim((CharSequence) substring).toString();
                        String substring2 = str2.substring(indexOf$default + 1);
                        Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
                        arrayList.add(TuplesKt.to(str, StringsKt.trim((CharSequence) substring2).toString()));
                    }
                }
            }
        }
        return arrayList;
    }
}
