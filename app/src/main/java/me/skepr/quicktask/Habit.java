package me.skepr.quicktask;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Models.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b"}, d2 = {"Lme/skepr/quicktask/Habit;", "", "name", "", "days", "", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getName", "()Ljava/lang/String;", "getDays", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final /* data */ class Habit {
    private final List<String> days;
    private final String name;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Habit copy$default(Habit habit, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = habit.name;
        }
        if ((i & 2) != 0) {
            list = habit.days;
        }
        return habit.copy(str, list);
    }

    /* renamed from: component1, reason: from getter */
    public final String component1() {
        return this.name;
    }

    public final List<String> component2() {
        return this.days;
    }

    public final Habit copy(String name, List<String> days) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(days, "days");
        return new Habit(name, days);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Habit)) {
            return false;
        }
        Habit habit = (Habit) other;
        return Intrinsics.areEqual(this.name, habit.name) && Intrinsics.areEqual(this.days, habit.days);
    }

    public int hashCode() {
        return (this.name.hashCode() * 31) + this.days.hashCode();
    }

    public String toString() {
        return "Habit(name=" + this.name + ", days=" + this.days + ')';
    }

    public Habit(String name, List<String> days) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(days, "days");
        this.name = name;
        this.days = days;
    }

    public final String getName() {
        return this.name;
    }

    public final List<String> getDays() {
        return this.days;
    }
}
