package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.facebook.react.views.text.internal.span.SetSpanOperation;

/* JADX INFO: renamed from: androidx.appcompat.app.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class DialogInterfaceC1070c extends r implements DialogInterface {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final AlertController f10774f;

    /* JADX INFO: renamed from: androidx.appcompat.app.c$a */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AlertController.b f10775a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f10776b;

        public a(Context context) {
            this(context, DialogInterfaceC1070c.j(context, 0));
        }

        public a a(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f10775a;
            bVar.f10711w = listAdapter;
            bVar.f10712x = onClickListener;
            return this;
        }

        public a b(View view) {
            this.f10775a.f10695g = view;
            return this;
        }

        public a c(Drawable drawable) {
            this.f10775a.f10692d = drawable;
            return this;
        }

        public DialogInterfaceC1070c create() {
            DialogInterfaceC1070c dialogInterfaceC1070c = new DialogInterfaceC1070c(this.f10775a.f10689a, this.f10776b);
            this.f10775a.a(dialogInterfaceC1070c.f10774f);
            dialogInterfaceC1070c.setCancelable(this.f10775a.f10706r);
            if (this.f10775a.f10706r) {
                dialogInterfaceC1070c.setCanceledOnTouchOutside(true);
            }
            dialogInterfaceC1070c.setOnCancelListener(this.f10775a.f10707s);
            dialogInterfaceC1070c.setOnDismissListener(this.f10775a.f10708t);
            DialogInterface.OnKeyListener onKeyListener = this.f10775a.f10709u;
            if (onKeyListener != null) {
                dialogInterfaceC1070c.setOnKeyListener(onKeyListener);
            }
            return dialogInterfaceC1070c;
        }

        public a d(CharSequence[] charSequenceArr, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f10775a;
            bVar.f10710v = charSequenceArr;
            bVar.f10712x = onClickListener;
            return this;
        }

        public a e(CharSequence charSequence) {
            this.f10775a.f10696h = charSequence;
            return this;
        }

        public a f(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f10775a;
            bVar.f10700l = charSequence;
            bVar.f10702n = onClickListener;
            return this;
        }

        public a g(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f10775a;
            bVar.f10703o = charSequence;
            bVar.f10705q = onClickListener;
            return this;
        }

        public Context getContext() {
            return this.f10775a.f10689a;
        }

        public a h(DialogInterface.OnKeyListener onKeyListener) {
            this.f10775a.f10709u = onKeyListener;
            return this;
        }

        public a i(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f10775a;
            bVar.f10697i = charSequence;
            bVar.f10699k = onClickListener;
            return this;
        }

        public a j(ListAdapter listAdapter, int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f10775a;
            bVar.f10711w = listAdapter;
            bVar.f10712x = onClickListener;
            bVar.f10682I = i10;
            bVar.f10681H = true;
            return this;
        }

        public a setNegativeButton(int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f10775a;
            bVar.f10700l = bVar.f10689a.getText(i10);
            this.f10775a.f10702n = onClickListener;
            return this;
        }

        public a setPositiveButton(int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f10775a;
            bVar.f10697i = bVar.f10689a.getText(i10);
            this.f10775a.f10699k = onClickListener;
            return this;
        }

        public a setTitle(CharSequence charSequence) {
            this.f10775a.f10694f = charSequence;
            return this;
        }

        public a setView(View view) {
            AlertController.b bVar = this.f10775a;
            bVar.f10714z = view;
            bVar.f10713y = 0;
            bVar.f10678E = false;
            return this;
        }

        public a(Context context, int i10) {
            this.f10775a = new AlertController.b(new ContextThemeWrapper(context, DialogInterfaceC1070c.j(context, i10)));
            this.f10776b = i10;
        }
    }

    protected DialogInterfaceC1070c(Context context, int i10) {
        super(context, j(context, i10));
        this.f10774f = new AlertController(getContext(), this, getWindow());
    }

    static int j(Context context, int i10) {
        if (((i10 >>> 24) & SetSpanOperation.SPAN_MAX_PRIORITY) >= 1) {
            return i10;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(p098h.a.f28863l, typedValue, true);
        return typedValue.resourceId;
    }

    public ListView i() {
        return this.f10774f.d();
    }

    @Override // androidx.appcompat.app.r, androidx.activity.q, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f10774f.e();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (this.f10774f.f(i10, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        if (this.f10774f.g(i10, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i10, keyEvent);
    }

    @Override // androidx.appcompat.app.r, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.f10774f.p(charSequence);
    }
}
