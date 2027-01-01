package me.skepr.quicktask;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: BubbleService.kt */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 /2\u00020\u0001:\u0001/B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\"\u0010\u0016\u001a\u00020\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\rH\u0016J\b\u0010\u001b\u001a\u00020\u001cH\u0002J\b\u0010\u001d\u001a\u00020\u0015H\u0002J\b\u0010\u001e\u001a\u00020\u0015H\u0002J\u0010\u0010\u001f\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\tH\u0002J6\u0010!\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\t2\u0006\u0010\"\u001a\u00020\r2\u0006\u0010#\u001a\u00020\r2\u0006\u0010$\u001a\u00020\r2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00150&H\u0002J\u0010\u0010'\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\tH\u0002J\b\u0010(\u001a\u00020\u0015H\u0002J\u0012\u0010)\u001a\u00020\u00152\b\u0010*\u001a\u0004\u0018\u00010\u0018H\u0016J\b\u0010+\u001a\u00020\u0015H\u0016J\u0014\u0010,\u001a\u0004\u0018\u00010-2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\u0010\u0010.\u001a\u00020\r2\u0006\u0010 \u001a\u00020\rH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000"}, d2 = {"Lme/skepr/quicktask/BubbleService;", "Landroid/app/Service;", "<init>", "()V", "wm", "Landroid/view/WindowManager;", "prefs", "Lme/skepr/quicktask/Prefs;", BubbleService.CHANNEL, "Landroid/view/View;", "params", "Landroid/view/WindowManager$LayoutParams;", "sizePx", "", "handler", "Landroid/os/Handler;", "idle", "", "idleTask", "Ljava/lang/Runnable;", "onCreate", "", "onStartCommand", "intent", "Landroid/content/Intent;", "flags", "startId", "buildNotification", "Landroid/app/Notification;", "addBubble", "goIdle", "restore", "v", "animateX", "from", "to", "durationMs", "done", "Lkotlin/Function0;", "snapToEdge", "openSheet", "onTaskRemoved", "rootIntent", "onDestroy", "onBind", "Landroid/os/IBinder;", "dp", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final class BubbleService extends Service {
    static final String CHANNEL = "bubble";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final long IDLE_MS = 3000;
    private static final int NOTIF_ID = 42;
    private View bubble;
    private boolean idle;
    private WindowManager.LayoutParams params;
    private Prefs prefs;
    private int sizePx;
    private WindowManager wm;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Runnable idleTask = new Runnable() { // from class: me.skepr.quicktask.BubbleService$$ExternalSyntheticLambda3
        @Override // java.lang.Runnable
        public final void run() {
            BubbleService.this.goIdle();
        }
    };

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        BubbleService bubbleService = this;
        this.prefs = new Prefs(bubbleService);
        Object systemService = getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.wm = (WindowManager) systemService;
        startForeground(NOTIF_ID, buildNotification());
        if (Settings.canDrawOverlays(bubbleService)) {
            addBubble();
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (this.bubble != null || !Settings.canDrawOverlays(this)) {
            return 1;
        }
        addBubble();
        return 1;
    }

    private final Notification buildNotification() {
        Object systemService = getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationChannel notificationChannel = new NotificationChannel(CHANNEL, getString(R.string.bubble_section), 2);
        notificationChannel.setShowBadge(false);
        ((NotificationManager) systemService).createNotificationChannel(notificationChannel);
        BubbleService bubbleService = this;
        Notification build = new Notification.Builder(bubbleService, CHANNEL).setContentTitle(getString(R.string.app_name)).setContentText(getString(R.string.bubble_notification)).setSmallIcon(android.R.drawable.ic_input_add).setContentIntent(PendingIntent.getActivity(bubbleService, 0, new Intent(bubbleService, (Class<?>) TasksActivity.class), 201326592)).setOngoing(true).build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        return build;
    }

    private final void addBubble() {
        this.sizePx = dp(58);
        ImageView imageView = new ImageView(this);
        imageView.setImageResource(R.drawable.ic_plus_dark);
        imageView.setPadding(dp(16), dp(16), dp(16), dp(16));
        imageView.setBackgroundResource(R.drawable.bg_bubble);
        imageView.setContentDescription(getString(R.string.widget_hint));
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        Prefs prefs = this.prefs;
        if (prefs == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            prefs = null;
        }
        int bubbleX = prefs.getBubbleX();
        Prefs prefs2 = this.prefs;
        if (prefs2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            prefs2 = null;
        }
        int bubbleY = prefs2.getBubbleY();
        int i = this.sizePx;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(i, i, 2038, 520, -3);
        layoutParams.gravity = 8388659;
        if (bubbleX < 0) {
            bubbleX = (displayMetrics.widthPixels - this.sizePx) - dp(8);
        }
        layoutParams.x = bubbleX;
        if (bubbleY < 0) {
            bubbleY = displayMetrics.heightPixels / 2;
        }
        layoutParams.y = bubbleY;
        this.params = layoutParams;
        imageView.setOnTouchListener(new View.OnTouchListener() { // from class: me.skepr.quicktask.BubbleService$addBubble$2
            private boolean moved;
            private float startX;
            private float startY;
            private int touchX;
            private int touchY;

            /* JADX WARN: Code restructure failed: missing block: B:11:0x0042, code lost:
            
                if (r1 > r5) goto L12;
             */
            @Override // android.view.View.OnTouchListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public boolean onTouch(View v, MotionEvent e) {
                Handler handler;
                Runnable runnable;
                boolean z;
                WindowManager.LayoutParams layoutParams2;
                WindowManager.LayoutParams layoutParams3;
                Handler handler2;
                Runnable runnable2;
                int dp;
                WindowManager.LayoutParams layoutParams4;
                WindowManager.LayoutParams layoutParams5;
                WindowManager windowManager;
                WindowManager.LayoutParams layoutParams6;
                int dp2;
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(e, "e");
                int action = e.getAction();
                WindowManager.LayoutParams layoutParams7 = null;
                if (action == 0) {
                    handler = BubbleService.this.handler;
                    runnable = BubbleService.this.idleTask;
                    handler.removeCallbacks(runnable);
                    z = BubbleService.this.idle;
                    if (z) {
                        BubbleService.this.restore(v);
                    }
                    this.startX = e.getRawX();
                    this.startY = e.getRawY();
                    layoutParams2 = BubbleService.this.params;
                    if (layoutParams2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("params");
                        layoutParams2 = null;
                    }
                    this.touchX = layoutParams2.x;
                    layoutParams3 = BubbleService.this.params;
                    if (layoutParams3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("params");
                    } else {
                        layoutParams7 = layoutParams3;
                    }
                    this.touchY = layoutParams7.y;
                    this.moved = false;
                    v.animate().scaleX(0.9f).scaleY(0.9f).setDuration(90L).start();
                    return true;
                }
                if (action == 1) {
                    v.animate().scaleX(1.0f).scaleY(1.0f).setDuration(110L).start();
                    if (!this.moved) {
                        BubbleService.this.openSheet();
                    } else {
                        BubbleService.this.snapToEdge(v);
                    }
                    handler2 = BubbleService.this.handler;
                    runnable2 = BubbleService.this.idleTask;
                    handler2.postDelayed(runnable2, 3000L);
                    return true;
                }
                if (action != 2) {
                    return false;
                }
                int rawX = (int) (e.getRawX() - this.startX);
                int rawY = (int) (e.getRawY() - this.startY);
                int abs = Math.abs(rawX);
                dp = BubbleService.this.dp(6);
                if (abs <= dp) {
                    int abs2 = Math.abs(rawY);
                    dp2 = BubbleService.this.dp(6);
                }
                this.moved = true;
                if (this.moved) {
                    layoutParams4 = BubbleService.this.params;
                    if (layoutParams4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("params");
                        layoutParams4 = null;
                    }
                    layoutParams4.x = this.touchX + rawX;
                    layoutParams5 = BubbleService.this.params;
                    if (layoutParams5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("params");
                        layoutParams5 = null;
                    }
                    layoutParams5.y = this.touchY + rawY;
                    BubbleService bubbleService = BubbleService.this;
                    try {
                        windowManager = bubbleService.wm;
                        if (windowManager == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("wm");
                            windowManager = null;
                        }
                        layoutParams6 = bubbleService.params;
                        if (layoutParams6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("params");
                        } else {
                            layoutParams7 = layoutParams6;
                        }
                        windowManager.updateViewLayout(v, layoutParams7);
                    } catch (Throwable th) {
                        // RECONSTRUCTED: original was kotlin.runCatching { } which swallowed the failure
                    }
                }
                return true;
            }
        });
        this.bubble = imageView;
        try {
            WindowManager windowManager = this.wm;
            if (windowManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("wm");
                windowManager = null;
            }
            ImageView imageView2 = imageView;
            WindowManager.LayoutParams layoutParams2 = this.params;
            if (layoutParams2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("params");
                layoutParams2 = null;
            }
            windowManager.addView(imageView2, layoutParams2);
        } catch (Exception unused) {
            this.bubble = null;
        }
        this.handler.postDelayed(this.idleTask, IDLE_MS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void goIdle() {
        View view = this.bubble;
        if (view == null) {
            return;
        }
        this.idle = true;
        int i = getResources().getDisplayMetrics().widthPixels;
        WindowManager.LayoutParams layoutParams = this.params;
        WindowManager.LayoutParams layoutParams2 = null;
        if (layoutParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
            layoutParams = null;
        }
        int i2 = layoutParams.x;
        int i3 = this.sizePx;
        int i4 = i2 + (i3 / 2) > i / 2 ? i - (i3 / 2) : (-i3) / 2;
        view.animate().scaleX(0.78f).scaleY(0.78f).alpha(0.55f).setDuration(260L).start();
        WindowManager.LayoutParams layoutParams3 = this.params;
        if (layoutParams3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
        } else {
            layoutParams2 = layoutParams3;
        }
        animateX(view, layoutParams2.x, i4, 220, new Function0() { // from class: me.skepr.quicktask.BubbleService$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit goIdle$lambda$3;
                goIdle$lambda$3 = BubbleService.goIdle$lambda$3(BubbleService.this);
                return goIdle$lambda$3;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit goIdle$lambda$3(BubbleService bubbleService) {
        Prefs prefs = bubbleService.prefs;
        WindowManager.LayoutParams layoutParams = null;
        if (prefs == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            prefs = null;
        }
        WindowManager.LayoutParams layoutParams2 = bubbleService.params;
        if (layoutParams2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
            layoutParams2 = null;
        }
        prefs.setBubbleX(layoutParams2.x);
        Prefs prefs2 = bubbleService.prefs;
        if (prefs2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            prefs2 = null;
        }
        WindowManager.LayoutParams layoutParams3 = bubbleService.params;
        if (layoutParams3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
        } else {
            layoutParams = layoutParams3;
        }
        prefs2.setBubbleY(layoutParams.y);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void restore(View v) {
        this.idle = false;
        int i = getResources().getDisplayMetrics().widthPixels;
        WindowManager.LayoutParams layoutParams = this.params;
        WindowManager.LayoutParams layoutParams2 = null;
        if (layoutParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
            layoutParams = null;
        }
        int coerceIn = RangesKt.coerceIn(layoutParams.x, 0, i - this.sizePx);
        v.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(180L).start();
        WindowManager.LayoutParams layoutParams3 = this.params;
        if (layoutParams3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
            layoutParams3 = null;
        }
        if (coerceIn != layoutParams3.x) {
            WindowManager.LayoutParams layoutParams4 = this.params;
            if (layoutParams4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("params");
            } else {
                layoutParams2 = layoutParams4;
            }
            animateX(v, layoutParams2.x, coerceIn, 180, new Function0() { // from class: me.skepr.quicktask.BubbleService$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit unit;
                    unit = Unit.INSTANCE;
                    return unit;
                }
            });
        }
    }

    private final void animateX(final View v, final int from, final int to, int durationMs, final Function0<Unit> done) {
        int i = 1;
        while (true) {
            final int i2 = 10;
            final int i3 = i;
            v.postDelayed(new Runnable() { // from class: me.skepr.quicktask.BubbleService$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    BubbleService.animateX$lambda$6(BubbleService.this, from, to, i3, i2, done, v);
                }
            }, (i * durationMs) / 10);
            if (i == 10) {
                return;
            } else {
                i++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateX$lambda$6(BubbleService bubbleService, int i, int i2, int i3, int i4, Function0 function0, View view) {
        WindowManager.LayoutParams layoutParams = bubbleService.params;
        WindowManager.LayoutParams layoutParams2 = null;
        if (layoutParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
            layoutParams = null;
        }
        layoutParams.x = i + (((i2 - i) * i3) / i4);
        try {
            WindowManager windowManager = bubbleService.wm;
            if (windowManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("wm");
                windowManager = null;
            }
            WindowManager.LayoutParams layoutParams3 = bubbleService.params;
            if (layoutParams3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("params");
            } else {
                layoutParams2 = layoutParams3;
            }
            windowManager.updateViewLayout(view, layoutParams2);
        } catch (Throwable th) {
            // RECONSTRUCTED: original was kotlin.runCatching { } which swallowed the failure
        }
        if (i3 == i4) {
            function0.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void snapToEdge(final View v) {
        int i = getResources().getDisplayMetrics().widthPixels;
        WindowManager.LayoutParams layoutParams = this.params;
        WindowManager.LayoutParams layoutParams2 = null;
        if (layoutParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
            layoutParams = null;
        }
        int i2 = layoutParams.x;
        int i3 = this.sizePx;
        int dp = i2 + (i3 / 2) < i / 2 ? dp(6) : (i - i3) - dp(6);
        WindowManager.LayoutParams layoutParams3 = this.params;
        if (layoutParams3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
        } else {
            layoutParams2 = layoutParams3;
        }
        final int i4 = layoutParams2.x;
        int i5 = 1;
        while (true) {
            final int i6 = 12;
            final int i7 = dp;
            final int i8 = i5;
            v.postDelayed(new Runnable() { // from class: me.skepr.quicktask.BubbleService$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    BubbleService.snapToEdge$lambda$8(BubbleService.this, i4, i7, i8, i6, v);
                }
            }, i5 * 12);
            if (i5 == 12) {
                return;
            } else {
                i5++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void snapToEdge$lambda$8(BubbleService bubbleService, int i, int i2, int i3, int i4, View view) {
        WindowManager.LayoutParams layoutParams = bubbleService.params;
        WindowManager.LayoutParams layoutParams2 = null;
        if (layoutParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
            layoutParams = null;
        }
        layoutParams.x = i + (((i2 - i) * i3) / i4);
        try {
            WindowManager windowManager = bubbleService.wm;
            if (windowManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("wm");
                windowManager = null;
            }
            WindowManager.LayoutParams layoutParams3 = bubbleService.params;
            if (layoutParams3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("params");
                layoutParams3 = null;
            }
            windowManager.updateViewLayout(view, layoutParams3);
        } catch (Throwable th) {
        }
        if (i3 == i4) {
            Prefs prefs = bubbleService.prefs;
            if (prefs == null) {
                Intrinsics.throwUninitializedPropertyAccessException("prefs");
                prefs = null;
            }
            WindowManager.LayoutParams layoutParams4 = bubbleService.params;
            if (layoutParams4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("params");
                layoutParams4 = null;
            }
            prefs.setBubbleX(layoutParams4.x);
            Prefs prefs2 = bubbleService.prefs;
            if (prefs2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("prefs");
                prefs2 = null;
            }
            WindowManager.LayoutParams layoutParams5 = bubbleService.params;
            if (layoutParams5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("params");
            } else {
                layoutParams2 = layoutParams5;
            }
            prefs2.setBubbleY(layoutParams2.y);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openSheet() {
        Intent intent = new Intent(this, (Class<?>) QuickAddActivity.class);
        intent.addFlags(335544320);
        startActivity(intent);
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent rootIntent) {
        try {
            Prefs prefs = this.prefs;
            if (prefs == null) {
                Intrinsics.throwUninitializedPropertyAccessException("prefs");
                prefs = null;
            }
            if (prefs.getBubbleEnabled()) {
                getApplicationContext().startForegroundService(new Intent(getApplicationContext(), (Class<?>) BubbleService.class));
            }
        } catch (Throwable th) {
            Log.w("Injaz", "bubble restart failed", th);
        }
        super.onTaskRemoved(rootIntent);
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.handler.removeCallbacks(this.idleTask);
        View view = this.bubble;
        if (view != null) {
            try {
                BubbleService bubbleService = this;
                WindowManager windowManager = this.wm;
                if (windowManager == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("wm");
                    windowManager = null;
                }
                windowManager.removeView(view);
            } catch (Throwable th) {
                // RECONSTRUCTED: original was kotlin.runCatching { } which swallowed the failure
            }
        }
        this.bubble = null;
        super.onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int dp(int v) {
        return (int) (v * getResources().getDisplayMetrics().density);
    }

    /* compiled from: BubbleService.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000"}, d2 = {"Lme/skepr/quicktask/BubbleService$Companion;", "", "<init>", "()V", "CHANNEL", "", "IDLE_MS", "", "NOTIF_ID", "", "start", "", "ctx", "Landroid/content/Context;", "stop"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void start(Context ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            ctx.startForegroundService(new Intent(ctx, (Class<?>) BubbleService.class));
        }

        public final void stop(Context ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            ctx.stopService(new Intent(ctx, (Class<?>) BubbleService.class));
        }
    }
}
