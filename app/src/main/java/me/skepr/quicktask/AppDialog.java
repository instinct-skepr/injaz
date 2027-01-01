package me.skepr.quicktask;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AppDialog.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JB\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00050\u000eJ8\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00050\u000eJ\u001e\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tJ2\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\t2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\u000e"}, d2 = {"Lme/skepr/quicktask/AppDialog;", "", "<init>", "()V", "confirm", "", "ctx", "Landroid/content/Context;", "title", "", "body", "positive", "negative", "onChoice", "Lkotlin/Function1;", "", "list", "items", "", "onPick", "", "message", "input", "hint", "onText"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final class AppDialog {
    public static final AppDialog INSTANCE = new AppDialog();

    private AppDialog() {
    }

    public final void confirm(Context ctx, String title, String body, String positive, String negative, final Function1<? super Boolean, Unit> onChoice) {
        View decorView;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(positive, "positive");
        Intrinsics.checkNotNullParameter(negative, "negative");
        Intrinsics.checkNotNullParameter(onChoice, "onChoice");
        AlertDialog create = new AlertDialog.Builder(ctx, R.style.AppDialogTheme).setTitle(title).setMessage(body).setPositiveButton(positive, new DialogInterface.OnClickListener() { // from class: me.skepr.quicktask.AppDialog$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                AppDialog.confirm$lambda$0(onChoice, dialogInterface, i);
            }
        }).setNegativeButton(negative, new DialogInterface.OnClickListener() { // from class: me.skepr.quicktask.AppDialog$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                AppDialog.confirm$lambda$1(onChoice, dialogInterface, i);
            }
        }).create();
        create.setCancelable(true);
        create.show();
        Window window = create.getWindow();
        if (window == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        decorView.setLayoutDirection(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void confirm$lambda$0(Function1 function1, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        function1.invoke(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void confirm$lambda$1(Function1 function1, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        function1.invoke(false);
    }

    public final void list(Context ctx, String title, List<String> items, final Function1<? super Integer, Unit> onPick) {
        View decorView;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(onPick, "onPick");
        if (items.isEmpty()) {
            message(ctx, title, "مفيش حاجة هنا");
            return;
        }
        AlertDialog create = new AlertDialog.Builder(ctx, R.style.AppDialogTheme).setTitle(title).setItems((CharSequence[]) items.toArray(new String[0]), new DialogInterface.OnClickListener() { // from class: me.skepr.quicktask.AppDialog$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                AppDialog.list$lambda$2(onPick, dialogInterface, i);
            }
        }).setNegativeButton("إغلاق", new DialogInterface.OnClickListener() { // from class: me.skepr.quicktask.AppDialog$$ExternalSyntheticLambda3
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).create();
        create.show();
        Window window = create.getWindow();
        if (window == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        decorView.setLayoutDirection(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void list$lambda$2(Function1 function1, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        function1.invoke(Integer.valueOf(i));
    }

    public final void message(Context ctx, String title, String body) {
        View decorView;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(body, "body");
        AlertDialog create = new AlertDialog.Builder(ctx, R.style.AppDialogTheme).setTitle(title).setMessage(body).setPositiveButton("تمام", new DialogInterface.OnClickListener() { // from class: me.skepr.quicktask.AppDialog$$ExternalSyntheticLambda6
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).create();
        create.show();
        Window window = create.getWindow();
        if (window == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        decorView.setLayoutDirection(1);
    }

    public final void input(Context ctx, String title, String hint, final Function1<? super String, Unit> onText) {
        View decorView;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(hint, "hint");
        Intrinsics.checkNotNullParameter(onText, "onText");
        final EditText editText = new EditText(ctx);
        editText.setHint(hint);
        editText.setTextColor(ctx.getColor(R.color.text));
        editText.setHintTextColor(ctx.getColor(R.color.text_muted));
        editText.setPadding(48, 32, 48, 32);
        AlertDialog create = new AlertDialog.Builder(ctx, R.style.AppDialogTheme).setTitle(title).setView(editText).setPositiveButton("تمام", new DialogInterface.OnClickListener() { // from class: me.skepr.quicktask.AppDialog$$ExternalSyntheticLambda4
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                AppDialog.input$lambda$5(onText, editText, dialogInterface, i);
            }
        }).setNegativeButton("إلغاء", new DialogInterface.OnClickListener() { // from class: me.skepr.quicktask.AppDialog$$ExternalSyntheticLambda5
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).create();
        create.show();
        Window window = create.getWindow();
        if (window == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        decorView.setLayoutDirection(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void input$lambda$5(Function1 function1, EditText editText, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        function1.invoke(editText.getText().toString());
    }
}
