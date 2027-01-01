package me.skepr.quicktask;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.Typography;

/* compiled from: MarkdownAppender.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u001cB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005J\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005JB\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005J*\u0010\u0013\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005J\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u000e\u001a\u00020\u0005J\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u00152\u0006\u0010\u000e\u001a\u00020\u0005J\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00152\u0006\u0010\u000e\u001a\u00020\u0005J$\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000"}, d2 = {"Lme/skepr/quicktask/MarkdownAppender;", "", "<init>", "()V", "SEP", "", "lineRegex", "Lkotlin/text/Regex;", "dateRegex", "normalize", "line", "headingFor", FilePickerActivity.EXTRA_CATEGORY, "appendTask", "content", "task", "date", "time", "audio", "setDateOnLine", "parseTaskLines", "", "Lme/skepr/quicktask/MarkdownAppender$TaskLine;", "openTasks", "doneTasks", "toggleTask", "Lkotlin/Pair;", "", "TaskLine"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final class MarkdownAppender {
    private static final String SEP = " — ";
    public static final MarkdownAppender INSTANCE = new MarkdownAppender();
    private static final Regex lineRegex = new Regex("^[\\s\\u00a0\\u202f\\u200e\\u200f]*[-*•]\\s*\\[([ xX])\\]\\s*(.*)$");
    private static final Regex dateRegex = new Regex("^(\\d{4}-\\d{2}-\\d{2})(?:\\s+(\\d{1,2}):(\\d{2}))?$");

    private MarkdownAppender() {
    }

    /* compiled from: MarkdownAppender.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003JI\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\bHÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000e"}, d2 = {"Lme/skepr/quicktask/MarkdownAppender$TaskLine;", "", "name", "", "done", "", "date", "hour", "", "minute", "audio", "<init>", "(Ljava/lang/String;ZLjava/lang/String;IILjava/lang/String;)V", "getName", "()Ljava/lang/String;", "getDone", "()Z", "getDate", "getHour", "()I", "getMinute", "getAudio", "time", "getTime", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class TaskLine {
        private final String audio;
        private final String date;
        private final boolean done;
        private final int hour;
        private final int minute;
        private final String name;

        public static /* synthetic */ TaskLine copy$default(TaskLine taskLine, String str, boolean z, String str2, int i, int i2, String str3, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = taskLine.name;
            }
            if ((i3 & 2) != 0) {
                z = taskLine.done;
            }
            boolean z2 = z;
            if ((i3 & 4) != 0) {
                str2 = taskLine.date;
            }
            String str4 = str2;
            if ((i3 & 8) != 0) {
                i = taskLine.hour;
            }
            int i4 = i;
            if ((i3 & 16) != 0) {
                i2 = taskLine.minute;
            }
            int i5 = i2;
            if ((i3 & 32) != 0) {
                str3 = taskLine.audio;
            }
            return taskLine.copy(str, z2, str4, i4, i5, str3);
        }

        /* renamed from: component1, reason: from getter */
        public final String component1() {
            return this.name;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean component2() {
            return this.done;
        }

        /* renamed from: component3, reason: from getter */
        public final String component3() {
            return this.date;
        }

        /* renamed from: component4, reason: from getter */
        public final int component4() {
            return this.hour;
        }

        /* renamed from: component5, reason: from getter */
        public final int component5() {
            return this.minute;
        }

        /* renamed from: component6, reason: from getter */
        public final String component6() {
            return this.audio;
        }

        public final TaskLine copy(String name, boolean done, String date, int hour, int minute, String audio) {
            Intrinsics.checkNotNullParameter(name, "name");
            return new TaskLine(name, done, date, hour, minute, audio);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TaskLine)) {
                return false;
            }
            TaskLine taskLine = (TaskLine) other;
            return Intrinsics.areEqual(this.name, taskLine.name) && this.done == taskLine.done && Intrinsics.areEqual(this.date, taskLine.date) && this.hour == taskLine.hour && this.minute == taskLine.minute && Intrinsics.areEqual(this.audio, taskLine.audio);
        }

        public int hashCode() {
            int hashCode = ((this.name.hashCode() * 31) + Boolean.hashCode(this.done)) * 31;
            String str = this.date;
            int hashCode2 = (((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.hour)) * 31) + Integer.hashCode(this.minute)) * 31;
            String str2 = this.audio;
            return hashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "TaskLine(name=" + this.name + ", done=" + this.done + ", date=" + this.date + ", hour=" + this.hour + ", minute=" + this.minute + ", audio=" + this.audio + ')';
        }

        public TaskLine(String name, boolean z, String str, int i, int i2, String str2) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
            this.done = z;
            this.date = str;
            this.hour = i;
            this.minute = i2;
            this.audio = str2;
        }

        public /* synthetic */ TaskLine(String str, boolean z, String str2, int i, int i2, String str3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, z, str2, i, i2, (i3 & 32) != 0 ? null : str3);
        }

        public final String getName() {
            return this.name;
        }

        public final boolean getDone() {
            return this.done;
        }

        public final String getDate() {
            return this.date;
        }

        public final int getHour() {
            return this.hour;
        }

        public final int getMinute() {
            return this.minute;
        }

        public final String getAudio() {
            return this.audio;
        }

        public final String getTime() {
            if (this.hour < 0) {
                return null;
            }
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format(Locale.US, "%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(this.hour), Integer.valueOf(this.minute)}, 2));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            return format;
        }
    }

    public final String normalize(String line) {
        Intrinsics.checkNotNullParameter(line, "line");
        return StringsKt.trimStart(StringsKt.replace(StringsKt.replace(line, Typography.nbsp, ' ', false), (char) 8239, ' ', false), (char) 8206, (char) 8207);
    }

    public final String headingFor(String category) {
        Intrinsics.checkNotNullParameter(category, "category");
        return "## " + StringsKt.trim((CharSequence) category).toString();
    }

    public final String appendTask(String content, String category, String task, String date, String time, String audio) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(task, "task");
        String replace = new Regex("\\s*\\n\\s*").replace(StringsKt.trim((CharSequence) task).toString(), " ");
        if ((replace.length() == 0) && audio == null) {
            return content;
        }
        String str = "- [ ] " + replace;
        String str2 = date;
        if (!(str2 == null || StringsKt.isBlank(str2))) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(SEP);
            sb.append(date);
            String str3 = time;
            sb.append(str3 == null || StringsKt.isBlank(str3) ? "" : " " + time);
            str = sb.toString();
        }
        String str4 = audio;
        if (!(str4 == null || StringsKt.isBlank(str4))) {
            str = str + " ![[" + audio + "]]";
        }
        String headingFor = headingFor(category);
        String replace$default = StringsKt.replace(StringsKt.replace(content, "\r\n", "\n", false), "\r", "\n", false);
        ArrayList arrayList2 = replace$default.length() == 0 ? new ArrayList() : new ArrayList(StringsKt.split((CharSequence) replace$default, new String[]{"\n"}, false, 0));
        ArrayList arrayList3 = arrayList2;
        Iterator it = arrayList3.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            String str5 = (String) it.next();
            Intrinsics.checkNotNull(str5);
            if (Intrinsics.areEqual(StringsKt.trim((CharSequence) str5).toString(), headingFor)) {
                break;
            }
            i++;
        }
        if (i < 0) {
            while (true) {
                arrayList = arrayList2;
                if (!(!arrayList.isEmpty())) {
                    break;
                }
                Object last = CollectionsKt.last((List<? extends Object>) arrayList3);
                Intrinsics.checkNotNullExpressionValue(last, "last(...)");
                if (!StringsKt.isBlank((CharSequence) last)) {
                    break;
                }
                arrayList2.remove(arrayList2.size() - 1);
            }
            if (!arrayList.isEmpty()) {
                arrayList2.add("");
            }
            arrayList2.add(headingFor);
            arrayList2.add(str);
            return CollectionsKt.joinToString(arrayList2, "\n", null, null, 0, null, null) + '\n';
        }
        int size = arrayList2.size();
        int i2 = i + 1;
        int size2 = arrayList2.size();
        for (int i3 = i2; i3 < size2; i3++) {
            Object obj = arrayList2.get(i3);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            String obj2 = StringsKt.trimStart((CharSequence) obj).toString();
            if (StringsKt.startsWith(obj2, "# ", false) || StringsKt.startsWith(obj2, "## ", false) || StringsKt.startsWith(obj2, "### ", false)) {
                size = i3;
                break;
            }
        }
        while (size > i2) {
            Object obj3 = arrayList2.get(size - 1);
            Intrinsics.checkNotNullExpressionValue(obj3, "get(...)");
            if (!StringsKt.isBlank((CharSequence) obj3)) {
                break;
            }
            size--;
        }
        arrayList2.add(size, str);
        return CollectionsKt.joinToString(arrayList2, "\n", null, null, 0, null, null);
    }

    public final String setDateOnLine(String content, String task, String date, String time) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(date, "date");
        String obj = StringsKt.trim((CharSequence) task).toString();
        List mutableList = CollectionsKt.toMutableList((Collection) StringsKt.split((CharSequence) StringsKt.replace(content, "\r\n", "\n", false), new String[]{"\n"}, false, 0));
        int size = mutableList.size();
        for (int i = 0; i < size; i++) {
            MatchResult find$default = lineRegex.find(normalize((String) mutableList.get(i)), 0);
            if (find$default != null && Intrinsics.areEqual(StringsKt.trim((CharSequence) find$default.getGroupValues().get(2)).toString(), obj)) {
                String str = (String) mutableList.get(i);
                int length = str.length();
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    }
                    char charAt = str.charAt(i2);
                    if (!(charAt == ' ' || charAt == '\t')) {
                        str = str.substring(0, i2);
                        Intrinsics.checkNotNullExpressionValue(str, "substring(...)");
                        break;
                    }
                    i2++;
                }
                String str2 = StringsKt.equals(find$default.getGroupValues().get(1), "x", true) ? "- [x] " : "- [ ] ";
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append(str2);
                sb.append(obj);
                sb.append(SEP);
                sb.append(date);
                String str3 = time;
                sb.append(str3 == null || StringsKt.isBlank(str3) ? "" : " " + time);
                mutableList.set(i, sb.toString());
                return CollectionsKt.joinToString(mutableList, "\n", null, null, 0, null, null);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x016c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0033 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<TaskLine> parseTaskLines(String content) {
        int lastIndexOf$default;
        String str;
        int i;
        int i2;
        List<String> groupValues;
        Intrinsics.checkNotNullParameter(content, "content");
        ArrayList arrayList = new ArrayList();
        Regex regex = new Regex("!?\\[\\[([^\\]]+)\\]\\]");
        Iterator it = StringsKt.split((CharSequence) StringsKt.replace(content, "\r\n", "\n", false), new String[]{"\n"}, false, 0).iterator();
        while (it.hasNext()) {
            String str2 = null;
            MatchResult find$default = lineRegex.find(normalize((String) it.next()), 0);
            if (find$default != null) {
                boolean equals = StringsKt.equals(find$default.getGroupValues().get(1), "x", true);
                String obj = StringsKt.trim((CharSequence) find$default.getGroupValues().get(2)).toString();
                if (!(obj.length() == 0)) {
                    MatchResult find$default2 = regex.find(obj, 0);
                    String str3 = (find$default2 == null || (groupValues = find$default2.getGroupValues()) == null) ? null : groupValues.get(1);
                    String obj2 = StringsKt.trim((CharSequence) regex.replace(obj, "")).toString();
                    String str4 = obj2;
                    int i3 = -1;
                    if (StringsKt.contains((CharSequence) str4, (CharSequence) SEP, false)) {
                        lastIndexOf$default = StringsKt.lastIndexOf((CharSequence) str4, SEP, 0, false);
                    } else {
                        lastIndexOf$default = StringsKt.contains((CharSequence) str4, (CharSequence) " -- ", false) ? StringsKt.lastIndexOf((CharSequence) str4, " -- ", 0, false) : -1;
                    }
                    if (lastIndexOf$default > 0) {
                        String substring = obj2.substring(lastIndexOf$default + 3);
                        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                        MatchResult find$default3 = dateRegex.find(StringsKt.trim((CharSequence) substring).toString(), 0);
                        if (find$default3 != null) {
                            str2 = find$default3.getGroupValues().get(1);
                            if (find$default3.getGroupValues().get(2).length() > 0) {
                                i3 = Integer.parseInt(find$default3.getGroupValues().get(2));
                                i2 = Integer.parseInt(find$default3.getGroupValues().get(3));
                            } else {
                                i2 = 0;
                            }
                            String substring2 = obj2.substring(0, lastIndexOf$default);
                            Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
                            str = StringsKt.trim((CharSequence) substring2).toString();
                            i = i2;
                            String str5 = str2;
                            int i4 = i3;
                            if (str.length() == 0) {
                                arrayList.add(new TaskLine(str, equals, str5, i4, i, str3));
                            }
                        }
                    }
                    str = obj2;
                    i = 0;
                    String str52 = str2;
                    int i42 = i3;
                    if (str.length() == 0) {
                    }
                }
            }
        }
        return arrayList;
    }

    public final List<String> openTasks(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        List<TaskLine> parseTaskLines = parseTaskLines(content);
        ArrayList arrayList = new ArrayList();
        for (Object obj : parseTaskLines) {
            if (!((TaskLine) obj).getDone()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((TaskLine) it.next()).getName());
        }
        return arrayList3;
    }

    public final List<String> doneTasks(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        List<TaskLine> parseTaskLines = parseTaskLines(content);
        ArrayList arrayList = new ArrayList();
        for (Object obj : parseTaskLines) {
            if (((TaskLine) obj).getDone()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((TaskLine) it.next()).getName());
        }
        return arrayList3;
    }

    public final Pair<String, Boolean> toggleTask(String content, String task) {
        int lastIndexOf$default;
        String str;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(task, "task");
        String obj = StringsKt.trim((CharSequence) task).toString();
        if (obj.length() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList(StringsKt.split((CharSequence) StringsKt.replace(content, "\r\n", "\n", false), new String[]{"\n"}, false, 0));
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Regex regex = lineRegex;
            Object obj2 = arrayList.get(i);
            Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
            MatchResult find$default = regex.find(normalize((String) obj2), 0);
            if (find$default != null) {
                String str2 = "";
                String obj3 = StringsKt.trim((CharSequence) new Regex("!?\\[\\[[^\\]]+\\]\\]").replace(StringsKt.trim((CharSequence) find$default.getGroupValues().get(2)).toString(), "")).toString();
                String str3 = obj3;
                if (StringsKt.contains((CharSequence) str3, (CharSequence) SEP, false)) {
                    lastIndexOf$default = StringsKt.lastIndexOf((CharSequence) str3, SEP, 0, false);
                } else {
                    lastIndexOf$default = StringsKt.contains((CharSequence) str3, (CharSequence) " -- ", false) ? StringsKt.lastIndexOf((CharSequence) str3, " -- ", 0, false) : -1;
                }
                if (lastIndexOf$default > 0) {
                    String substring = obj3.substring(0, lastIndexOf$default);
                    Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                    str = StringsKt.trim((CharSequence) substring).toString();
                } else {
                    str = obj3;
                }
                if (Intrinsics.areEqual(str, obj)) {
                    Object obj4 = arrayList.get(i);
                    Intrinsics.checkNotNullExpressionValue(obj4, "get(...)");
                    String str4 = (String) obj4;
                    int length = str4.length();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            break;
                        }
                        char charAt = str4.charAt(i2);
                        if (!(charAt == ' ' || charAt == '\t')) {
                            str4 = str4.substring(0, i2);
                            Intrinsics.checkNotNullExpressionValue(str4, "substring(...)");
                            break;
                        }
                        i2++;
                    }
                    boolean equals = StringsKt.equals(find$default.getGroupValues().get(1), "x", true);
                    if (lastIndexOf$default > 0) {
                        str2 = obj3.substring(lastIndexOf$default);
                        Intrinsics.checkNotNullExpressionValue(str2, "substring(...)");
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append(str4);
                    sb.append(equals ? "- [ ] " : "- [x] ");
                    sb.append(str);
                    sb.append(str2);
                    arrayList.set(i, sb.toString());
                    return TuplesKt.to(CollectionsKt.joinToString(arrayList, "\n", null, null, 0, null, null), Boolean.valueOf(!equals));
                }
            }
        }
        return null;
    }
}
