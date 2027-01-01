package me.skepr.quicktask;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.Typography;

/* compiled from: GraphView.kt */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020'2\b\b\u0002\u0010(\u001a\u00020!H\u0002J\u0010\u0010)\u001a\u00020\u00142\u0006\u0010*\u001a\u00020+H\u0014J0\u0010,\u001a\u00020\u00142\u0006\u0010*\u001a\u00020+2\u0006\u0010-\u001a\u00020'2\u0006\u0010.\u001a\u00020'2\u0006\u0010/\u001a\u00020\u00072\u0006\u00100\u001a\u00020!H\u0002J\u0010\u00101\u001a\u00020!2\u0006\u00102\u001a\u000203H\u0016R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R(\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000RB\u0010\u001d\u001a6\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020!0\u001f0\u001ej\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020!0\u001f`\"X\u0082\u0004¢\u0006\u0002\n\u0000"}, d2 = {"Lme/skepr/quicktask/GraphView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "center", "", "getCenter", "()Ljava/lang/String;", "setCenter", "(Ljava/lang/String;)V", "neighbors", "", "getNeighbors", "()Ljava/util/List;", "setNeighbors", "(Ljava/util/List;)V", "onPick", "Lkotlin/Function1;", "", "getOnPick", "()Lkotlin/jvm/functions/Function1;", "setOnPick", "(Lkotlin/jvm/functions/Function1;)V", "accent", "", "text", "muted", "nodes", "Ljava/util/ArrayList;", "Lkotlin/Triple;", "Landroid/graphics/RectF;", "", "Lkotlin/collections/ArrayList;", "paint", "Landroid/graphics/Paint;", "color", "size", "", "bold", "onDraw", "canvas", "Landroid/graphics/Canvas;", "drawNode", "x", "y", "name", "isCenter", "onTouchEvent", "event", "Landroid/view/MotionEvent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final class GraphView extends View {
    private final int accent;
    private String center;
    private final int muted;
    private List<String> neighbors;
    private final ArrayList<Triple<RectF, String, Boolean>> nodes;
    private Function1<? super String, Unit> onPick;
    private final int text;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GraphView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.center = "";
        this.neighbors = CollectionsKt.emptyList();
        this.accent = context.getColor(R.color.accent);
        this.text = context.getColor(R.color.text);
        this.muted = context.getColor(R.color.text_muted);
        this.nodes = new ArrayList<>();
    }

    public final String getCenter() {
        return this.center;
    }

    public final void setCenter(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.center = str;
    }

    public final List<String> getNeighbors() {
        return this.neighbors;
    }

    public final void setNeighbors(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.neighbors = list;
    }

    public final Function1<? super String, Unit> getOnPick() {
        return this.onPick;
    }

    public final void setOnPick(Function1<? super String, Unit> function1) {
        this.onPick = function1;
    }

    private final Paint paint(int color, float size, boolean bold) {
        Paint paint = new Paint(1);
        paint.setColor(color);
        paint.setTextSize(size * getResources().getDisplayMetrics().scaledDensity);
        if (bold) {
            paint.setTypeface(Typeface.DEFAULT_BOLD);
        }
        return paint;
    }

    static /* synthetic */ Paint paint$default(GraphView graphView, int i, float f, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        return graphView.paint(i, f, z);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        this.nodes.clear();
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float min = Math.min(getWidth(), getHeight()) / 3.0f;
        Paint paint = new Paint(1);
        paint.setColor(this.muted);
        paint.setStrokeWidth(2.0f);
        paint.setAlpha(90);
        int i = 0;
        for (String str : CollectionsKt.take(this.neighbors, 10)) {
            int i2 = i + 1;
            double size = ((i * 6.283185307179586d) / this.neighbors.size()) - 1.5707963267948966d;
            double d = min;
            float cos = ((float) (Math.cos(size) * d)) + width;
            float sin = height + ((float) (d * Math.sin(size)));
            canvas.drawLine(width, height, cos, sin, paint);
            drawNode(canvas, cos, sin, str, false);
            paint = paint;
            min = min;
            i = i2;
        }
        drawNode(canvas, width, height, StringsKt.removeSuffix(StringsKt.substringAfterLast(this.center, "/", this.center), (CharSequence) ".md"), true);
    }

    private final void drawNode(Canvas canvas, float x, float y, String name, boolean isCenter) {
        String str;
        Paint paint = paint(isCenter ? this.accent : this.text, isCenter ? 12.0f : 10.0f, isCenter);
        if (name.length() > 14) {
            str = StringsKt.take(name, 13) + Typography.ellipsis;
        } else {
            str = name;
        }
        float f = 2;
        float measureText = (paint.measureText(str) + 24.0f) / f;
        float textSize = (paint.getTextSize() + 20.0f) / f;
        RectF rectF = new RectF(x - measureText, y - textSize, x + measureText, y + textSize);
        Paint paint2 = new Paint(1);
        paint2.setColor(isCenter ? Color.argb(40, Color.red(this.accent), Color.green(this.accent), Color.blue(this.accent)) : 444629120);
        paint2.setStyle(Paint.Style.FILL);
        canvas.drawRoundRect(rectF, 14.0f, 14.0f, paint2);
        canvas.drawText(str, rectF.centerX() - (paint.measureText(str) / f), rectF.centerY() + (paint.getTextSize() / 3), paint);
        this.nodes.add(new Triple<>(rectF, name, Boolean.valueOf(isCenter)));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getAction() == 0) {
            Iterator<Triple<RectF, String, Boolean>> it = this.nodes.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Triple<RectF, String, Boolean> next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                Triple<RectF, String, Boolean> triple = next;
                RectF component1 = triple.component1();
                String component2 = triple.component2();
                if (!triple.component3().booleanValue() && component1.contains(event.getX(), event.getY())) {
                    Function1<? super String, Unit> function1 = this.onPick;
                    if (function1 != null) {
                        function1.invoke(component2);
                    }
                }
            }
        }
        return true;
    }
}
