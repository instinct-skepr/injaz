package me.skepr.quicktask;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Prefs.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003JK\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r"}, d2 = {"Lme/skepr/quicktask/LocalTask;", "", FilePickerActivity.EXTRA_CATEGORY, "", "name", "done", "", "date", "time", "audio", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCategory", "()Ljava/lang/String;", "getName", "getDone", "()Z", "getDate", "getTime", "getAudio", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final /* data */ class LocalTask {
    private final String audio;
    private final String category;
    private final String date;
    private final boolean done;
    private final String name;
    private final String time;

    public static /* synthetic */ LocalTask copy$default(LocalTask localTask, String str, String str2, boolean z, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = localTask.category;
        }
        if ((i & 2) != 0) {
            str2 = localTask.name;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            z = localTask.done;
        }
        boolean z2 = z;
        if ((i & 8) != 0) {
            str3 = localTask.date;
        }
        String str7 = str3;
        if ((i & 16) != 0) {
            str4 = localTask.time;
        }
        String str8 = str4;
        if ((i & 32) != 0) {
            str5 = localTask.audio;
        }
        return localTask.copy(str, str6, z2, str7, str8, str5);
    }

    /* renamed from: component1, reason: from getter */
    public final String component1() {
        return this.category;
    }

    /* renamed from: component2, reason: from getter */
    public final String component2() {
        return this.name;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean component3() {
        return this.done;
    }

    /* renamed from: component4, reason: from getter */
    public final String component4() {
        return this.date;
    }

    /* renamed from: component5, reason: from getter */
    public final String component5() {
        return this.time;
    }

    /* renamed from: component6, reason: from getter */
    public final String component6() {
        return this.audio;
    }

    public final LocalTask copy(String category, String name, boolean done, String date, String time, String audio) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(name, "name");
        return new LocalTask(category, name, done, date, time, audio);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocalTask)) {
            return false;
        }
        LocalTask localTask = (LocalTask) other;
        return Intrinsics.areEqual(this.category, localTask.category) && Intrinsics.areEqual(this.name, localTask.name) && this.done == localTask.done && Intrinsics.areEqual(this.date, localTask.date) && Intrinsics.areEqual(this.time, localTask.time) && Intrinsics.areEqual(this.audio, localTask.audio);
    }

    public int hashCode() {
        int hashCode = ((((this.category.hashCode() * 31) + this.name.hashCode()) * 31) + Boolean.hashCode(this.done)) * 31;
        String str = this.date;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.time;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.audio;
        return hashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "LocalTask(category=" + this.category + ", name=" + this.name + ", done=" + this.done + ", date=" + this.date + ", time=" + this.time + ", audio=" + this.audio + ')';
    }

    public LocalTask(String category, String name, boolean z, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(name, "name");
        this.category = category;
        this.name = name;
        this.done = z;
        this.date = str;
        this.time = str2;
        this.audio = str3;
    }

    public final String getCategory() {
        return this.category;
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

    public final String getTime() {
        return this.time;
    }

    public final String getAudio() {
        return this.audio;
    }
}
