package me.skepr.quicktask;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* compiled from: Links.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\u000bJ\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\u000bJ\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\n2\u0006\u0010\f\u001a\u00020\u000bJ \u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u00110\n2\u0006\u0010\f\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000"}, d2 = {"Lme/skepr/quicktask/Links;", "", "<init>", "()V", "WIKI", "Lkotlin/text/Regex;", "TAG", "HEADING", "FOOTNOTE_DEF", "wikilinks", "", "", "text", "tags", "headings", "Lme/skepr/quicktask/Links$Heading;", "footnotes", "Lkotlin/Pair;", "Heading"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final class Links {
    public static final Links INSTANCE = new Links();
    private static final Regex WIKI = new Regex("!?\\[\\[([^\\]|#^]+)(?:#[^\\]|]*)?(?:\\|[^\\]]*)?\\]\\]");
    private static final Regex TAG = new Regex("(^|\\s)#([\\p{L}\\p{N}_/-]{2,})");
    private static final Regex HEADING = new Regex("^(#{1,6})\\s+(.+)$");
    private static final Regex FOOTNOTE_DEF = new Regex("^\\[\\^([^\\]]+)\\]:\\s*(.+)$");

    private Links() {
    }

    /* compiled from: Links.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n"}, d2 = {"Lme/skepr/quicktask/Links$Heading;", "", "level", "", "text", "", "line", "<init>", "(ILjava/lang/String;I)V", "getLevel", "()I", "getText", "()Ljava/lang/String;", "getLine", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Heading {
        private final int level;
        private final int line;
        private final String text;

        public static /* synthetic */ Heading copy$default(Heading heading, int i, String str, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = heading.level;
            }
            if ((i3 & 2) != 0) {
                str = heading.text;
            }
            if ((i3 & 4) != 0) {
                i2 = heading.line;
            }
            return heading.copy(i, str, i2);
        }

        /* renamed from: component1, reason: from getter */
        public final int component1() {
            return this.level;
        }

        /* renamed from: component2, reason: from getter */
        public final String component2() {
            return this.text;
        }

        /* renamed from: component3, reason: from getter */
        public final int component3() {
            return this.line;
        }

        public final Heading copy(int level, String text, int line) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new Heading(level, text, line);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Heading)) {
                return false;
            }
            Heading heading = (Heading) other;
            return this.level == heading.level && Intrinsics.areEqual(this.text, heading.text) && this.line == heading.line;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.level) * 31) + this.text.hashCode()) * 31) + Integer.hashCode(this.line);
        }

        public String toString() {
            return "Heading(level=" + this.level + ", text=" + this.text + ", line=" + this.line + ')';
        }

        public Heading(int i, String text, int i2) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.level = i;
            this.text = text;
            this.line = i2;
        }

        public final int getLevel() {
            return this.level;
        }

        public final int getLine() {
            return this.line;
        }

        public final String getText() {
            return this.text;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String wikilinks$lambda$0(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.trim((CharSequence) it.getGroupValues().get(1)).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean wikilinks$lambda$1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.length() > 0;
    }

    public final List<String> wikilinks(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return SequencesKt.toList(SequencesKt.distinct(SequencesKt.filter(SequencesKt.map(WIKI.findAll(text, 0), new Function1() { // from class: me.skepr.quicktask.Links$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                String wikilinks$lambda$0;
                wikilinks$lambda$0 = Links.wikilinks$lambda$0((MatchResult) obj);
                return wikilinks$lambda$0;
            }
        }), new Function1() { // from class: me.skepr.quicktask.Links$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean wikilinks$lambda$1;
                wikilinks$lambda$1 = Links.wikilinks$lambda$1((String) obj);
                return Boolean.valueOf(wikilinks$lambda$1);
            }
        })));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String tags$lambda$2(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getGroupValues().get(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean tags$lambda$4(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String str = it;
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= str.length()) {
                z = true;
                break;
            }
            if (!Character.isDigit(str.charAt(i))) {
                break;
            }
            i++;
        }
        return !z;
    }

    public final List<String> tags(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return SequencesKt.toList(SequencesKt.distinct(SequencesKt.filter(SequencesKt.map(TAG.findAll(text, 0), new Function1() { // from class: me.skepr.quicktask.Links$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                String tags$lambda$2;
                tags$lambda$2 = Links.tags$lambda$2((MatchResult) obj);
                return tags$lambda$2;
            }
        }), new Function1() { // from class: me.skepr.quicktask.Links$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean tags$lambda$4;
                tags$lambda$4 = Links.tags$lambda$4((String) obj);
                return Boolean.valueOf(tags$lambda$4);
            }
        })));
    }

    public final List<Heading> headings(String text) {
        MatchResult find$default;
        Intrinsics.checkNotNullParameter(text, "text");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        boolean z = false;
        for (Object obj : StringsKt.split((CharSequence) text, new String[]{"\n"}, false, 0)) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String str = (String) obj;
            if (StringsKt.startsWith(StringsKt.trimStart((CharSequence) str).toString(), "```", false)) {
                z = !z;
            } else if (!z && (find$default = HEADING.find(str, 0)) != null) {
                arrayList.add(new Heading(find$default.getGroupValues().get(1).length(), StringsKt.trim((CharSequence) find$default.getGroupValues().get(2)).toString(), i));
            }
            i = i2;
        }
        return arrayList;
    }

    public final List<Pair<String, String>> footnotes(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        List split$default = StringsKt.split((CharSequence) text, new String[]{"\n"}, false, 0);
        ArrayList arrayList = new ArrayList();
        Iterator it = split$default.iterator();
        while (it.hasNext()) {
            MatchResult find$default = FOOTNOTE_DEF.find((String) it.next(), 0);
            Pair pair = find$default != null ? TuplesKt.to(find$default.getGroupValues().get(1), find$default.getGroupValues().get(2)) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return arrayList;
    }
}
