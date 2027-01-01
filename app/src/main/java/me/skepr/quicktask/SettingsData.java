package me.skepr.quicktask;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.uuid.Uuid;

/* compiled from: Prefs.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u000bHÆ\u0003J\t\u0010&\u001a\u00020\u000bHÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0003Ji\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0001J\u0013\u0010)\u001a\u00020\u00052\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020\u000bHÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e"}, d2 = {"Lme/skepr/quicktask/SettingsData;", "", "theme", "", "sound", "", "bubble", "showHidden", "lastCategory", "migrated", "bubbleX", "", "bubbleY", "categories", "", "Lme/skepr/quicktask/Category;", "<init>", "(Ljava/lang/String;ZZZLjava/lang/String;ZIILjava/util/List;)V", "getTheme", "()Ljava/lang/String;", "getSound", "()Z", "getBubble", "getShowHidden", "getLastCategory", "getMigrated", "getBubbleX", "()I", "getBubbleY", "getCategories", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final /* data */ class SettingsData {
    private final boolean bubble;
    private final int bubbleX;
    private final int bubbleY;
    private final List<Category> categories;
    private final String lastCategory;
    private final boolean migrated;
    private final boolean showHidden;
    private final boolean sound;
    private final String theme;

    public SettingsData() {
        this(null, false, false, false, null, false, 0, 0, null, 511, null);
    }

    /* renamed from: component1, reason: from getter */
    public final String component1() {
        return this.theme;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean component2() {
        return this.sound;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean component3() {
        return this.bubble;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean component4() {
        return this.showHidden;
    }

    /* renamed from: component5, reason: from getter */
    public final String component5() {
        return this.lastCategory;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean component6() {
        return this.migrated;
    }

    /* renamed from: component7, reason: from getter */
    public final int component7() {
        return this.bubbleX;
    }

    /* renamed from: component8, reason: from getter */
    public final int component8() {
        return this.bubbleY;
    }

    public final List<Category> component9() {
        return this.categories;
    }

    public final SettingsData copy(String theme, boolean sound, boolean bubble, boolean showHidden, String lastCategory, boolean migrated, int bubbleX, int bubbleY, List<Category> categories) {
        Intrinsics.checkNotNullParameter(theme, "theme");
        Intrinsics.checkNotNullParameter(lastCategory, "lastCategory");
        Intrinsics.checkNotNullParameter(categories, "categories");
        return new SettingsData(theme, sound, bubble, showHidden, lastCategory, migrated, bubbleX, bubbleY, categories);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SettingsData)) {
            return false;
        }
        SettingsData settingsData = (SettingsData) other;
        return Intrinsics.areEqual(this.theme, settingsData.theme) && this.sound == settingsData.sound && this.bubble == settingsData.bubble && this.showHidden == settingsData.showHidden && Intrinsics.areEqual(this.lastCategory, settingsData.lastCategory) && this.migrated == settingsData.migrated && this.bubbleX == settingsData.bubbleX && this.bubbleY == settingsData.bubbleY && Intrinsics.areEqual(this.categories, settingsData.categories);
    }

    public int hashCode() {
        return (((((((((((((((this.theme.hashCode() * 31) + Boolean.hashCode(this.sound)) * 31) + Boolean.hashCode(this.bubble)) * 31) + Boolean.hashCode(this.showHidden)) * 31) + this.lastCategory.hashCode()) * 31) + Boolean.hashCode(this.migrated)) * 31) + Integer.hashCode(this.bubbleX)) * 31) + Integer.hashCode(this.bubbleY)) * 31) + this.categories.hashCode();
    }

    public String toString() {
        return "SettingsData(theme=" + this.theme + ", sound=" + this.sound + ", bubble=" + this.bubble + ", showHidden=" + this.showHidden + ", lastCategory=" + this.lastCategory + ", migrated=" + this.migrated + ", bubbleX=" + this.bubbleX + ", bubbleY=" + this.bubbleY + ", categories=" + this.categories + ')';
    }

    public SettingsData(String theme, boolean z, boolean z2, boolean z3, String lastCategory, boolean z4, int i, int i2, List<Category> categories) {
        Intrinsics.checkNotNullParameter(theme, "theme");
        Intrinsics.checkNotNullParameter(lastCategory, "lastCategory");
        Intrinsics.checkNotNullParameter(categories, "categories");
        this.theme = theme;
        this.sound = z;
        this.bubble = z2;
        this.showHidden = z3;
        this.lastCategory = lastCategory;
        this.migrated = z4;
        this.bubbleX = i;
        this.bubbleY = i2;
        this.categories = categories;
    }

    public final String getTheme() {
        return this.theme;
    }

    public final boolean getSound() {
        return this.sound;
    }

    public final boolean getBubble() {
        return this.bubble;
    }

    public final boolean getShowHidden() {
        return this.showHidden;
    }

    public final String getLastCategory() {
        return this.lastCategory;
    }

    public final boolean getMigrated() {
        return this.migrated;
    }

    public final int getBubbleX() {
        return this.bubbleX;
    }

    public final int getBubbleY() {
        return this.bubbleY;
    }

    public /* synthetic */ SettingsData(String str, boolean z, boolean z2, boolean z3, String str2, boolean z4, int i, int i2, List list, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "system" : str, (i3 & 2) != 0 ? true : z, (i3 & 4) != 0 ? false : z2, (i3 & 8) != 0 ? false : z3, (i3 & 16) != 0 ? "" : str2, (i3 & 32) == 0 ? z4 : false, (i3 & 64) != 0 ? -1 : i, (i3 & Uuid.SIZE_BITS) == 0 ? i2 : -1, (i3 & 256) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final List<Category> getCategories() {
        return this.categories;
    }
}
