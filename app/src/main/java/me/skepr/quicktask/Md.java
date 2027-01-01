package me.skepr.quicktask;

import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.BackgroundColorSpan;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.view.View;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.sequences.SequencesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* compiled from: Md.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JL\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00100\u000fJ(\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002J.\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0002J\u000e\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007"}, d2 = {"Lme/skepr/quicktask/Md;", "", "<init>", "()V", "render", "", "text", "", "accent", "", "muted", "onLink", "Lkotlin/Function1;", "", "images", "", "Landroid/graphics/drawable/Drawable;", "heading", "out", "Landroid/text/SpannableStringBuilder;", "line", "level", "inline", "s", "wordCount"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final class Md {
    public static final Md INSTANCE = new Md();

    private Md() {
    }

    public static /* synthetic */ CharSequence render$default(Md md, String str, int i, int i2, Function1 function1, Map map, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            function1 = null;
        }
        Function1 function12 = function1;
        if ((i3 & 16) != 0) {
            map = MapsKt.emptyMap();
        }
        return md.render(str, i, i2, function12, map);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x011e, code lost:
    
        if (r8 == null) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0131, code lost:
    
        if (r8.equals("warning") == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0186, code lost:
    
        r8 = "⚠ تحذير";
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x013b, code lost:
    
        if (r8.equals("caution") != false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0144, code lost:
    
        if (r8.equals("quote") == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0162, code lost:
    
        r8 = "❝ اقتباس";
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x014d, code lost:
    
        if (r8.equals("error") == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0192, code lost:
    
        r8 = "⛔ خطر";
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0156, code lost:
    
        if (r8.equals("hint") == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x016e, code lost:
    
        r8 = "💡 نصيحة";
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x015f, code lost:
    
        if (r8.equals("cite") == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x016b, code lost:
    
        if (r8.equals("tip") == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0183, code lost:
    
        if (r8.equals("attention") == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x018f, code lost:
    
        if (r8.equals("danger") == false) goto L81;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CharSequence render(String text, int accent, int muted, Function1<? super String, Unit> onLink, Map<String, ? extends Drawable> images) {
        Iterator it;
        boolean z;
        List<String> groupValues;
        String str;
        boolean z2;
        List<String> groupValues2;
        String str2;
        String obj;
        String str3;
        List<String> groupValues3;
        String str4;
        String str5 = "ℹ ملاحظة"; // RECONSTRUCTED: jadx lost the other switch arms
        List<String> groupValues4;
        String str6;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(images, "images");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        Iterator it2 = StringsKt.split((CharSequence) StringsKt.replace(text, "\r\n", "\n", false), new String[]{"\n"}, false, 0).iterator();
        boolean z3 = false;
        boolean z4 = false;
        while (it2.hasNext()) {
            String str7 = (String) it2.next();
            String str8 = str7;
            if (StringsKt.startsWith(StringsKt.trimStart((CharSequence) str8).toString(), "```", z3)) {
                z4 = !z4;
            } else {
                if (z4) {
                    int length = spannableStringBuilder.length();
                    spannableStringBuilder.append((CharSequence) str8).append("\n");
                    spannableStringBuilder.setSpan(new TypefaceSpan("monospace"), length, spannableStringBuilder.length(), 33);
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(578846848), length, spannableStringBuilder.length(), 33);
                } else if (StringsKt.startsWith(str7, "###### ", z3)) {
                    heading(spannableStringBuilder, str7, 6, muted);
                } else if (StringsKt.startsWith(str7, "##### ", z3)) {
                    heading(spannableStringBuilder, str7, 5, muted);
                } else if (StringsKt.startsWith(str7, "#### ", z3)) {
                    heading(spannableStringBuilder, str7, 4, muted);
                } else if (StringsKt.startsWith(str7, "### ", z3)) {
                    heading(spannableStringBuilder, str7, 3, muted);
                } else if (StringsKt.startsWith(str7, "## ", z3)) {
                    heading(spannableStringBuilder, str7, 2, muted);
                } else {
                    if (StringsKt.startsWith(str7, "# ", z3)) {
                        heading(spannableStringBuilder, str7, 1, muted);
                    } else if (new Regex("^\\s*> \\[!([a-zA-Z]+)\\]").containsMatchIn(str8)) {
                        MatchResult find$default = new Regex("\\[!([a-zA-Z]+)\\]").find(str8, 0);
                        if (find$default != null && (groupValues4 = find$default.getGroupValues()) != null && (str6 = groupValues4.get(1)) != null) {
                            str4 = str6.toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(str4, "toLowerCase(...)");
                        }
                        str4 = "note";
                        switch (str4.hashCode()) {
                            case -1339091421:
                                break;
                            case -353951458:
                                break;
                            case -208525278:
                                if (str4.equals("important")) {
                                    str5 = "❗ مهم";
                                    break;
                                }
                                str5 = "ℹ ملاحظة";
                                break;
                            case 114843:
                                break;
                            case 3053911:
                                break;
                            case 3202695:
                                break;
                            case 96784904:
                                break;
                            case 107953788:
                                break;
                            case 557191019:
                                break;
                            case 1124446108:
                                break;
                            default:
                                str5 = "ℹ ملاحظة";
                                break;
                        }
                        int length2 = spannableStringBuilder.length();
                        spannableStringBuilder.append((CharSequence) str5).append("\n");
                        spannableStringBuilder.setSpan(new StyleSpan(1), length2, spannableStringBuilder.length(), 33);
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(accent), length2, spannableStringBuilder.length(), 33);
                    } else {
                        it = it2;
                        String str9 = "";
                        if (StringsKt.startsWith(StringsKt.trimStart((CharSequence) str8).toString(), "|", false)) {
                            z = z4;
                            if (StringsKt.endsWith(StringsKt.trimEnd((CharSequence) str8).toString(), "|", false)) {
                                if (new Regex("[\\s|:-]").replace(str8, "").length() > 0) {
                                    List split$default = StringsKt.split((CharSequence) StringsKt.trim(StringsKt.trim((CharSequence) str8).toString(), '|'), new String[]{"|"}, false, 0);
                                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(split$default, 10));
                                    Iterator it3 = split$default.iterator();
                                    while (it3.hasNext()) {
                                        arrayList.add(StringsKt.trim((CharSequence) it3.next()).toString());
                                    }
                                    int length3 = spannableStringBuilder.length();
                                    spannableStringBuilder.append((CharSequence) CollectionsKt.joinToString(arrayList, "  │  ", null, null, 0, null, null)).append("\n");
                                    spannableStringBuilder.setSpan(new TypefaceSpan("monospace"), length3, spannableStringBuilder.length(), 33);
                                }
                                z2 = false;
                                z3 = z2;
                                it2 = it;
                                z4 = z;
                            }
                        } else {
                            z = z4;
                        }
                        if (new Regex("^\\s*!\\[\\[([^\\]]+)\\]\\]\\s*$").matches(str8) || new Regex("^\\s*!\\[[^\\]]*]\\([^)]*\\)\\s*$").matches(str8)) {
                            MatchResult find$default2 = new Regex("!\\[\\[([^\\]]+)\\]\\]").find(str8, 0);
                            if (find$default2 == null || (groupValues2 = find$default2.getGroupValues()) == null || (str2 = groupValues2.get(1)) == null || (obj = StringsKt.trim((CharSequence) str2).toString()) == null) {
                                MatchResult find$default3 = new Regex("!\\[[^\\]]*]\\(([^)]*)\\)").find(str8, 0);
                                if (find$default3 != null && (groupValues = find$default3.getGroupValues()) != null && (str = groupValues.get(1)) != null) {
                                    str9 = StringsKt.trim((CharSequence) str).toString();
                                }
                            } else {
                                str9 = obj;
                            }
                            Drawable drawable = images.get(str9);
                            if (drawable == null) {
                                drawable = images.get(StringsKt.substringAfterLast(str9, "/", str9));
                            }
                            if (drawable != null) {
                                int length4 = spannableStringBuilder.length();
                                spannableStringBuilder.append("￼").append("\n");
                                z2 = false;
                                drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                                spannableStringBuilder.setSpan(new ImageSpan(drawable), length4, length4 + 1, 33);
                            } else {
                                z2 = false;
                                int length5 = spannableStringBuilder.length();
                                SpannableStringBuilder append = spannableStringBuilder.append("🖼 ");
                                if (StringsKt.isBlank(str9)) {
                                    str9 = "صورة";
                                }
                                append.append((CharSequence) str9).append("\n");
                                spannableStringBuilder.setSpan(new ForegroundColorSpan(accent), length5, spannableStringBuilder.length(), 33);
                            }
                            z3 = z2;
                            it2 = it;
                            z4 = z;
                        } else {
                            if (StringsKt.startsWith(StringsKt.trimStart((CharSequence) str8).toString(), "> ", false)) {
                                int length6 = spannableStringBuilder.length();
                                spannableStringBuilder.append("▏ ").append(inline(StringsKt.removePrefix(StringsKt.trimStart((CharSequence) str8).toString(), (CharSequence) "> "), accent, onLink));
                                spannableStringBuilder.setSpan(new StyleSpan(2), length6, spannableStringBuilder.length(), 33);
                                spannableStringBuilder.setSpan(new ForegroundColorSpan(muted), length6, spannableStringBuilder.length(), 33);
                                spannableStringBuilder.append("\n");
                            } else if (new Regex("^\\s*[-*] \\[[ xX]\\] ").containsMatchIn(str8)) {
                                boolean z5 = StringsKt.contains((CharSequence) str8, (CharSequence) "[x]", false) || StringsKt.contains((CharSequence) str8, (CharSequence) "[X]", false);
                                String replaceFirst = new Regex("^\\s*[-*] \\[[ xX]\\] ").replaceFirst(str8, "");
                                spannableStringBuilder.append((CharSequence) (z5 ? "☑ " : "☐ "));
                                int length7 = spannableStringBuilder.length();
                                spannableStringBuilder.append(inline(replaceFirst, accent, onLink));
                                if (z5) {
                                    spannableStringBuilder.setSpan(new StyleSpan(2), length7, spannableStringBuilder.length(), 33);
                                }
                                spannableStringBuilder.append("\n");
                            } else if (new Regex("^\\s*[-*] ").containsMatchIn(str8)) {
                                spannableStringBuilder.append("• ");
                                spannableStringBuilder.append(inline(new Regex("^\\s*[-*] ").replaceFirst(str8, ""), accent, onLink)).append("\n");
                            } else if (new Regex("^\\s*\\d+\\. ").containsMatchIn(str8)) {
                                MatchResult find$default4 = new Regex("^\\s*(\\d+)\\. ").find(str8, 0);
                                if (find$default4 == null || (groupValues3 = find$default4.getGroupValues()) == null || (str3 = groupValues3.get(1)) == null) {
                                    str3 = "1";
                                }
                                spannableStringBuilder.append((CharSequence) (str3 + ". "));
                                spannableStringBuilder.append(inline(new Regex("^\\s*\\d+\\. ").replaceFirst(str8, ""), accent, onLink)).append("\n");
                            } else if (StringsKt.startsWith(str7, "---", false)) {
                                spannableStringBuilder.append("──────────\n");
                            } else {
                                spannableStringBuilder.append(inline(str7, accent, onLink)).append("\n");
                            }
                            z2 = false;
                            z3 = z2;
                            it2 = it;
                            z4 = z;
                        }
                    }
                    it = it2;
                    z = z4;
                    z2 = false;
                    z3 = z2;
                    it2 = it;
                    z4 = z;
                }
                it = it2;
                z2 = z3;
                z = z4;
                z3 = z2;
                it2 = it;
                z4 = z;
            }
        }
        return spannableStringBuilder;
    }

    private final void heading(SpannableStringBuilder out, String line, int level, int muted) {
        String substring = line.substring(level + 1);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        int length = out.length();
        out.append((CharSequence) substring).append("\n");
        out.setSpan(new RelativeSizeSpan(new float[]{1.6f, 1.4f, 1.25f, 1.12f, 1.05f, 1.0f}[level - 1]), length, out.length(), 33);
        out.setSpan(new StyleSpan(1), length, out.length(), 33);
        if (level <= 2) {
            out.setSpan(new ForegroundColorSpan(muted), length, out.length(), 33);
        }
    }

    private final CharSequence inline(String s, final int accent, final Function1<? super String, Unit> onLink) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i = 0;
        for (MatchResult matchResult : SequencesKt.toList(new Regex("(!\\[\\[[^\\]]+\\]\\])|(\\[\\[[^\\]]+\\]\\])|(`[^`]+`)|(\\*\\*[^*]+\\*\\*)|(__[^_]+__)|(==[^=]+==)|(\\*[^*\\s][^*]*\\*)|(_[^_\\s][^_]*_)|(~~[^~]+~~)|(\\[[^\\]]+]\\([^)]*\\))").findAll(s, 0))) {
            if (matchResult.getRange().getFirst() > i) {
                String substring = s.substring(i, matchResult.getRange().getFirst());
                Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                spannableStringBuilder.append((CharSequence) substring);
            }
            String value = matchResult.getValue();
            int length = spannableStringBuilder.length();
            if (StringsKt.startsWith(value, "![[", false)) {
                spannableStringBuilder.append((CharSequence) "🖼 ").append((CharSequence) StringsKt.removeSurrounding(value, (CharSequence) "![[", (CharSequence) "]]"));
                spannableStringBuilder.setSpan(new ForegroundColorSpan(accent), length, spannableStringBuilder.length(), 33);
            } else if (StringsKt.startsWith(value, "[[", false)) {
                String removeSurrounding = StringsKt.removeSurrounding(value, (CharSequence) "[[", (CharSequence) "]]");
                String obj = StringsKt.trim((CharSequence) StringsKt.substringBefore(removeSurrounding, '|', removeSurrounding)).toString();
                final String obj2 = StringsKt.trim((CharSequence) StringsKt.substringBefore(StringsKt.substringBefore(StringsKt.substringBefore(removeSurrounding, '|', removeSurrounding), '#', StringsKt.substringBefore(removeSurrounding, '|', removeSurrounding)), '^', StringsKt.substringBefore(StringsKt.substringBefore(removeSurrounding, '|', removeSurrounding), '#', StringsKt.substringBefore(removeSurrounding, '|', removeSurrounding)))).toString();
                if (StringsKt.contains((CharSequence) removeSurrounding, '|', false)) {
                    obj = StringsKt.substringAfter(removeSurrounding, '|', removeSurrounding);
                }
                spannableStringBuilder.append((CharSequence) obj);
                if (onLink != null) {
                    spannableStringBuilder.setSpan(new ClickableSpan() { // from class: me.skepr.quicktask.Md$inline$1
                        @Override // android.text.style.ClickableSpan
                        public void onClick(View w) {
                            Intrinsics.checkNotNullParameter(w, "w");
                            onLink.invoke(obj2);
                        }

                        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                        public void updateDrawState(TextPaint ds) {
                            Intrinsics.checkNotNullParameter(ds, "ds");
                            ds.setColor(accent);
                            ds.setUnderlineText(true);
                        }
                    }, length, spannableStringBuilder.length(), 33);
                } else {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(accent), length, spannableStringBuilder.length(), 33);
                }
            } else if (StringsKt.startsWith(value, "`", false)) {
                spannableStringBuilder.append((CharSequence) StringsKt.trim(value, '`'));
                spannableStringBuilder.setSpan(new TypefaceSpan("monospace"), length, spannableStringBuilder.length(), 33);
                spannableStringBuilder.setSpan(new BackgroundColorSpan(578846848), length, spannableStringBuilder.length(), 33);
            } else if (StringsKt.startsWith(value, "**", false)) {
                spannableStringBuilder.append((CharSequence) StringsKt.removeSurrounding(value, (CharSequence) "**"));
                spannableStringBuilder.setSpan(new StyleSpan(1), length, spannableStringBuilder.length(), 33);
            } else if (StringsKt.startsWith(value, "__", false)) {
                spannableStringBuilder.append((CharSequence) StringsKt.removeSurrounding(value, (CharSequence) "__"));
                spannableStringBuilder.setSpan(new StyleSpan(1), length, spannableStringBuilder.length(), 33);
            } else if (StringsKt.startsWith(value, "==", false)) {
                spannableStringBuilder.append((CharSequence) StringsKt.removeSurrounding(value, (CharSequence) "=="));
                spannableStringBuilder.setSpan(new BackgroundColorSpan(872399111), length, spannableStringBuilder.length(), 33);
            } else if (StringsKt.startsWith(value, "~~", false)) {
                spannableStringBuilder.append((CharSequence) StringsKt.removeSurrounding(value, (CharSequence) "~~"));
                spannableStringBuilder.setSpan(new StrikethroughSpan(), length, spannableStringBuilder.length(), 33);
            } else if (StringsKt.startsWith(value, "*", false)) {
                spannableStringBuilder.append((CharSequence) StringsKt.removeSurrounding(value, (CharSequence) "*"));
                spannableStringBuilder.setSpan(new StyleSpan(2), length, spannableStringBuilder.length(), 33);
            } else if (StringsKt.startsWith(value, "_", false)) {
                spannableStringBuilder.append((CharSequence) StringsKt.removeSurrounding(value, (CharSequence) "_"));
                spannableStringBuilder.setSpan(new StyleSpan(2), length, spannableStringBuilder.length(), 33);
            } else if (StringsKt.startsWith(value, "[", false)) {
                spannableStringBuilder.append((CharSequence) StringsKt.substringBefore(StringsKt.substringAfter(value, '[', value), ']', StringsKt.substringAfter(value, '[', value)));
                spannableStringBuilder.setSpan(new ForegroundColorSpan(accent), length, spannableStringBuilder.length(), 33);
            } else {
                spannableStringBuilder.append((CharSequence) value);
            }
            i = matchResult.getRange().getLast() + 1;
        }
        if (i < s.length()) {
            String substring2 = s.substring(i);
            Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
            spannableStringBuilder.append((CharSequence) substring2);
        }
        return spannableStringBuilder;
    }

    public final int wordCount(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        int i = 0;
        List<String> split = new Regex("[\\s\\u00a0]+").split(text, 0);
        if (!(split instanceof Collection) || !split.isEmpty()) {
            Iterator it = split.iterator();
            while (it.hasNext()) {
                if ((!StringsKt.isBlank((String) it.next())) && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        return i;
    }
}
