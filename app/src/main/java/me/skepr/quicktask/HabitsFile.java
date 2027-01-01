package me.skepr.quicktask;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* compiled from: SettingsFile.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000bJ\u001c\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000"}, d2 = {"Lme/skepr/quicktask/HabitsFile;", "", "<init>", "()V", "boxRegex", "Lkotlin/text/Regex;", "dateRegex", "parse", "", "Lme/skepr/quicktask/Habit;", "text", "", "render", "existing", BottomBar.HABITS}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final class HabitsFile {
    public static final HabitsFile INSTANCE = new HabitsFile();
    private static final Regex boxRegex = new Regex("^-\\s*\\[([ xX])\\]\\s*(.*)$");
    private static final Regex dateRegex = new Regex("\\d{4}-\\d{2}-\\d{2}");

    private HabitsFile() {
    }

    public final List<Habit> parse(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        ArrayList arrayList = new ArrayList();
        Iterator it = StringsKt.split((CharSequence) StringsKt.replace(text, "\r\n", "\n", false), new String[]{"\n"}, false, 0).iterator();
        while (it.hasNext()) {
            MatchResult find$default = boxRegex.find(StringsKt.trim((CharSequence) it.next()).toString(), 0);
            if (find$default != null) {
                String str = find$default.getGroupValues().get(2);
                String str2 = str;
                String str3 = "—";
                if (!StringsKt.contains((CharSequence) str2, (CharSequence) "—", false)) {
                    str3 = "--";
                    if (!StringsKt.contains((CharSequence) str2, (CharSequence) "--", false)) {
                        str3 = null;
                    }
                }
                if (str3 != null) {
                    str2 = StringsKt.substringBefore(str, str3, str);
                }
                String obj = StringsKt.trim((CharSequence) str2).toString();
                if (!(obj.length() == 0)) {
                    List split$default = StringsKt.split((CharSequence) (str3 == null ? "" : StringsKt.substringAfter(str, str3, str)), new String[]{",", "،"}, false, 0);
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(split$default, 10));
                    Iterator it2 = split$default.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(StringsKt.trim((CharSequence) it2.next()).toString());
                    }
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj2 : arrayList2) {
                        if (dateRegex.matches((String) obj2)) {
                            arrayList3.add(obj2);
                        }
                    }
                    arrayList.add(new Habit(obj, CollectionsKt.sortedDescending(CollectionsKt.distinct(arrayList3))));
                }
            }
        }
        return arrayList;
    }

    public final String render(String existing, List<Habit> habits) {
        boolean z = true;
        String existing2 = existing;
        Intrinsics.checkNotNullParameter(existing2, "existing");
        Intrinsics.checkNotNullParameter(habits, "habits");
        if (StringsKt.isBlank(existing2)) {
            existing2 = "# العادات\n";
        }
        List split$default = StringsKt.split((CharSequence) StringsKt.replace(existing2, "\r\n", "\n", false), new String[]{"\n"}, false, 0);
        ArrayList arrayList = new ArrayList();
        Iterator it = split$default.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String str = (String) next;
            if (!StringsKt.startsWith(StringsKt.trim((CharSequence) str).toString(), "-", false) && (StringsKt.isBlank(str) ^ true)) {
                arrayList.add(next);
            }
        }
        List mutableList = CollectionsKt.toMutableList((Collection) arrayList);
        List list = mutableList;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                if (StringsKt.startsWith(StringsKt.trim((CharSequence) it2.next()).toString(), "#", false)) {
                    z = false;
                    break;
                }
            }
        }
        if (z) {
            mutableList.add(0, "# العادات");
        }
        String str2 = ReminderTime.INSTANCE.todayKey();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(mutableList);
        arrayList2.add("");
        for (Habit habit : habits) {
            arrayList2.add("- [" + (habit.getDays().contains(str2) ? "x" : " ") + "] " + habit.getName() + " — " + CollectionsKt.joinToString(CollectionsKt.sortedDescending(habit.getDays()), ", ", null, null, 0, null, null));
        }
        return StringsKt.trimEnd((CharSequence) CollectionsKt.joinToString(arrayList2, "\n", null, null, 0, null, null)).toString() + '\n';
    }
}
