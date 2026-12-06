package com.google.android.material.internal;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodManager;
import androidx.core.view.AbstractC1099b0;
import androidx.core.view.I;
import androidx.core.view.L0;
import androidx.core.view.m1;
import io.sentry.SentryLockReason;

/* JADX INFO: loaded from: classes2.dex */
public abstract class n {

    class a implements I {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f22602a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d f22603b;

        a(c cVar, d dVar) {
            this.f22602a = cVar;
            this.f22603b = dVar;
        }

        @Override // androidx.core.view.I
        public L0 b(View view, L0 l10) {
            return this.f22602a.a(view, l10, new d(this.f22603b));
        }
    }

    class b implements View.OnAttachStateChangeListener {
        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            view.removeOnAttachStateChangeListener(this);
            AbstractC1099b0.k0(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    public interface c {
        L0 a(View view, L0 l10, d dVar);
    }

    public static void b(View view, c cVar) {
        AbstractC1099b0.B0(view, new a(cVar, new d(AbstractC1099b0.E(view), view.getPaddingTop(), AbstractC1099b0.D(view), view.getPaddingBottom())));
        j(view);
    }

    public static float c(Context context, int i10) {
        return TypedValue.applyDimension(1, i10, context.getResources().getDisplayMetrics());
    }

    public static Integer d(View view) {
        ColorStateList colorStateListF = com.google.android.material.drawable.d.f(view.getBackground());
        if (colorStateListF != null) {
            return Integer.valueOf(colorStateListF.getDefaultColor());
        }
        return null;
    }

    private static InputMethodManager e(View view) {
        return (InputMethodManager) androidx.core.content.c.i(view.getContext(), InputMethodManager.class);
    }

    public static float f(View view) {
        float fU = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            fU += AbstractC1099b0.u((View) parent);
        }
        return fU;
    }

    public static void g(View view, boolean z10) {
        m1 m1VarK;
        if (z10 && (m1VarK = AbstractC1099b0.K(view)) != null) {
            m1VarK.c(L0.n.b());
            return;
        }
        InputMethodManager inputMethodManagerE = e(view);
        if (inputMethodManagerE != null) {
            inputMethodManagerE.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public static boolean h(View view) {
        return AbstractC1099b0.z(view) == 1;
    }

    public static PorterDuff.Mode i(int i10, PorterDuff.Mode mode) {
        if (i10 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i10 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i10 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i10) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case SentryLockReason.ANY /* 15 */:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    public static void j(View view) {
        if (AbstractC1099b0.R(view)) {
            AbstractC1099b0.k0(view);
        } else {
            view.addOnAttachStateChangeListener(new b());
        }
    }

    public static void k(final View view, final boolean z10) {
        view.requestFocus();
        view.post(new Runnable() { // from class: com.google.android.material.internal.m
            @Override // java.lang.Runnable
            public final void run() {
                n.l(view, z10);
            }
        });
    }

    public static void l(View view, boolean z10) {
        m1 m1VarK;
        if (!z10 || (m1VarK = AbstractC1099b0.K(view)) == null) {
            e(view).showSoftInput(view, 1);
        } else {
            m1VarK.g(L0.n.b());
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f22604a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f22605b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f22606c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f22607d;

        public d(int i10, int i11, int i12, int i13) {
            this.f22604a = i10;
            this.f22605b = i11;
            this.f22606c = i12;
            this.f22607d = i13;
        }

        public d(d dVar) {
            this.f22604a = dVar.f22604a;
            this.f22605b = dVar.f22605b;
            this.f22606c = dVar.f22606c;
            this.f22607d = dVar.f22607d;
        }
    }
}
