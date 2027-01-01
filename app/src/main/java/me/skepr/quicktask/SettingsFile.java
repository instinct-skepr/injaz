package me.skepr.quicktask;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: SettingsFile.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005J\u0016\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\b"}, d2 = {"Lme/skepr/quicktask/SettingsFile;", "", "<init>", "()V", "themeLabel", "", "theme", "parse", "Lme/skepr/quicktask/SettingsData;", "text", "render", "existing", "d"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final class SettingsFile {
    public static final SettingsFile INSTANCE = new SettingsFile();

    private SettingsFile() {
    }

    private final String themeLabel(String theme) {
        return Intrinsics.areEqual(theme, "dark") ? "غامق" : Intrinsics.areEqual(theme, "light") ? "فاتح" : "حسب النظام";
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:23:0x0113. Please report as an issue. */
    public final SettingsData parse(String text) {
        boolean z;
        boolean z2;
        int i;
        Intrinsics.checkNotNullParameter(text, "text");
        ArrayList arrayList = new ArrayList();
        Iterator it = StringsKt.split((CharSequence) StringsKt.replace(text, "\r\n", "\n", false), new String[]{"\n"}, false, 0).iterator();
        String str = "system";
        String str2 = "system";
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        String str3 = "";
        boolean z6 = true;
        int i2 = -1;
        int i3 = -1;
        boolean z7 = false;
        while (it.hasNext()) {
            String obj = StringsKt.trim((CharSequence) it.next()).toString();
            Iterator it2 = it;
            if (StringsKt.startsWith(obj, "##", false)) {
                z7 = Intrinsics.areEqual(StringsKt.trim((CharSequence) StringsKt.removePrefix(obj, (CharSequence) "##")).toString(), "التصنيفات");
                it = it2;
            } else {
                String str4 = str;
                if (z7 && StringsKt.startsWith(obj, "-", false)) {
                    String obj2 = StringsKt.trim((CharSequence) StringsKt.removePrefix(obj, (CharSequence) "-")).toString();
                    int indexOf$default = StringsKt.indexOf((CharSequence) obj2, ':', 0, false);
                    if (indexOf$default > 0) {
                        String substring = obj2.substring(0, indexOf$default);
                        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                        String obj3 = StringsKt.trim((CharSequence) substring).toString();
                        String substring2 = obj2.substring(indexOf$default + 1);
                        Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
                        arrayList.add(new Category(obj3, StringsKt.trim((CharSequence) substring2).toString()));
                    }
                } else {
                    int indexOf$default2 = StringsKt.indexOf((CharSequence) obj, ':', 0, false);
                    if (indexOf$default2 > 0) {
                        String substring3 = obj.substring(0, indexOf$default2);
                        Intrinsics.checkNotNullExpressionValue(substring3, "substring(...)");
                        String obj4 = StringsKt.trim((CharSequence) substring3).toString();
                        String substring4 = obj.substring(indexOf$default2 + 1);
                        Intrinsics.checkNotNullExpressionValue(substring4, "substring(...)");
                        String obj5 = StringsKt.trim((CharSequence) substring4).toString();
                        switch (obj4.hashCode()) {
                            case -2136676135:
                                z = z7;
                                if (obj4.equals("الفقاعة")) {
                                    if (!StringsKt.contains((CharSequence) obj5, (CharSequence) "شغال", false)) {
                                        z2 = true;
                                        if (!StringsKt.equals(obj5, "on", true) && !StringsKt.equals(obj5, "true", true)) {
                                            z3 = false;
                                            it = it2;
                                            str = str4;
                                            z7 = z;
                                            break;
                                        }
                                    } else {
                                        z2 = true;
                                    }
                                    z3 = z2;
                                    it = it2;
                                    str = str4;
                                    z7 = z;
                                }
                                it = it2;
                                str = str4;
                                z7 = z;
                                break;
                            case -737513121:
                                z = z7;
                                if (obj4.equals("موضع الفقاعة")) {
                                    List split$default = StringsKt.split((CharSequence) obj5, new String[]{","}, false, 0);
                                    if (split$default.size() == 2) {
                                        Integer intOrNull = StringsKt.toIntOrNull(StringsKt.trim((CharSequence) split$default.get(0)).toString());
                                        if (intOrNull != null) {
                                            i2 = intOrNull.intValue();
                                            i = 1;
                                        } else {
                                            i = 1;
                                            i2 = -1;
                                        }
                                        Integer intOrNull2 = StringsKt.toIntOrNull(StringsKt.trim((CharSequence) split$default.get(i)).toString());
                                        i3 = intOrNull2 != null ? intOrNull2.intValue() : -1;
                                    }
                                }
                                it = it2;
                                str = str4;
                                z7 = z;
                                break;
                            case -623003878:
                                z = z7;
                                if (obj4.equals("المظهر")) {
                                    String str5 = obj5;
                                    str2 = (StringsKt.contains((CharSequence) str5, (CharSequence) "غامق", false) || StringsKt.equals(obj5, "dark", true)) ? "dark" : (StringsKt.contains((CharSequence) str5, (CharSequence) "فاتح", false) || StringsKt.equals(obj5, "light", true)) ? "light" : str4;
                                    it = it2;
                                    str = str4;
                                    z7 = z;
                                    break;
                                }
                                it = it2;
                                str = str4;
                                z7 = z;
                                break;
                            case -28580416:
                                z = z7;
                                if (obj4.equals("إظهار الملفات المخفية")) {
                                    z4 = StringsKt.contains((CharSequence) obj5, (CharSequence) "نعم", false) || StringsKt.equals(obj5, "on", true) || StringsKt.equals(obj5, "true", true);
                                    it = it2;
                                    str = str4;
                                    z7 = z;
                                    break;
                                }
                                it = it2;
                                str = str4;
                                z7 = z;
                                break;
                            case 99492752:
                                if (obj4.equals("صوت الإنجاز")) {
                                    z = z7;
                                    z6 = StringsKt.contains((CharSequence) obj5, (CharSequence) "تشغيل", false) || StringsKt.equals(obj5, "on", true) || StringsKt.equals(obj5, "true", true);
                                    it = it2;
                                    str = str4;
                                    z7 = z;
                                    break;
                                }
                                break;
                            case 1393264727:
                                if (!obj4.equals("آخر تصنيف")) {
                                    break;
                                } else {
                                    str3 = obj5;
                                    it = it2;
                                    str = str4;
                                    break;
                                }
                            case 2136550051:
                                if (!obj4.equals("الترحيل")) {
                                    break;
                                } else {
                                    z5 = StringsKt.contains((CharSequence) obj5, (CharSequence) "تم", false) || StringsKt.equals(obj5, "done", true);
                                    it = it2;
                                    str = str4;
                                    break;
                                }
                            default:
                                z = z7;
                                it = it2;
                                str = str4;
                                z7 = z;
                                break;
                        }
                    }
                }
                z = z7;
                it = it2;
                str = str4;
                z7 = z;
            }
        }
        return new SettingsData(str2, z6, z3, z4, str3, z5, i2, i3, arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0276 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String render(String existing, SettingsData d) {
        boolean z;
        int i;
        int i2;
        boolean z2;
        int i3;
        int i4;
        String existing2 = existing;
        Intrinsics.checkNotNullParameter(existing2, "existing");
        Intrinsics.checkNotNullParameter(d, "d");
        if (StringsKt.isBlank(existing2)) {
            existing2 = "# إعدادات الإنجاز\n";
        }
        List mutableList = CollectionsKt.toMutableList((Collection) StringsKt.split((CharSequence) StringsKt.replace(existing2, "\r\n", "\n", false), new String[]{"\n"}, false, 0));
        List list = mutableList;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (StringsKt.startsWith(StringsKt.trim((CharSequence) it.next()).toString(), "#", false)) {
                    z = false;
                    break;
                }
            }
        }
        z = true;
        if (z) {
            mutableList.add(0, "# إعدادات الإنجاز");
        }
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("المظهر", themeLabel(d.getTheme()));
        pairArr[1] = TuplesKt.to("صوت الإنجاز", d.getSound() ? "تشغيل" : "إيقاف");
        pairArr[2] = TuplesKt.to("الفقاعة", d.getBubble() ? "شغالة" : "مقفولة");
        pairArr[3] = TuplesKt.to("إظهار الملفات المخفية", d.getShowHidden() ? "نعم" : "لا");
        pairArr[4] = TuplesKt.to("آخر تصنيف", d.getLastCategory());
        StringBuilder sb = new StringBuilder();
        sb.append(d.getBubbleX());
        sb.append(',');
        sb.append(d.getBubbleY());
        pairArr[5] = TuplesKt.to("موضع الفقاعة", sb.toString());
        pairArr[6] = TuplesKt.to("الترحيل", d.getMigrated() ? "تم" : "لسه");
        for (Map.Entry entry : ((Map<Object, Object>) MapsKt.linkedMapOf(pairArr)).entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            Iterator it2 = mutableList.iterator();
            int i5 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i3 = -1;
                    break;
                }
                if (StringsKt.startsWith(StringsKt.trim((CharSequence) it2.next()).toString(), str + ':', false)) {
                    i3 = i5;
                    break;
                }
                i5++;
            }
            if (i3 >= 0) {
                mutableList.set(i3, str + ": " + str2);
            } else {
                Iterator it3 = mutableList.iterator();
                int i6 = 0;
                while (true) {
                    if (!it3.hasNext()) {
                        i4 = -1;
                        break;
                    }
                    if (StringsKt.startsWith(StringsKt.trim((CharSequence) it3.next()).toString(), "##", false)) {
                        i4 = i6;
                        break;
                    }
                    i6++;
                }
                if (i4 < 0) {
                    i4 = mutableList.size();
                }
                mutableList.add(i4, str + ": " + str2);
            }
        }
        Iterator it4 = mutableList.iterator();
        int i7 = 0;
        while (true) {
            if (!it4.hasNext()) {
                i = -1;
                break;
            }
            if (Intrinsics.areEqual(StringsKt.trim((CharSequence) it4.next()).toString(), "## التصنيفات")) {
                i = i7;
                break;
            }
            i7++;
        }
        if (i < 0) {
            mutableList.add("");
            mutableList.add("## التصنيفات");
            i2 = 1;
            i = mutableList.size() - 1;
        } else {
            i2 = 1;
        }
        int i8 = i + i2;
        int i9 = i8;
        while (i9 < mutableList.size() && !StringsKt.startsWith(StringsKt.trim((CharSequence) mutableList.get(i9)).toString(), "##", false)) {
            i9++;
        }
        List subList = mutableList.subList(i8, i9);
        ArrayList arrayList = new ArrayList();
        Iterator it5 = subList.iterator();
        while (it5.hasNext()) {
            Object next = it5.next();
            Iterator it6 = it5;
            if (!StringsKt.startsWith(StringsKt.trim((CharSequence) ((String) next)).toString(), "-", false) && (!StringsKt.isBlank((CharSequence) next))) {
                z2 = true;
                if (!z2) {
                    arrayList.add(next);
                }
                it5 = it6;
            }
            z2 = false;
            if (!z2) {
            }
            it5 = it6;
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add("");
        for (Category category : d.getCategories()) {
            arrayList3.add("- " + category.getName() + ": " + category.getPath());
        }
        arrayList3.addAll(arrayList2);
        mutableList.subList(i8, i9).clear();
        mutableList.addAll(i8, arrayList3);
        return StringsKt.trimEnd((CharSequence) CollectionsKt.joinToString(list, "\n", null, null, 0, null, null)).toString() + '\n';
    }
}
