package com.google.android.material.bottomsheet;

import G6.k;
import M.A;
import M.D;
import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.RoundedCorner;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.AbstractC1099b0;
import androidx.core.view.L0;
import com.google.android.material.internal.n;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import p210p6.i;
import p210p6.j;

/* JADX INFO: loaded from: classes2.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.c {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final int f21969i0 = i.f34103d;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f21970A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final h f21971B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private ValueAnimator f21972C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    int f21973D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    int f21974E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    int f21975F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    float f21976G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    int f21977H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    float f21978I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    boolean f21979J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private boolean f21980K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private boolean f21981L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    int f21982M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    int f21983N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    androidx.customview.widget.c f21984O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private boolean f21985P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private int f21986Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private boolean f21987R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private float f21988S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private int f21989T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    int f21990U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    int f21991V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    WeakReference f21992W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    WeakReference f21993X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    WeakReference f21994Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private final ArrayList f21995Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f21996a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private VelocityTracker f21997a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f21998b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    B6.b f21999b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f22000c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    int f22001c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f22002d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private int f22003d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f22004e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    boolean f22005e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f22006f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private Map f22007f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f22008g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    final SparseIntArray f22009g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f22010h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final androidx.customview.widget.c.AbstractC0245c f22011h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f22012i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private G6.g f22013j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ColorStateList f22014k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f22015l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f22016m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f22017n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f22018o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f22019p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f22020q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f22021r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f22022s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f22023t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f22024u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f22025v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f22026w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f22027x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f22028y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private k f22029z;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f22030a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f22031b;

        a(View view, int i10) {
            this.f22030a = view;
            this.f22031b = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            BottomSheetBehavior.this.b1(this.f22030a, this.f22031b, false);
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (BottomSheetBehavior.this.f22013j != null) {
                BottomSheetBehavior.this.f22013j.W(fFloatValue);
            }
        }
    }

    class c implements n.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f22034a;

        c(boolean z10) {
            this.f22034a = z10;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0080  */
        /* JADX WARN: Code duplicated, block: B:33:0x00a3  */
        @Override // com.google.android.material.internal.n.c
        public L0 a(View view, L0 l10, n.d dVar) {
            boolean z10;
            C.d dVarF = l10.f(L0.n.g());
            C.d dVarF2 = l10.f(L0.n.d());
            BottomSheetBehavior.this.f22027x = dVarF.f901b;
            boolean zH = n.h(view);
            int paddingBottom = view.getPaddingBottom();
            int paddingLeft = view.getPaddingLeft();
            int paddingRight = view.getPaddingRight();
            if (BottomSheetBehavior.this.f22019p) {
                BottomSheetBehavior.this.f22026w = l10.i();
                paddingBottom = dVar.f22607d + BottomSheetBehavior.this.f22026w;
            }
            if (BottomSheetBehavior.this.f22020q) {
                paddingLeft = (zH ? dVar.f22606c : dVar.f22604a) + dVarF.f900a;
            }
            if (BottomSheetBehavior.this.f22021r) {
                paddingRight = (zH ? dVar.f22604a : dVar.f22606c) + dVarF.f902c;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            boolean z11 = true;
            if (BottomSheetBehavior.this.f22023t) {
                int i10 = marginLayoutParams.leftMargin;
                int i11 = dVarF.f900a;
                if (i10 != i11) {
                    marginLayoutParams.leftMargin = i11;
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            if (BottomSheetBehavior.this.f22024u) {
                int i12 = marginLayoutParams.rightMargin;
                int i13 = dVarF.f902c;
                if (i12 != i13) {
                    marginLayoutParams.rightMargin = i13;
                    z10 = true;
                }
            }
            if (BottomSheetBehavior.this.f22025v) {
                int i14 = marginLayoutParams.topMargin;
                int i15 = dVarF.f901b;
                if (i14 != i15) {
                    marginLayoutParams.topMargin = i15;
                } else {
                    z11 = z10;
                }
            } else {
                z11 = z10;
            }
            if (z11) {
                view.setLayoutParams(marginLayoutParams);
            }
            view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
            if (this.f22034a) {
                BottomSheetBehavior.this.f22017n = dVarF2.f903d;
            }
            if (!BottomSheetBehavior.this.f22019p && !this.f22034a) {
                return l10;
            }
            BottomSheetBehavior.this.g1(false);
            return l10;
        }
    }

    class d extends androidx.customview.widget.c.AbstractC0245c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f22036a;

        d() {
        }

        private boolean n(View view) {
            int top = view.getTop();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return top > (bottomSheetBehavior.f21991V + bottomSheetBehavior.n0()) / 2;
        }

        @Override // androidx.customview.widget.c.AbstractC0245c
        public int a(View view, int i10, int i11) {
            return view.getLeft();
        }

        @Override // androidx.customview.widget.c.AbstractC0245c
        public int b(View view, int i10, int i11) {
            return G.a.b(i10, BottomSheetBehavior.this.n0(), e(view));
        }

        @Override // androidx.customview.widget.c.AbstractC0245c
        public int e(View view) {
            return BottomSheetBehavior.this.f0() ? BottomSheetBehavior.this.f21991V : BottomSheetBehavior.this.f21977H;
        }

        @Override // androidx.customview.widget.c.AbstractC0245c
        public void j(int i10) {
            if (i10 == 1 && BottomSheetBehavior.this.f21981L) {
                BottomSheetBehavior.this.U0(1);
            }
        }

        @Override // androidx.customview.widget.c.AbstractC0245c
        public void k(View view, int i10, int i11, int i12, int i13) {
            BottomSheetBehavior.this.k0(i11);
        }

        /* JADX WARN: Code duplicated, block: B:39:0x00ad  */
        /* JADX WARN: Code duplicated, block: B:6:0x0010  */
        @Override // androidx.customview.widget.c.AbstractC0245c
        public void l(View view, float f10, float f11) {
            int i10 = 6;
            if (f11 >= 0.0f) {
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.f21979J && bottomSheetBehavior.Y0(view, f11)) {
                    if ((Math.abs(f10) < Math.abs(f11) && f11 > BottomSheetBehavior.this.f22004e) || n(view)) {
                        i10 = 5;
                    } else if (BottomSheetBehavior.this.f21998b || Math.abs(view.getTop() - BottomSheetBehavior.this.n0()) < Math.abs(view.getTop() - BottomSheetBehavior.this.f21975F)) {
                        i10 = 3;
                    }
                } else if (f11 == 0.0f || Math.abs(f10) > Math.abs(f11)) {
                    int top = view.getTop();
                    if (!BottomSheetBehavior.this.f21998b) {
                        BottomSheetBehavior bottomSheetBehavior2 = BottomSheetBehavior.this;
                        int i11 = bottomSheetBehavior2.f21975F;
                        if (top < i11) {
                            if (top < Math.abs(top - bottomSheetBehavior2.f21977H)) {
                                i10 = 3;
                            } else if (BottomSheetBehavior.this.Z0()) {
                                i10 = 4;
                            }
                        } else if (Math.abs(top - i11) >= Math.abs(top - BottomSheetBehavior.this.f21977H) || BottomSheetBehavior.this.Z0()) {
                            i10 = 4;
                        }
                    } else if (Math.abs(top - BottomSheetBehavior.this.f21974E) < Math.abs(top - BottomSheetBehavior.this.f21977H)) {
                        i10 = 3;
                    } else {
                        i10 = 4;
                    }
                } else if (BottomSheetBehavior.this.f21998b) {
                    i10 = 4;
                } else {
                    int top2 = view.getTop();
                    if (Math.abs(top2 - BottomSheetBehavior.this.f21975F) >= Math.abs(top2 - BottomSheetBehavior.this.f21977H) || BottomSheetBehavior.this.Z0()) {
                        i10 = 4;
                    }
                }
            } else if (BottomSheetBehavior.this.f21998b) {
                i10 = 3;
            } else {
                int top3 = view.getTop();
                long jCurrentTimeMillis = System.currentTimeMillis() - this.f22036a;
                if (BottomSheetBehavior.this.Z0()) {
                    BottomSheetBehavior bottomSheetBehavior3 = BottomSheetBehavior.this;
                    if (!bottomSheetBehavior3.W0(jCurrentTimeMillis, (top3 * 100.0f) / bottomSheetBehavior3.f21991V)) {
                        i10 = 4;
                    }
                } else if (top3 <= BottomSheetBehavior.this.f21975F) {
                }
                i10 = 3;
            }
            BottomSheetBehavior bottomSheetBehavior4 = BottomSheetBehavior.this;
            bottomSheetBehavior4.b1(view, i10, bottomSheetBehavior4.a1());
        }

        @Override // androidx.customview.widget.c.AbstractC0245c
        public boolean m(View view, int i10) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            int i11 = bottomSheetBehavior.f21982M;
            if (i11 == 1 || bottomSheetBehavior.f22005e0) {
                return false;
            }
            if (i11 == 3 && bottomSheetBehavior.f22001c0 == i10) {
                WeakReference weakReference = bottomSheetBehavior.f21994Y;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && view2.canScrollVertically(-1)) {
                    return false;
                }
            }
            this.f22036a = System.currentTimeMillis();
            WeakReference weakReference2 = BottomSheetBehavior.this.f21992W;
            return weakReference2 != null && weakReference2.get() == view;
        }
    }

    class e implements D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f22038a;

        e(int i10) {
            this.f22038a = i10;
        }

        @Override // M.D
        public boolean a(View view, D.a aVar) {
            BottomSheetBehavior.this.T0(this.f22038a);
            return true;
        }
    }

    public static abstract class f {
        void a(View view) {
        }

        public abstract void b(View view, float f10);

        public abstract void c(View view, int i10);
    }

    public BottomSheetBehavior() {
        this.f21996a = 0;
        this.f21998b = true;
        this.f22000c = false;
        this.f22015l = -1;
        this.f22016m = -1;
        this.f21971B = new h(this, null);
        this.f21976G = 0.5f;
        this.f21978I = -1.0f;
        this.f21981L = true;
        this.f21982M = 4;
        this.f21983N = 4;
        this.f21988S = 0.1f;
        this.f21995Z = new ArrayList();
        this.f22003d0 = -1;
        this.f22009g0 = new SparseIntArray();
        this.f22011h0 = new d();
    }

    private void C0(View view, A.a aVar, int i10) {
        AbstractC1099b0.j0(view, aVar, null, h0(i10));
    }

    private void D0() {
        this.f22001c0 = -1;
        this.f22003d0 = -1;
        VelocityTracker velocityTracker = this.f21997a0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f21997a0 = null;
        }
    }

    private void E0(g gVar) {
        int i10 = this.f21996a;
        if (i10 == 0) {
            return;
        }
        if (i10 == -1 || (i10 & 1) == 1) {
            this.f22006f = gVar.f22041d;
        }
        if (i10 == -1 || (i10 & 2) == 2) {
            this.f21998b = gVar.f22042e;
        }
        if (i10 == -1 || (i10 & 4) == 4) {
            this.f21979J = gVar.f22043f;
        }
        if (i10 == -1 || (i10 & 8) == 8) {
            this.f21980K = gVar.f22044g;
        }
    }

    private void F0(View view, Runnable runnable) {
        if (z0(view)) {
            view.post(runnable);
        } else {
            runnable.run();
        }
    }

    private void V0(View view) {
        boolean z10 = (Build.VERSION.SDK_INT < 29 || w0() || this.f22008g) ? false : true;
        if (this.f22019p || this.f22020q || this.f22021r || this.f22023t || this.f22024u || this.f22025v || z10) {
            n.b(view, new c(z10));
        }
    }

    private int X(View view, int i10, int i11) {
        return AbstractC1099b0.c(view, view.getResources().getString(i10), h0(i11));
    }

    private boolean X0() {
        if (this.f21984O != null) {
            return this.f21981L || this.f21982M == 1;
        }
        return false;
    }

    private void Z() {
        int iD0 = d0();
        if (this.f21998b) {
            this.f21977H = Math.max(this.f21991V - iD0, this.f21974E);
        } else {
            this.f21977H = this.f21991V - iD0;
        }
    }

    private float a0(float f10, RoundedCorner roundedCorner) {
        if (roundedCorner != null) {
            float radius = roundedCorner.getRadius();
            if (radius > 0.0f && f10 > 0.0f) {
                return radius / f10;
            }
        }
        return 0.0f;
    }

    private void b0() {
        this.f21975F = (int) (this.f21991V * (1.0f - this.f21976G));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b1(View view, int i10, boolean z10) {
        int iS0 = s0(i10);
        androidx.customview.widget.c cVar = this.f21984O;
        if (cVar == null || (!z10 ? cVar.Q(view, view.getLeft(), iS0) : cVar.O(view.getLeft(), iS0))) {
            U0(i10);
            return;
        }
        U0(2);
        e1(i10, true);
        this.f21971B.c(i10);
    }

    private float c0() {
        WeakReference weakReference;
        WindowInsets rootWindowInsets;
        if (this.f22013j == null || (weakReference = this.f21992W) == null || weakReference.get() == null || Build.VERSION.SDK_INT < 31) {
            return 0.0f;
        }
        View view = (View) this.f21992W.get();
        if (!u0() || (rootWindowInsets = view.getRootWindowInsets()) == null) {
            return 0.0f;
        }
        return Math.max(a0(this.f22013j.E(), rootWindowInsets.getRoundedCorner(0)), a0(this.f22013j.F(), rootWindowInsets.getRoundedCorner(1)));
    }

    private void c1() {
        WeakReference weakReference = this.f21992W;
        if (weakReference != null) {
            d1((View) weakReference.get(), 0);
        }
        WeakReference weakReference2 = this.f21993X;
        if (weakReference2 != null) {
            d1((View) weakReference2.get(), 1);
        }
    }

    private int d0() {
        int i10;
        if (this.f22008g) {
            return Math.min(Math.max(this.f22010h, this.f21991V - ((this.f21990U * 9) / 16)), this.f21989T) + this.f22026w;
        }
        return (this.f22018o || this.f22019p || (i10 = this.f22017n) <= 0) ? this.f22006f + this.f22026w : Math.max(this.f22006f, i10 + this.f22012i);
    }

    private void d1(View view, int i10) {
        if (view == null) {
            return;
        }
        g0(view, i10);
        if (!this.f21998b && this.f21982M != 6) {
            this.f22009g0.put(i10, X(view, p210p6.h.f34074a, 6));
        }
        if (this.f21979J && y0() && this.f21982M != 5) {
            C0(view, A.a.f4638y, 5);
        }
        int i11 = this.f21982M;
        if (i11 == 3) {
            C0(view, A.a.f4637x, this.f21998b ? 4 : 6);
            return;
        }
        if (i11 == 4) {
            C0(view, A.a.f4636w, this.f21998b ? 3 : 6);
        } else {
            if (i11 != 6) {
                return;
            }
            C0(view, A.a.f4637x, 4);
            C0(view, A.a.f4636w, 3);
        }
    }

    private float e0(int i10) {
        float f10;
        float fN0;
        int i11 = this.f21977H;
        if (i10 > i11 || i11 == n0()) {
            int i12 = this.f21977H;
            f10 = i12 - i10;
            fN0 = this.f21991V - i12;
        } else {
            int i13 = this.f21977H;
            f10 = i13 - i10;
            fN0 = i13 - n0();
        }
        return f10 / fN0;
    }

    private void e1(int i10, boolean z10) {
        boolean zV0;
        ValueAnimator valueAnimator;
        if (i10 == 2 || this.f21970A == (zV0 = v0()) || this.f22013j == null) {
            return;
        }
        this.f21970A = zV0;
        if (!z10 || (valueAnimator = this.f21972C) == null) {
            ValueAnimator valueAnimator2 = this.f21972C;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.f21972C.cancel();
            }
            this.f22013j.W(this.f21970A ? c0() : 1.0f);
            return;
        }
        if (valueAnimator.isRunning()) {
            this.f21972C.reverse();
        } else {
            this.f21972C.setFloatValues(this.f22013j.w(), zV0 ? c0() : 1.0f);
            this.f21972C.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean f0() {
        return x0() && y0();
    }

    private void f1(boolean z10) {
        Map map;
        WeakReference weakReference = this.f21992W;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = ((View) weakReference.get()).getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z10) {
                if (this.f22007f0 != null) {
                    return;
                } else {
                    this.f22007f0 = new HashMap(childCount);
                }
            }
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = coordinatorLayout.getChildAt(i10);
                if (childAt != this.f21992W.get()) {
                    if (z10) {
                        this.f22007f0.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        if (this.f22000c) {
                            AbstractC1099b0.w0(childAt, 4);
                        }
                    } else if (this.f22000c && (map = this.f22007f0) != null && map.containsKey(childAt)) {
                        AbstractC1099b0.w0(childAt, ((Integer) this.f22007f0.get(childAt)).intValue());
                    }
                }
            }
            if (!z10) {
                this.f22007f0 = null;
            } else if (this.f22000c) {
                ((View) this.f21992W.get()).sendAccessibilityEvent(8);
            }
        }
    }

    private void g0(View view, int i10) {
        if (view == null) {
            return;
        }
        AbstractC1099b0.h0(view, 524288);
        AbstractC1099b0.h0(view, 262144);
        AbstractC1099b0.h0(view, 1048576);
        int i11 = this.f22009g0.get(i10, -1);
        if (i11 != -1) {
            AbstractC1099b0.h0(view, i11);
            this.f22009g0.delete(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g1(boolean z10) {
        View view;
        if (this.f21992W != null) {
            Z();
            if (this.f21982M != 4 || (view = (View) this.f21992W.get()) == null) {
                return;
            }
            if (z10) {
                T0(4);
            } else {
                view.requestLayout();
            }
        }
    }

    private D h0(int i10) {
        return new e(i10);
    }

    private void i0(Context context) {
        if (this.f22029z == null) {
            return;
        }
        G6.g gVar = new G6.g(this.f22029z);
        this.f22013j = gVar;
        gVar.L(context);
        ColorStateList colorStateList = this.f22014k;
        if (colorStateList != null) {
            this.f22013j.V(colorStateList);
            return;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
        this.f22013j.setTint(typedValue.data);
    }

    private void j0() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(c0(), 1.0f);
        this.f21972C = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.f21972C.addUpdateListener(new b());
    }

    private int m0(int i10, int i11, int i12, int i13) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, i11, i13);
        if (i12 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i12), 1073741824);
        }
        if (size != 0) {
            i12 = Math.min(size, i12);
        }
        return View.MeasureSpec.makeMeasureSpec(i12, androidx.customview.widget.a.INVALID_ID);
    }

    private int s0(int i10) {
        if (i10 == 3) {
            return n0();
        }
        if (i10 == 4) {
            return this.f21977H;
        }
        if (i10 == 5) {
            return this.f21991V;
        }
        if (i10 == 6) {
            return this.f21975F;
        }
        throw new IllegalArgumentException("Invalid state to get top offset: " + i10);
    }

    private float t0() {
        VelocityTracker velocityTracker = this.f21997a0;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(1000, this.f22002d);
        return this.f21997a0.getYVelocity(this.f22001c0);
    }

    private boolean u0() {
        WeakReference weakReference = this.f21992W;
        if (weakReference != null && weakReference.get() != null) {
            int[] iArr = new int[2];
            ((View) this.f21992W.get()).getLocationOnScreen(iArr);
            if (iArr[1] == 0) {
                return true;
            }
        }
        return false;
    }

    private boolean v0() {
        if (this.f21982M == 3) {
            return this.f22028y || u0();
        }
        return false;
    }

    private boolean z0(View view) {
        ViewParent parent = view.getParent();
        return parent != null && parent.isLayoutRequested() && AbstractC1099b0.R(view);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean A(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i10, int i11) {
        this.f21986Q = 0;
        this.f21987R = false;
        return (i10 & 2) != 0;
    }

    public boolean A0() {
        return true;
    }

    public void B0(f fVar) {
        this.f21995Z.remove(fVar);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0092  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a9  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void C(CoordinatorLayout coordinatorLayout, View view, View view2, int i10) {
        WeakReference weakReference;
        int i11 = 3;
        if (view.getTop() == n0()) {
            U0(3);
            return;
        }
        if (!A0() || ((weakReference = this.f21994Y) != null && view2 == weakReference.get() && this.f21987R)) {
            if (this.f21986Q > 0) {
                if (!this.f21998b && view.getTop() > this.f21975F) {
                    i11 = 6;
                }
            } else if (this.f21979J && Y0(view, t0())) {
                i11 = 5;
            } else if (this.f21986Q == 0) {
                int top = view.getTop();
                if (!this.f21998b) {
                    int i12 = this.f21975F;
                    if (top < i12) {
                        if (top >= Math.abs(top - this.f21977H)) {
                            if (Z0()) {
                                i11 = 4;
                            } else {
                                i11 = 6;
                            }
                        }
                    } else if (Math.abs(top - i12) < Math.abs(top - this.f21977H)) {
                        i11 = 6;
                    } else {
                        i11 = 4;
                    }
                } else if (Math.abs(top - this.f21974E) >= Math.abs(top - this.f21977H)) {
                    i11 = 4;
                }
            } else {
                if (!this.f21998b) {
                    int top2 = view.getTop();
                    if (Math.abs(top2 - this.f21975F) < Math.abs(top2 - this.f21977H)) {
                        i11 = 6;
                    }
                }
                i11 = 4;
            }
            b1(view, i11, false);
            this.f21987R = false;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f21982M == 1 && actionMasked == 0) {
            return true;
        }
        if (X0()) {
            this.f21984O.F(motionEvent);
        }
        if (actionMasked == 0) {
            D0();
        }
        if (this.f21997a0 == null) {
            this.f21997a0 = VelocityTracker.obtain();
        }
        this.f21997a0.addMovement(motionEvent);
        if (X0() && actionMasked == 2 && !this.f21985P && Math.abs(this.f22003d0 - motionEvent.getY()) > this.f21984O.z()) {
            this.f21984O.b(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.f21985P;
    }

    public void G0(boolean z10) {
        this.f21981L = z10;
    }

    public void H0(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("offset must be greater than or equal to 0");
        }
        this.f21973D = i10;
        e1(this.f21982M, true);
    }

    public void I0(boolean z10) {
        if (this.f21998b == z10) {
            return;
        }
        this.f21998b = z10;
        if (this.f21992W != null) {
            Z();
        }
        U0((this.f21998b && this.f21982M == 6) ? 3 : this.f21982M);
        e1(this.f21982M, true);
        c1();
    }

    public void J0(boolean z10) {
        this.f22018o = z10;
    }

    public void K0(float f10) {
        if (f10 <= 0.0f || f10 >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.f21976G = f10;
        if (this.f21992W != null) {
            b0();
        }
    }

    public void L0(boolean z10) {
        if (this.f21979J != z10) {
            this.f21979J = z10;
            if (!z10 && this.f21982M == 5) {
                T0(4);
            }
            c1();
        }
    }

    public void M0(int i10) {
        this.f22016m = i10;
    }

    public void N0(int i10) {
        this.f22015l = i10;
    }

    public void O0(int i10) {
        P0(i10, false);
    }

    public final void P0(int i10, boolean z10) {
        if (i10 == -1) {
            if (this.f22008g) {
                return;
            } else {
                this.f22008g = true;
            }
        } else {
            if (!this.f22008g && this.f22006f == i10) {
                return;
            }
            this.f22008g = false;
            this.f22006f = Math.max(0, i10);
        }
        g1(z10);
    }

    public void Q0(int i10) {
        this.f21996a = i10;
    }

    public void R0(int i10) {
        this.f22004e = i10;
    }

    public void S0(boolean z10) {
        this.f21980K = z10;
    }

    public void T0(int i10) {
        if (i10 == 1 || i10 == 2) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("STATE_");
            sb2.append(i10 == 1 ? "DRAGGING" : "SETTLING");
            sb2.append(" should not be set externally.");
            throw new IllegalArgumentException(sb2.toString());
        }
        if (!this.f21979J && i10 == 5) {
            Log.w("BottomSheetBehavior", "Cannot set state: " + i10);
            return;
        }
        int i11 = (i10 == 6 && this.f21998b && s0(i10) <= this.f21974E) ? 3 : i10;
        WeakReference weakReference = this.f21992W;
        if (weakReference == null || weakReference.get() == null) {
            U0(i10);
        } else {
            View view = (View) this.f21992W.get();
            F0(view, new a(view, i11));
        }
    }

    void U0(int i10) {
        View view;
        if (this.f21982M == i10) {
            return;
        }
        this.f21982M = i10;
        if (i10 == 4 || i10 == 3 || i10 == 6 || (this.f21979J && i10 == 5)) {
            this.f21983N = i10;
        }
        WeakReference weakReference = this.f21992W;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        if (i10 == 3) {
            f1(true);
        } else if (i10 == 6 || i10 == 5 || i10 == 4) {
            f1(false);
        }
        e1(i10, true);
        for (int i11 = 0; i11 < this.f21995Z.size(); i11++) {
            ((f) this.f21995Z.get(i11)).c(view, i10);
        }
        c1();
    }

    public boolean W0(long j10, float f10) {
        return false;
    }

    public void Y(f fVar) {
        if (this.f21995Z.contains(fVar)) {
            return;
        }
        this.f21995Z.add(fVar);
    }

    boolean Y0(View view, float f10) {
        if (this.f21980K) {
            return true;
        }
        if (y0() && view.getTop() >= this.f21977H) {
            return Math.abs((((float) view.getTop()) + (f10 * this.f21988S)) - ((float) this.f21977H)) / ((float) d0()) > 0.5f;
        }
        return false;
    }

    public boolean Z0() {
        return false;
    }

    public boolean a1() {
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void g(CoordinatorLayout.f fVar) {
        super.g(fVar);
        this.f21992W = null;
        this.f21984O = null;
        this.f21999b0 = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void j() {
        super.j();
        this.f21992W = null;
        this.f21984O = null;
        this.f21999b0 = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        int i10;
        androidx.customview.widget.c cVar;
        if (!view.isShown() || !this.f21981L) {
            this.f21985P = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            D0();
        }
        if (this.f21997a0 == null) {
            this.f21997a0 = VelocityTracker.obtain();
        }
        this.f21997a0.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x10 = (int) motionEvent.getX();
            this.f22003d0 = (int) motionEvent.getY();
            if (this.f21982M != 2) {
                WeakReference weakReference = this.f21994Y;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && coordinatorLayout.w(view2, x10, this.f22003d0)) {
                    this.f22001c0 = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.f22005e0 = true;
                }
            }
            this.f21985P = this.f22001c0 == -1 && !coordinatorLayout.w(view, x10, this.f22003d0);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f22005e0 = false;
            this.f22001c0 = -1;
            if (this.f21985P) {
                this.f21985P = false;
                return false;
            }
        }
        if (!this.f21985P && (cVar = this.f21984O) != null && cVar.P(motionEvent)) {
            return true;
        }
        WeakReference weakReference2 = this.f21994Y;
        View view3 = weakReference2 != null ? (View) weakReference2.get() : null;
        return (actionMasked != 2 || view3 == null || this.f21985P || this.f21982M == 1 || coordinatorLayout.w(view3, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.f21984O == null || (i10 = this.f22003d0) == -1 || Math.abs(((float) i10) - motionEvent.getY()) <= ((float) this.f21984O.z())) ? false : true;
    }

    void k0(int i10) {
        View view = (View) this.f21992W.get();
        if (view == null || this.f21995Z.isEmpty()) {
            return;
        }
        float fE0 = e0(i10);
        for (int i11 = 0; i11 < this.f21995Z.size(); i11++) {
            ((f) this.f21995Z.get(i11)).b(view, fE0);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i10) {
        if (AbstractC1099b0.w(coordinatorLayout) && !AbstractC1099b0.w(view)) {
            view.setFitsSystemWindows(true);
        }
        if (this.f21992W == null) {
            this.f22010h = coordinatorLayout.getResources().getDimensionPixelSize(p210p6.c.f33946b);
            V0(view);
            AbstractC1099b0.I0(view, new com.google.android.material.bottomsheet.a(view));
            this.f21992W = new WeakReference(view);
            this.f21999b0 = new B6.b(view);
            G6.g gVar = this.f22013j;
            if (gVar != null) {
                AbstractC1099b0.r0(view, gVar);
                G6.g gVar2 = this.f22013j;
                float fU = this.f21978I;
                if (fU == -1.0f) {
                    fU = AbstractC1099b0.u(view);
                }
                gVar2.U(fU);
            } else {
                ColorStateList colorStateList = this.f22014k;
                if (colorStateList != null) {
                    AbstractC1099b0.s0(view, colorStateList);
                }
            }
            c1();
            if (AbstractC1099b0.x(view) == 0) {
                AbstractC1099b0.w0(view, 1);
            }
        }
        if (this.f21984O == null) {
            this.f21984O = androidx.customview.widget.c.o(coordinatorLayout, this.f22011h0);
        }
        int top = view.getTop();
        coordinatorLayout.E(view, i10);
        this.f21990U = coordinatorLayout.getWidth();
        this.f21991V = coordinatorLayout.getHeight();
        int height = view.getHeight();
        this.f21989T = height;
        int iMin = this.f21991V;
        int i11 = iMin - height;
        int i12 = this.f22027x;
        if (i11 < i12) {
            if (this.f22022s) {
                int i13 = this.f22016m;
                if (i13 != -1) {
                    iMin = Math.min(iMin, i13);
                }
                this.f21989T = iMin;
            } else {
                int iMin2 = iMin - i12;
                int i14 = this.f22016m;
                if (i14 != -1) {
                    iMin2 = Math.min(iMin2, i14);
                }
                this.f21989T = iMin2;
            }
        }
        this.f21974E = Math.max(0, this.f21991V - this.f21989T);
        b0();
        Z();
        int i15 = this.f21982M;
        if (i15 == 3) {
            AbstractC1099b0.Y(view, n0());
        } else if (i15 == 6) {
            AbstractC1099b0.Y(view, this.f21975F);
        } else if (this.f21979J && i15 == 5) {
            AbstractC1099b0.Y(view, this.f21991V);
        } else if (i15 == 4) {
            AbstractC1099b0.Y(view, this.f21977H);
        } else if (i15 == 1 || i15 == 2) {
            AbstractC1099b0.Y(view, top - view.getTop());
        }
        e1(this.f21982M, false);
        this.f21994Y = new WeakReference(l0(view));
        for (int i16 = 0; i16 < this.f21995Z.size(); i16++) {
            ((f) this.f21995Z.get(i16)).a(view);
        }
        return true;
    }

    View l0(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        if (AbstractC1099b0.T(view)) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View viewL0 = l0(viewGroup.getChildAt(i10));
                if (viewL0 != null) {
                    return viewL0;
                }
            }
        }
        return null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean m(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(m0(i10, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, this.f22015l, marginLayoutParams.width), m0(i12, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, this.f22016m, marginLayoutParams.height));
        return true;
    }

    public int n0() {
        if (this.f21998b) {
            return this.f21974E;
        }
        return Math.max(this.f21973D, this.f22022s ? 0 : this.f22027x);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean o(CoordinatorLayout coordinatorLayout, View view, View view2, float f10, float f11) {
        WeakReference weakReference;
        return A0() && (weakReference = this.f21994Y) != null && view2 == weakReference.get() && (this.f21982M != 3 || super.o(coordinatorLayout, view, view2, f10, f11));
    }

    public float o0() {
        return this.f21976G;
    }

    public int p0() {
        return this.f22016m;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void q(CoordinatorLayout coordinatorLayout, View view, View view2, int i10, int i11, int[] iArr, int i12) {
        if (i12 == 1) {
            return;
        }
        WeakReference weakReference = this.f21994Y;
        View view3 = weakReference != null ? (View) weakReference.get() : null;
        if (!A0() || view2 == view3) {
            int top = view.getTop();
            int i13 = top - i11;
            if (i11 > 0) {
                if (i13 < n0()) {
                    int iN0 = top - n0();
                    iArr[1] = iN0;
                    AbstractC1099b0.Y(view, -iN0);
                    U0(3);
                } else {
                    if (!this.f21981L) {
                        return;
                    }
                    iArr[1] = i11;
                    AbstractC1099b0.Y(view, -i11);
                    U0(1);
                }
            } else if (i11 < 0 && !view2.canScrollVertically(-1)) {
                if (i13 > this.f21977H && !f0()) {
                    int i14 = top - this.f21977H;
                    iArr[1] = i14;
                    AbstractC1099b0.Y(view, -i14);
                    U0(4);
                } else {
                    if (!this.f21981L) {
                        return;
                    }
                    iArr[1] = i11;
                    AbstractC1099b0.Y(view, -i11);
                    U0(1);
                }
            }
            k0(view.getTop());
            this.f21986Q = i11;
            this.f21987R = true;
        }
    }

    public int q0() {
        if (this.f22008g) {
            return -1;
        }
        return this.f22006f;
    }

    public int r0() {
        return this.f21982M;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void t(CoordinatorLayout coordinatorLayout, View view, View view2, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
    }

    public boolean w0() {
        return this.f22018o;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void x(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
        g gVar = (g) parcelable;
        super.x(coordinatorLayout, view, gVar.d());
        E0(gVar);
        int i10 = gVar.f22040c;
        if (i10 == 1 || i10 == 2) {
            this.f21982M = 4;
            this.f21983N = 4;
        } else {
            this.f21982M = i10;
            this.f21983N = i10;
        }
    }

    public boolean x0() {
        return this.f21979J;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public Parcelable y(CoordinatorLayout coordinatorLayout, View view) {
        return new g(super.y(coordinatorLayout, view), this);
    }

    public boolean y0() {
        return true;
    }

    private class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f22045a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f22046b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Runnable f22047c;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                h.this.f22046b = false;
                androidx.customview.widget.c cVar = BottomSheetBehavior.this.f21984O;
                if (cVar != null && cVar.m(true)) {
                    h hVar = h.this;
                    hVar.c(hVar.f22045a);
                    return;
                }
                h hVar2 = h.this;
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.f21982M == 2) {
                    bottomSheetBehavior.U0(hVar2.f22045a);
                }
            }
        }

        private h() {
            this.f22047c = new a();
        }

        void c(int i10) {
            WeakReference weakReference = BottomSheetBehavior.this.f21992W;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            this.f22045a = i10;
            if (this.f22046b) {
                return;
            }
            AbstractC1099b0.f0((View) BottomSheetBehavior.this.f21992W.get(), this.f22047c);
            this.f22046b = true;
        }

        /* synthetic */ h(BottomSheetBehavior bottomSheetBehavior, a aVar) {
            this();
        }
    }

    protected static class g extends R.a {
        public static final Parcelable.Creator<g> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f22040c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f22041d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f22042e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f22043f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f22044g;

        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public g createFromParcel(Parcel parcel) {
                return new g(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public g createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new g(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public g[] newArray(int i10) {
                return new g[i10];
            }
        }

        public g(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f22040c = parcel.readInt();
            this.f22041d = parcel.readInt();
            this.f22042e = parcel.readInt() == 1;
            this.f22043f = parcel.readInt() == 1;
            this.f22044g = parcel.readInt() == 1;
        }

        @Override // R.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f22040c);
            parcel.writeInt(this.f22041d);
            parcel.writeInt(this.f22042e ? 1 : 0);
            parcel.writeInt(this.f22043f ? 1 : 0);
            parcel.writeInt(this.f22044g ? 1 : 0);
        }

        public g(Parcelable parcelable, BottomSheetBehavior bottomSheetBehavior) {
            super(parcelable);
            this.f22040c = bottomSheetBehavior.f21982M;
            this.f22041d = bottomSheetBehavior.f22006f;
            this.f22042e = bottomSheetBehavior.f21998b;
            this.f22043f = bottomSheetBehavior.f21979J;
            this.f22044g = bottomSheetBehavior.f21980K;
        }
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i10;
        super(context, attributeSet);
        this.f21996a = 0;
        this.f21998b = true;
        this.f22000c = false;
        this.f22015l = -1;
        this.f22016m = -1;
        this.f21971B = new h(this, null);
        this.f21976G = 0.5f;
        this.f21978I = -1.0f;
        this.f21981L = true;
        this.f21982M = 4;
        this.f21983N = 4;
        this.f21988S = 0.1f;
        this.f21995Z = new ArrayList();
        this.f22003d0 = -1;
        this.f22009g0 = new SparseIntArray();
        this.f22011h0 = new d();
        this.f22012i = context.getResources().getDimensionPixelSize(p210p6.c.f33938T);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.f34190J);
        if (typedArrayObtainStyledAttributes.hasValue(j.f34222N)) {
            this.f22014k = D6.c.a(context, typedArrayObtainStyledAttributes, j.f34222N);
        }
        if (typedArrayObtainStyledAttributes.hasValue(j.f34372f0)) {
            this.f22029z = k.e(context, attributeSet, p210p6.a.f33889c, f21969i0).m();
        }
        i0(context);
        j0();
        this.f21978I = typedArrayObtainStyledAttributes.getDimension(j.f34214M, -1.0f);
        if (typedArrayObtainStyledAttributes.hasValue(j.f34198K)) {
            N0(typedArrayObtainStyledAttributes.getDimensionPixelSize(j.f34198K, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(j.f34206L)) {
            M0(typedArrayObtainStyledAttributes.getDimensionPixelSize(j.f34206L, -1));
        }
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(j.f34270T);
        if (typedValuePeekValue != null && (i10 = typedValuePeekValue.data) == -1) {
            O0(i10);
        } else {
            O0(typedArrayObtainStyledAttributes.getDimensionPixelSize(j.f34270T, -1));
        }
        L0(typedArrayObtainStyledAttributes.getBoolean(j.f34262S, false));
        J0(typedArrayObtainStyledAttributes.getBoolean(j.f34302X, false));
        I0(typedArrayObtainStyledAttributes.getBoolean(j.f34246Q, true));
        S0(typedArrayObtainStyledAttributes.getBoolean(j.f34294W, false));
        G0(typedArrayObtainStyledAttributes.getBoolean(j.f34230O, true));
        Q0(typedArrayObtainStyledAttributes.getInt(j.f34278U, 0));
        K0(typedArrayObtainStyledAttributes.getFloat(j.f34254R, 0.5f));
        TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(j.f34238P);
        if (typedValuePeekValue2 != null && typedValuePeekValue2.type == 16) {
            H0(typedValuePeekValue2.data);
        } else {
            H0(typedArrayObtainStyledAttributes.getDimensionPixelOffset(j.f34238P, 0));
        }
        R0(typedArrayObtainStyledAttributes.getInt(j.f34286V, 500));
        this.f22019p = typedArrayObtainStyledAttributes.getBoolean(j.f34336b0, false);
        this.f22020q = typedArrayObtainStyledAttributes.getBoolean(j.f34345c0, false);
        this.f22021r = typedArrayObtainStyledAttributes.getBoolean(j.f34354d0, false);
        this.f22022s = typedArrayObtainStyledAttributes.getBoolean(j.f34363e0, true);
        this.f22023t = typedArrayObtainStyledAttributes.getBoolean(j.f34310Y, false);
        this.f22024u = typedArrayObtainStyledAttributes.getBoolean(j.f34318Z, false);
        this.f22025v = typedArrayObtainStyledAttributes.getBoolean(j.f34327a0, false);
        this.f22028y = typedArrayObtainStyledAttributes.getBoolean(j.f34381g0, true);
        typedArrayObtainStyledAttributes.recycle();
        this.f22002d = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
