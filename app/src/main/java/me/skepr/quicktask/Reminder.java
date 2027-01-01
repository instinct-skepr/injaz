package me.skepr.quicktask;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Models.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e"}, d2 = {"Lme/skepr/quicktask/Reminder;", "", "id", "", FilePickerActivity.EXTRA_CATEGORY, "", "task", "atMillis", "dateKey", "<init>", "(JLjava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "getId", "()J", "getCategory", "()Ljava/lang/String;", "getTask", "getAtMillis", "getDateKey", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final /* data */ class Reminder {
    private final long atMillis;
    private final String category;
    private final String dateKey;
    private final long id;
    private final String task;

    /* renamed from: component1, reason: from getter */
    public final long component1() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String component2() {
        return this.category;
    }

    /* renamed from: component3, reason: from getter */
    public final String component3() {
        return this.task;
    }

    /* renamed from: component4, reason: from getter */
    public final long component4() {
        return this.atMillis;
    }

    /* renamed from: component5, reason: from getter */
    public final String component5() {
        return this.dateKey;
    }

    public final Reminder copy(long id, String category, String task, long atMillis, String dateKey) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(dateKey, "dateKey");
        return new Reminder(id, category, task, atMillis, dateKey);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Reminder)) {
            return false;
        }
        Reminder reminder = (Reminder) other;
        return this.id == reminder.id && Intrinsics.areEqual(this.category, reminder.category) && Intrinsics.areEqual(this.task, reminder.task) && this.atMillis == reminder.atMillis && Intrinsics.areEqual(this.dateKey, reminder.dateKey);
    }

    public int hashCode() {
        return (((((((Long.hashCode(this.id) * 31) + this.category.hashCode()) * 31) + this.task.hashCode()) * 31) + Long.hashCode(this.atMillis)) * 31) + this.dateKey.hashCode();
    }

    public String toString() {
        return "Reminder(id=" + this.id + ", category=" + this.category + ", task=" + this.task + ", atMillis=" + this.atMillis + ", dateKey=" + this.dateKey + ')';
    }

    public Reminder(long j, String category, String task, long j2, String dateKey) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(dateKey, "dateKey");
        this.id = j;
        this.category = category;
        this.task = task;
        this.atMillis = j2;
        this.dateKey = dateKey;
    }

    public final long getId() {
        return this.id;
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getTask() {
        return this.task;
    }

    public final long getAtMillis() {
        return this.atMillis;
    }

    public final String getDateKey() {
        return this.dateKey;
    }
}
