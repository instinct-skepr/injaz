package me.skepr.quicktask;

import android.content.Context;
import android.media.AudioManager;
import android.media.ToneGenerator;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CheckSound.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\rJ\u0006\u0010\u000e\u001a\u00020\u000bR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000"}, d2 = {"Lme/skepr/quicktask/CheckSound;", "", "<init>", "()V", "tone", "Landroid/media/ToneGenerator;", "isSilent", "", "ctx", "Landroid/content/Context;", "play", "", "view", "Landroid/view/View;", "release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final class CheckSound {
    public static final CheckSound INSTANCE = new CheckSound();
    private static ToneGenerator tone;

    private CheckSound() {
    }

    private final boolean isSilent(Context ctx) {
        Object systemService = ctx.getSystemService("audio");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        return ((AudioManager) systemService).getRingerMode() != 2;
    }

    public final void play(Context ctx, View view) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (view != null) {
            view.performHapticFeedback(16);
        }
        if (isSilent(ctx)) {
            return;
        }
        try {
            ToneGenerator toneGenerator = tone;
            if (toneGenerator == null) {
                toneGenerator = new ToneGenerator(5, 45);
                tone = toneGenerator;
            }
            toneGenerator.startTone(25, 120);
        } catch (Exception unused) {
        }
    }

    public final void release() {
        try {
            ToneGenerator toneGenerator = tone;
            if (toneGenerator != null) {
                toneGenerator.release();
            }
        } catch (Exception unused) {
        }
        tone = null;
    }
}
