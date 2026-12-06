package androidx.viewpager2.widget;

import M.A;
import M.D;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.AbstractC1099b0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public final class f extends ViewGroup {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static boolean f16390u = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Rect f16391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Rect f16392b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private androidx.viewpager2.widget.b f16393c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f16394d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f16395e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private RecyclerView.j f16396f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    LinearLayoutManager f16397g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f16398h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Parcelable f16399i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    RecyclerView f16400j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private androidx.recyclerview.widget.j f16401k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    androidx.viewpager2.widget.e f16402l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private androidx.viewpager2.widget.b f16403m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private androidx.viewpager2.widget.c f16404n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private androidx.viewpager2.widget.d f16405o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private RecyclerView.m f16406p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f16407q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f16408r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f16409s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    e f16410t;

    class a extends g {
        a() {
            super(null);
        }

        @Override // androidx.viewpager2.widget.f.g, androidx.recyclerview.widget.RecyclerView.j
        public void a() {
            f fVar = f.this;
            fVar.f16395e = true;
            fVar.f16402l.l();
        }
    }

    class b extends i {
        b() {
        }

        @Override // androidx.viewpager2.widget.f.i
        public void a(int i10) {
            if (i10 == 0) {
                f.this.n();
            }
        }

        @Override // androidx.viewpager2.widget.f.i
        public void c(int i10) {
            f fVar = f.this;
            if (fVar.f16394d != i10) {
                fVar.f16394d = i10;
                fVar.f16410t.r();
            }
        }
    }

    class c extends i {
        c() {
        }

        @Override // androidx.viewpager2.widget.f.i
        public void c(int i10) {
            f.this.clearFocus();
            if (f.this.hasFocus()) {
                f.this.f16400j.requestFocus(2);
            }
        }
    }

    class d implements RecyclerView.r {
        d() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.r
        public void a(View view) {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.r
        public void b(View view) {
            RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
            if (((ViewGroup.MarginLayoutParams) qVar).width != -1 || ((ViewGroup.MarginLayoutParams) qVar).height != -1) {
                throw new IllegalStateException("Pages must fill the whole ViewPager2 (use match_parent)");
            }
        }
    }

    private abstract class e {
        private e() {
        }

        boolean a() {
            return false;
        }

        boolean b(int i10) {
            return false;
        }

        boolean c(int i10, Bundle bundle) {
            return false;
        }

        boolean d() {
            return false;
        }

        void e(RecyclerView.h hVar) {
        }

        void f(RecyclerView.h hVar) {
        }

        String g() {
            throw new IllegalStateException("Not implemented.");
        }

        void h(androidx.viewpager2.widget.b bVar, RecyclerView recyclerView) {
        }

        void i(AccessibilityNodeInfo accessibilityNodeInfo) {
        }

        boolean l(int i10) {
            throw new IllegalStateException("Not implemented.");
        }

        boolean m(int i10, Bundle bundle) {
            throw new IllegalStateException("Not implemented.");
        }

        void n() {
        }

        CharSequence o() {
            throw new IllegalStateException("Not implemented.");
        }

        void p(AccessibilityEvent accessibilityEvent) {
        }

        void q() {
        }

        void r() {
        }

        void s() {
        }

        void t() {
        }

        /* synthetic */ e(f fVar, a aVar) {
            this();
        }

        void j(A a10) {
        }

        void k(View view, A a10) {
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager2.widget.f$f, reason: collision with other inner class name */
    class C0288f extends e {
        C0288f() {
            super(f.this, null);
        }

        @Override // androidx.viewpager2.widget.f.e
        public boolean b(int i10) {
            return (i10 == 8192 || i10 == 4096) && !f.this.e();
        }

        @Override // androidx.viewpager2.widget.f.e
        public boolean d() {
            return true;
        }

        @Override // androidx.viewpager2.widget.f.e
        public void j(A a10) {
            if (f.this.e()) {
                return;
            }
            a10.j0(A.a.f4631r);
            a10.j0(A.a.f4630q);
            a10.M0(false);
        }

        @Override // androidx.viewpager2.widget.f.e
        public boolean l(int i10) {
            if (b(i10)) {
                return false;
            }
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.f.e
        public CharSequence o() {
            if (d()) {
                return "androidx.viewpager.widget.ViewPager";
            }
            throw new IllegalStateException();
        }
    }

    private static abstract class g extends RecyclerView.j {
        private g() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public abstract void a();

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public final void b(int i10, int i11) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public final void c(int i10, int i11) {
            a();
        }

        /* synthetic */ g(a aVar) {
            this();
        }
    }

    private class h extends LinearLayoutManager {
        h(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        protected void Q1(RecyclerView.B b10, int[] iArr) {
            int offscreenPageLimit = f.this.getOffscreenPageLimit();
            if (offscreenPageLimit == -1) {
                super.Q1(b10, iArr);
                return;
            }
            int pageSize = f.this.getPageSize() * offscreenPageLimit;
            iArr[0] = pageSize;
            iArr[1] = pageSize;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.p
        public void R0(RecyclerView.w wVar, RecyclerView.B b10, A a10) {
            super.R0(wVar, b10, a10);
            f.this.f16410t.j(a10);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.p
        public void T0(RecyclerView.w wVar, RecyclerView.B b10, View view, A a10) {
            f.this.f16410t.k(view, a10);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.p
        public boolean l1(RecyclerView.w wVar, RecyclerView.B b10, int i10, Bundle bundle) {
            return f.this.f16410t.b(i10) ? f.this.f16410t.l(i10) : super.l1(wVar, b10, i10, bundle);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.p
        public boolean w1(RecyclerView recyclerView, View view, Rect rect, boolean z10, boolean z11) {
            return false;
        }
    }

    public static abstract class i {
        public void a(int i10) {
        }

        public void b(int i10, float f10, int i11) {
        }

        public void c(int i10) {
        }
    }

    class j extends e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final D f16418b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final D f16419c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private RecyclerView.j f16420d;

        class a implements D {
            a() {
            }

            @Override // M.D
            public boolean a(View view, D.a aVar) {
                j.this.x(((f) view).getCurrentItem() + 1);
                return true;
            }
        }

        class b implements D {
            b() {
            }

            @Override // M.D
            public boolean a(View view, D.a aVar) {
                j.this.x(((f) view).getCurrentItem() - 1);
                return true;
            }
        }

        class c extends g {
            c() {
                super(null);
            }

            @Override // androidx.viewpager2.widget.f.g, androidx.recyclerview.widget.RecyclerView.j
            public void a() {
                j.this.y();
            }
        }

        j() {
            super(f.this, null);
            this.f16418b = new a();
            this.f16419c = new b();
        }

        private void u(A a10) {
            int iE;
            int iE2;
            if (f.this.getAdapter() != null) {
                iE2 = 1;
                if (f.this.getOrientation() == 1) {
                    iE2 = f.this.getAdapter().e();
                    iE = 1;
                } else {
                    iE = f.this.getAdapter().e();
                }
            } else {
                iE = 0;
                iE2 = 0;
            }
            a10.t0(A.e.b(iE2, iE, false, 0));
        }

        private void v(View view, A a10) {
            a10.u0(A.f.b(f.this.getOrientation() == 1 ? f.this.f16397g.l0(view) : 0, 1, f.this.getOrientation() == 0 ? f.this.f16397g.l0(view) : 0, 1, false, false));
        }

        private void w(A a10) {
            int iE;
            RecyclerView.h adapter = f.this.getAdapter();
            if (adapter == null || (iE = adapter.e()) == 0 || !f.this.e()) {
                return;
            }
            if (f.this.f16394d > 0) {
                a10.a(8192);
            }
            if (f.this.f16394d < iE - 1) {
                a10.a(4096);
            }
            a10.M0(true);
        }

        @Override // androidx.viewpager2.widget.f.e
        public boolean a() {
            return true;
        }

        @Override // androidx.viewpager2.widget.f.e
        public boolean c(int i10, Bundle bundle) {
            return i10 == 8192 || i10 == 4096;
        }

        @Override // androidx.viewpager2.widget.f.e
        public void e(RecyclerView.h hVar) {
            y();
            if (hVar != null) {
                hVar.w(this.f16420d);
            }
        }

        @Override // androidx.viewpager2.widget.f.e
        public void f(RecyclerView.h hVar) {
            if (hVar != null) {
                hVar.y(this.f16420d);
            }
        }

        @Override // androidx.viewpager2.widget.f.e
        public String g() {
            if (a()) {
                return "androidx.viewpager.widget.ViewPager";
            }
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.f.e
        public void h(androidx.viewpager2.widget.b bVar, RecyclerView recyclerView) {
            recyclerView.setImportantForAccessibility(2);
            this.f16420d = new c();
            if (f.this.getImportantForAccessibility() == 0) {
                f.this.setImportantForAccessibility(1);
            }
        }

        @Override // androidx.viewpager2.widget.f.e
        public void i(AccessibilityNodeInfo accessibilityNodeInfo) {
            A aY0 = A.Y0(accessibilityNodeInfo);
            u(aY0);
            w(aY0);
        }

        @Override // androidx.viewpager2.widget.f.e
        void k(View view, A a10) {
            v(view, a10);
        }

        @Override // androidx.viewpager2.widget.f.e
        public boolean m(int i10, Bundle bundle) {
            if (!c(i10, bundle)) {
                throw new IllegalStateException();
            }
            x(i10 == 8192 ? f.this.getCurrentItem() - 1 : f.this.getCurrentItem() + 1);
            return true;
        }

        @Override // androidx.viewpager2.widget.f.e
        public void n() {
            y();
        }

        @Override // androidx.viewpager2.widget.f.e
        public void p(AccessibilityEvent accessibilityEvent) {
            accessibilityEvent.setSource(f.this);
            accessibilityEvent.setClassName(g());
        }

        @Override // androidx.viewpager2.widget.f.e
        public void q() {
            y();
        }

        @Override // androidx.viewpager2.widget.f.e
        public void r() {
            y();
        }

        @Override // androidx.viewpager2.widget.f.e
        public void s() {
            y();
        }

        @Override // androidx.viewpager2.widget.f.e
        public void t() {
            y();
        }

        void x(int i10) {
            if (f.this.e()) {
                f.this.k(i10, true);
            }
        }

        void y() {
            int iE;
            f fVar = f.this;
            int i10 = R.id.accessibilityActionPageLeft;
            AbstractC1099b0.h0(fVar, R.id.accessibilityActionPageLeft);
            AbstractC1099b0.h0(fVar, R.id.accessibilityActionPageRight);
            AbstractC1099b0.h0(fVar, R.id.accessibilityActionPageUp);
            AbstractC1099b0.h0(fVar, R.id.accessibilityActionPageDown);
            if (f.this.getAdapter() == null || (iE = f.this.getAdapter().e()) == 0 || !f.this.e()) {
                return;
            }
            if (f.this.getOrientation() != 0) {
                if (f.this.f16394d < iE - 1) {
                    AbstractC1099b0.j0(fVar, new A.a(R.id.accessibilityActionPageDown, null), null, this.f16418b);
                }
                if (f.this.f16394d > 0) {
                    AbstractC1099b0.j0(fVar, new A.a(R.id.accessibilityActionPageUp, null), null, this.f16419c);
                    return;
                }
                return;
            }
            boolean zD = f.this.d();
            int i11 = zD ? 16908360 : 16908361;
            if (zD) {
                i10 = 16908361;
            }
            if (f.this.f16394d < iE - 1) {
                AbstractC1099b0.j0(fVar, new A.a(i11, null), null, this.f16418b);
            }
            if (f.this.f16394d > 0) {
                AbstractC1099b0.j0(fVar, new A.a(i10, null), null, this.f16419c);
            }
        }
    }

    public interface k {
        void a(View view, float f10);
    }

    private class l extends androidx.recyclerview.widget.j {
        l() {
        }

        @Override // androidx.recyclerview.widget.j, androidx.recyclerview.widget.n
        public View f(RecyclerView.p pVar) {
            if (f.this.c()) {
                return null;
            }
            return super.f(pVar);
        }
    }

    private class m extends RecyclerView {
        m(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
        public CharSequence getAccessibilityClassName() {
            return f.this.f16410t.d() ? f.this.f16410t.o() : super.getAccessibilityClassName();
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setFromIndex(f.this.f16394d);
            accessibilityEvent.setToIndex(f.this.f16394d);
            f.this.f16410t.p(accessibilityEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            return f.this.e() && super.onInterceptTouchEvent(motionEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return f.this.e() && super.onTouchEvent(motionEvent);
        }
    }

    private static class o implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f16430a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final RecyclerView f16431b;

        o(int i10, RecyclerView recyclerView) {
            this.f16430a = i10;
            this.f16431b = recyclerView;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f16431b.z1(this.f16430a);
        }
    }

    public f(Context context) {
        super(context);
        this.f16391a = new Rect();
        this.f16392b = new Rect();
        this.f16393c = new androidx.viewpager2.widget.b(3);
        this.f16395e = false;
        this.f16396f = new a();
        this.f16398h = -1;
        this.f16406p = null;
        this.f16407q = false;
        this.f16408r = true;
        this.f16409s = -1;
        b(context, null);
    }

    private RecyclerView.r a() {
        return new d();
    }

    private void b(Context context, AttributeSet attributeSet) {
        this.f16410t = f16390u ? new j() : new C0288f();
        m mVar = new m(context);
        this.f16400j = mVar;
        mVar.setId(View.generateViewId());
        this.f16400j.setDescendantFocusability(131072);
        h hVar = new h(context);
        this.f16397g = hVar;
        this.f16400j.setLayoutManager(hVar);
        this.f16400j.setScrollingTouchSlop(1);
        l(context, attributeSet);
        this.f16400j.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f16400j.l(a());
        androidx.viewpager2.widget.e eVar = new androidx.viewpager2.widget.e(this);
        this.f16402l = eVar;
        this.f16404n = new androidx.viewpager2.widget.c(this, eVar, this.f16400j);
        l lVar = new l();
        this.f16401k = lVar;
        lVar.b(this.f16400j);
        this.f16400j.n(this.f16402l);
        androidx.viewpager2.widget.b bVar = new androidx.viewpager2.widget.b(3);
        this.f16403m = bVar;
        this.f16402l.o(bVar);
        b bVar2 = new b();
        c cVar = new c();
        this.f16403m.d(bVar2);
        this.f16403m.d(cVar);
        this.f16410t.h(this.f16403m, this.f16400j);
        this.f16403m.d(this.f16393c);
        androidx.viewpager2.widget.d dVar = new androidx.viewpager2.widget.d(this.f16397g);
        this.f16405o = dVar;
        this.f16403m.d(dVar);
        RecyclerView recyclerView = this.f16400j;
        attachViewToParent(recyclerView, 0, recyclerView.getLayoutParams());
    }

    private void f(RecyclerView.h hVar) {
        if (hVar != null) {
            hVar.w(this.f16396f);
        }
    }

    private void i() {
        RecyclerView.h adapter;
        if (this.f16398h == -1 || (adapter = getAdapter()) == null) {
            return;
        }
        if (this.f16399i != null) {
            this.f16399i = null;
        }
        int iMax = Math.max(0, Math.min(this.f16398h, adapter.e() - 1));
        this.f16394d = iMax;
        this.f16398h = -1;
        this.f16400j.q1(iMax);
        this.f16410t.n();
    }

    private void l(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Q1.a.f6115a);
        AbstractC1099b0.l0(this, context, Q1.a.f6115a, attributeSet, typedArrayObtainStyledAttributes, 0, 0);
        try {
            setOrientation(typedArrayObtainStyledAttributes.getInt(Q1.a.f6116b, 0));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private void m(RecyclerView.h hVar) {
        if (hVar != null) {
            hVar.y(this.f16396f);
        }
    }

    public boolean c() {
        return this.f16404n.a();
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i10) {
        return this.f16400j.canScrollHorizontally(i10);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i10) {
        return this.f16400j.canScrollVertically(i10);
    }

    boolean d() {
        return this.f16397g.d0() == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray sparseArray) {
        Parcelable parcelable = (Parcelable) sparseArray.get(getId());
        if (parcelable instanceof n) {
            int i10 = ((n) parcelable).f16427a;
            sparseArray.put(this.f16400j.getId(), (Parcelable) sparseArray.get(i10));
            sparseArray.remove(i10);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        i();
    }

    public boolean e() {
        return this.f16408r;
    }

    public void g(i iVar) {
        this.f16393c.d(iVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return this.f16410t.a() ? this.f16410t.g() : super.getAccessibilityClassName();
    }

    public RecyclerView.h getAdapter() {
        return this.f16400j.getAdapter();
    }

    public int getCurrentItem() {
        return this.f16394d;
    }

    public int getItemDecorationCount() {
        return this.f16400j.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.f16409s;
    }

    public int getOrientation() {
        return this.f16397g.p2() == 1 ? 1 : 0;
    }

    int getPageSize() {
        int height;
        int paddingBottom;
        RecyclerView recyclerView = this.f16400j;
        if (getOrientation() == 0) {
            height = recyclerView.getWidth() - recyclerView.getPaddingLeft();
            paddingBottom = recyclerView.getPaddingRight();
        } else {
            height = recyclerView.getHeight() - recyclerView.getPaddingTop();
            paddingBottom = recyclerView.getPaddingBottom();
        }
        return height - paddingBottom;
    }

    public int getScrollState() {
        return this.f16402l.h();
    }

    public void h() {
        if (this.f16405o.d() == null) {
            return;
        }
        double dG = this.f16402l.g();
        int i10 = (int) dG;
        float f10 = (float) (dG - ((double) i10));
        this.f16405o.b(i10, f10, Math.round(getPageSize() * f10));
    }

    public void j(int i10, boolean z10) {
        if (c()) {
            throw new IllegalStateException("Cannot change current item when ViewPager2 is fake dragging");
        }
        k(i10, z10);
    }

    void k(int i10, boolean z10) {
        RecyclerView.h adapter = getAdapter();
        if (adapter == null) {
            if (this.f16398h != -1) {
                this.f16398h = Math.max(i10, 0);
                return;
            }
            return;
        }
        if (adapter.e() <= 0) {
            return;
        }
        int iMin = Math.min(Math.max(i10, 0), adapter.e() - 1);
        if (iMin == this.f16394d && this.f16402l.j()) {
            return;
        }
        int i11 = this.f16394d;
        if (iMin == i11 && z10) {
            return;
        }
        double dG = i11;
        this.f16394d = iMin;
        this.f16410t.r();
        if (!this.f16402l.j()) {
            dG = this.f16402l.g();
        }
        this.f16402l.m(iMin, z10);
        if (!z10) {
            this.f16400j.q1(iMin);
            return;
        }
        double d10 = iMin;
        if (Math.abs(d10 - dG) <= 3.0d) {
            this.f16400j.z1(iMin);
            return;
        }
        this.f16400j.q1(d10 > dG ? iMin - 3 : iMin + 3);
        RecyclerView recyclerView = this.f16400j;
        recyclerView.post(new o(iMin, recyclerView));
    }

    void n() {
        androidx.recyclerview.widget.j jVar = this.f16401k;
        if (jVar == null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        View viewF = jVar.f(this.f16397g);
        if (viewF == null) {
            return;
        }
        int iL0 = this.f16397g.l0(viewF);
        if (iL0 != this.f16394d && getScrollState() == 0) {
            this.f16403m.c(iL0);
        }
        this.f16395e = false;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.f16410t.i(accessibilityNodeInfo);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int measuredWidth = this.f16400j.getMeasuredWidth();
        int measuredHeight = this.f16400j.getMeasuredHeight();
        this.f16391a.left = getPaddingLeft();
        this.f16391a.right = (i12 - i10) - getPaddingRight();
        this.f16391a.top = getPaddingTop();
        this.f16391a.bottom = (i13 - i11) - getPaddingBottom();
        Gravity.apply(8388659, measuredWidth, measuredHeight, this.f16391a, this.f16392b);
        RecyclerView recyclerView = this.f16400j;
        Rect rect = this.f16392b;
        recyclerView.layout(rect.left, rect.top, rect.right, rect.bottom);
        if (this.f16395e) {
            n();
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        measureChild(this.f16400j, i10, i11);
        int measuredWidth = this.f16400j.getMeasuredWidth();
        int measuredHeight = this.f16400j.getMeasuredHeight();
        int measuredState = this.f16400j.getMeasuredState();
        int paddingLeft = measuredWidth + getPaddingLeft() + getPaddingRight();
        int paddingTop = measuredHeight + getPaddingTop() + getPaddingBottom();
        setMeasuredDimension(View.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i10, measuredState), View.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i11, measuredState << 16));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof n)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        n nVar = (n) parcelable;
        super.onRestoreInstanceState(nVar.getSuperState());
        this.f16398h = nVar.f16428b;
        this.f16399i = nVar.f16429c;
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        n nVar = new n(super.onSaveInstanceState());
        nVar.f16427a = this.f16400j.getId();
        int i10 = this.f16398h;
        if (i10 == -1) {
            i10 = this.f16394d;
        }
        nVar.f16428b = i10;
        Parcelable parcelable = this.f16399i;
        if (parcelable != null) {
            nVar.f16429c = parcelable;
            return nVar;
        }
        this.f16400j.getAdapter();
        return nVar;
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        throw new IllegalStateException(f.class.getSimpleName() + " does not support direct child views");
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i10, Bundle bundle) {
        return this.f16410t.c(i10, bundle) ? this.f16410t.m(i10, bundle) : super.performAccessibilityAction(i10, bundle);
    }

    public void setAdapter(RecyclerView.h hVar) {
        RecyclerView.h adapter = this.f16400j.getAdapter();
        this.f16410t.f(adapter);
        m(adapter);
        this.f16400j.setAdapter(hVar);
        this.f16394d = 0;
        i();
        this.f16410t.e(hVar);
        f(hVar);
    }

    public void setCurrentItem(int i10) {
        j(i10, true);
    }

    @Override // android.view.View
    public void setLayoutDirection(int i10) {
        super.setLayoutDirection(i10);
        this.f16410t.q();
    }

    public void setOffscreenPageLimit(int i10) {
        if (i10 < 1 && i10 != -1) {
            throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
        }
        this.f16409s = i10;
        this.f16400j.requestLayout();
    }

    public void setOrientation(int i10) {
        this.f16397g.C2(i10);
        this.f16410t.s();
    }

    public void setPageTransformer(k kVar) {
        if (kVar != null) {
            if (!this.f16407q) {
                this.f16406p = this.f16400j.getItemAnimator();
                this.f16407q = true;
            }
            this.f16400j.setItemAnimator(null);
        } else if (this.f16407q) {
            this.f16400j.setItemAnimator(this.f16406p);
            this.f16406p = null;
            this.f16407q = false;
        }
        if (kVar == this.f16405o.d()) {
            return;
        }
        this.f16405o.e(kVar);
        h();
    }

    public void setUserInputEnabled(boolean z10) {
        this.f16408r = z10;
        this.f16410t.t();
    }

    static class n extends View.BaseSavedState {
        public static final Parcelable.Creator<n> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f16427a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f16428b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Parcelable f16429c;

        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public n createFromParcel(Parcel parcel) {
                return createFromParcel(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public n createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new n(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public n[] newArray(int i10) {
                return new n[i10];
            }
        }

        n(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            d(parcel, classLoader);
        }

        private void d(Parcel parcel, ClassLoader classLoader) {
            this.f16427a = parcel.readInt();
            this.f16428b = parcel.readInt();
            this.f16429c = parcel.readParcelable(classLoader);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f16427a);
            parcel.writeInt(this.f16428b);
            parcel.writeParcelable(this.f16429c, i10);
        }

        n(Parcelable parcelable) {
            super(parcelable);
        }
    }
}
