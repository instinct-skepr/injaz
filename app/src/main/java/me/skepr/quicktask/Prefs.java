package me.skepr.quicktask;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Prefs.kt */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\t\u001a\u00020\nJ\f\u00100\u001a\b\u0012\u0004\u0012\u00020201J\u0014\u00103\u001a\u0002042\f\u00105\u001a\b\u0012\u0004\u0012\u00020201J\u0010\u00106\u001a\u0004\u0018\u0001022\u0006\u00107\u001a\u00020\fJ\u000e\u0010<\u001a\u00020\u00122\u0006\u00107\u001a\u00020\fJ\u0016\u0010=\u001a\u0002042\u0006\u00107\u001a\u00020\f2\u0006\u0010>\u001a\u00020\fJ\u000e\u0010?\u001a\u0002042\u0006\u00107\u001a\u00020\fJ\u0014\u0010@\u001a\b\u0012\u0004\u0012\u00020A012\u0006\u00106\u001a\u00020\fJ\f\u0010B\u001a\b\u0012\u0004\u0012\u00020A01J\u001c\u0010C\u001a\u0002042\u0006\u00106\u001a\u00020\f2\f\u00105\u001a\b\u0012\u0004\u0012\u00020A01J4\u0010D\u001a\u0002042\u0006\u00106\u001a\u00020\f2\u0006\u00107\u001a\u00020\f2\b\u0010E\u001a\u0004\u0018\u00010\f2\b\u0010F\u001a\u0004\u0018\u00010\f2\b\u0010G\u001a\u0004\u0018\u00010\fJ\u001e\u0010H\u001a\u0002042\u0006\u00106\u001a\u00020\f2\u0006\u00107\u001a\u00020\f2\u0006\u0010I\u001a\u00020\u0012J\f\u0010J\u001a\b\u0012\u0004\u0012\u00020K01J\u0006\u0010L\u001a\u000204J\f\u0010M\u001a\b\u0012\u0004\u0012\u00020N01J\u0014\u0010O\u001a\u0002042\f\u00105\u001a\b\u0012\u0004\u0012\u00020N01J\u000e\u0010P\u001a\u00020\u00122\u0006\u00107\u001a\u00020\fJ\u000e\u0010Q\u001a\u0002042\u0006\u00107\u001a\u00020\fJ\u000e\u0010R\u001a\u0002042\u0006\u00107\u001a\u00020\fJ\u000e\u0010S\u001a\u00020T2\u0006\u0010U\u001a\u00020\fJ\u0016\u0010V\u001a\u0002042\u0006\u0010U\u001a\u00020\f2\u0006\u0010W\u001a\u00020TJ\f\u0010X\u001a\b\u0012\u0004\u0012\u00020\f01J\u000e\u0010Y\u001a\u0002042\u0006\u0010U\u001a\u00020\fR\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u00128F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u00128F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R$\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u00128F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u0017R$\u0010\u001e\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010\u000f\"\u0004\b \u0010\u0011R$\u0010\"\u001a\u00020!2\u0006\u0010\u000b\u001a\u00020!8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R$\u0010'\u001a\u00020!2\u0006\u0010\u000b\u001a\u00020!8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b(\u0010$\"\u0004\b)\u0010&R$\u0010*\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u00128F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b+\u0010\u0015\"\u0004\b,\u0010\u0017R$\u0010-\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u00128F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b.\u0010\u0015\"\u0004\b/\u0010\u0017R\u0011\u00108\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b9\u0010\u0015R\u0011\u0010:\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b;\u0010\u000f"}, d2 = {"Lme/skepr/quicktask/Prefs;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "ctx", "sp", "Landroid/content/SharedPreferences;", "settings", "Lme/skepr/quicktask/SettingsData;", "v", "", "themeMode", "getThemeMode", "()Ljava/lang/String;", "setThemeMode", "(Ljava/lang/String;)V", "", "soundEnabled", "getSoundEnabled", "()Z", "setSoundEnabled", "(Z)V", "bubbleEnabled", "getBubbleEnabled", "setBubbleEnabled", "showHidden", "getShowHidden", "setShowHidden", "lastCategory", "getLastCategory", "setLastCategory", "", "bubbleX", "getBubbleX", "()I", "setBubbleX", "(I)V", "bubbleY", "getBubbleY", "setBubbleY", "tasksSeeded", "getTasksSeeded", "setTasksSeeded", "migrated", "getMigrated", "setMigrated", "categories", "", "Lme/skepr/quicktask/Category;", "setCategories", "", "list", FilePickerActivity.EXTRA_CATEGORY, "name", "configured", "getConfigured", "mode", "getMode", "addCategory", "setCategoryFile", "relPath", "removeCategory", BottomBar.TASKS, "Lme/skepr/quicktask/LocalTask;", "allTasks", "setTasks", "addTask", "date", "time", "audio", "setDone", "done", "reminders", "Lme/skepr/quicktask/Reminder;", "rescheduleReminders", BottomBar.HABITS, "Lme/skepr/quicktask/Habit;", "setHabits", "addHabit", "removeHabit", "toggleHabitToday", "fingerprint", "", FilePickerActivity.EXTRA_PATH, "setFingerprint", "value", "bookmarks", "toggleBookmark"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final class Prefs {
    private final Context ctx;
    private final SharedPreferences sp;

    public Prefs(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        context = applicationContext != null ? applicationContext : context;
        this.ctx = context;
        SharedPreferences sharedPreferences = context.getSharedPreferences("injaz", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.sp = sharedPreferences;
    }

    public final SettingsData settings() {
        String string = this.sp.getString("theme", "system");
        String str = string == null ? "system" : string;
        boolean z = this.sp.getBoolean("sound", true);
        boolean z2 = this.sp.getBoolean("bubble", false);
        boolean z3 = this.sp.getBoolean("show_hidden", false);
        String string2 = this.sp.getString("last_category", "");
        return new SettingsData(str, z, z2, z3, string2 != null ? string2 : "", this.sp.getBoolean("migrated", false), this.sp.getInt("bubble_x", -1), this.sp.getInt("bubble_y", -1), categories());
    }

    public final String getThemeMode() {
        String string = this.sp.getString("theme", "system");
        return string == null ? "system" : string;
    }

    public final void setThemeMode(String v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.sp.edit().putString("theme", v).apply();
        UiPrefs.INSTANCE.setTheme(this.ctx, v);
    }

    public final boolean getSoundEnabled() {
        return this.sp.getBoolean("sound", true);
    }

    public final void setSoundEnabled(boolean z) {
        this.sp.edit().putBoolean("sound", z).apply();
    }

    public final boolean getBubbleEnabled() {
        return this.sp.getBoolean("bubble", false);
    }

    public final void setBubbleEnabled(boolean z) {
        this.sp.edit().putBoolean("bubble", z).apply();
    }

    public final boolean getShowHidden() {
        return this.sp.getBoolean("show_hidden", false);
    }

    public final void setShowHidden(boolean z) {
        this.sp.edit().putBoolean("show_hidden", z).apply();
    }

    public final String getLastCategory() {
        String string = this.sp.getString("last_category", "");
        return string == null ? "" : string;
    }

    public final void setLastCategory(String v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.sp.edit().putString("last_category", v).apply();
    }

    public final int getBubbleX() {
        return this.sp.getInt("bubble_x", -1);
    }

    public final void setBubbleX(int i) {
        this.sp.edit().putInt("bubble_x", i).apply();
    }

    public final int getBubbleY() {
        return this.sp.getInt("bubble_y", -1);
    }

    public final void setBubbleY(int i) {
        this.sp.edit().putInt("bubble_y", i).apply();
    }

    public final boolean getTasksSeeded() {
        return this.sp.getBoolean("tasks_seeded", false);
    }

    public final void setTasksSeeded(boolean z) {
        this.sp.edit().putBoolean("tasks_seeded", z).apply();
    }

    public final boolean getMigrated() {
        return this.sp.getBoolean("migrated", false);
    }

    public final void setMigrated(boolean z) {
        this.sp.edit().putBoolean("migrated", z).apply();
    }

    public final List<Category> categories() {
        String string = this.sp.getString("categories", null);
        if (string == null) {
            return CollectionsKt.emptyList();
        }
        try {
            JSONArray jSONArray = new JSONArray(string);
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                String string2 = jSONObject.getString("name");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String optString = jSONObject.optString(FilePickerActivity.EXTRA_PATH, "");
                Intrinsics.checkNotNullExpressionValue(optString, "optString(...)");
                arrayList.add(new Category(string2, optString));
            }
            return arrayList;
        } catch (Exception unused) {
            return CollectionsKt.emptyList();
        }
    }

    public final void setCategories(List<Category> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        JSONArray jSONArray = new JSONArray();
        for (Category category : list) {
            JSONObject jSONObject = new JSONObject();
            jput(jSONObject, "name", category.getName());
            jput(jSONObject, FilePickerActivity.EXTRA_PATH, category.getPath());
            jSONArray.put(jSONObject);
        }
        this.sp.edit().putString("categories", jSONArray.toString()).apply();
    }

    public final Category category(String name) {
        Object obj;
        Intrinsics.checkNotNullParameter(name, "name");
        Iterator it = categories().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.areEqual(((Category) obj).getName(), name)) {
                break;
            }
        }
        return (Category) obj;
    }

    public final boolean getConfigured() {
        List<Category> categories = categories();
        if ((categories instanceof Collection) && categories.isEmpty()) {
            return false;
        }
        Iterator it = categories.iterator();
        while (it.hasNext()) {
            if (((Category) it.next()).getHasFile()) {
                return true;
            }
        }
        return false;
    }

    public final String getMode() {
        return Vault.INSTANCE.tree(this.ctx) != null ? "saf" : "none";
    }

    public final boolean addCategory(String name) {
        boolean z;
        Intrinsics.checkNotNullParameter(name, "name");
        String obj = StringsKt.trim((CharSequence) name).toString();
        if (obj.length() == 0) {
            return false;
        }
        List<Category> mutableList = CollectionsKt.toMutableList((Collection) categories());
        List<Category> list = mutableList;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((Category) it.next()).getName(), obj)) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if (z) {
            return false;
        }
        mutableList.add(new Category(obj, ""));
        setCategories(mutableList);
        return true;
    }

    public final void setCategoryFile(String name, String relPath) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(relPath, "relPath");
        List<Category> categories = categories();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(categories, 10));
        for (Category category : categories) {
            if (Intrinsics.areEqual(category.getName(), name)) {
                category = Category.copy$default(category, null, relPath, 1, null);
            }
            arrayList.add(category);
        }
        setCategories(arrayList);
    }

    public final void removeCategory(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        List<Category> categories = categories();
        ArrayList arrayList = new ArrayList();
        for (Object obj : categories) {
            if (!Intrinsics.areEqual(((Category) obj).getName(), name)) {
                arrayList.add(obj);
            }
        }
        setCategories(arrayList);
        setTasks(name, CollectionsKt.emptyList());
    }

    public final List<LocalTask> tasks(String category) {
        Intrinsics.checkNotNullParameter(category, "category");
        String str = null;
        String string = this.sp.getString("tasks:" + category, null);
        if (string == null) {
            return CollectionsKt.emptyList();
        }
        try {
            JSONArray jSONArray = new JSONArray(string);
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            boolean z = false;
            int i = 0;
            while (i < length) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                String string2 = jSONObject.getString("name");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                boolean optBoolean = jSONObject.optBoolean("done", z);
                String optString = jSONObject.isNull("date") ? str : jSONObject.optString("date");
                arrayList.add(new LocalTask(category, string2, optBoolean, optString, jSONObject.isNull("time") ? str : jSONObject.optString("time"), jSONObject.isNull("audio") ? str : jSONObject.optString("audio")));
                i++;
                z = z;
                str = null;
            }
            return arrayList;
        } catch (Exception unused) {
            return CollectionsKt.emptyList();
        }
    }

    public final List<LocalTask> allTasks() {
        List<Category> categories = categories();
        ArrayList arrayList = new ArrayList();
        Iterator it = categories.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList, tasks(((Category) it.next()).getName()));
        }
        return arrayList;
    }

    public final void setTasks(String category, List<LocalTask> list) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(list, "list");
        JSONArray jSONArray = new JSONArray();
        for (LocalTask localTask : list) {
            JSONObject jSONObject = new JSONObject();
            jput(jSONObject, "name", localTask.getName());
            jput(jSONObject, "done", localTask.getDone());
            Object date = localTask.getDate();
            if (date == null) {
                date = JSONObject.NULL;
            }
            jput(jSONObject, "date", date);
            Object time = localTask.getTime();
            if (time == null) {
                time = JSONObject.NULL;
            }
            jput(jSONObject, "time", time);
            Object audio = localTask.getAudio();
            if (audio == null) {
                audio = JSONObject.NULL;
            }
            jput(jSONObject, "audio", audio);
            jSONArray.put(jSONObject);
        }
        this.sp.edit().putString("tasks:" + category, jSONArray.toString()).apply();
    }

    public final void addTask(String category, String name, String date, String time, String audio) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(name, "name");
        List<LocalTask> mutableList = CollectionsKt.toMutableList((Collection) tasks(category));
        mutableList.add(new LocalTask(category, name, false, date, time, audio));
        setTasks(category, mutableList);
    }

    public final void setDone(String category, String name, boolean done) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(name, "name");
        List<LocalTask> tasks = tasks(category);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(tasks, 10));
        for (LocalTask localTask : tasks) {
            if (Intrinsics.areEqual(localTask.getName(), name)) {
                localTask = LocalTask.copy$default(localTask, null, null, done, null, null, null, 59, null);
            }
            arrayList.add(localTask);
        }
        setTasks(category, arrayList);
    }

    public final List<Reminder> reminders() {
        String substringAfter$default;
        Integer intOrNull;
        String substringBefore$default;
        Integer intOrNull2;
        ArrayList arrayList = new ArrayList();
        for (LocalTask localTask : allTasks()) {
            String date = localTask.getDate();
            if (date != null && !localTask.getDone()) {
                String time = localTask.getTime();
                int intValue = (time == null || (substringBefore$default = StringsKt.substringBefore(time, ":", time)) == null || (intOrNull2 = StringsKt.toIntOrNull(substringBefore$default)) == null) ? -1 : intOrNull2.intValue();
                String time2 = localTask.getTime();
                int intValue2 = (time2 == null || (substringAfter$default = StringsKt.substringAfter(time2, ":", time2)) == null || (intOrNull = StringsKt.toIntOrNull(substringAfter$default)) == null) ? 0 : intOrNull.intValue();
                long hashCode = (localTask.getCategory() + '|' + localTask.getName() + '|' + date).hashCode();
                if (hashCode < 0) {
                    hashCode = -hashCode;
                }
                arrayList.add(new Reminder(hashCode, localTask.getCategory(), localTask.getName(), ReminderTime.INSTANCE.atDate(date, intValue, intValue2), date));
            }
        }
        return CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: me.skepr.quicktask.Prefs$reminders$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(Object t, Object t2) {
                return ComparisonsKt.compareValues(Long.valueOf(((Reminder) t).getAtMillis()), Long.valueOf(((Reminder) t2).getAtMillis()));
            }
        });
    }

    public final void rescheduleReminders() {
        long currentTimeMillis = System.currentTimeMillis();
        List<Reminder> reminders = reminders();
        ArrayList arrayList = new ArrayList();
        for (Object obj : reminders) {
            if (((Reminder) obj).getAtMillis() > currentTimeMillis) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Reminders.INSTANCE.schedule(this.ctx, (Reminder) it.next());
        }
    }

    public final List<Habit> habits() {
        String string = this.sp.getString(BottomBar.HABITS, null);
        if (string == null) {
            return CollectionsKt.emptyList();
        }
        try {
            JSONArray jSONArray = new JSONArray(string);
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                JSONArray optJSONArray = jSONObject.optJSONArray("days");
                if (optJSONArray == null) {
                    optJSONArray = new JSONArray();
                }
                ArrayList arrayList2 = new ArrayList();
                int length2 = optJSONArray.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    arrayList2.add(optJSONArray.getString(i2));
                }
                String string2 = jSONObject.getString("name");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                arrayList.add(new Habit(string2, arrayList2));
            }
            return arrayList;
        } catch (Exception unused) {
            return CollectionsKt.emptyList();
        }
    }

    public final void setHabits(List<Habit> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        JSONArray jSONArray = new JSONArray();
        for (Habit habit : list) {
            JSONObject jSONObject = new JSONObject();
            jput(jSONObject, "name", habit.getName());
            JSONArray jSONArray2 = new JSONArray();
            Iterator it = habit.getDays().iterator();
            while (it.hasNext()) {
                jSONArray2.put((String) it.next());
            }
            jput(jSONObject, "days", jSONArray2);
            jSONArray.put(jSONObject);
        }
        this.sp.edit().putString(BottomBar.HABITS, jSONArray.toString()).apply();
        Mirror.INSTANCE.habits(this.ctx, list);
    }

    public final boolean addHabit(String name) {
        boolean z;
        Intrinsics.checkNotNullParameter(name, "name");
        String obj = StringsKt.trim((CharSequence) name).toString();
        if (obj.length() == 0) {
            return false;
        }
        List<Habit> mutableList = CollectionsKt.toMutableList((Collection) habits());
        List<Habit> list = mutableList;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((Habit) it.next()).getName(), obj)) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if (z) {
            return false;
        }
        mutableList.add(new Habit(obj, CollectionsKt.emptyList()));
        setHabits(mutableList);
        return true;
    }

    public final void removeHabit(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        List<Habit> habits = habits();
        ArrayList arrayList = new ArrayList();
        for (Object obj : habits) {
            if (!Intrinsics.areEqual(((Habit) obj).getName(), name)) {
                arrayList.add(obj);
            }
        }
        setHabits(arrayList);
    }

    public final void toggleHabitToday(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        String str = ReminderTime.INSTANCE.todayKey();
        List<Habit> habits = habits();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(habits, 10));
        for (Habit habit : habits) {
            if (Intrinsics.areEqual(habit.getName(), name)) {
                if (!habit.getDays().contains(str)) {
                    habit = Habit.copy$default(habit, null, CollectionsKt.sortedDescending(CollectionsKt.plus((Collection<? extends String>) habit.getDays(), str)), 1, null);
                } else {
                    List<String> days = habit.getDays();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : days) {
                        if (!Intrinsics.areEqual((String) obj, str)) {
                            arrayList2.add(obj);
                        }
                    }
                    habit = Habit.copy$default(habit, null, arrayList2, 1, null);
                }
            }
            arrayList.add(habit);
        }
        setHabits(arrayList);
    }

    public final long fingerprint(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return this.sp.getLong("fp:" + path, -1L);
    }

    public final void setFingerprint(String path, long value) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.sp.edit().putLong("fp:" + path, value).apply();
    }

    public final List<String> bookmarks() {
        String string = this.sp.getString("bookmarks", "");
        List split$default = StringsKt.split((CharSequence) (string != null ? string : ""), new String[]{"\n"}, false, 0);
        ArrayList arrayList = new ArrayList();
        for (Object obj : split$default) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final void toggleBookmark(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        List mutableList = CollectionsKt.toMutableList((Collection) bookmarks());
        if (mutableList.contains(path)) {
            mutableList.remove(path);
        } else {
            mutableList.add(path);
        }
        this.sp.edit().putString("bookmarks", CollectionsKt.joinToString(mutableList, "\n", null, null, 0, null, null)).apply();
    }

    /* RECONSTRUCTED: Kotlin ignores checked exceptions; org.json.put throws JSONException in Java. */
    private static void jput(JSONObject o, String key, Object value) {
        try {
            o.put(key, value);
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }
}
