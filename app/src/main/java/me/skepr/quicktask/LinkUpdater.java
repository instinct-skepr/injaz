package me.skepr.quicktask;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import me.skepr.quicktask.NotesIndex;

/* compiled from: LinkUpdater.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J6\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000f"}, d2 = {"Lme/skepr/quicktask/LinkUpdater;", "", "<init>", "()V", "rewrite", "", "ctx", "Landroid/content/Context;", FilePickerActivity.EXTRA_TREE, "Landroid/net/Uri;", "oldName", "", "newName", "skipPath", "index", "Lme/skepr/quicktask/NotesIndex;"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final class LinkUpdater {
    public static final LinkUpdater INSTANCE = new LinkUpdater();

    private LinkUpdater() {
    }

    public final void rewrite(Context ctx, Uri tree, String oldName, String newName, String skipPath, NotesIndex index) {
        String read;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(tree, "tree");
        Intrinsics.checkNotNullParameter(oldName, "oldName");
        Intrinsics.checkNotNullParameter(newName, "newName");
        Intrinsics.checkNotNullParameter(skipPath, "skipPath");
        Intrinsics.checkNotNullParameter(index, "index");
        if (Intrinsics.areEqual(oldName, newName)) {
            return;
        }
        try {
            for (NotesIndex.Node node : index.allFiles(800)) {
                if (!Intrinsics.areEqual(node.getPath(), skipPath) && node.getSize() <= 800000 && (read = Vault.INSTANCE.read(ctx, tree, node.getPath())) != null) {
                    if (StringsKt.contains((CharSequence) read, (CharSequence) ("[[" + oldName), false)) {
                        String replace$default = StringsKt.replace(StringsKt.replace(StringsKt.replace(read, "[[" + oldName + "]]", "[[" + newName + "]]", false), "[[" + oldName + '|', "[[" + newName + '|', false), "[[" + oldName + '#', "[[" + newName + '#', false);
                        if (!Intrinsics.areEqual(replace$default, read)) {
                            Snapshots.INSTANCE.save(ctx, node.getPath(), read);
                            Vault.INSTANCE.write(ctx, tree, node.getPath(), replace$default);
                        }
                    }
                }
            }
        } catch (Throwable th) {
            Log.w("Injaz", "link rewrite failed", th);
        }
    }
}
