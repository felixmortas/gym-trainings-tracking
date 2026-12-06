package com.google.android.material.sidesheet;

import G6.g;
import G6.k;
import M.A;
import M.D;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.AbstractC1099b0;
import androidx.core.view.AbstractC1131s;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import p210p6.h;
import p210p6.i;
import p210p6.j;

/* JADX INFO: loaded from: classes2.dex */
public class SideSheetBehavior<V extends View> extends CoordinatorLayout.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.google.android.material.sidesheet.c f22611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f22612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private g f22613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ColorStateList f22614d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private k f22615e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c f22616f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f22617g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f22618h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f22619i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f22620j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private androidx.customview.widget.c f22621k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f22622l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f22623m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f22624n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f22625o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f22626p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f22627q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private WeakReference f22628r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private WeakReference f22629s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f22630t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private VelocityTracker f22631u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private B6.c f22632v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f22633w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Set f22634x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final androidx.customview.widget.c.AbstractC0245c f22635y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f22610z = h.f34073R;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final int f22609A = i.f34106g;

    class a extends androidx.customview.widget.c.AbstractC0245c {
        a() {
        }

        @Override // androidx.customview.widget.c.AbstractC0245c
        public int a(View view, int i10, int i11) {
            return G.a.b(i10, SideSheetBehavior.this.f22611a.f(), SideSheetBehavior.this.f22611a.e());
        }

        @Override // androidx.customview.widget.c.AbstractC0245c
        public int b(View view, int i10, int i11) {
            return view.getTop();
        }

        @Override // androidx.customview.widget.c.AbstractC0245c
        public int d(View view) {
            return SideSheetBehavior.this.f22624n + SideSheetBehavior.this.d0();
        }

        @Override // androidx.customview.widget.c.AbstractC0245c
        public void j(int i10) {
            if (i10 == 1 && SideSheetBehavior.this.f22618h) {
                SideSheetBehavior.this.z0(1);
            }
        }

        @Override // androidx.customview.widget.c.AbstractC0245c
        public void k(View view, int i10, int i11, int i12, int i13) {
            ViewGroup.MarginLayoutParams marginLayoutParams;
            View viewZ = SideSheetBehavior.this.Z();
            if (viewZ != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) viewZ.getLayoutParams()) != null) {
                SideSheetBehavior.this.f22611a.n(marginLayoutParams, view.getLeft(), view.getRight());
                viewZ.setLayoutParams(marginLayoutParams);
            }
            SideSheetBehavior.this.V(view, i10);
        }

        @Override // androidx.customview.widget.c.AbstractC0245c
        public void l(View view, float f10, float f11) {
            int iR = SideSheetBehavior.this.R(view, f10, f11);
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            sideSheetBehavior.E0(view, iR, sideSheetBehavior.D0());
        }

        @Override // androidx.customview.widget.c.AbstractC0245c
        public boolean m(View view, int i10) {
            return (SideSheetBehavior.this.f22619i == 1 || SideSheetBehavior.this.f22628r == null || SideSheetBehavior.this.f22628r.get() != view) ? false : true;
        }
    }

    class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f22638a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f22639b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Runnable f22640c = new Runnable() { // from class: com.google.android.material.sidesheet.e
            @Override // java.lang.Runnable
            public final void run() {
                SideSheetBehavior.c.a(this.f22644a);
            }
        };

        c() {
        }

        public static /* synthetic */ void a(c cVar) {
            cVar.f22639b = false;
            if (SideSheetBehavior.this.f22621k != null && SideSheetBehavior.this.f22621k.m(true)) {
                cVar.b(cVar.f22638a);
            } else if (SideSheetBehavior.this.f22619i == 2) {
                SideSheetBehavior.this.z0(cVar.f22638a);
            }
        }

        void b(int i10) {
            if (SideSheetBehavior.this.f22628r == null || SideSheetBehavior.this.f22628r.get() == null) {
                return;
            }
            this.f22638a = i10;
            if (this.f22639b) {
                return;
            }
            AbstractC1099b0.f0((View) SideSheetBehavior.this.f22628r.get(), this.f22640c);
            this.f22639b = true;
        }
    }

    public SideSheetBehavior() {
        this.f22616f = new c();
        this.f22618h = true;
        this.f22619i = 5;
        this.f22620j = 5;
        this.f22623m = 0.1f;
        this.f22630t = -1;
        this.f22634x = new LinkedHashSet();
        this.f22635y = new a();
    }

    private boolean A0() {
        if (this.f22621k != null) {
            return this.f22618h || this.f22619i == 1;
        }
        return false;
    }

    private boolean C0(View view) {
        return (view.isShown() || AbstractC1099b0.o(view) != null) && this.f22618h;
    }

    public static /* synthetic */ boolean E(SideSheetBehavior sideSheetBehavior, int i10, View view, D.a aVar) {
        sideSheetBehavior.y0(i10);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E0(View view, int i10, boolean z10) {
        if (!p0(view, i10, z10)) {
            z0(i10);
        } else {
            z0(2);
            this.f22616f.b(i10);
        }
    }

    public static /* synthetic */ void F(SideSheetBehavior sideSheetBehavior, int i10) {
        View view = (View) sideSheetBehavior.f22628r.get();
        if (view != null) {
            sideSheetBehavior.E0(view, i10, false);
        }
    }

    private void F0() {
        View view;
        WeakReference weakReference = this.f22628r;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        AbstractC1099b0.h0(view, 262144);
        AbstractC1099b0.h0(view, 1048576);
        if (this.f22619i != 5) {
            r0(view, A.a.f4638y, 5);
        }
        if (this.f22619i != 3) {
            r0(view, A.a.f4636w, 3);
        }
    }

    private void G0(k kVar) {
        g gVar = this.f22613c;
        if (gVar != null) {
            gVar.setShapeAppearanceModel(kVar);
        }
    }

    private void H0(View view) {
        int i10 = this.f22619i == 5 ? 4 : 0;
        if (view.getVisibility() != i10) {
            view.setVisibility(i10);
        }
    }

    private int P(int i10, View view) {
        int i11 = this.f22619i;
        if (i11 == 1 || i11 == 2) {
            return i10 - this.f22611a.g(view);
        }
        if (i11 == 3) {
            return 0;
        }
        if (i11 == 5) {
            return this.f22611a.d();
        }
        throw new IllegalStateException("Unexpected value: " + this.f22619i);
    }

    private float Q(float f10, float f11) {
        return Math.abs(f10 - f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int R(View view, float f10, float f11) {
        if (n0(f10)) {
            return 3;
        }
        if (B0(view, f10)) {
            return (this.f22611a.l(f10, f11) || this.f22611a.k(view)) ? 5 : 3;
        }
        if (f10 != 0.0f && d.a(f10, f11)) {
            return 5;
        }
        int left = view.getLeft();
        return Math.abs(left - a0()) < Math.abs(left - this.f22611a.d()) ? 3 : 5;
    }

    private void S() {
        WeakReference weakReference = this.f22629s;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f22629s = null;
    }

    private D T(final int i10) {
        return new D() { // from class: H6.a
            @Override // M.D
            public final boolean a(View view, D.a aVar) {
                return SideSheetBehavior.E(this.f3474a, i10, view, aVar);
            }
        };
    }

    private void U(Context context) {
        if (this.f22615e == null) {
            return;
        }
        g gVar = new g(this.f22615e);
        this.f22613c = gVar;
        gVar.L(context);
        ColorStateList colorStateList = this.f22614d;
        if (colorStateList != null) {
            this.f22613c.V(colorStateList);
            return;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
        this.f22613c.setTint(typedValue.data);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V(View view, int i10) {
        if (this.f22634x.isEmpty()) {
            return;
        }
        this.f22611a.b(i10);
        Iterator it = this.f22634x.iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            throw null;
        }
    }

    private void W(View view) {
        if (AbstractC1099b0.o(view) == null) {
            AbstractC1099b0.q0(view, view.getResources().getString(f22610z));
        }
    }

    private int X(int i10, int i11, int i12, int i13) {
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

    private CoordinatorLayout.f j0() {
        View view;
        WeakReference weakReference = this.f22628r;
        if (weakReference == null || (view = (View) weakReference.get()) == null || !(view.getLayoutParams() instanceof CoordinatorLayout.f)) {
            return null;
        }
        return (CoordinatorLayout.f) view.getLayoutParams();
    }

    private boolean k0() {
        CoordinatorLayout.f fVarJ0 = j0();
        return fVarJ0 != null && ((ViewGroup.MarginLayoutParams) fVarJ0).leftMargin > 0;
    }

    private boolean l0() {
        CoordinatorLayout.f fVarJ0 = j0();
        return fVarJ0 != null && ((ViewGroup.MarginLayoutParams) fVarJ0).rightMargin > 0;
    }

    private boolean m0(MotionEvent motionEvent) {
        return A0() && Q((float) this.f22633w, motionEvent.getX()) > ((float) this.f22621k.z());
    }

    private boolean n0(float f10) {
        return this.f22611a.j(f10);
    }

    private boolean o0(View view) {
        ViewParent parent = view.getParent();
        return parent != null && parent.isLayoutRequested() && AbstractC1099b0.R(view);
    }

    private boolean p0(View view, int i10, boolean z10) {
        int iE0 = e0(i10);
        androidx.customview.widget.c cVarI0 = i0();
        if (cVarI0 == null) {
            return false;
        }
        if (z10) {
            return cVarI0.O(iE0, view.getTop());
        }
        return cVarI0.Q(view, iE0, view.getTop());
    }

    private void q0(CoordinatorLayout coordinatorLayout) {
        int i10;
        View viewFindViewById;
        if (this.f22629s != null || (i10 = this.f22630t) == -1 || (viewFindViewById = coordinatorLayout.findViewById(i10)) == null) {
            return;
        }
        this.f22629s = new WeakReference(viewFindViewById);
    }

    private void r0(View view, A.a aVar, int i10) {
        AbstractC1099b0.j0(view, aVar, null, T(i10));
    }

    private void s0() {
        VelocityTracker velocityTracker = this.f22631u;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f22631u = null;
        }
    }

    private void t0(View view, Runnable runnable) {
        if (o0(view)) {
            view.post(runnable);
        } else {
            runnable.run();
        }
    }

    private void w0(int i10) {
        com.google.android.material.sidesheet.c cVar = this.f22611a;
        if (cVar == null || cVar.i() != i10) {
            if (i10 == 0) {
                this.f22611a = new com.google.android.material.sidesheet.b(this);
                if (this.f22615e == null || l0()) {
                    return;
                }
                k.b bVarV = this.f22615e.v();
                bVarV.G(0.0f).w(0.0f);
                G0(bVarV.m());
                return;
            }
            if (i10 == 1) {
                this.f22611a = new com.google.android.material.sidesheet.a(this);
                if (this.f22615e == null || k0()) {
                    return;
                }
                k.b bVarV2 = this.f22615e.v();
                bVarV2.B(0.0f).s(0.0f);
                G0(bVarV2.m());
                return;
            }
            throw new IllegalArgumentException("Invalid sheet edge position value: " + i10 + ". Must be 0 or 1.");
        }
    }

    private void x0(View view, int i10) {
        w0(AbstractC1131s.b(((CoordinatorLayout.f) view.getLayoutParams()).f12659c, i10) == 3 ? 1 : 0);
    }

    boolean B0(View view, float f10) {
        return this.f22611a.m(view, f10);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f22619i == 1 && actionMasked == 0) {
            return true;
        }
        if (A0()) {
            this.f22621k.F(motionEvent);
        }
        if (actionMasked == 0) {
            s0();
        }
        if (this.f22631u == null) {
            this.f22631u = VelocityTracker.obtain();
        }
        this.f22631u.addMovement(motionEvent);
        if (A0() && actionMasked == 2 && !this.f22622l && m0(motionEvent)) {
            this.f22621k.b(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.f22622l;
    }

    public boolean D0() {
        return true;
    }

    int Y() {
        return this.f22624n;
    }

    public View Z() {
        WeakReference weakReference = this.f22629s;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    public int a0() {
        return this.f22611a.c();
    }

    public float b0() {
        return this.f22623m;
    }

    float c0() {
        return 0.5f;
    }

    int d0() {
        return this.f22627q;
    }

    int e0(int i10) {
        if (i10 == 3) {
            return a0();
        }
        if (i10 == 5) {
            return this.f22611a.d();
        }
        throw new IllegalArgumentException("Invalid state to get outer edge offset: " + i10);
    }

    int f0() {
        return this.f22626p;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void g(CoordinatorLayout.f fVar) {
        super.g(fVar);
        this.f22628r = null;
        this.f22621k = null;
        this.f22632v = null;
    }

    int g0() {
        return this.f22625o;
    }

    int h0() {
        return 500;
    }

    androidx.customview.widget.c i0() {
        return this.f22621k;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void j() {
        super.j();
        this.f22628r = null;
        this.f22621k = null;
        this.f22632v = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        androidx.customview.widget.c cVar;
        if (!C0(view)) {
            this.f22622l = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            s0();
        }
        if (this.f22631u == null) {
            this.f22631u = VelocityTracker.obtain();
        }
        this.f22631u.addMovement(motionEvent);
        if (actionMasked == 0) {
            this.f22633w = (int) motionEvent.getX();
        } else if ((actionMasked == 1 || actionMasked == 3) && this.f22622l) {
            this.f22622l = false;
            return false;
        }
        return (this.f22622l || (cVar = this.f22621k) == null || !cVar.P(motionEvent)) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i10) {
        if (AbstractC1099b0.w(coordinatorLayout) && !AbstractC1099b0.w(view)) {
            view.setFitsSystemWindows(true);
        }
        if (this.f22628r == null) {
            this.f22628r = new WeakReference(view);
            this.f22632v = new B6.c(view);
            g gVar = this.f22613c;
            if (gVar != null) {
                AbstractC1099b0.r0(view, gVar);
                g gVar2 = this.f22613c;
                float fU = this.f22617g;
                if (fU == -1.0f) {
                    fU = AbstractC1099b0.u(view);
                }
                gVar2.U(fU);
            } else {
                ColorStateList colorStateList = this.f22614d;
                if (colorStateList != null) {
                    AbstractC1099b0.s0(view, colorStateList);
                }
            }
            H0(view);
            F0();
            if (AbstractC1099b0.x(view) == 0) {
                AbstractC1099b0.w0(view, 1);
            }
            W(view);
        }
        x0(view, i10);
        if (this.f22621k == null) {
            this.f22621k = androidx.customview.widget.c.o(coordinatorLayout, this.f22635y);
        }
        int iG = this.f22611a.g(view);
        coordinatorLayout.E(view, i10);
        this.f22625o = coordinatorLayout.getWidth();
        this.f22626p = this.f22611a.h(coordinatorLayout);
        this.f22624n = view.getWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        this.f22627q = marginLayoutParams != null ? this.f22611a.a(marginLayoutParams) : 0;
        AbstractC1099b0.X(view, P(iG, view));
        q0(coordinatorLayout);
        Iterator it = this.f22634x.iterator();
        while (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean m(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(X(i10, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, -1, marginLayoutParams.width), X(i12, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, -1, marginLayoutParams.height));
        return true;
    }

    public void u0(int i10) {
        this.f22630t = i10;
        S();
        WeakReference weakReference = this.f22628r;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            if (i10 == -1 || !AbstractC1099b0.S(view)) {
                return;
            }
            view.requestLayout();
        }
    }

    public void v0(boolean z10) {
        this.f22618h = z10;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void x(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
        b bVar = (b) parcelable;
        if (bVar.d() != null) {
            super.x(coordinatorLayout, view, bVar.d());
        }
        int i10 = bVar.f22637c;
        if (i10 == 1 || i10 == 2) {
            i10 = 5;
        }
        this.f22619i = i10;
        this.f22620j = i10;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public Parcelable y(CoordinatorLayout coordinatorLayout, View view) {
        return new b(super.y(coordinatorLayout, view), this);
    }

    public void y0(final int i10) {
        if (i10 == 1 || i10 == 2) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("STATE_");
            sb2.append(i10 == 1 ? "DRAGGING" : "SETTLING");
            sb2.append(" should not be set externally.");
            throw new IllegalArgumentException(sb2.toString());
        }
        WeakReference weakReference = this.f22628r;
        if (weakReference == null || weakReference.get() == null) {
            z0(i10);
        } else {
            t0((View) this.f22628r.get(), new Runnable() { // from class: H6.b
                @Override // java.lang.Runnable
                public final void run() {
                    SideSheetBehavior.F(this.f3476a, i10);
                }
            });
        }
    }

    void z0(int i10) {
        View view;
        if (this.f22619i == i10) {
            return;
        }
        this.f22619i = i10;
        if (i10 == 3 || i10 == 5) {
            this.f22620j = i10;
        }
        WeakReference weakReference = this.f22628r;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        H0(view);
        Iterator it = this.f22634x.iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            throw null;
        }
        F0();
    }

    protected static class b extends R.a {
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f22637c;

        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public b createFromParcel(Parcel parcel) {
                return new b(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public b createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new b(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public b[] newArray(int i10) {
                return new b[i10];
            }
        }

        public b(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f22637c = parcel.readInt();
        }

        @Override // R.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f22637c);
        }

        public b(Parcelable parcelable, SideSheetBehavior sideSheetBehavior) {
            super(parcelable);
            this.f22637c = sideSheetBehavior.f22619i;
        }
    }

    public SideSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22616f = new c();
        this.f22618h = true;
        this.f22619i = 5;
        this.f22620j = 5;
        this.f22623m = 0.1f;
        this.f22630t = -1;
        this.f22634x = new LinkedHashSet();
        this.f22635y = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.f34195J4);
        if (typedArrayObtainStyledAttributes.hasValue(j.f34211L4)) {
            this.f22614d = D6.c.a(context, typedArrayObtainStyledAttributes, j.f34211L4);
        }
        if (typedArrayObtainStyledAttributes.hasValue(j.f34235O4)) {
            this.f22615e = k.e(context, attributeSet, 0, f22609A).m();
        }
        if (typedArrayObtainStyledAttributes.hasValue(j.f34227N4)) {
            u0(typedArrayObtainStyledAttributes.getResourceId(j.f34227N4, -1));
        }
        U(context);
        this.f22617g = typedArrayObtainStyledAttributes.getDimension(j.f34203K4, -1.0f);
        v0(typedArrayObtainStyledAttributes.getBoolean(j.f34219M4, true));
        typedArrayObtainStyledAttributes.recycle();
        this.f22612b = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
