package androidx.recyclerview.widget;

import M.AbstractC0810b;
import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.core.view.AbstractC1099b0;
import androidx.core.view.AbstractC1105e0;
import androidx.core.view.C1096a;
import androidx.core.view.ScrollingView;
import com.facebook.react.uimanager.ViewDefaults;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;
import com.revenuecat.purchases.common.Constants;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements ScrollingView, androidx.core.view.D {

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    static boolean f15559I0 = false;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    static boolean f15560J0 = false;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    private static final int[] f15561K0 = {R.attr.nestedScrollingEnabled};

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    private static final float f15562L0 = (float) (Math.log(0.78d) / Math.log(0.9d));

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    static final boolean f15563M0 = false;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    static final boolean f15564N0 = true;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    static final boolean f15565O0 = true;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    static final boolean f15566P0 = true;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    private static final boolean f15567Q0 = false;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    private static final boolean f15568R0 = false;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    private static final Class[] f15569S0;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    static final Interpolator f15570T0;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    static final C f15571U0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f15572A;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    private final int[] f15573A0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    boolean f15574B;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    final int[] f15575B0;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final AccessibilityManager f15576C;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    final List f15577C0;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private List f15578D;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    private Runnable f15579D0;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    boolean f15580E;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    private boolean f15581E0;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    boolean f15582F;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    private int f15583F0;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f15584G;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    private int f15585G0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private int f15586H;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    private final androidx.recyclerview.widget.p.b f15587H0;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private l f15588I;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private EdgeEffect f15589Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private EdgeEffect f15590R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private EdgeEffect f15591S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private EdgeEffect f15592T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    m f15593U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private int f15594V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private int f15595W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f15596a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private VelocityTracker f15597a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y f15598b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private int f15599b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final w f15600c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private int f15601c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    z f15602d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private int f15603d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    a f15604e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private int f15605e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    b f15606f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f15607f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final androidx.recyclerview.widget.p f15608g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private s f15609g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f15610h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final int f15611h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final Runnable f15612i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final int f15613i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final Rect f15614j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private float f15615j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Rect f15616k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private float f15617k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final RectF f15618l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private boolean f15619l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    h f15620m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    final E f15621m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    p f15622n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    e f15623n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final List f15624o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    e.b f15625o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final ArrayList f15626p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    final B f15627p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ArrayList f15628q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private u f15629q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private t f15630r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private List f15631r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    boolean f15632s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    boolean f15633s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    boolean f15634t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    boolean f15635t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    boolean f15636u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private m.a f15637u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    boolean f15638v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    boolean f15639v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f15640w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    androidx.recyclerview.widget.k f15641w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    boolean f15642x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private final int[] f15643x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    boolean f15644y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private androidx.core.view.E f15645y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f15646z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private final int[] f15647z0;

    public static abstract class A {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private RecyclerView f15649b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private p f15650c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f15651d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f15652e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private View f15653f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f15655h;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f15648a = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final a f15654g = new a(0, 0);

        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f15656a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f15657b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f15658c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f15659d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private Interpolator f15660e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private boolean f15661f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private int f15662g;

            public a(int i10, int i11) {
                this(i10, i11, androidx.customview.widget.a.INVALID_ID, null);
            }

            private void e() {
                if (this.f15660e != null && this.f15658c < 1) {
                    throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
                }
                if (this.f15658c < 1) {
                    throw new IllegalStateException("Scroll duration must be a positive number");
                }
            }

            boolean a() {
                return this.f15659d >= 0;
            }

            public void b(int i10) {
                this.f15659d = i10;
            }

            void c(RecyclerView recyclerView) {
                int i10 = this.f15659d;
                if (i10 >= 0) {
                    this.f15659d = -1;
                    recyclerView.C0(i10);
                    this.f15661f = false;
                } else {
                    if (!this.f15661f) {
                        this.f15662g = 0;
                        return;
                    }
                    e();
                    recyclerView.f15621m0.e(this.f15656a, this.f15657b, this.f15658c, this.f15660e);
                    int i11 = this.f15662g + 1;
                    this.f15662g = i11;
                    if (i11 > 10) {
                        Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
                    }
                    this.f15661f = false;
                }
            }

            public void d(int i10, int i11, int i12, Interpolator interpolator) {
                this.f15656a = i10;
                this.f15657b = i11;
                this.f15658c = i12;
                this.f15660e = interpolator;
                this.f15661f = true;
            }

            public a(int i10, int i11, int i12, Interpolator interpolator) {
                this.f15659d = -1;
                this.f15661f = false;
                this.f15662g = 0;
                this.f15656a = i10;
                this.f15657b = i11;
                this.f15658c = i12;
                this.f15660e = interpolator;
            }
        }

        public interface b {
            PointF c(int i10);
        }

        public PointF a(int i10) {
            Object objE = e();
            if (objE instanceof b) {
                return ((b) objE).c(i10);
            }
            Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + b.class.getCanonicalName());
            return null;
        }

        public View b(int i10) {
            return this.f15649b.f15622n.H(i10);
        }

        public int c() {
            return this.f15649b.f15622n.O();
        }

        public int d(View view) {
            return this.f15649b.j0(view);
        }

        public p e() {
            return this.f15650c;
        }

        public int f() {
            return this.f15648a;
        }

        public boolean g() {
            return this.f15651d;
        }

        public boolean h() {
            return this.f15652e;
        }

        protected void i(PointF pointF) {
            float f10 = pointF.x;
            float f11 = pointF.y;
            float fSqrt = (float) Math.sqrt((f10 * f10) + (f11 * f11));
            pointF.x /= fSqrt;
            pointF.y /= fSqrt;
        }

        void j(int i10, int i11) {
            PointF pointFA;
            RecyclerView recyclerView = this.f15649b;
            if (this.f15648a == -1 || recyclerView == null) {
                r();
            }
            if (this.f15651d && this.f15653f == null && this.f15650c != null && (pointFA = a(this.f15648a)) != null) {
                float f10 = pointFA.x;
                if (f10 != 0.0f || pointFA.y != 0.0f) {
                    recyclerView.p1((int) Math.signum(f10), (int) Math.signum(pointFA.y), null);
                }
            }
            this.f15651d = false;
            View view = this.f15653f;
            if (view != null) {
                if (d(view) == this.f15648a) {
                    o(this.f15653f, recyclerView.f15627p0, this.f15654g);
                    this.f15654g.c(recyclerView);
                    r();
                } else {
                    Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                    this.f15653f = null;
                }
            }
            if (this.f15652e) {
                l(i10, i11, recyclerView.f15627p0, this.f15654g);
                boolean zA = this.f15654g.a();
                this.f15654g.c(recyclerView);
                if (zA && this.f15652e) {
                    this.f15651d = true;
                    recyclerView.f15621m0.d();
                }
            }
        }

        protected void k(View view) {
            if (d(view) == f()) {
                this.f15653f = view;
                if (RecyclerView.f15560J0) {
                    Log.d("RecyclerView", "smooth scroll target view has been attached");
                }
            }
        }

        protected abstract void l(int i10, int i11, B b10, a aVar);

        protected abstract void m();

        protected abstract void n();

        protected abstract void o(View view, B b10, a aVar);

        public void p(int i10) {
            this.f15648a = i10;
        }

        void q(RecyclerView recyclerView, p pVar) {
            recyclerView.f15621m0.f();
            if (this.f15655h) {
                Log.w("RecyclerView", "An instance of " + getClass().getSimpleName() + " was started more than once. Each instance of" + getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
            }
            this.f15649b = recyclerView;
            this.f15650c = pVar;
            int i10 = this.f15648a;
            if (i10 == -1) {
                throw new IllegalArgumentException("Invalid target position");
            }
            recyclerView.f15627p0.f15663a = i10;
            this.f15652e = true;
            this.f15651d = true;
            this.f15653f = b(f());
            m();
            this.f15649b.f15621m0.d();
            this.f15655h = true;
        }

        protected final void r() {
            if (this.f15652e) {
                this.f15652e = false;
                n();
                this.f15649b.f15627p0.f15663a = -1;
                this.f15653f = null;
                this.f15648a = -1;
                this.f15651d = false;
                this.f15650c.j1(this);
                this.f15650c = null;
                this.f15649b = null;
            }
        }
    }

    public static class B {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private SparseArray f15664b;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f15675m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        long f15676n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f15677o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f15678p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f15679q;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f15663a = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f15665c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f15666d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f15667e = 1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f15668f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f15669g = false;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f15670h = false;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        boolean f15671i = false;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f15672j = false;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        boolean f15673k = false;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        boolean f15674l = false;

        void a(int i10) {
            if ((this.f15667e & i10) != 0) {
                return;
            }
            throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i10) + " but it is " + Integer.toBinaryString(this.f15667e));
        }

        public int b() {
            return this.f15670h ? this.f15665c - this.f15666d : this.f15668f;
        }

        public int c() {
            return this.f15663a;
        }

        public boolean d() {
            return this.f15663a != -1;
        }

        public boolean e() {
            return this.f15670h;
        }

        void f(h hVar) {
            this.f15667e = 1;
            this.f15668f = hVar.e();
            this.f15670h = false;
            this.f15671i = false;
            this.f15672j = false;
        }

        public boolean g() {
            return this.f15674l;
        }

        public String toString() {
            return "State{mTargetPosition=" + this.f15663a + ", mData=" + this.f15664b + ", mItemCount=" + this.f15668f + ", mIsMeasuring=" + this.f15672j + ", mPreviousLayoutItemCount=" + this.f15665c + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.f15666d + ", mStructureChanged=" + this.f15669g + ", mInPreLayout=" + this.f15670h + ", mRunSimpleAnimations=" + this.f15673k + ", mRunPredictiveAnimations=" + this.f15674l + '}';
        }
    }

    static class C extends l {
        C() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        protected EdgeEffect a(RecyclerView recyclerView, int i10) {
            return new EdgeEffect(recyclerView.getContext());
        }
    }

    public static abstract class D {
    }

    class E implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f15680a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f15681b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        OverScroller f15682c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Interpolator f15683d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f15684e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f15685f;

        E() {
            Interpolator interpolator = RecyclerView.f15570T0;
            this.f15683d = interpolator;
            this.f15684e = false;
            this.f15685f = false;
            this.f15682c = new OverScroller(RecyclerView.this.getContext(), interpolator);
        }

        private int a(int i10, int i11) {
            int iAbs = Math.abs(i10);
            int iAbs2 = Math.abs(i11);
            boolean z10 = iAbs > iAbs2;
            RecyclerView recyclerView = RecyclerView.this;
            int width = z10 ? recyclerView.getWidth() : recyclerView.getHeight();
            if (!z10) {
                iAbs = iAbs2;
            }
            return Math.min((int) (((iAbs / width) + 1.0f) * 300.0f), 2000);
        }

        private void c() {
            RecyclerView.this.removeCallbacks(this);
            AbstractC1099b0.f0(RecyclerView.this, this);
        }

        public void b(int i10, int i11) {
            RecyclerView.this.setScrollState(2);
            this.f15681b = 0;
            this.f15680a = 0;
            Interpolator interpolator = this.f15683d;
            Interpolator interpolator2 = RecyclerView.f15570T0;
            if (interpolator != interpolator2) {
                this.f15683d = interpolator2;
                this.f15682c = new OverScroller(RecyclerView.this.getContext(), interpolator2);
            }
            this.f15682c.fling(0, 0, i10, i11, androidx.customview.widget.a.INVALID_ID, ViewDefaults.NUMBER_OF_LINES, androidx.customview.widget.a.INVALID_ID, ViewDefaults.NUMBER_OF_LINES);
            d();
        }

        void d() {
            if (this.f15684e) {
                this.f15685f = true;
            } else {
                c();
            }
        }

        public void e(int i10, int i11, int i12, Interpolator interpolator) {
            if (i12 == Integer.MIN_VALUE) {
                i12 = a(i10, i11);
            }
            int i13 = i12;
            if (interpolator == null) {
                interpolator = RecyclerView.f15570T0;
            }
            if (this.f15683d != interpolator) {
                this.f15683d = interpolator;
                this.f15682c = new OverScroller(RecyclerView.this.getContext(), interpolator);
            }
            this.f15681b = 0;
            this.f15680a = 0;
            RecyclerView.this.setScrollState(2);
            this.f15682c.startScroll(0, 0, i10, i11, i13);
            d();
        }

        public void f() {
            RecyclerView.this.removeCallbacks(this);
            this.f15682c.abortAnimation();
        }

        @Override // java.lang.Runnable
        public void run() {
            int i10;
            int i11;
            int i12;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f15622n == null) {
                f();
                return;
            }
            this.f15685f = false;
            this.f15684e = true;
            recyclerView.A();
            OverScroller overScroller = this.f15682c;
            if (overScroller.computeScrollOffset()) {
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i13 = currX - this.f15680a;
                int i14 = currY - this.f15681b;
                this.f15680a = currX;
                this.f15681b = currY;
                int iX = RecyclerView.this.x(i13);
                int iZ = RecyclerView.this.z(i14);
                RecyclerView recyclerView2 = RecyclerView.this;
                int[] iArr = recyclerView2.f15575B0;
                iArr[0] = 0;
                iArr[1] = 0;
                if (recyclerView2.L(iX, iZ, iArr, null, 1)) {
                    int[] iArr2 = RecyclerView.this.f15575B0;
                    iX -= iArr2[0];
                    iZ -= iArr2[1];
                }
                if (RecyclerView.this.getOverScrollMode() != 2) {
                    RecyclerView.this.w(iX, iZ);
                }
                RecyclerView recyclerView3 = RecyclerView.this;
                if (recyclerView3.f15620m != null) {
                    int[] iArr3 = recyclerView3.f15575B0;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    recyclerView3.p1(iX, iZ, iArr3);
                    RecyclerView recyclerView4 = RecyclerView.this;
                    int[] iArr4 = recyclerView4.f15575B0;
                    int i15 = iArr4[0];
                    int i16 = iArr4[1];
                    iX -= i15;
                    iZ -= i16;
                    A a10 = recyclerView4.f15622n.f15737g;
                    if (a10 != null && !a10.g() && a10.h()) {
                        int iB = RecyclerView.this.f15627p0.b();
                        if (iB == 0) {
                            a10.r();
                        } else if (a10.f() >= iB) {
                            a10.p(iB - 1);
                            a10.j(i15, i16);
                        } else {
                            a10.j(i15, i16);
                        }
                    }
                    i11 = i16;
                    i10 = i15;
                } else {
                    i10 = 0;
                    i11 = 0;
                }
                int i17 = iX;
                int i18 = iZ;
                if (!RecyclerView.this.f15626p.isEmpty()) {
                    RecyclerView.this.invalidate();
                }
                RecyclerView recyclerView5 = RecyclerView.this;
                int[] iArr5 = recyclerView5.f15575B0;
                iArr5[0] = 0;
                iArr5[1] = 0;
                recyclerView5.M(i10, i11, i17, i18, null, 1, iArr5);
                RecyclerView recyclerView6 = RecyclerView.this;
                int[] iArr6 = recyclerView6.f15575B0;
                int i19 = i17 - iArr6[0];
                int i20 = i18 - iArr6[1];
                if (i10 != 0 || i11 != 0) {
                    recyclerView6.O(i10, i11);
                }
                if (!RecyclerView.this.awakenScrollBars()) {
                    RecyclerView.this.invalidate();
                }
                boolean z10 = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i19 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i20 != 0));
                A a11 = RecyclerView.this.f15622n.f15737g;
                if ((a11 == null || !a11.g()) && z10) {
                    if (RecyclerView.this.getOverScrollMode() != 2) {
                        int currVelocity = (int) overScroller.getCurrVelocity();
                        if (i19 < 0) {
                            i12 = -currVelocity;
                        } else {
                            i12 = i19 > 0 ? currVelocity : 0;
                        }
                        if (i20 < 0) {
                            currVelocity = -currVelocity;
                        } else if (i20 <= 0) {
                            currVelocity = 0;
                        }
                        RecyclerView.this.b(i12, currVelocity);
                    }
                    if (RecyclerView.f15566P0) {
                        RecyclerView.this.f15625o0.b();
                    }
                } else {
                    d();
                    RecyclerView recyclerView7 = RecyclerView.this;
                    e eVar = recyclerView7.f15623n0;
                    if (eVar != null) {
                        eVar.f(recyclerView7, i10, i11);
                    }
                }
            }
            A a12 = RecyclerView.this.f15622n.f15737g;
            if (a12 != null && a12.g()) {
                a12.j(0, 0);
            }
            this.f15684e = false;
            if (this.f15685f) {
                c();
            } else {
                RecyclerView.this.setScrollState(0);
                RecyclerView.this.E1(1);
            }
        }
    }

    public static abstract class F {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static final List f15687t = Collections.EMPTY_LIST;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f15688a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        WeakReference f15689b;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f15697j;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        RecyclerView f15705r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        h f15706s;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f15690c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f15691d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f15692e = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f15693f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f15694g = -1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        F f15695h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        F f15696i = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        List f15698k = null;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        List f15699l = null;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f15700m = 0;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        w f15701n = null;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        boolean f15702o = false;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f15703p = 0;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f15704q = -1;

        public F(View view) {
            if (view == null) {
                throw new IllegalArgumentException("itemView may not be null");
            }
            this.f15688a = view;
        }

        private void g() {
            if (this.f15698k == null) {
                ArrayList arrayList = new ArrayList();
                this.f15698k = arrayList;
                this.f15699l = Collections.unmodifiableList(arrayList);
            }
        }

        boolean A() {
            return (this.f15697j & 2) != 0;
        }

        void B(int i10, boolean z10) {
            if (this.f15691d == -1) {
                this.f15691d = this.f15690c;
            }
            if (this.f15694g == -1) {
                this.f15694g = this.f15690c;
            }
            if (z10) {
                this.f15694g += i10;
            }
            this.f15690c += i10;
            if (this.f15688a.getLayoutParams() != null) {
                ((q) this.f15688a.getLayoutParams()).f15757c = true;
            }
        }

        void C(RecyclerView recyclerView) {
            int i10 = this.f15704q;
            if (i10 != -1) {
                this.f15703p = i10;
            } else {
                this.f15703p = AbstractC1099b0.x(this.f15688a);
            }
            recyclerView.s1(this, 4);
        }

        void D(RecyclerView recyclerView) {
            recyclerView.s1(this, this.f15703p);
            this.f15703p = 0;
        }

        void E() {
            if (RecyclerView.f15559I0 && y()) {
                throw new IllegalStateException("Attempting to reset temp-detached ViewHolder: " + this + ". ViewHolders should be fully detached before resetting.");
            }
            this.f15697j = 0;
            this.f15690c = -1;
            this.f15691d = -1;
            this.f15692e = -1L;
            this.f15694g = -1;
            this.f15700m = 0;
            this.f15695h = null;
            this.f15696i = null;
            d();
            this.f15703p = 0;
            this.f15704q = -1;
            RecyclerView.u(this);
        }

        void F() {
            if (this.f15691d == -1) {
                this.f15691d = this.f15690c;
            }
        }

        void G(int i10, int i11) {
            this.f15697j = (i10 & i11) | (this.f15697j & (~i11));
        }

        public final void H(boolean z10) {
            int i10 = this.f15700m;
            int i11 = z10 ? i10 - 1 : i10 + 1;
            this.f15700m = i11;
            if (i11 < 0) {
                this.f15700m = 0;
                if (RecyclerView.f15559I0) {
                    throw new RuntimeException("isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
                }
                Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
            } else if (!z10 && i11 == 1) {
                this.f15697j |= 16;
            } else if (z10 && i11 == 0) {
                this.f15697j &= -17;
            }
            if (RecyclerView.f15560J0) {
                Log.d("RecyclerView", "setIsRecyclable val:" + z10 + Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR + this);
            }
        }

        void I(w wVar, boolean z10) {
            this.f15701n = wVar;
            this.f15702o = z10;
        }

        boolean J() {
            return (this.f15697j & 16) != 0;
        }

        boolean K() {
            return (this.f15697j & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0;
        }

        void L() {
            this.f15701n.O(this);
        }

        boolean M() {
            return (this.f15697j & 32) != 0;
        }

        void a(Object obj) {
            if (obj == null) {
                b(1024);
            } else if ((1024 & this.f15697j) == 0) {
                g();
                this.f15698k.add(obj);
            }
        }

        void b(int i10) {
            this.f15697j = i10 | this.f15697j;
        }

        void c() {
            this.f15691d = -1;
            this.f15694g = -1;
        }

        void d() {
            List list = this.f15698k;
            if (list != null) {
                list.clear();
            }
            this.f15697j &= -1025;
        }

        void e() {
            this.f15697j &= -33;
        }

        void f() {
            this.f15697j &= -257;
        }

        boolean h() {
            return (this.f15697j & 16) == 0 && AbstractC1099b0.P(this.f15688a);
        }

        void i(int i10, int i11, boolean z10) {
            b(8);
            B(i11, z10);
            this.f15690c = i10;
        }

        public final int j() {
            RecyclerView recyclerView = this.f15705r;
            if (recyclerView == null) {
                return -1;
            }
            return recyclerView.h0(this);
        }

        public final int k() {
            RecyclerView recyclerView;
            h adapter;
            int iH0;
            if (this.f15706s == null || (recyclerView = this.f15705r) == null || (adapter = recyclerView.getAdapter()) == null || (iH0 = this.f15705r.h0(this)) == -1) {
                return -1;
            }
            return adapter.d(this.f15706s, this, iH0);
        }

        public final long l() {
            return this.f15692e;
        }

        public final int m() {
            return this.f15693f;
        }

        public final int n() {
            int i10 = this.f15694g;
            return i10 == -1 ? this.f15690c : i10;
        }

        public final int o() {
            return this.f15691d;
        }

        List p() {
            if ((this.f15697j & 1024) != 0) {
                return f15687t;
            }
            List list = this.f15698k;
            return (list == null || list.size() == 0) ? f15687t : this.f15699l;
        }

        boolean q(int i10) {
            return (i10 & this.f15697j) != 0;
        }

        boolean r() {
            return (this.f15697j & 512) != 0 || u();
        }

        boolean s() {
            return (this.f15688a.getParent() == null || this.f15688a.getParent() == this.f15705r) ? false : true;
        }

        boolean t() {
            return (this.f15697j & 1) != 0;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder((getClass().isAnonymousClass() ? "ViewHolder" : getClass().getSimpleName()) + "{" + Integer.toHexString(hashCode()) + " position=" + this.f15690c + " id=" + this.f15692e + ", oldPos=" + this.f15691d + ", pLpos:" + this.f15694g);
            if (x()) {
                sb2.append(" scrap ");
                sb2.append(this.f15702o ? "[changeScrap]" : "[attachedScrap]");
            }
            if (u()) {
                sb2.append(" invalid");
            }
            if (!t()) {
                sb2.append(" unbound");
            }
            if (A()) {
                sb2.append(" update");
            }
            if (w()) {
                sb2.append(" removed");
            }
            if (K()) {
                sb2.append(" ignored");
            }
            if (y()) {
                sb2.append(" tmpDetached");
            }
            if (!v()) {
                sb2.append(" not recyclable(" + this.f15700m + ")");
            }
            if (r()) {
                sb2.append(" undefined adapter position");
            }
            if (this.f15688a.getParent() == null) {
                sb2.append(" no parent");
            }
            sb2.append("}");
            return sb2.toString();
        }

        boolean u() {
            return (this.f15697j & 4) != 0;
        }

        public final boolean v() {
            return (this.f15697j & 16) == 0 && !AbstractC1099b0.P(this.f15688a);
        }

        boolean w() {
            return (this.f15697j & 8) != 0;
        }

        boolean x() {
            return this.f15701n != null;
        }

        boolean y() {
            return (this.f15697j & 256) != 0;
        }

        boolean z() {
            return (this.f15697j & 2) != 0;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$a, reason: case insensitive filesystem */
    class RunnableC1247a implements Runnable {
        RunnableC1247a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = RecyclerView.this;
            if (!recyclerView.f15638v || recyclerView.isLayoutRequested()) {
                return;
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            if (!recyclerView2.f15632s) {
                recyclerView2.requestLayout();
            } else if (recyclerView2.f15644y) {
                recyclerView2.f15642x = true;
            } else {
                recyclerView2.A();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$b, reason: case insensitive filesystem */
    class RunnableC1248b implements Runnable {
        RunnableC1248b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            m mVar = RecyclerView.this.f15593U;
            if (mVar != null) {
                mVar.u();
            }
            RecyclerView.this.f15639v0 = false;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$c, reason: case insensitive filesystem */
    class InterpolatorC1249c implements Interpolator {
        InterpolatorC1249c() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            float f11 = f10 - 1.0f;
            return (f11 * f11 * f11 * f11 * f11) + 1.0f;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$d, reason: case insensitive filesystem */
    class C1250d implements androidx.recyclerview.widget.p.b {
        C1250d() {
        }

        @Override // androidx.recyclerview.widget.p.b
        public void a(F f10, m.b bVar, m.b bVar2) {
            RecyclerView.this.o(f10, bVar, bVar2);
        }

        @Override // androidx.recyclerview.widget.p.b
        public void b(F f10) {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f15622n.q1(f10.f15688a, recyclerView.f15600c);
        }

        @Override // androidx.recyclerview.widget.p.b
        public void c(F f10, m.b bVar, m.b bVar2) {
            RecyclerView.this.f15600c.O(f10);
            RecyclerView.this.q(f10, bVar, bVar2);
        }

        @Override // androidx.recyclerview.widget.p.b
        public void d(F f10, m.b bVar, m.b bVar2) {
            f10.H(false);
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f15580E) {
                if (recyclerView.f15593U.b(f10, f10, bVar, bVar2)) {
                    RecyclerView.this.T0();
                }
            } else if (recyclerView.f15593U.d(f10, bVar, bVar2)) {
                RecyclerView.this.T0();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$e, reason: case insensitive filesystem */
    class C1251e implements b.InterfaceC0275b {
        C1251e() {
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0275b
        public void a(View view) {
            F fL0 = RecyclerView.l0(view);
            if (fL0 != null) {
                fL0.C(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0275b
        public F b(View view) {
            return RecyclerView.l0(view);
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0275b
        public void c(int i10) {
            View childAt = getChildAt(i10);
            if (childAt != null) {
                F fL0 = RecyclerView.l0(childAt);
                if (fL0 != null) {
                    if (fL0.y() && !fL0.K()) {
                        throw new IllegalArgumentException("called detach on an already detached child " + fL0 + RecyclerView.this.V());
                    }
                    if (RecyclerView.f15560J0) {
                        Log.d("RecyclerView", "tmpDetach " + fL0);
                    }
                    fL0.b(256);
                }
            } else if (RecyclerView.f15559I0) {
                throw new IllegalArgumentException("No view at offset " + i10 + RecyclerView.this.V());
            }
            RecyclerView.this.detachViewFromParent(i10);
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0275b
        public void d(View view, int i10) {
            RecyclerView.this.addView(view, i10);
            RecyclerView.this.E(view);
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0275b
        public void e() {
            int childCount = getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = getChildAt(i10);
                RecyclerView.this.F(childAt);
                childAt.clearAnimation();
            }
            RecyclerView.this.removeAllViews();
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0275b
        public int f(View view) {
            return RecyclerView.this.indexOfChild(view);
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0275b
        public void g(View view) {
            F fL0 = RecyclerView.l0(view);
            if (fL0 != null) {
                fL0.D(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0275b
        public View getChildAt(int i10) {
            return RecyclerView.this.getChildAt(i10);
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0275b
        public int getChildCount() {
            return RecyclerView.this.getChildCount();
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0275b
        public void h(int i10) {
            View childAt = RecyclerView.this.getChildAt(i10);
            if (childAt != null) {
                RecyclerView.this.F(childAt);
                childAt.clearAnimation();
            }
            RecyclerView.this.removeViewAt(i10);
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0275b
        public void i(View view, int i10, ViewGroup.LayoutParams layoutParams) {
            F fL0 = RecyclerView.l0(view);
            if (fL0 != null) {
                if (!fL0.y() && !fL0.K()) {
                    throw new IllegalArgumentException("Called attach on a child which is not detached: " + fL0 + RecyclerView.this.V());
                }
                if (RecyclerView.f15560J0) {
                    Log.d("RecyclerView", "reAttach " + fL0);
                }
                fL0.f();
            } else if (RecyclerView.f15559I0) {
                throw new IllegalArgumentException("No ViewHolder found for child: " + view + ", index: " + i10 + RecyclerView.this.V());
            }
            RecyclerView.this.attachViewToParent(view, i10, layoutParams);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$f, reason: case insensitive filesystem */
    class C1252f implements a.InterfaceC0274a {
        C1252f() {
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0274a
        public void a(int i10, int i11) {
            RecyclerView.this.J0(i10, i11);
            RecyclerView.this.f15633s0 = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0274a
        public void b(a.b bVar) {
            i(bVar);
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0274a
        public void c(a.b bVar) {
            i(bVar);
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0274a
        public void d(int i10, int i11) {
            RecyclerView.this.K0(i10, i11, false);
            RecyclerView.this.f15633s0 = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0274a
        public void e(int i10, int i11, Object obj) {
            RecyclerView.this.H1(i10, i11, obj);
            RecyclerView.this.f15635t0 = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0274a
        public F f(int i10) {
            F fF0 = RecyclerView.this.f0(i10, true);
            if (fF0 == null) {
                return null;
            }
            if (!RecyclerView.this.f15606f.n(fF0.f15688a)) {
                return fF0;
            }
            if (RecyclerView.f15560J0) {
                Log.d("RecyclerView", "assuming view holder cannot be find because it is hidden");
            }
            return null;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0274a
        public void g(int i10, int i11) {
            RecyclerView.this.I0(i10, i11);
            RecyclerView.this.f15633s0 = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0274a
        public void h(int i10, int i11) {
            RecyclerView.this.K0(i10, i11, true);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f15633s0 = true;
            recyclerView.f15627p0.f15666d += i11;
        }

        void i(a.b bVar) {
            int i10 = bVar.f15840a;
            if (i10 == 1) {
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.f15622n.V0(recyclerView, bVar.f15841b, bVar.f15843d);
                return;
            }
            if (i10 == 2) {
                RecyclerView recyclerView2 = RecyclerView.this;
                recyclerView2.f15622n.Y0(recyclerView2, bVar.f15841b, bVar.f15843d);
            } else if (i10 == 4) {
                RecyclerView recyclerView3 = RecyclerView.this;
                recyclerView3.f15622n.a1(recyclerView3, bVar.f15841b, bVar.f15843d, bVar.f15842c);
            } else {
                if (i10 != 8) {
                    return;
                }
                RecyclerView recyclerView4 = RecyclerView.this;
                recyclerView4.f15622n.X0(recyclerView4, bVar.f15841b, bVar.f15843d, 1);
            }
        }
    }

    static /* synthetic */ class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f15712a;

        static {
            int[] iArr = new int[h.a.values().length];
            f15712a = iArr;
            try {
                iArr[h.a.PREVENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15712a[h.a.PREVENT_WHEN_EMPTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static abstract class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final i f15713a = new i();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f15714b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private a f15715c = a.ALLOW;

        public enum a {
            ALLOW,
            PREVENT_WHEN_EMPTY,
            PREVENT
        }

        public final void a(F f10, int i10) {
            boolean z10 = f10.f15706s == null;
            if (z10) {
                f10.f15690c = i10;
                if (i()) {
                    f10.f15692e = f(i10);
                }
                f10.G(1, 519);
                I.l.a("RV OnBindView");
            }
            f10.f15706s = this;
            if (RecyclerView.f15559I0) {
                if (f10.f15688a.getParent() == null && AbstractC1099b0.R(f10.f15688a) != f10.y()) {
                    throw new IllegalStateException("Temp-detached state out of sync with reality. holder.isTmpDetached(): " + f10.y() + ", attached to window: " + AbstractC1099b0.R(f10.f15688a) + ", holder: " + f10);
                }
                if (f10.f15688a.getParent() == null && AbstractC1099b0.R(f10.f15688a)) {
                    throw new IllegalStateException("Attempting to bind attached holder with no parent (AKA temp detached): " + f10);
                }
            }
            p(f10, i10, f10.p());
            if (z10) {
                f10.d();
                ViewGroup.LayoutParams layoutParams = f10.f15688a.getLayoutParams();
                if (layoutParams instanceof q) {
                    ((q) layoutParams).f15757c = true;
                }
                I.l.b();
            }
        }

        boolean b() {
            int i10 = g.f15712a[this.f15715c.ordinal()];
            return i10 != 1 && (i10 != 2 || e() > 0);
        }

        public final F c(ViewGroup viewGroup, int i10) {
            try {
                I.l.a("RV CreateView");
                F fQ = q(viewGroup, i10);
                if (fQ.f15688a.getParent() != null) {
                    throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                }
                fQ.f15693f = i10;
                I.l.b();
                return fQ;
            } catch (Throwable th) {
                I.l.b();
                throw th;
            }
        }

        public int d(h hVar, F f10, int i10) {
            if (hVar == this) {
                return i10;
            }
            return -1;
        }

        public abstract int e();

        public long f(int i10) {
            return -1L;
        }

        public int g(int i10) {
            return 0;
        }

        public final boolean h() {
            return this.f15713a.a();
        }

        public final boolean i() {
            return this.f15714b;
        }

        public final void j() {
            this.f15713a.b();
        }

        public final void k(int i10) {
            this.f15713a.c(i10, 1);
        }

        public final void l(int i10, int i11) {
            this.f15713a.d(i10, i11);
        }

        public final void m(int i10) {
            this.f15713a.d(i10, 1);
        }

        public void n(RecyclerView recyclerView) {
        }

        public abstract void o(F f10, int i10);

        public void p(F f10, int i10, List list) {
            o(f10, i10);
        }

        public abstract F q(ViewGroup viewGroup, int i10);

        public void r(RecyclerView recyclerView) {
        }

        public boolean s(F f10) {
            return false;
        }

        public void t(F f10) {
        }

        public void u(F f10) {
        }

        public void v(F f10) {
        }

        public void w(j jVar) {
            this.f15713a.registerObserver(jVar);
        }

        public void x(boolean z10) {
            if (h()) {
                throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
            }
            this.f15714b = z10;
        }

        public void y(j jVar) {
            this.f15713a.unregisterObserver(jVar);
        }
    }

    static class i extends Observable {
        i() {
        }

        public boolean a() {
            return !((Observable) this).mObservers.isEmpty();
        }

        public void b() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((j) ((Observable) this).mObservers.get(size)).a();
            }
        }

        public void c(int i10, int i11) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((j) ((Observable) this).mObservers.get(size)).b(i10, i11);
            }
        }

        public void d(int i10, int i11) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((j) ((Observable) this).mObservers.get(size)).c(i10, i11);
            }
        }
    }

    public static abstract class j {
        public abstract void a();

        public abstract void b(int i10, int i11);

        public abstract void c(int i10, int i11);
    }

    public interface k {
    }

    public static class l {
        protected abstract EdgeEffect a(RecyclerView recyclerView, int i10);
    }

    public static abstract class m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private a f15720a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ArrayList f15721b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f15722c = 120;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f15723d = 120;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f15724e = 250;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f15725f = 250;

        interface a {
            void a(F f10);
        }

        public static class b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f15726a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f15727b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f15728c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f15729d;

            public b a(F f10) {
                return b(f10, 0);
            }

            public b b(F f10, int i10) {
                View view = f10.f15688a;
                this.f15726a = view.getLeft();
                this.f15727b = view.getTop();
                this.f15728c = view.getRight();
                this.f15729d = view.getBottom();
                return this;
            }
        }

        static int e(F f10) {
            int i10 = f10.f15697j;
            int i11 = i10 & 14;
            if (f10.u()) {
                return 4;
            }
            if ((i10 & 4) == 0) {
                int iO = f10.o();
                int iJ = f10.j();
                if (iO != -1 && iJ != -1 && iO != iJ) {
                    return i11 | CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE;
                }
            }
            return i11;
        }

        public abstract boolean a(F f10, b bVar, b bVar2);

        public abstract boolean b(F f10, F f11, b bVar, b bVar2);

        public abstract boolean c(F f10, b bVar, b bVar2);

        public abstract boolean d(F f10, b bVar, b bVar2);

        public abstract boolean f(F f10);

        public boolean g(F f10, List list) {
            return f(f10);
        }

        public final void h(F f10) {
            r(f10);
            a aVar = this.f15720a;
            if (aVar != null) {
                aVar.a(f10);
            }
        }

        public final void i() {
            if (this.f15721b.size() <= 0) {
                this.f15721b.clear();
            } else {
                android.support.v4.media.session.b.a(this.f15721b.get(0));
                throw null;
            }
        }

        public abstract void j(F f10);

        public abstract void k();

        public long l() {
            return this.f15722c;
        }

        public long m() {
            return this.f15725f;
        }

        public long n() {
            return this.f15724e;
        }

        public long o() {
            return this.f15723d;
        }

        public abstract boolean p();

        public b q() {
            return new b();
        }

        public void r(F f10) {
        }

        public b s(B b10, F f10) {
            return q().a(f10);
        }

        public b t(B b10, F f10, int i10, List list) {
            return q().a(f10);
        }

        public abstract void u();

        void v(a aVar) {
            this.f15720a = aVar;
        }
    }

    private class n implements m.a {
        n() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.m.a
        public void a(F f10) {
            f10.H(true);
            if (f10.f15695h != null && f10.f15696i == null) {
                f10.f15695h = null;
            }
            f10.f15696i = null;
            if (f10.J() || RecyclerView.this.e1(f10.f15688a) || !f10.y()) {
                return;
            }
            RecyclerView.this.removeDetachedView(f10.f15688a, false);
        }
    }

    public static abstract class o {
        public void d(Rect rect, int i10, RecyclerView recyclerView) {
            rect.set(0, 0, 0, 0);
        }

        public void e(Rect rect, View view, RecyclerView recyclerView, B b10) {
            d(rect, ((q) view.getLayoutParams()).a(), recyclerView);
        }

        public void f(Canvas canvas, RecyclerView recyclerView) {
        }

        public void g(Canvas canvas, RecyclerView recyclerView, B b10) {
            f(canvas, recyclerView);
        }

        public void h(Canvas canvas, RecyclerView recyclerView) {
        }

        public void i(Canvas canvas, RecyclerView recyclerView, B b10) {
            h(canvas, recyclerView);
        }
    }

    public interface r {
        void a(View view);

        void b(View view);
    }

    public static abstract class s {
        public abstract boolean a(int i10, int i11);
    }

    public interface t {
        void a(RecyclerView recyclerView, MotionEvent motionEvent);

        boolean b(RecyclerView recyclerView, MotionEvent motionEvent);

        void c(boolean z10);
    }

    public static abstract class u {
        public void a(RecyclerView recyclerView, int i10) {
        }

        public abstract void b(RecyclerView recyclerView, int i10, int i11);
    }

    public static class v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        SparseArray f15759a = new SparseArray();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f15760b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Set f15761c = Collections.newSetFromMap(new IdentityHashMap());

        static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final ArrayList f15762a = new ArrayList();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f15763b = 5;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            long f15764c = 0;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            long f15765d = 0;

            a() {
            }
        }

        private a i(int i10) {
            a aVar = (a) this.f15759a.get(i10);
            if (aVar != null) {
                return aVar;
            }
            a aVar2 = new a();
            this.f15759a.put(i10, aVar2);
            return aVar2;
        }

        void a() {
            this.f15760b++;
        }

        void b(h hVar) {
            this.f15761c.add(hVar);
        }

        public void c() {
            for (int i10 = 0; i10 < this.f15759a.size(); i10++) {
                a aVar = (a) this.f15759a.valueAt(i10);
                Iterator it = aVar.f15762a.iterator();
                while (it.hasNext()) {
                    Q.a.a(((F) it.next()).f15688a);
                }
                aVar.f15762a.clear();
            }
        }

        void d() {
            this.f15760b--;
        }

        void e(h hVar, boolean z10) {
            this.f15761c.remove(hVar);
            if (this.f15761c.size() != 0 || z10) {
                return;
            }
            for (int i10 = 0; i10 < this.f15759a.size(); i10++) {
                SparseArray sparseArray = this.f15759a;
                ArrayList arrayList = ((a) sparseArray.get(sparseArray.keyAt(i10))).f15762a;
                for (int i11 = 0; i11 < arrayList.size(); i11++) {
                    Q.a.a(((F) arrayList.get(i11)).f15688a);
                }
            }
        }

        void f(int i10, long j10) {
            a aVarI = i(i10);
            aVarI.f15765d = l(aVarI.f15765d, j10);
        }

        void g(int i10, long j10) {
            a aVarI = i(i10);
            aVarI.f15764c = l(aVarI.f15764c, j10);
        }

        public F h(int i10) {
            a aVar = (a) this.f15759a.get(i10);
            if (aVar == null || aVar.f15762a.isEmpty()) {
                return null;
            }
            ArrayList arrayList = aVar.f15762a;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (!((F) arrayList.get(size)).s()) {
                    return (F) arrayList.remove(size);
                }
            }
            return null;
        }

        void j(h hVar, h hVar2, boolean z10) {
            if (hVar != null) {
                d();
            }
            if (!z10 && this.f15760b == 0) {
                c();
            }
            if (hVar2 != null) {
                a();
            }
        }

        public void k(F f10) {
            int iM = f10.m();
            ArrayList arrayList = i(iM).f15762a;
            if (((a) this.f15759a.get(iM)).f15763b <= arrayList.size()) {
                Q.a.a(f10.f15688a);
            } else {
                if (RecyclerView.f15559I0 && arrayList.contains(f10)) {
                    throw new IllegalArgumentException("this scrap item already exists");
                }
                f10.E();
                arrayList.add(f10);
            }
        }

        long l(long j10, long j11) {
            return j10 == 0 ? j11 : ((j10 / 4) * 3) + (j11 / 4);
        }

        boolean m(int i10, long j10, long j11) {
            long j12 = i(i10).f15765d;
            return j12 == 0 || j10 + j12 < j11;
        }

        boolean n(int i10, long j10, long j11) {
            long j12 = i(i10).f15764c;
            return j12 == 0 || j10 + j12 < j11;
        }
    }

    public final class w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ArrayList f15766a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ArrayList f15767b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final ArrayList f15768c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List f15769d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f15770e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f15771f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        v f15772g;

        public w() {
            ArrayList arrayList = new ArrayList();
            this.f15766a = arrayList;
            this.f15767b = null;
            this.f15768c = new ArrayList();
            this.f15769d = Collections.unmodifiableList(arrayList);
            this.f15770e = 2;
            this.f15771f = 2;
        }

        private void B(h hVar) {
            C(hVar, false);
        }

        private void C(h hVar, boolean z10) {
            v vVar = this.f15772g;
            if (vVar != null) {
                vVar.e(hVar, z10);
            }
        }

        private boolean M(F f10, int i10, int i11, long j10) {
            f10.f15706s = null;
            f10.f15705r = RecyclerView.this;
            int iM = f10.m();
            long nanoTime = RecyclerView.this.getNanoTime();
            boolean z10 = false;
            if (j10 != Long.MAX_VALUE && !this.f15772g.m(iM, nanoTime, j10)) {
                return false;
            }
            if (f10.y()) {
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.attachViewToParent(f10.f15688a, recyclerView.getChildCount(), f10.f15688a.getLayoutParams());
                z10 = true;
            }
            RecyclerView.this.f15620m.a(f10, i10);
            if (z10) {
                RecyclerView.this.detachViewFromParent(f10.f15688a);
            }
            this.f15772g.f(f10.m(), RecyclerView.this.getNanoTime() - nanoTime);
            b(f10);
            if (RecyclerView.this.f15627p0.e()) {
                f10.f15694g = i11;
            }
            return true;
        }

        private void b(F f10) {
            if (RecyclerView.this.z0()) {
                View view = f10.f15688a;
                if (AbstractC1099b0.x(view) == 0) {
                    AbstractC1099b0.w0(view, 1);
                }
                androidx.recyclerview.widget.k kVar = RecyclerView.this.f15641w0;
                if (kVar == null) {
                    return;
                }
                C1096a c1096aC = kVar.c();
                if (c1096aC instanceof androidx.recyclerview.widget.k.a) {
                    ((androidx.recyclerview.widget.k.a) c1096aC).d(view);
                }
                AbstractC1099b0.n0(view, c1096aC);
            }
        }

        private void q(ViewGroup viewGroup, boolean z10) {
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt instanceof ViewGroup) {
                    q((ViewGroup) childAt, true);
                }
            }
            if (z10) {
                if (viewGroup.getVisibility() == 4) {
                    viewGroup.setVisibility(0);
                    viewGroup.setVisibility(4);
                } else {
                    int visibility = viewGroup.getVisibility();
                    viewGroup.setVisibility(4);
                    viewGroup.setVisibility(visibility);
                }
            }
        }

        private void r(F f10) {
            View view = f10.f15688a;
            if (view instanceof ViewGroup) {
                q((ViewGroup) view, false);
            }
        }

        private void u() {
            if (this.f15772g != null) {
                RecyclerView recyclerView = RecyclerView.this;
                if (recyclerView.f15620m == null || !recyclerView.isAttachedToWindow()) {
                    return;
                }
                this.f15772g.b(RecyclerView.this.f15620m);
            }
        }

        void A() {
            for (int i10 = 0; i10 < this.f15768c.size(); i10++) {
                Q.a.a(((F) this.f15768c.get(i10)).f15688a);
            }
            B(RecyclerView.this.f15620m);
        }

        void D(View view) {
            F fL0 = RecyclerView.l0(view);
            fL0.f15701n = null;
            fL0.f15702o = false;
            fL0.e();
            H(fL0);
        }

        void E() {
            for (int size = this.f15768c.size() - 1; size >= 0; size--) {
                F(size);
            }
            this.f15768c.clear();
            if (RecyclerView.f15566P0) {
                RecyclerView.this.f15625o0.b();
            }
        }

        void F(int i10) {
            if (RecyclerView.f15560J0) {
                Log.d("RecyclerView", "Recycling cached view at index " + i10);
            }
            F f10 = (F) this.f15768c.get(i10);
            if (RecyclerView.f15560J0) {
                Log.d("RecyclerView", "CachedViewHolder to be recycled: " + f10);
            }
            a(f10, true);
            this.f15768c.remove(i10);
        }

        public void G(View view) {
            F fL0 = RecyclerView.l0(view);
            if (fL0.y()) {
                RecyclerView.this.removeDetachedView(view, false);
            }
            if (fL0.x()) {
                fL0.L();
            } else if (fL0.M()) {
                fL0.e();
            }
            H(fL0);
            if (RecyclerView.this.f15593U == null || fL0.v()) {
                return;
            }
            RecyclerView.this.f15593U.j(fL0);
        }

        void H(F f10) {
            boolean z10;
            boolean z11 = false;
            boolean z12 = true;
            if (f10.x() || f10.f15688a.getParent() != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Scrapped or attached views may not be recycled. isScrap:");
                sb2.append(f10.x());
                sb2.append(" isAttached:");
                sb2.append(f10.f15688a.getParent() != null);
                sb2.append(RecyclerView.this.V());
                throw new IllegalArgumentException(sb2.toString());
            }
            if (f10.y()) {
                throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + f10 + RecyclerView.this.V());
            }
            if (f10.K()) {
                throw new IllegalArgumentException("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle." + RecyclerView.this.V());
            }
            boolean zH = f10.h();
            h hVar = RecyclerView.this.f15620m;
            boolean z13 = hVar != null && zH && hVar.s(f10);
            if (RecyclerView.f15559I0 && this.f15768c.contains(f10)) {
                throw new IllegalArgumentException("cached view received recycle internal? " + f10 + RecyclerView.this.V());
            }
            if (z13 || f10.v()) {
                if (this.f15771f <= 0 || f10.q(526)) {
                    z10 = false;
                } else {
                    int size = this.f15768c.size();
                    if (size >= this.f15771f && size > 0) {
                        F(0);
                        size--;
                    }
                    if (RecyclerView.f15566P0 && size > 0 && !RecyclerView.this.f15625o0.d(f10.f15690c)) {
                        int i10 = size - 1;
                        while (i10 >= 0) {
                            if (!RecyclerView.this.f15625o0.d(((F) this.f15768c.get(i10)).f15690c)) {
                                break;
                            } else {
                                i10--;
                            }
                        }
                        size = i10 + 1;
                    }
                    this.f15768c.add(size, f10);
                    z10 = true;
                }
                if (z10) {
                    z12 = false;
                } else {
                    a(f10, true);
                }
                z11 = z10;
            } else {
                if (RecyclerView.f15560J0) {
                    Log.d("RecyclerView", "trying to recycle a non-recycleable holder. Hopefully, it will re-visit here. We are still removing it from animation lists" + RecyclerView.this.V());
                }
                z12 = false;
            }
            RecyclerView.this.f15608g.q(f10);
            if (z11 || z12 || !zH) {
                return;
            }
            Q.a.a(f10.f15688a);
            f10.f15706s = null;
            f10.f15705r = null;
        }

        void I(View view) {
            F fL0 = RecyclerView.l0(view);
            if (!fL0.q(12) && fL0.z() && !RecyclerView.this.s(fL0)) {
                if (this.f15767b == null) {
                    this.f15767b = new ArrayList();
                }
                fL0.I(this, true);
                this.f15767b.add(fL0);
                return;
            }
            if (!fL0.u() || fL0.w() || RecyclerView.this.f15620m.i()) {
                fL0.I(this, false);
                this.f15766a.add(fL0);
            } else {
                throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool." + RecyclerView.this.V());
            }
        }

        void J(v vVar) {
            B(RecyclerView.this.f15620m);
            v vVar2 = this.f15772g;
            if (vVar2 != null) {
                vVar2.d();
            }
            this.f15772g = vVar;
            if (vVar != null && RecyclerView.this.getAdapter() != null) {
                this.f15772g.a();
            }
            u();
        }

        void K(D d10) {
        }

        public void L(int i10) {
            this.f15770e = i10;
            P();
        }

        /* JADX WARN: Code duplicated, block: B:100:0x0217  */
        /* JADX WARN: Code duplicated, block: B:103:0x021d A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:105:0x0220  */
        /* JADX WARN: Code duplicated, block: B:18:0x0037 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:19:0x0039  */
        /* JADX WARN: Code duplicated, block: B:21:0x0043  */
        /* JADX WARN: Code duplicated, block: B:22:0x004e  */
        /* JADX WARN: Code duplicated, block: B:24:0x0054  */
        /* JADX WARN: Code duplicated, block: B:27:0x005c  */
        /* JADX WARN: Code duplicated, block: B:29:0x005f  */
        /* JADX WARN: Code duplicated, block: B:72:0x0171  */
        /* JADX WARN: Code duplicated, block: B:78:0x019d  */
        /* JADX WARN: Code duplicated, block: B:80:0x01a3  */
        /* JADX WARN: Code duplicated, block: B:88:0x01b6  */
        /* JADX WARN: Code duplicated, block: B:96:0x01f3  */
        /* JADX WARN: Code duplicated, block: B:97:0x0201  */
        /* JADX WARN: Code duplicated, block: B:99:0x0209  */
        F N(int i10, boolean z10, long j10) {
            F fC;
            boolean z11;
            F f10;
            boolean z12;
            boolean zM;
            ViewGroup.LayoutParams layoutParams;
            q qVar;
            int iM;
            RecyclerView recyclerViewB0;
            if (i10 < 0 || i10 >= RecyclerView.this.f15627p0.b()) {
                throw new IndexOutOfBoundsException("Invalid item position " + i10 + "(" + i10 + "). Item count:" + RecyclerView.this.f15627p0.b() + RecyclerView.this.V());
            }
            if (RecyclerView.this.f15627p0.e()) {
                fC = h(i10);
                if (fC != null) {
                    z11 = true;
                }
                if (fC == null && (fC = m(i10, z10)) != null) {
                    if (Q(fC)) {
                        z11 = true;
                    } else {
                        if (!z10) {
                            fC.b(4);
                            if (fC.x()) {
                                RecyclerView.this.removeDetachedView(fC.f15688a, false);
                                fC.L();
                            } else if (fC.M()) {
                                fC.e();
                            }
                            H(fC);
                        }
                        fC = null;
                    }
                }
                if (fC == null) {
                    iM = RecyclerView.this.f15604e.m(i10);
                    if (iM >= 0 || iM >= RecyclerView.this.f15620m.e()) {
                        throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i10 + "(offset:" + iM + ").state:" + RecyclerView.this.f15627p0.b() + RecyclerView.this.V());
                    }
                    int iG = RecyclerView.this.f15620m.g(iM);
                    if (RecyclerView.this.f15620m.i() && (fC = l(RecyclerView.this.f15620m.f(iM), iG, z10)) != null) {
                        fC.f15690c = iM;
                        z11 = true;
                    }
                    if (fC == null) {
                        if (RecyclerView.f15560J0) {
                            Log.d("RecyclerView", "tryGetViewHolderForPositionByDeadline(" + i10 + ") fetching from shared pool");
                        }
                        fC = i().h(iG);
                        if (fC != null) {
                            fC.E();
                            if (RecyclerView.f15563M0) {
                                r(fC);
                            }
                        }
                    }
                    if (fC == null) {
                        long nanoTime = RecyclerView.this.getNanoTime();
                        if (j10 != Long.MAX_VALUE && !this.f15772g.n(iG, nanoTime, j10)) {
                            return null;
                        }
                        RecyclerView recyclerView = RecyclerView.this;
                        fC = recyclerView.f15620m.c(recyclerView, iG);
                        if (RecyclerView.f15566P0 && (recyclerViewB0 = RecyclerView.b0(fC.f15688a)) != null) {
                            fC.f15689b = new WeakReference(recyclerViewB0);
                        }
                        this.f15772g.g(iG, RecyclerView.this.getNanoTime() - nanoTime);
                        if (RecyclerView.f15560J0) {
                            Log.d("RecyclerView", "tryGetViewHolderForPositionByDeadline created new ViewHolder");
                        }
                    }
                }
                f10 = fC;
                z12 = z11;
                if (z12 && !RecyclerView.this.f15627p0.e() && f10.q(8192)) {
                    f10.G(0, 8192);
                    if (RecyclerView.this.f15627p0.f15673k) {
                        int iE = m.e(f10) | 4096;
                        RecyclerView recyclerView2 = RecyclerView.this;
                        RecyclerView.this.Y0(f10, recyclerView2.f15593U.t(recyclerView2.f15627p0, f10, iE, f10.p()));
                    }
                }
                if (RecyclerView.this.f15627p0.e() || !f10.t()) {
                    if (f10.t() || f10.A() || f10.u()) {
                        if (!RecyclerView.f15559I0 && f10.w()) {
                            throw new IllegalStateException("Removed holder should be bound and it should come here only in pre-layout. Holder: " + f10 + RecyclerView.this.V());
                        }
                        zM = M(f10, RecyclerView.this.f15604e.m(i10), i10, j10);
                    }
                    layoutParams = f10.f15688a.getLayoutParams();
                    if (layoutParams == null) {
                        qVar = (q) RecyclerView.this.generateDefaultLayoutParams();
                        f10.f15688a.setLayoutParams(qVar);
                    } else if (RecyclerView.this.checkLayoutParams(layoutParams)) {
                        qVar = (q) layoutParams;
                    } else {
                        qVar = (q) RecyclerView.this.generateLayoutParams(layoutParams);
                        f10.f15688a.setLayoutParams(qVar);
                    }
                    qVar.f15755a = f10;
                    qVar.f15758d = !z12 && zM;
                    return f10;
                }
                f10.f15694g = i10;
                zM = false;
                layoutParams = f10.f15688a.getLayoutParams();
                if (layoutParams == null) {
                    qVar = (q) RecyclerView.this.generateDefaultLayoutParams();
                    f10.f15688a.setLayoutParams(qVar);
                } else if (RecyclerView.this.checkLayoutParams(layoutParams)) {
                    qVar = (q) RecyclerView.this.generateLayoutParams(layoutParams);
                    f10.f15688a.setLayoutParams(qVar);
                } else {
                    qVar = (q) layoutParams;
                }
                qVar.f15755a = f10;
                qVar.f15758d = !z12 && zM;
                return f10;
            }
            fC = null;
            z11 = false;
            if (fC == null) {
                if (Q(fC)) {
                    if (!z10) {
                        fC.b(4);
                        if (fC.x()) {
                            RecyclerView.this.removeDetachedView(fC.f15688a, false);
                            fC.L();
                        } else if (fC.M()) {
                            fC.e();
                        }
                        H(fC);
                    }
                    fC = null;
                } else {
                    z11 = true;
                }
            }
            if (fC == null) {
                iM = RecyclerView.this.f15604e.m(i10);
                if (iM >= 0) {
                }
                throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i10 + "(offset:" + iM + ").state:" + RecyclerView.this.f15627p0.b() + RecyclerView.this.V());
            }
            f10 = fC;
            z12 = z11;
            if (z12) {
                f10.G(0, 8192);
                if (RecyclerView.this.f15627p0.f15673k) {
                    int iE2 = m.e(f10) | 4096;
                    RecyclerView recyclerView3 = RecyclerView.this;
                    RecyclerView.this.Y0(f10, recyclerView3.f15593U.t(recyclerView3.f15627p0, f10, iE2, f10.p()));
                }
            }
            if (RecyclerView.this.f15627p0.e()) {
                if (f10.t()) {
                }
                if (!RecyclerView.f15559I0) {
                }
                zM = M(f10, RecyclerView.this.f15604e.m(i10), i10, j10);
            } else {
                if (f10.t()) {
                }
                if (!RecyclerView.f15559I0) {
                }
                zM = M(f10, RecyclerView.this.f15604e.m(i10), i10, j10);
            }
            layoutParams = f10.f15688a.getLayoutParams();
            if (layoutParams == null) {
                qVar = (q) RecyclerView.this.generateDefaultLayoutParams();
                f10.f15688a.setLayoutParams(qVar);
            } else if (RecyclerView.this.checkLayoutParams(layoutParams)) {
                qVar = (q) RecyclerView.this.generateLayoutParams(layoutParams);
                f10.f15688a.setLayoutParams(qVar);
            } else {
                qVar = (q) layoutParams;
            }
            qVar.f15755a = f10;
            qVar.f15758d = !z12 && zM;
            return f10;
        }

        void O(F f10) {
            if (f10.f15702o) {
                this.f15767b.remove(f10);
            } else {
                this.f15766a.remove(f10);
            }
            f10.f15701n = null;
            f10.f15702o = false;
            f10.e();
        }

        void P() {
            p pVar = RecyclerView.this.f15622n;
            this.f15771f = this.f15770e + (pVar != null ? pVar.f15743m : 0);
            for (int size = this.f15768c.size() - 1; size >= 0 && this.f15768c.size() > this.f15771f; size--) {
                F(size);
            }
        }

        boolean Q(F f10) {
            if (f10.w()) {
                if (!RecyclerView.f15559I0 || RecyclerView.this.f15627p0.e()) {
                    return RecyclerView.this.f15627p0.e();
                }
                throw new IllegalStateException("should not receive a removed view unless it is pre layout" + RecyclerView.this.V());
            }
            int i10 = f10.f15690c;
            if (i10 >= 0 && i10 < RecyclerView.this.f15620m.e()) {
                if (RecyclerView.this.f15627p0.e() || RecyclerView.this.f15620m.g(f10.f15690c) == f10.m()) {
                    return !RecyclerView.this.f15620m.i() || f10.l() == RecyclerView.this.f15620m.f(f10.f15690c);
                }
                return false;
            }
            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + f10 + RecyclerView.this.V());
        }

        void R(int i10, int i11) {
            int i12;
            int i13 = i11 + i10;
            for (int size = this.f15768c.size() - 1; size >= 0; size--) {
                F f10 = (F) this.f15768c.get(size);
                if (f10 != null && (i12 = f10.f15690c) >= i10 && i12 < i13) {
                    f10.b(2);
                    F(size);
                }
            }
        }

        void a(F f10, boolean z10) {
            RecyclerView.u(f10);
            View view = f10.f15688a;
            androidx.recyclerview.widget.k kVar = RecyclerView.this.f15641w0;
            if (kVar != null) {
                C1096a c1096aC = kVar.c();
                AbstractC1099b0.n0(view, c1096aC instanceof androidx.recyclerview.widget.k.a ? ((androidx.recyclerview.widget.k.a) c1096aC).c(view) : null);
            }
            if (z10) {
                g(f10);
            }
            f10.f15706s = null;
            f10.f15705r = null;
            i().k(f10);
        }

        public void c() {
            this.f15766a.clear();
            E();
        }

        void d() {
            int size = this.f15768c.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((F) this.f15768c.get(i10)).c();
            }
            int size2 = this.f15766a.size();
            for (int i11 = 0; i11 < size2; i11++) {
                ((F) this.f15766a.get(i11)).c();
            }
            ArrayList arrayList = this.f15767b;
            if (arrayList != null) {
                int size3 = arrayList.size();
                for (int i12 = 0; i12 < size3; i12++) {
                    ((F) this.f15767b.get(i12)).c();
                }
            }
        }

        void e() {
            this.f15766a.clear();
            ArrayList arrayList = this.f15767b;
            if (arrayList != null) {
                arrayList.clear();
            }
        }

        public int f(int i10) {
            if (i10 >= 0 && i10 < RecyclerView.this.f15627p0.b()) {
                return !RecyclerView.this.f15627p0.e() ? i10 : RecyclerView.this.f15604e.m(i10);
            }
            throw new IndexOutOfBoundsException("invalid position " + i10 + ". State item count is " + RecyclerView.this.f15627p0.b() + RecyclerView.this.V());
        }

        void g(F f10) {
            RecyclerView.this.getClass();
            if (RecyclerView.this.f15624o.size() > 0) {
                android.support.v4.media.session.b.a(RecyclerView.this.f15624o.get(0));
                throw null;
            }
            h hVar = RecyclerView.this.f15620m;
            if (hVar != null) {
                hVar.v(f10);
            }
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f15627p0 != null) {
                recyclerView.f15608g.q(f10);
            }
            if (RecyclerView.f15560J0) {
                Log.d("RecyclerView", "dispatchViewRecycled: " + f10);
            }
        }

        F h(int i10) {
            int size;
            int iM;
            ArrayList arrayList = this.f15767b;
            if (arrayList != null && (size = arrayList.size()) != 0) {
                for (int i11 = 0; i11 < size; i11++) {
                    F f10 = (F) this.f15767b.get(i11);
                    if (!f10.M() && f10.n() == i10) {
                        f10.b(32);
                        return f10;
                    }
                }
                if (RecyclerView.this.f15620m.i() && (iM = RecyclerView.this.f15604e.m(i10)) > 0 && iM < RecyclerView.this.f15620m.e()) {
                    long jF = RecyclerView.this.f15620m.f(iM);
                    for (int i12 = 0; i12 < size; i12++) {
                        F f11 = (F) this.f15767b.get(i12);
                        if (!f11.M() && f11.l() == jF) {
                            f11.b(32);
                            return f11;
                        }
                    }
                }
            }
            return null;
        }

        v i() {
            if (this.f15772g == null) {
                this.f15772g = new v();
                u();
            }
            return this.f15772g;
        }

        int j() {
            return this.f15766a.size();
        }

        public List k() {
            return this.f15769d;
        }

        F l(long j10, int i10, boolean z10) {
            for (int size = this.f15766a.size() - 1; size >= 0; size--) {
                F f10 = (F) this.f15766a.get(size);
                if (f10.l() == j10 && !f10.M()) {
                    if (i10 == f10.m()) {
                        f10.b(32);
                        if (f10.w() && !RecyclerView.this.f15627p0.e()) {
                            f10.G(2, 14);
                        }
                        return f10;
                    }
                    if (!z10) {
                        this.f15766a.remove(size);
                        RecyclerView.this.removeDetachedView(f10.f15688a, false);
                        D(f10.f15688a);
                    }
                }
            }
            int size2 = this.f15768c.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    return null;
                }
                F f11 = (F) this.f15768c.get(size2);
                if (f11.l() == j10 && !f11.s()) {
                    if (i10 == f11.m()) {
                        if (!z10) {
                            this.f15768c.remove(size2);
                        }
                        return f11;
                    }
                    if (!z10) {
                        F(size2);
                        return null;
                    }
                }
            }
        }

        F m(int i10, boolean z10) {
            View viewE;
            int size = this.f15766a.size();
            for (int i11 = 0; i11 < size; i11++) {
                F f10 = (F) this.f15766a.get(i11);
                if (!f10.M() && f10.n() == i10 && !f10.u() && (RecyclerView.this.f15627p0.f15670h || !f10.w())) {
                    f10.b(32);
                    return f10;
                }
            }
            if (!z10 && (viewE = RecyclerView.this.f15606f.e(i10)) != null) {
                F fL0 = RecyclerView.l0(viewE);
                RecyclerView.this.f15606f.s(viewE);
                int iM = RecyclerView.this.f15606f.m(viewE);
                if (iM != -1) {
                    RecyclerView.this.f15606f.d(iM);
                    I(viewE);
                    fL0.b(8224);
                    return fL0;
                }
                throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + fL0 + RecyclerView.this.V());
            }
            int size2 = this.f15768c.size();
            for (int i12 = 0; i12 < size2; i12++) {
                F f11 = (F) this.f15768c.get(i12);
                if (!f11.u() && f11.n() == i10 && !f11.s()) {
                    if (!z10) {
                        this.f15768c.remove(i12);
                    }
                    if (RecyclerView.f15560J0) {
                        Log.d("RecyclerView", "getScrapOrHiddenOrCachedHolderForPosition(" + i10 + ") found match in cache: " + f11);
                    }
                    return f11;
                }
            }
            return null;
        }

        View n(int i10) {
            return ((F) this.f15766a.get(i10)).f15688a;
        }

        public View o(int i10) {
            return p(i10, false);
        }

        View p(int i10, boolean z10) {
            return N(i10, z10, Long.MAX_VALUE).f15688a;
        }

        void s() {
            int size = this.f15768c.size();
            for (int i10 = 0; i10 < size; i10++) {
                q qVar = (q) ((F) this.f15768c.get(i10)).f15688a.getLayoutParams();
                if (qVar != null) {
                    qVar.f15757c = true;
                }
            }
        }

        void t() {
            int size = this.f15768c.size();
            for (int i10 = 0; i10 < size; i10++) {
                F f10 = (F) this.f15768c.get(i10);
                if (f10 != null) {
                    f10.b(6);
                    f10.a(null);
                }
            }
            h hVar = RecyclerView.this.f15620m;
            if (hVar == null || !hVar.i()) {
                E();
            }
        }

        void v(int i10, int i11) {
            int size = this.f15768c.size();
            for (int i12 = 0; i12 < size; i12++) {
                F f10 = (F) this.f15768c.get(i12);
                if (f10 != null && f10.f15690c >= i10) {
                    if (RecyclerView.f15560J0) {
                        Log.d("RecyclerView", "offsetPositionRecordsForInsert cached " + i12 + " holder " + f10 + " now at position " + (f10.f15690c + i11));
                    }
                    f10.B(i11, false);
                }
            }
        }

        void w(int i10, int i11) {
            int i12;
            int i13;
            int i14;
            int i15;
            if (i10 < i11) {
                i12 = -1;
                i14 = i10;
                i13 = i11;
            } else {
                i12 = 1;
                i13 = i10;
                i14 = i11;
            }
            int size = this.f15768c.size();
            for (int i16 = 0; i16 < size; i16++) {
                F f10 = (F) this.f15768c.get(i16);
                if (f10 != null && (i15 = f10.f15690c) >= i14 && i15 <= i13) {
                    if (i15 == i10) {
                        f10.B(i11 - i10, false);
                    } else {
                        f10.B(i12, false);
                    }
                    if (RecyclerView.f15560J0) {
                        Log.d("RecyclerView", "offsetPositionRecordsForMove cached child " + i16 + " holder " + f10);
                    }
                }
            }
        }

        void x(int i10, int i11, boolean z10) {
            int i12 = i10 + i11;
            for (int size = this.f15768c.size() - 1; size >= 0; size--) {
                F f10 = (F) this.f15768c.get(size);
                if (f10 != null) {
                    int i13 = f10.f15690c;
                    if (i13 >= i12) {
                        if (RecyclerView.f15560J0) {
                            Log.d("RecyclerView", "offsetPositionRecordsForRemove cached " + size + " holder " + f10 + " now at position " + (f10.f15690c - i11));
                        }
                        f10.B(-i11, z10);
                    } else if (i13 >= i10) {
                        f10.b(8);
                        F(size);
                    }
                }
            }
        }

        void y(h hVar, h hVar2, boolean z10) {
            c();
            C(hVar, true);
            i().j(hVar, hVar2, z10);
            u();
        }

        void z() {
            u();
        }
    }

    public interface x {
    }

    private class y extends j {
        y() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void a() {
            RecyclerView.this.r(null);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f15627p0.f15669g = true;
            recyclerView.W0(true);
            if (RecyclerView.this.f15604e.p()) {
                return;
            }
            RecyclerView.this.requestLayout();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void b(int i10, int i11) {
            RecyclerView.this.r(null);
            if (RecyclerView.this.f15604e.r(i10, i11)) {
                d();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void c(int i10, int i11) {
            RecyclerView.this.r(null);
            if (RecyclerView.this.f15604e.s(i10, i11)) {
                d();
            }
        }

        void d() {
            if (RecyclerView.f15565O0) {
                RecyclerView recyclerView = RecyclerView.this;
                if (recyclerView.f15634t && recyclerView.f15632s) {
                    AbstractC1099b0.f0(recyclerView, recyclerView.f15612i);
                    return;
                }
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            recyclerView2.f15574B = true;
            recyclerView2.requestLayout();
        }
    }

    static {
        Class cls = Integer.TYPE;
        f15569S0 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        f15570T0 = new InterpolatorC1249c();
        f15571U0 = new C();
    }

    public RecyclerView(Context context) {
        this(context, null);
    }

    private void B(Context context, String str, AttributeSet attributeSet, int i10, int i11) {
        Constructor constructor;
        Object[] objArr;
        if (str != null) {
            String strTrim = str.trim();
            if (strTrim.isEmpty()) {
                return;
            }
            String strO0 = o0(context, strTrim);
            try {
                Class<? extends U> clsAsSubclass = Class.forName(strO0, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(p.class);
                try {
                    constructor = clsAsSubclass.getConstructor(f15569S0);
                    objArr = new Object[]{context, attributeSet, Integer.valueOf(i10), Integer.valueOf(i11)};
                } catch (NoSuchMethodException e10) {
                    try {
                        constructor = clsAsSubclass.getConstructor(new Class[0]);
                        objArr = null;
                    } catch (NoSuchMethodException e11) {
                        e11.initCause(e10);
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + strO0, e11);
                    }
                }
                constructor.setAccessible(true);
                setLayoutManager((p) constructor.newInstance(objArr));
            } catch (ClassCastException e12) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + strO0, e12);
            } catch (ClassNotFoundException e13) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + strO0, e13);
            } catch (IllegalAccessException e14) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + strO0, e14);
            } catch (InstantiationException e15) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + strO0, e15);
            } catch (InvocationTargetException e16) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + strO0, e16);
            }
        }
    }

    private boolean B0(View view, View view2, int i10) {
        int i11;
        if (view2 == null || view2 == this || view2 == view || X(view2) == null) {
            return false;
        }
        if (view == null || X(view) == null) {
            return true;
        }
        this.f15614j.set(0, 0, view.getWidth(), view.getHeight());
        this.f15616k.set(0, 0, view2.getWidth(), view2.getHeight());
        offsetDescendantRectToMyCoords(view, this.f15614j);
        offsetDescendantRectToMyCoords(view2, this.f15616k);
        byte b10 = -1;
        int i12 = this.f15622n.d0() == 1 ? -1 : 1;
        Rect rect = this.f15614j;
        int i13 = rect.left;
        Rect rect2 = this.f15616k;
        int i14 = rect2.left;
        if ((i13 < i14 || rect.right <= i14) && rect.right < rect2.right) {
            i11 = 1;
        } else {
            int i15 = rect.right;
            int i16 = rect2.right;
            i11 = ((i15 > i16 || i13 >= i16) && i13 > i14) ? -1 : 0;
        }
        int i17 = rect.top;
        int i18 = rect2.top;
        if ((i17 < i18 || rect.bottom <= i18) && rect.bottom < rect2.bottom) {
            b10 = 1;
        } else {
            int i19 = rect.bottom;
            int i20 = rect2.bottom;
            if ((i19 <= i20 && i17 < i20) || i17 <= i18) {
                b10 = 0;
            }
        }
        if (i10 == 1) {
            return b10 < 0 || (b10 == 0 && i11 * i12 < 0);
        }
        if (i10 == 2) {
            return b10 > 0 || (b10 == 0 && i11 * i12 > 0);
        }
        if (i10 == 17) {
            return i11 < 0;
        }
        if (i10 == 33) {
            return b10 < 0;
        }
        if (i10 == 66) {
            return i11 > 0;
        }
        if (i10 == 130) {
            return b10 > 0;
        }
        throw new IllegalArgumentException("Invalid direction: " + i10 + V());
    }

    private boolean C1(MotionEvent motionEvent) {
        boolean z10;
        EdgeEffect edgeEffect = this.f15589Q;
        if (edgeEffect == null || androidx.core.widget.d.b(edgeEffect) == 0.0f || canScrollHorizontally(-1)) {
            z10 = false;
        } else {
            androidx.core.widget.d.d(this.f15589Q, 0.0f, 1.0f - (motionEvent.getY() / getHeight()));
            z10 = true;
        }
        EdgeEffect edgeEffect2 = this.f15591S;
        if (edgeEffect2 != null && androidx.core.widget.d.b(edgeEffect2) != 0.0f && !canScrollHorizontally(1)) {
            androidx.core.widget.d.d(this.f15591S, 0.0f, motionEvent.getY() / getHeight());
            z10 = true;
        }
        EdgeEffect edgeEffect3 = this.f15590R;
        if (edgeEffect3 != null && androidx.core.widget.d.b(edgeEffect3) != 0.0f && !canScrollVertically(-1)) {
            androidx.core.widget.d.d(this.f15590R, 0.0f, motionEvent.getX() / getWidth());
            z10 = true;
        }
        EdgeEffect edgeEffect4 = this.f15592T;
        if (edgeEffect4 == null || androidx.core.widget.d.b(edgeEffect4) == 0.0f || canScrollVertically(1)) {
            return z10;
        }
        androidx.core.widget.d.d(this.f15592T, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    private boolean D(int i10, int i11) {
        a0(this.f15643x0);
        int[] iArr = this.f15643x0;
        return (iArr[0] == i10 && iArr[1] == i11) ? false : true;
    }

    private void F0(int i10, int i11, MotionEvent motionEvent, int i12) {
        p pVar = this.f15622n;
        if (pVar == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f15644y) {
            return;
        }
        int[] iArr = this.f15575B0;
        iArr[0] = 0;
        iArr[1] = 0;
        boolean zP = pVar.p();
        boolean zQ = this.f15622n.q();
        int i13 = zQ ? (zP ? 1 : 0) | 2 : zP ? 1 : 0;
        float height = motionEvent == null ? getHeight() / 2.0f : motionEvent.getY();
        float width = motionEvent == null ? getWidth() / 2.0f : motionEvent.getX();
        int iB1 = i10 - b1(i10, height);
        int iC1 = i11 - c1(i11, width);
        B1(i13, i12);
        if (L(zP ? iB1 : 0, zQ ? iC1 : 0, this.f15575B0, this.f15647z0, i12)) {
            int[] iArr2 = this.f15575B0;
            iB1 -= iArr2[0];
            iC1 -= iArr2[1];
        }
        o1(zP ? iB1 : 0, zQ ? iC1 : 0, motionEvent, i12);
        e eVar = this.f15623n0;
        if (eVar != null && (iB1 != 0 || iC1 != 0)) {
            eVar.f(this, iB1, iC1);
        }
        E1(i12);
    }

    private void G() {
        int i10 = this.f15572A;
        this.f15572A = 0;
        if (i10 == 0 || !z0()) {
            return;
        }
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
        accessibilityEventObtain.setEventType(CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE);
        AbstractC0810b.b(accessibilityEventObtain, i10);
        sendAccessibilityEventUnchecked(accessibilityEventObtain);
    }

    private void G1() {
        this.f15621m0.f();
        p pVar = this.f15622n;
        if (pVar != null) {
            pVar.O1();
        }
    }

    private void I() {
        this.f15627p0.a(1);
        W(this.f15627p0);
        this.f15627p0.f15672j = false;
        A1();
        this.f15608g.f();
        N0();
        V0();
        m1();
        B b10 = this.f15627p0;
        b10.f15671i = b10.f15673k && this.f15635t0;
        this.f15635t0 = false;
        this.f15633s0 = false;
        b10.f15670h = b10.f15674l;
        b10.f15668f = this.f15620m.e();
        a0(this.f15643x0);
        if (this.f15627p0.f15673k) {
            int iG = this.f15606f.g();
            for (int i10 = 0; i10 < iG; i10++) {
                F fL0 = l0(this.f15606f.f(i10));
                if (!fL0.K() && (!fL0.u() || this.f15620m.i())) {
                    this.f15608g.e(fL0, this.f15593U.t(this.f15627p0, fL0, m.e(fL0), fL0.p()));
                    if (this.f15627p0.f15671i && fL0.z() && !fL0.w() && !fL0.K() && !fL0.u()) {
                        this.f15608g.c(i0(fL0), fL0);
                    }
                }
            }
        }
        if (this.f15627p0.f15674l) {
            n1();
            B b11 = this.f15627p0;
            boolean z10 = b11.f15669g;
            b11.f15669g = false;
            this.f15622n.b1(this.f15600c, b11);
            this.f15627p0.f15669g = z10;
            for (int i11 = 0; i11 < this.f15606f.g(); i11++) {
                F fL1 = l0(this.f15606f.f(i11));
                if (!fL1.K() && !this.f15608g.i(fL1)) {
                    int iE = m.e(fL1);
                    boolean zQ = fL1.q(8192);
                    if (!zQ) {
                        iE |= 4096;
                    }
                    m.b bVarT = this.f15593U.t(this.f15627p0, fL1, iE, fL1.p());
                    if (zQ) {
                        Y0(fL1, bVarT);
                    } else {
                        this.f15608g.a(fL1, bVarT);
                    }
                }
            }
            v();
        } else {
            v();
        }
        O0();
        D1(false);
        this.f15627p0.f15667e = 2;
    }

    private void J() {
        A1();
        N0();
        this.f15627p0.a(6);
        this.f15604e.j();
        this.f15627p0.f15668f = this.f15620m.e();
        this.f15627p0.f15666d = 0;
        if (this.f15602d != null && this.f15620m.b()) {
            Parcelable parcelable = this.f15602d.f15775c;
            if (parcelable != null) {
                this.f15622n.g1(parcelable);
            }
            this.f15602d = null;
        }
        B b10 = this.f15627p0;
        b10.f15670h = false;
        this.f15622n.b1(this.f15600c, b10);
        B b11 = this.f15627p0;
        b11.f15669g = false;
        b11.f15673k = b11.f15673k && this.f15593U != null;
        b11.f15667e = 4;
        O0();
        D1(false);
    }

    private void K() {
        RecyclerView recyclerView;
        this.f15627p0.a(4);
        A1();
        N0();
        B b10 = this.f15627p0;
        b10.f15667e = 1;
        if (b10.f15673k) {
            for (int iG = this.f15606f.g() - 1; iG >= 0; iG--) {
                F fL0 = l0(this.f15606f.f(iG));
                if (!fL0.K()) {
                    long jI0 = i0(fL0);
                    m.b bVarS = this.f15593U.s(this.f15627p0, fL0);
                    F fG = this.f15608g.g(jI0);
                    if (fG == null || fG.K()) {
                        this.f15608g.d(fL0, bVarS);
                    } else {
                        boolean zH = this.f15608g.h(fG);
                        boolean zH2 = this.f15608g.h(fL0);
                        if (zH && fG == fL0) {
                            this.f15608g.d(fL0, bVarS);
                        } else {
                            m.b bVarN = this.f15608g.n(fG);
                            this.f15608g.d(fL0, bVarS);
                            m.b bVarM = this.f15608g.m(fL0);
                            if (bVarN == null) {
                                r0(jI0, fL0, fG);
                            } else {
                                p(fG, fL0, bVarN, bVarM, zH, zH2);
                            }
                        }
                    }
                }
            }
            recyclerView = this;
            recyclerView.f15608g.o(recyclerView.f15587H0);
        } else {
            recyclerView = this;
        }
        recyclerView.f15622n.p1(recyclerView.f15600c);
        B b11 = recyclerView.f15627p0;
        b11.f15665c = b11.f15668f;
        recyclerView.f15580E = false;
        recyclerView.f15582F = false;
        b11.f15673k = false;
        b11.f15674l = false;
        recyclerView.f15622n.f15738h = false;
        ArrayList arrayList = recyclerView.f15600c.f15767b;
        if (arrayList != null) {
            arrayList.clear();
        }
        p pVar = recyclerView.f15622n;
        if (pVar.f15744n) {
            pVar.f15743m = 0;
            pVar.f15744n = false;
            recyclerView.f15600c.P();
        }
        recyclerView.f15622n.c1(recyclerView.f15627p0);
        O0();
        D1(false);
        recyclerView.f15608g.f();
        int[] iArr = recyclerView.f15643x0;
        if (D(iArr[0], iArr[1])) {
            O(0, 0);
        }
        Z0();
        k1();
    }

    private boolean Q(MotionEvent motionEvent) {
        t tVar = this.f15630r;
        if (tVar == null) {
            if (motionEvent.getAction() == 0) {
                return false;
            }
            return Z(motionEvent);
        }
        tVar.a(this, motionEvent);
        int action = motionEvent.getAction();
        if (action == 3 || action == 1) {
            this.f15630r = null;
        }
        return true;
    }

    private void Q0(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f15595W) {
            int i10 = actionIndex == 0 ? 1 : 0;
            this.f15595W = motionEvent.getPointerId(i10);
            int x10 = (int) (motionEvent.getX(i10) + 0.5f);
            this.f15603d0 = x10;
            this.f15599b0 = x10;
            int y10 = (int) (motionEvent.getY(i10) + 0.5f);
            this.f15605e0 = y10;
            this.f15601c0 = y10;
        }
    }

    private boolean U0() {
        return this.f15593U != null && this.f15622n.P1();
    }

    private void V0() {
        boolean z10;
        if (this.f15580E) {
            this.f15604e.w();
            if (this.f15582F) {
                this.f15622n.W0(this);
            }
        }
        if (U0()) {
            this.f15604e.u();
        } else {
            this.f15604e.j();
        }
        boolean z11 = this.f15633s0 || this.f15635t0;
        this.f15627p0.f15673k = this.f15638v && this.f15593U != null && ((z10 = this.f15580E) || z11 || this.f15622n.f15738h) && (!z10 || this.f15620m.i());
        B b10 = this.f15627p0;
        b10.f15674l = b10.f15673k && z11 && !this.f15580E && U0();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0040  */
    /* JADX WARN: Code duplicated, block: B:13:0x0056  */
    /* JADX WARN: Code duplicated, block: B:15:0x005a  */
    /* JADX WARN: Code duplicated, block: B:16:0x0071  */
    private void X0(float f10, float f11, float f12, float f13) {
        boolean z10;
        boolean z11 = true;
        if (f11 >= 0.0f) {
            if (f11 > 0.0f) {
                T();
                androidx.core.widget.d.d(this.f15591S, f11 / getWidth(), f12 / getHeight());
            } else {
                z10 = false;
            }
            if (f13 < 0.0f) {
                U();
                androidx.core.widget.d.d(this.f15590R, (-f13) / getHeight(), f10 / getWidth());
            } else if (f13 > 0.0f) {
                R();
                androidx.core.widget.d.d(this.f15592T, f13 / getHeight(), 1.0f - (f10 / getWidth()));
            } else {
                z11 = z10;
            }
            if (z11 && f11 == 0.0f && f13 == 0.0f) {
                return;
            }
            AbstractC1099b0.e0(this);
        }
        S();
        androidx.core.widget.d.d(this.f15589Q, (-f11) / getWidth(), 1.0f - (f12 / getHeight()));
        z10 = true;
        if (f13 < 0.0f) {
            U();
            androidx.core.widget.d.d(this.f15590R, (-f13) / getHeight(), f10 / getWidth());
        } else if (f13 > 0.0f) {
            R();
            androidx.core.widget.d.d(this.f15592T, f13 / getHeight(), 1.0f - (f10 / getWidth()));
        } else {
            z11 = z10;
        }
        if (z11) {
        }
        AbstractC1099b0.e0(this);
    }

    private boolean Z(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int size = this.f15628q.size();
        for (int i10 = 0; i10 < size; i10++) {
            t tVar = (t) this.f15628q.get(i10);
            if (tVar.b(this, motionEvent) && action != 3) {
                this.f15630r = tVar;
                return true;
            }
        }
        return false;
    }

    private void Z0() {
        View viewFindViewById;
        if (!this.f15619l0 || this.f15620m == null || !hasFocus() || getDescendantFocusability() == 393216) {
            return;
        }
        if (getDescendantFocusability() == 131072 && isFocused()) {
            return;
        }
        if (!isFocused()) {
            View focusedChild = getFocusedChild();
            if (!f15568R0 || (focusedChild.getParent() != null && focusedChild.hasFocus())) {
                if (!this.f15606f.n(focusedChild)) {
                    return;
                }
            } else if (this.f15606f.g() == 0) {
                requestFocus();
                return;
            }
        }
        View viewC0 = null;
        F fE0 = (this.f15627p0.f15676n == -1 || !this.f15620m.i()) ? null : e0(this.f15627p0.f15676n);
        if (fE0 != null && !this.f15606f.n(fE0.f15688a) && fE0.f15688a.hasFocusable()) {
            viewC0 = fE0.f15688a;
        } else if (this.f15606f.g() > 0) {
            viewC0 = c0();
        }
        if (viewC0 != null) {
            int i10 = this.f15627p0.f15677o;
            if (i10 != -1 && (viewFindViewById = viewC0.findViewById(i10)) != null && viewFindViewById.isFocusable()) {
                viewC0 = viewFindViewById;
            }
            viewC0.requestFocus();
        }
    }

    private void a0(int[] iArr) {
        int iG = this.f15606f.g();
        if (iG == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i10 = ViewDefaults.NUMBER_OF_LINES;
        int i11 = androidx.customview.widget.a.INVALID_ID;
        for (int i12 = 0; i12 < iG; i12++) {
            F fL0 = l0(this.f15606f.f(i12));
            if (!fL0.K()) {
                int iN = fL0.n();
                if (iN < i10) {
                    i10 = iN;
                }
                if (iN > i11) {
                    i11 = iN;
                }
            }
        }
        iArr[0] = i10;
        iArr[1] = i11;
    }

    private void a1() {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.f15589Q;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.f15589Q.isFinished();
        } else {
            zIsFinished = false;
        }
        EdgeEffect edgeEffect2 = this.f15590R;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.f15590R.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f15591S;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.f15591S.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f15592T;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.f15592T.isFinished();
        }
        if (zIsFinished) {
            AbstractC1099b0.e0(this);
        }
    }

    static RecyclerView b0(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            RecyclerView recyclerViewB0 = b0(viewGroup.getChildAt(i10));
            if (recyclerViewB0 != null) {
                return recyclerViewB0;
            }
        }
        return null;
    }

    private int b1(int i10, float f10) {
        float height = f10 / getHeight();
        float width = i10 / getWidth();
        EdgeEffect edgeEffect = this.f15589Q;
        float f11 = 0.0f;
        if (edgeEffect == null || androidx.core.widget.d.b(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.f15591S;
            if (edgeEffect2 != null && androidx.core.widget.d.b(edgeEffect2) != 0.0f) {
                if (canScrollHorizontally(1)) {
                    this.f15591S.onRelease();
                } else {
                    float fD = androidx.core.widget.d.d(this.f15591S, width, height);
                    if (androidx.core.widget.d.b(this.f15591S) == 0.0f) {
                        this.f15591S.onRelease();
                    }
                    f11 = fD;
                }
                invalidate();
            }
        } else {
            if (canScrollHorizontally(-1)) {
                this.f15589Q.onRelease();
            } else {
                float f12 = -androidx.core.widget.d.d(this.f15589Q, -width, 1.0f - height);
                if (androidx.core.widget.d.b(this.f15589Q) == 0.0f) {
                    this.f15589Q.onRelease();
                }
                f11 = f12;
            }
            invalidate();
        }
        return Math.round(f11 * getWidth());
    }

    private View c0() {
        F fD0;
        B b10 = this.f15627p0;
        int i10 = b10.f15675m;
        if (i10 == -1) {
            i10 = 0;
        }
        int iB = b10.b();
        for (int i11 = i10; i11 < iB; i11++) {
            F fD1 = d0(i11);
            if (fD1 == null) {
                break;
            }
            if (fD1.f15688a.hasFocusable()) {
                return fD1.f15688a;
            }
        }
        int iMin = Math.min(iB, i10);
        do {
            iMin--;
            if (iMin < 0 || (fD0 = d0(iMin)) == null) {
                return null;
            }
        } while (!fD0.f15688a.hasFocusable());
        return fD0.f15688a;
    }

    private int c1(int i10, float f10) {
        float width = f10 / getWidth();
        float height = i10 / getHeight();
        EdgeEffect edgeEffect = this.f15590R;
        float f11 = 0.0f;
        if (edgeEffect == null || androidx.core.widget.d.b(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.f15592T;
            if (edgeEffect2 != null && androidx.core.widget.d.b(edgeEffect2) != 0.0f) {
                if (canScrollVertically(1)) {
                    this.f15592T.onRelease();
                } else {
                    float fD = androidx.core.widget.d.d(this.f15592T, height, 1.0f - width);
                    if (androidx.core.widget.d.b(this.f15592T) == 0.0f) {
                        this.f15592T.onRelease();
                    }
                    f11 = fD;
                }
                invalidate();
            }
        } else {
            if (canScrollVertically(-1)) {
                this.f15590R.onRelease();
            } else {
                float f12 = -androidx.core.widget.d.d(this.f15590R, -height, width);
                if (androidx.core.widget.d.b(this.f15590R) == 0.0f) {
                    this.f15590R.onRelease();
                }
                f11 = f12;
            }
            invalidate();
        }
        return Math.round(f11 * getHeight());
    }

    private androidx.core.view.E getScrollingChildHelper() {
        if (this.f15645y0 == null) {
            this.f15645y0 = new androidx.core.view.E(this);
        }
        return this.f15645y0;
    }

    private void i(F f10) {
        View view = f10.f15688a;
        boolean z10 = view.getParent() == this;
        this.f15600c.O(k0(view));
        if (f10.y()) {
            this.f15606f.c(view, -1, view.getLayoutParams(), true);
        } else if (z10) {
            this.f15606f.k(view);
        } else {
            this.f15606f.b(view, true);
        }
    }

    private void j1(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        this.f15614j.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof q) {
            q qVar = (q) layoutParams;
            if (!qVar.f15757c) {
                Rect rect = qVar.f15756b;
                Rect rect2 = this.f15614j;
                rect2.left -= rect.left;
                rect2.right += rect.right;
                rect2.top -= rect.top;
                rect2.bottom += rect.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.f15614j);
            offsetRectIntoDescendantCoords(view, this.f15614j);
        }
        this.f15622n.w1(this, view, this.f15614j, !this.f15638v, view2 == null);
    }

    private void k1() {
        B b10 = this.f15627p0;
        b10.f15676n = -1L;
        b10.f15675m = -1;
        b10.f15677o = -1;
    }

    static F l0(View view) {
        if (view == null) {
            return null;
        }
        return ((q) view.getLayoutParams()).f15755a;
    }

    private void l1() {
        VelocityTracker velocityTracker = this.f15597a0;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        E1(0);
        a1();
    }

    static void m0(View view, Rect rect) {
        q qVar = (q) view.getLayoutParams();
        Rect rect2 = qVar.f15756b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) qVar).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) qVar).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) qVar).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) qVar).bottomMargin);
    }

    private void m1() {
        int iJ;
        View focusedChild = (this.f15619l0 && hasFocus() && this.f15620m != null) ? getFocusedChild() : null;
        F fY = focusedChild != null ? Y(focusedChild) : null;
        if (fY == null) {
            k1();
            return;
        }
        this.f15627p0.f15676n = this.f15620m.i() ? fY.l() : -1L;
        B b10 = this.f15627p0;
        if (this.f15580E) {
            iJ = -1;
        } else {
            iJ = fY.w() ? fY.f15691d : fY.j();
        }
        b10.f15675m = iJ;
        this.f15627p0.f15677o = n0(fY.f15688a);
    }

    private int n0(View view) {
        int id = view.getId();
        while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
            view = ((ViewGroup) view).getFocusedChild();
            if (view.getId() != -1) {
                id = view.getId();
            }
        }
        return id;
    }

    private String o0(Context context, String str) {
        if (str.charAt(0) == '.') {
            return context.getPackageName() + str;
        }
        if (str.contains(".")) {
            return str;
        }
        return RecyclerView.class.getPackage().getName() + com.amazon.a.a.o.c.a.b.f17916a + str;
    }

    private void p(F f10, F f11, m.b bVar, m.b bVar2, boolean z10, boolean z11) {
        f10.H(false);
        if (z10) {
            i(f10);
        }
        if (f10 != f11) {
            if (z11) {
                i(f11);
            }
            f10.f15695h = f11;
            i(f10);
            this.f15600c.O(f10);
            f11.H(false);
            f11.f15696i = f10;
        }
        if (this.f15593U.b(f10, f11, bVar, bVar2)) {
            T0();
        }
    }

    private float q0(int i10) {
        double dLog = Math.log((Math.abs(i10) * 0.35f) / (this.f15596a * 0.015f));
        float f10 = f15562L0;
        return (float) (((double) (this.f15596a * 0.015f)) * Math.exp((((double) f10) / (((double) f10) - 1.0d)) * dLog));
    }

    private void r0(long j10, F f10, F f11) {
        int iG = this.f15606f.g();
        for (int i10 = 0; i10 < iG; i10++) {
            F fL0 = l0(this.f15606f.f(i10));
            if (fL0 != f10 && i0(fL0) == j10) {
                h hVar = this.f15620m;
                if (hVar == null || !hVar.i()) {
                    throw new IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + fL0 + " \n View Holder 2:" + f10 + V());
                }
                throw new IllegalStateException("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:" + fL0 + " \n View Holder 2:" + f10 + V());
            }
        }
        Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + f11 + " cannot be found but it is necessary for " + f10 + V());
    }

    private void r1(h hVar, boolean z10, boolean z11) {
        h hVar2 = this.f15620m;
        if (hVar2 != null) {
            hVar2.y(this.f15598b);
            this.f15620m.r(this);
        }
        if (!z10 || z11) {
            d1();
        }
        this.f15604e.w();
        h hVar3 = this.f15620m;
        this.f15620m = hVar;
        if (hVar != null) {
            hVar.w(this.f15598b);
            hVar.n(this);
        }
        p pVar = this.f15622n;
        if (pVar != null) {
            pVar.I0(hVar3, this.f15620m);
        }
        this.f15600c.y(hVar3, this.f15620m, z10);
        this.f15627p0.f15669g = true;
    }

    public static void setDebugAssertionsEnabled(boolean z10) {
        f15559I0 = z10;
    }

    public static void setVerboseLoggingEnabled(boolean z10) {
        f15560J0 = z10;
    }

    private void t() {
        l1();
        setScrollState(0);
    }

    private boolean t0() {
        int iG = this.f15606f.g();
        for (int i10 = 0; i10 < iG; i10++) {
            F fL0 = l0(this.f15606f.f(i10));
            if (fL0 != null && !fL0.K() && fL0.z()) {
                return true;
            }
        }
        return false;
    }

    private boolean t1(EdgeEffect edgeEffect, int i10, int i11) {
        if (i10 > 0) {
            return true;
        }
        return q0(-i10) < androidx.core.widget.d.b(edgeEffect) * ((float) i11);
    }

    static void u(F f10) {
        WeakReference weakReference = f10.f15689b;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            while (view != null) {
                if (view == f10.f15688a) {
                    return;
                }
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            f10.f15689b = null;
        }
    }

    private void v0() {
        if (AbstractC1099b0.y(this) == 0) {
            AbstractC1099b0.y0(this, 8);
        }
    }

    private void w0() {
        this.f15606f = new b(new C1251e());
    }

    private int y(int i10, EdgeEffect edgeEffect, EdgeEffect edgeEffect2, int i11) {
        if (i10 > 0 && edgeEffect != null && androidx.core.widget.d.b(edgeEffect) != 0.0f) {
            int iRound = Math.round(((-i11) / 4.0f) * androidx.core.widget.d.d(edgeEffect, ((-i10) * 4.0f) / i11, 0.5f));
            if (iRound != i10) {
                edgeEffect.finish();
            }
            return i10 - iRound;
        }
        if (i10 >= 0 || edgeEffect2 == null || androidx.core.widget.d.b(edgeEffect2) == 0.0f) {
            return i10;
        }
        float f10 = i11;
        int iRound2 = Math.round((f10 / 4.0f) * androidx.core.widget.d.d(edgeEffect2, (i10 * 4.0f) / f10, 0.5f));
        if (iRound2 != i10) {
            edgeEffect2.finish();
        }
        return i10 - iRound2;
    }

    void A() {
        if (!this.f15638v || this.f15580E) {
            I.l.a("RV FullInvalidate");
            H();
            I.l.b();
            return;
        }
        if (this.f15604e.p()) {
            if (!this.f15604e.o(4) || this.f15604e.o(11)) {
                if (this.f15604e.p()) {
                    I.l.a("RV FullInvalidate");
                    H();
                    I.l.b();
                    return;
                }
                return;
            }
            I.l.a("RV PartialInvalidate");
            A1();
            N0();
            this.f15604e.u();
            if (!this.f15642x) {
                if (t0()) {
                    H();
                } else {
                    this.f15604e.i();
                }
            }
            D1(true);
            O0();
            I.l.b();
        }
    }

    public boolean A0() {
        return this.f15584G > 0;
    }

    void A1() {
        int i10 = this.f15640w + 1;
        this.f15640w = i10;
        if (i10 != 1 || this.f15644y) {
            return;
        }
        this.f15642x = false;
    }

    public boolean B1(int i10, int i11) {
        return getScrollingChildHelper().q(i10, i11);
    }

    void C(int i10, int i11) {
        setMeasuredDimension(p.s(i10, getPaddingLeft() + getPaddingRight(), AbstractC1099b0.B(this)), p.s(i11, getPaddingTop() + getPaddingBottom(), AbstractC1099b0.A(this)));
    }

    void C0(int i10) {
        if (this.f15622n == null) {
            return;
        }
        setScrollState(2);
        this.f15622n.B1(i10);
        awakenScrollBars();
    }

    void D0() {
        int iJ = this.f15606f.j();
        for (int i10 = 0; i10 < iJ; i10++) {
            ((q) this.f15606f.i(i10).getLayoutParams()).f15757c = true;
        }
        this.f15600c.s();
    }

    void D1(boolean z10) {
        if (this.f15640w < 1) {
            if (f15559I0) {
                throw new IllegalStateException("stopInterceptRequestLayout was called more times than startInterceptRequestLayout." + V());
            }
            this.f15640w = 1;
        }
        if (!z10 && !this.f15644y) {
            this.f15642x = false;
        }
        if (this.f15640w == 1) {
            if (z10 && this.f15642x && !this.f15644y && this.f15622n != null && this.f15620m != null) {
                H();
            }
            if (!this.f15644y) {
                this.f15642x = false;
            }
        }
        this.f15640w--;
    }

    void E(View view) {
        F fL0 = l0(view);
        L0(view);
        h hVar = this.f15620m;
        if (hVar != null && fL0 != null) {
            hVar.t(fL0);
        }
        List list = this.f15578D;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((r) this.f15578D.get(size)).b(view);
            }
        }
    }

    void E0() {
        int iJ = this.f15606f.j();
        for (int i10 = 0; i10 < iJ; i10++) {
            F fL0 = l0(this.f15606f.i(i10));
            if (fL0 != null && !fL0.K()) {
                fL0.b(6);
            }
        }
        D0();
        this.f15600c.t();
    }

    public void E1(int i10) {
        getScrollingChildHelper().s(i10);
    }

    void F(View view) {
        F fL0 = l0(view);
        M0(view);
        h hVar = this.f15620m;
        if (hVar != null && fL0 != null) {
            hVar.u(fL0);
        }
        List list = this.f15578D;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((r) this.f15578D.get(size)).a(view);
            }
        }
    }

    public void F1() {
        setScrollState(0);
        G1();
    }

    public void G0(int i10) {
        int iG = this.f15606f.g();
        for (int i11 = 0; i11 < iG; i11++) {
            this.f15606f.f(i11).offsetLeftAndRight(i10);
        }
    }

    void H() {
        if (this.f15620m == null) {
            Log.w("RecyclerView", "No adapter attached; skipping layout");
            return;
        }
        if (this.f15622n == null) {
            Log.e("RecyclerView", "No layout manager attached; skipping layout");
            return;
        }
        this.f15627p0.f15672j = false;
        boolean z10 = this.f15581E0 && !(this.f15583F0 == getWidth() && this.f15585G0 == getHeight());
        this.f15583F0 = 0;
        this.f15585G0 = 0;
        this.f15581E0 = false;
        if (this.f15627p0.f15667e == 1) {
            I();
            this.f15622n.D1(this);
            J();
        } else if (this.f15604e.q() || z10 || this.f15622n.s0() != getWidth() || this.f15622n.b0() != getHeight()) {
            this.f15622n.D1(this);
            J();
        } else {
            this.f15622n.D1(this);
        }
        K();
    }

    public void H0(int i10) {
        int iG = this.f15606f.g();
        for (int i11 = 0; i11 < iG; i11++) {
            this.f15606f.f(i11).offsetTopAndBottom(i10);
        }
    }

    void H1(int i10, int i11, Object obj) {
        int i12;
        int iJ = this.f15606f.j();
        int i13 = i10 + i11;
        for (int i14 = 0; i14 < iJ; i14++) {
            View viewI = this.f15606f.i(i14);
            F fL0 = l0(viewI);
            if (fL0 != null && !fL0.K() && (i12 = fL0.f15690c) >= i10 && i12 < i13) {
                fL0.b(2);
                fL0.a(obj);
                ((q) viewI.getLayoutParams()).f15757c = true;
            }
        }
        this.f15600c.R(i10, i11);
    }

    void I0(int i10, int i11) {
        int iJ = this.f15606f.j();
        for (int i12 = 0; i12 < iJ; i12++) {
            F fL0 = l0(this.f15606f.i(i12));
            if (fL0 != null && !fL0.K() && fL0.f15690c >= i10) {
                if (f15560J0) {
                    Log.d("RecyclerView", "offsetPositionRecordsForInsert attached child " + i12 + " holder " + fL0 + " now at position " + (fL0.f15690c + i11));
                }
                fL0.B(i11, false);
                this.f15627p0.f15669g = true;
            }
        }
        this.f15600c.v(i10, i11);
        requestLayout();
    }

    void J0(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int iJ = this.f15606f.j();
        if (i10 < i11) {
            i14 = -1;
            i13 = i10;
            i12 = i11;
        } else {
            i12 = i10;
            i13 = i11;
            i14 = 1;
        }
        for (int i16 = 0; i16 < iJ; i16++) {
            F fL0 = l0(this.f15606f.i(i16));
            if (fL0 != null && (i15 = fL0.f15690c) >= i13 && i15 <= i12) {
                if (f15560J0) {
                    Log.d("RecyclerView", "offsetPositionRecordsForMove attached child " + i16 + " holder " + fL0);
                }
                if (fL0.f15690c == i10) {
                    fL0.B(i11 - i10, false);
                } else {
                    fL0.B(i14, false);
                }
                this.f15627p0.f15669g = true;
            }
        }
        this.f15600c.w(i10, i11);
        requestLayout();
    }

    void K0(int i10, int i11, boolean z10) {
        int i12 = i10 + i11;
        int iJ = this.f15606f.j();
        for (int i13 = 0; i13 < iJ; i13++) {
            F fL0 = l0(this.f15606f.i(i13));
            if (fL0 != null && !fL0.K()) {
                int i14 = fL0.f15690c;
                if (i14 >= i12) {
                    if (f15560J0) {
                        Log.d("RecyclerView", "offsetPositionRecordsForRemove attached child " + i13 + " holder " + fL0 + " now at position " + (fL0.f15690c - i11));
                    }
                    fL0.B(-i11, z10);
                    this.f15627p0.f15669g = true;
                } else if (i14 >= i10) {
                    if (f15560J0) {
                        Log.d("RecyclerView", "offsetPositionRecordsForRemove attached child " + i13 + " holder " + fL0 + " now REMOVED");
                    }
                    fL0.i(i10 - 1, -i11, z10);
                    this.f15627p0.f15669g = true;
                }
            }
        }
        this.f15600c.x(i10, i11, z10);
        requestLayout();
    }

    public boolean L(int i10, int i11, int[] iArr, int[] iArr2, int i12) {
        return getScrollingChildHelper().d(i10, i11, iArr, iArr2, i12);
    }

    public void L0(View view) {
    }

    public final void M(int i10, int i11, int i12, int i13, int[] iArr, int i14, int[] iArr2) {
        getScrollingChildHelper().e(i10, i11, i12, i13, iArr, i14, iArr2);
    }

    public void M0(View view) {
    }

    void N(int i10) {
        p pVar = this.f15622n;
        if (pVar != null) {
            pVar.i1(i10);
        }
        R0(i10);
        u uVar = this.f15629q0;
        if (uVar != null) {
            uVar.a(this, i10);
        }
        List list = this.f15631r0;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((u) this.f15631r0.get(size)).a(this, i10);
            }
        }
    }

    void N0() {
        this.f15584G++;
    }

    void O(int i10, int i11) {
        this.f15586H++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i10, scrollY - i11);
        S0(i10, i11);
        u uVar = this.f15629q0;
        if (uVar != null) {
            uVar.b(this, i10, i11);
        }
        List list = this.f15631r0;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((u) this.f15631r0.get(size)).b(this, i10, i11);
            }
        }
        this.f15586H--;
    }

    void O0() {
        P0(true);
    }

    void P() {
        int i10;
        for (int size = this.f15577C0.size() - 1; size >= 0; size--) {
            F f10 = (F) this.f15577C0.get(size);
            if (f10.f15688a.getParent() == this && !f10.K() && (i10 = f10.f15704q) != -1) {
                AbstractC1099b0.w0(f10.f15688a, i10);
                f10.f15704q = -1;
            }
        }
        this.f15577C0.clear();
    }

    void P0(boolean z10) {
        int i10 = this.f15584G - 1;
        this.f15584G = i10;
        if (i10 < 1) {
            if (f15559I0 && i10 < 0) {
                throw new IllegalStateException("layout or scroll counter cannot go below zero.Some calls are not matching" + V());
            }
            this.f15584G = 0;
            if (z10) {
                G();
                P();
            }
        }
    }

    void R() {
        if (this.f15592T != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.f15588I.a(this, 3);
        this.f15592T = edgeEffectA;
        if (this.f15610h) {
            edgeEffectA.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffectA.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void R0(int i10) {
    }

    void S() {
        if (this.f15589Q != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.f15588I.a(this, 0);
        this.f15589Q = edgeEffectA;
        if (this.f15610h) {
            edgeEffectA.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffectA.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public void S0(int i10, int i11) {
    }

    void T() {
        if (this.f15591S != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.f15588I.a(this, 2);
        this.f15591S = edgeEffectA;
        if (this.f15610h) {
            edgeEffectA.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffectA.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    void T0() {
        if (this.f15639v0 || !this.f15632s) {
            return;
        }
        AbstractC1099b0.f0(this, this.f15579D0);
        this.f15639v0 = true;
    }

    void U() {
        if (this.f15590R != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.f15588I.a(this, 1);
        this.f15590R = edgeEffectA;
        if (this.f15610h) {
            edgeEffectA.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffectA.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    String V() {
        return " " + super.toString() + ", adapter:" + this.f15620m + ", layout:" + this.f15622n + ", context:" + getContext();
    }

    final void W(B b10) {
        if (getScrollState() != 2) {
            b10.f15678p = 0;
            b10.f15679q = 0;
        } else {
            OverScroller overScroller = this.f15621m0.f15682c;
            b10.f15678p = overScroller.getFinalX() - overScroller.getCurrX();
            b10.f15679q = overScroller.getFinalY() - overScroller.getCurrY();
        }
    }

    void W0(boolean z10) {
        this.f15582F = z10 | this.f15582F;
        this.f15580E = true;
        E0();
    }

    public View X(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    public F Y(View view) {
        View viewX = X(view);
        if (viewX == null) {
            return null;
        }
        return k0(viewX);
    }

    void Y0(F f10, m.b bVar) {
        f10.G(0, 8192);
        if (this.f15627p0.f15671i && f10.z() && !f10.w() && !f10.K()) {
            this.f15608g.c(i0(f10), f10);
        }
        this.f15608g.e(f10, bVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList arrayList, int i10, int i11) {
        p pVar = this.f15622n;
        if (pVar == null || !pVar.J0(this, arrayList, i10, i11)) {
            super.addFocusables(arrayList, i10, i11);
        }
    }

    void b(int i10, int i11) {
        if (i10 < 0) {
            S();
            if (this.f15589Q.isFinished()) {
                this.f15589Q.onAbsorb(-i10);
            }
        } else if (i10 > 0) {
            T();
            if (this.f15591S.isFinished()) {
                this.f15591S.onAbsorb(i10);
            }
        }
        if (i11 < 0) {
            U();
            if (this.f15590R.isFinished()) {
                this.f15590R.onAbsorb(-i11);
            }
        } else if (i11 > 0) {
            R();
            if (this.f15592T.isFinished()) {
                this.f15592T.onAbsorb(i11);
            }
        }
        if (i10 == 0 && i11 == 0) {
            return;
        }
        AbstractC1099b0.e0(this);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof q) && this.f15622n.r((q) layoutParams);
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeHorizontalScrollExtent() {
        p pVar = this.f15622n;
        if (pVar != null && pVar.p()) {
            return this.f15622n.v(this.f15627p0);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeHorizontalScrollOffset() {
        p pVar = this.f15622n;
        if (pVar != null && pVar.p()) {
            return this.f15622n.w(this.f15627p0);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeHorizontalScrollRange() {
        p pVar = this.f15622n;
        if (pVar != null && pVar.p()) {
            return this.f15622n.x(this.f15627p0);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeVerticalScrollExtent() {
        p pVar = this.f15622n;
        if (pVar != null && pVar.q()) {
            return this.f15622n.y(this.f15627p0);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeVerticalScrollOffset() {
        p pVar = this.f15622n;
        if (pVar != null && pVar.q()) {
            return this.f15622n.z(this.f15627p0);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeVerticalScrollRange() {
        p pVar = this.f15622n;
        if (pVar != null && pVar.q()) {
            return this.f15622n.A(this.f15627p0);
        }
        return 0;
    }

    public F d0(int i10) {
        F f10 = null;
        if (this.f15580E) {
            return null;
        }
        int iJ = this.f15606f.j();
        for (int i11 = 0; i11 < iJ; i11++) {
            F fL0 = l0(this.f15606f.i(i11));
            if (fL0 != null && !fL0.w() && h0(fL0) == i10) {
                if (!this.f15606f.n(fL0.f15688a)) {
                    return fL0;
                }
                f10 = fL0;
            }
        }
        return f10;
    }

    void d1() {
        m mVar = this.f15593U;
        if (mVar != null) {
            mVar.k();
        }
        p pVar = this.f15622n;
        if (pVar != null) {
            pVar.o1(this.f15600c);
            this.f15622n.p1(this.f15600c);
        }
        this.f15600c.c();
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f10, float f11, boolean z10) {
        return getScrollingChildHelper().a(f10, f11, z10);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f10, float f11) {
        return getScrollingChildHelper().b(f10, f11);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i10, int i11, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i10, i11, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr) {
        return getScrollingChildHelper().f(i10, i11, i12, i13, iArr);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchSaveInstanceState(SparseArray sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z10;
        super.draw(canvas);
        int size = this.f15626p.size();
        boolean z11 = false;
        for (int i10 = 0; i10 < size; i10++) {
            ((o) this.f15626p.get(i10)).i(canvas, this, this.f15627p0);
        }
        EdgeEffect edgeEffect = this.f15589Q;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z10 = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom = this.f15610h ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.f15589Q;
            z10 = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.f15590R;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.f15610h) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.f15590R;
            z10 |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.f15591S;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.f15610h ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(paddingTop, -width);
            EdgeEffect edgeEffect6 = this.f15591S;
            z10 |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.f15592T;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f15610h) {
                canvas.translate((-getWidth()) + getPaddingRight(), (-getHeight()) + getPaddingBottom());
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.f15592T;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z11 = true;
            }
            z10 |= z11;
            canvas.restoreToCount(iSave4);
        }
        if ((z10 || this.f15593U == null || this.f15626p.size() <= 0 || !this.f15593U.p()) ? z10 : true) {
            AbstractC1099b0.e0(this);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j10) {
        return super.drawChild(canvas, view, j10);
    }

    public F e0(long j10) {
        h hVar = this.f15620m;
        F f10 = null;
        if (hVar != null && hVar.i()) {
            int iJ = this.f15606f.j();
            for (int i10 = 0; i10 < iJ; i10++) {
                F fL0 = l0(this.f15606f.i(i10));
                if (fL0 != null && !fL0.w() && fL0.l() == j10) {
                    if (!this.f15606f.n(fL0.f15688a)) {
                        return fL0;
                    }
                    f10 = fL0;
                }
            }
        }
        return f10;
    }

    boolean e1(View view) {
        A1();
        boolean zR = this.f15606f.r(view);
        if (zR) {
            F fL0 = l0(view);
            this.f15600c.O(fL0);
            this.f15600c.H(fL0);
            if (f15560J0) {
                Log.d("RecyclerView", "after removing animated view: " + view + ", " + this);
            }
        }
        D1(!zR);
        return zR;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002a  */
    /* JADX WARN: Code duplicated, block: B:17:0x0034  */
    /* JADX WARN: Code duplicated, block: B:22:0x0036 A[SYNTHETIC] */
    F f0(int i10, boolean z10) {
        int iJ = this.f15606f.j();
        F f10 = null;
        for (int i11 = 0; i11 < iJ; i11++) {
            F fL0 = l0(this.f15606f.i(i11));
            if (fL0 != null && !fL0.w()) {
                if (z10) {
                    if (fL0.f15690c != i10) {
                        continue;
                    } else {
                        if (this.f15606f.n(fL0.f15688a)) {
                            return fL0;
                        }
                        f10 = fL0;
                    }
                } else if (fL0.n() != i10) {
                    continue;
                } else {
                    if (this.f15606f.n(fL0.f15688a)) {
                        return fL0;
                    }
                    f10 = fL0;
                }
            }
        }
        return f10;
    }

    public void f1(o oVar) {
        p pVar = this.f15622n;
        if (pVar != null) {
            pVar.l("Cannot remove item decoration during a scroll  or layout");
        }
        this.f15626p.remove(oVar);
        if (this.f15626p.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        D0();
        requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i10) {
        View viewN0;
        boolean z10;
        View viewU0 = this.f15622n.U0(view, i10);
        if (viewU0 != null) {
            return viewU0;
        }
        boolean z11 = (this.f15620m == null || this.f15622n == null || A0() || this.f15644y) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        if (z11 && (i10 == 2 || i10 == 1)) {
            if (this.f15622n.q()) {
                int i11 = i10 == 2 ? 130 : 33;
                z10 = focusFinder.findNextFocus(this, view, i11) == null;
                if (f15567Q0) {
                    i10 = i11;
                }
            } else {
                z10 = false;
            }
            if (!z10 && this.f15622n.p()) {
                int i12 = (this.f15622n.d0() == 1) ^ (i10 == 2) ? 66 : 17;
                boolean z12 = focusFinder.findNextFocus(this, view, i12) == null;
                if (f15567Q0) {
                    i10 = i12;
                }
                z10 = z12;
            }
            if (z10) {
                A();
                if (X(view) == null) {
                    return null;
                }
                A1();
                this.f15622n.N0(view, i10, this.f15600c, this.f15627p0);
                D1(false);
            }
            viewN0 = focusFinder.findNextFocus(this, view, i10);
        } else {
            View viewFindNextFocus = focusFinder.findNextFocus(this, view, i10);
            if (viewFindNextFocus == null && z11) {
                A();
                if (X(view) == null) {
                    return null;
                }
                A1();
                viewN0 = this.f15622n.N0(view, i10, this.f15600c, this.f15627p0);
                D1(false);
            } else {
                viewN0 = viewFindNextFocus;
            }
        }
        if (viewN0 == null || viewN0.hasFocusable()) {
            return B0(view, viewN0, i10) ? viewN0 : super.focusSearch(view, i10);
        }
        if (getFocusedChild() == null) {
            return super.focusSearch(view, i10);
        }
        j1(viewN0, null);
        return view;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x007a  */
    /* JADX WARN: Code duplicated, block: B:57:0x00bc  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v6 */
    public boolean g0(int i10, int i11) {
        int iMax;
        int i12;
        p pVar = this.f15622n;
        if (pVar == null) {
            Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return false;
        }
        if (this.f15644y) {
            return false;
        }
        int iP = pVar.p();
        boolean zQ = this.f15622n.q();
        if (iP == 0 || Math.abs(i10) < this.f15611h0) {
            i10 = 0;
        }
        if (!zQ || Math.abs(i11) < this.f15611h0) {
            i11 = 0;
        }
        if (i10 == 0 && i11 == 0) {
            return false;
        }
        if (i10 == 0) {
            iMax = 0;
        } else {
            EdgeEffect edgeEffect = this.f15589Q;
            if (edgeEffect == null || androidx.core.widget.d.b(edgeEffect) == 0.0f) {
                EdgeEffect edgeEffect2 = this.f15591S;
                if (edgeEffect2 == null || androidx.core.widget.d.b(edgeEffect2) == 0.0f) {
                    iMax = 0;
                } else if (t1(this.f15591S, i10, getWidth())) {
                    this.f15591S.onAbsorb(i10);
                    i10 = 0;
                }
            } else {
                int i13 = -i10;
                if (t1(this.f15589Q, i13, getWidth())) {
                    this.f15589Q.onAbsorb(i13);
                    i10 = 0;
                }
            }
            iMax = i10;
            i10 = 0;
        }
        if (i11 == 0) {
            i12 = i11;
            i11 = 0;
        } else {
            EdgeEffect edgeEffect3 = this.f15590R;
            if (edgeEffect3 == null || androidx.core.widget.d.b(edgeEffect3) == 0.0f) {
                EdgeEffect edgeEffect4 = this.f15592T;
                if (edgeEffect4 == null || androidx.core.widget.d.b(edgeEffect4) == 0.0f) {
                    i12 = i11;
                    i11 = 0;
                } else if (t1(this.f15592T, i11, getHeight())) {
                    this.f15592T.onAbsorb(i11);
                    i11 = 0;
                }
            } else {
                int i14 = -i11;
                if (t1(this.f15590R, i14, getHeight())) {
                    this.f15590R.onAbsorb(i14);
                    i11 = 0;
                }
            }
            i12 = 0;
        }
        if (iMax != 0 || i11 != 0) {
            int i15 = this.f15613i0;
            iMax = Math.max(-i15, Math.min(iMax, i15));
            int i16 = this.f15613i0;
            i11 = Math.max(-i16, Math.min(i11, i16));
            this.f15621m0.b(iMax, i11);
        }
        if (i10 == 0 && i12 == 0) {
            return (iMax == 0 && i11 == 0) ? false : true;
        }
        float f10 = i10;
        float f11 = i12;
        if (!dispatchNestedPreFling(f10, f11)) {
            boolean z10 = iP != 0 || zQ;
            dispatchNestedFling(f10, f11, z10);
            s sVar = this.f15609g0;
            if (sVar != null && sVar.a(i10, i12)) {
                return true;
            }
            if (z10) {
                if (zQ) {
                    iP = (iP == true ? 1 : 0) | 2;
                }
                B1(iP, 1);
                int i17 = this.f15613i0;
                int iMax2 = Math.max(-i17, Math.min(i10, i17));
                int i18 = this.f15613i0;
                this.f15621m0.b(iMax2, Math.max(-i18, Math.min(i12, i18)));
                return true;
            }
        }
        return false;
    }

    public void g1(t tVar) {
        this.f15628q.remove(tVar);
        if (this.f15630r == tVar) {
            this.f15630r = null;
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        p pVar = this.f15622n;
        if (pVar != null) {
            return pVar.I();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + V());
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        p pVar = this.f15622n;
        if (pVar != null) {
            return pVar.J(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + V());
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public h getAdapter() {
        return this.f15620m;
    }

    @Override // android.view.View
    public int getBaseline() {
        p pVar = this.f15622n;
        return pVar != null ? pVar.L() : super.getBaseline();
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i10, int i11) {
        return super.getChildDrawingOrder(i10, i11);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.f15610h;
    }

    public androidx.recyclerview.widget.k getCompatAccessibilityDelegate() {
        return this.f15641w0;
    }

    public l getEdgeEffectFactory() {
        return this.f15588I;
    }

    public m getItemAnimator() {
        return this.f15593U;
    }

    public int getItemDecorationCount() {
        return this.f15626p.size();
    }

    public p getLayoutManager() {
        return this.f15622n;
    }

    public int getMaxFlingVelocity() {
        return this.f15613i0;
    }

    public int getMinFlingVelocity() {
        return this.f15611h0;
    }

    long getNanoTime() {
        if (f15566P0) {
            return System.nanoTime();
        }
        return 0L;
    }

    public s getOnFlingListener() {
        return this.f15609g0;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f15619l0;
    }

    public v getRecycledViewPool() {
        return this.f15600c.i();
    }

    public int getScrollState() {
        return this.f15594V;
    }

    int h0(F f10) {
        if (f10.q(524) || !f10.t()) {
            return -1;
        }
        return this.f15604e.e(f10.f15690c);
    }

    public void h1(u uVar) {
        List list = this.f15631r0;
        if (list != null) {
            list.remove(uVar);
        }
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().k();
    }

    long i0(F f10) {
        return this.f15620m.i() ? f10.l() : f10.f15690c;
    }

    void i1() {
        F f10;
        int iG = this.f15606f.g();
        for (int i10 = 0; i10 < iG; i10++) {
            View viewF = this.f15606f.f(i10);
            F fK0 = k0(viewF);
            if (fK0 != null && (f10 = fK0.f15696i) != null) {
                View view = f10.f15688a;
                int left = viewF.getLeft();
                int top = viewF.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.f15632s;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.f15644y;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().m();
    }

    public void j(o oVar) {
        k(oVar, -1);
    }

    public int j0(View view) {
        F fL0 = l0(view);
        if (fL0 != null) {
            return fL0.n();
        }
        return -1;
    }

    public void k(o oVar, int i10) {
        p pVar = this.f15622n;
        if (pVar != null) {
            pVar.l("Cannot add item decoration during a scroll  or layout");
        }
        if (this.f15626p.isEmpty()) {
            setWillNotDraw(false);
        }
        if (i10 < 0) {
            this.f15626p.add(oVar);
        } else {
            this.f15626p.add(i10, oVar);
        }
        D0();
        requestLayout();
    }

    public F k0(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return l0(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    public void l(r rVar) {
        if (this.f15578D == null) {
            this.f15578D = new ArrayList();
        }
        this.f15578D.add(rVar);
    }

    public void m(t tVar) {
        this.f15628q.add(tVar);
    }

    public void n(u uVar) {
        if (this.f15631r0 == null) {
            this.f15631r0 = new ArrayList();
        }
        this.f15631r0.add(uVar);
    }

    void n1() {
        int iJ = this.f15606f.j();
        for (int i10 = 0; i10 < iJ; i10++) {
            F fL0 = l0(this.f15606f.i(i10));
            if (f15559I0 && fL0.f15690c == -1 && !fL0.w()) {
                throw new IllegalStateException("view holder cannot have position -1 unless it is removed" + V());
            }
            if (!fL0.K()) {
                fL0.F();
            }
        }
    }

    void o(F f10, m.b bVar, m.b bVar2) {
        f10.H(false);
        if (this.f15593U.a(f10, bVar, bVar2)) {
            T0();
        }
    }

    boolean o1(int i10, int i11, MotionEvent motionEvent, int i12) {
        int i13;
        int i14;
        int i15;
        int i16;
        A();
        if (this.f15620m != null) {
            int[] iArr = this.f15575B0;
            iArr[0] = 0;
            iArr[1] = 0;
            p1(i10, i11, iArr);
            int[] iArr2 = this.f15575B0;
            int i17 = iArr2[0];
            int i18 = iArr2[1];
            i15 = i10 - i17;
            i16 = i11 - i18;
            i14 = i18;
            i13 = i17;
        } else {
            i13 = 0;
            i14 = 0;
            i15 = 0;
            i16 = 0;
        }
        if (!this.f15626p.isEmpty()) {
            invalidate();
        }
        int[] iArr3 = this.f15575B0;
        iArr3[0] = 0;
        iArr3[1] = 0;
        M(i13, i14, i15, i16, this.f15647z0, i12, iArr3);
        int[] iArr4 = this.f15575B0;
        int i19 = iArr4[0];
        int i20 = i15 - i19;
        int i21 = iArr4[1];
        int i22 = i16 - i21;
        boolean z10 = (i19 == 0 && i21 == 0) ? false : true;
        int i23 = this.f15603d0;
        int[] iArr5 = this.f15647z0;
        int i24 = iArr5[0];
        this.f15603d0 = i23 - i24;
        int i25 = this.f15605e0;
        int i26 = iArr5[1];
        this.f15605e0 = i25 - i26;
        int[] iArr6 = this.f15573A0;
        iArr6[0] = iArr6[0] + i24;
        iArr6[1] = iArr6[1] + i26;
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && !androidx.core.view.C.a(motionEvent, 8194)) {
                X0(motionEvent.getX(), i20, motionEvent.getY(), i22);
            }
            w(i10, i11);
        }
        if (i13 != 0 || i14 != 0) {
            O(i13, i14);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z10 && i13 == 0 && i14 == 0) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0053  */
    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        float refreshRate;
        super.onAttachedToWindow();
        this.f15584G = 0;
        this.f15632s = true;
        this.f15638v = this.f15638v && !isLayoutRequested();
        this.f15600c.z();
        p pVar = this.f15622n;
        if (pVar != null) {
            pVar.E(this);
        }
        this.f15639v0 = false;
        if (f15566P0) {
            ThreadLocal threadLocal = e.f15936e;
            e eVar = (e) threadLocal.get();
            this.f15623n0 = eVar;
            if (eVar == null) {
                this.f15623n0 = new e();
                Display displayT = AbstractC1099b0.t(this);
                if (isInEditMode() || displayT == null) {
                    refreshRate = 60.0f;
                } else {
                    refreshRate = displayT.getRefreshRate();
                    if (refreshRate < 30.0f) {
                        refreshRate = 60.0f;
                    }
                }
                e eVar2 = this.f15623n0;
                eVar2.f15940c = (long) (1.0E9f / refreshRate);
                threadLocal.set(eVar2);
            }
            this.f15623n0.a(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        e eVar;
        super.onDetachedFromWindow();
        m mVar = this.f15593U;
        if (mVar != null) {
            mVar.k();
        }
        F1();
        this.f15632s = false;
        p pVar = this.f15622n;
        if (pVar != null) {
            pVar.F(this, this.f15600c);
        }
        this.f15577C0.clear();
        removeCallbacks(this.f15579D0);
        this.f15608g.j();
        this.f15600c.A();
        Q.a.b(this);
        if (!f15566P0 || (eVar = this.f15623n0) == null) {
            return;
        }
        eVar.j(this);
        this.f15623n0 = null;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int size = this.f15626p.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((o) this.f15626p.get(i10)).g(canvas, this, this.f15627p0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0062  */
    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f10;
        float axisValue;
        if (this.f15622n != null && !this.f15644y && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f10 = this.f15622n.q() ? -motionEvent.getAxisValue(9) : 0.0f;
                axisValue = this.f15622n.p() ? motionEvent.getAxisValue(10) : 0.0f;
            } else if ((motionEvent.getSource() & 4194304) != 0) {
                float axisValue2 = motionEvent.getAxisValue(26);
                if (this.f15622n.q()) {
                    f10 = -axisValue2;
                } else if (this.f15622n.p()) {
                    axisValue = axisValue2;
                    f10 = 0.0f;
                } else {
                    f10 = 0.0f;
                    axisValue = 0.0f;
                }
            } else {
                f10 = 0.0f;
                axisValue = 0.0f;
            }
            if (f10 != 0.0f || axisValue != 0.0f) {
                F0((int) (axisValue * this.f15615j0), (int) (f10 * this.f15617k0), motionEvent, 1);
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        if (this.f15644y) {
            return false;
        }
        this.f15630r = null;
        if (Z(motionEvent)) {
            t();
            return true;
        }
        p pVar = this.f15622n;
        if (pVar == null) {
            return false;
        }
        boolean zP = pVar.p();
        boolean zQ = this.f15622n.q();
        if (this.f15597a0 == null) {
            this.f15597a0 = VelocityTracker.obtain();
        }
        this.f15597a0.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.f15646z) {
                this.f15646z = false;
            }
            this.f15595W = motionEvent.getPointerId(0);
            int x10 = (int) (motionEvent.getX() + 0.5f);
            this.f15603d0 = x10;
            this.f15599b0 = x10;
            int y10 = (int) (motionEvent.getY() + 0.5f);
            this.f15605e0 = y10;
            this.f15601c0 = y10;
            if (C1(motionEvent) || this.f15594V == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                E1(1);
            }
            int[] iArr = this.f15573A0;
            iArr[1] = 0;
            iArr[0] = 0;
            int i10 = zP;
            if (zQ) {
                i10 = (zP ? 1 : 0) | 2;
            }
            B1(i10, 0);
        } else if (actionMasked == 1) {
            this.f15597a0.clear();
            E1(0);
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f15595W);
            if (iFindPointerIndex < 0) {
                Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f15595W + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x11 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
            int y11 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
            if (this.f15594V != 1) {
                int i11 = x11 - this.f15599b0;
                int i12 = y11 - this.f15601c0;
                if (!zP || Math.abs(i11) <= this.f15607f0) {
                    z10 = false;
                } else {
                    this.f15603d0 = x11;
                    z10 = true;
                }
                if (zQ && Math.abs(i12) > this.f15607f0) {
                    this.f15605e0 = y11;
                    z10 = true;
                }
                if (z10) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            t();
        } else if (actionMasked == 5) {
            this.f15595W = motionEvent.getPointerId(actionIndex);
            int x12 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.f15603d0 = x12;
            this.f15599b0 = x12;
            int y12 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.f15605e0 = y12;
            this.f15601c0 = y12;
        } else if (actionMasked == 6) {
            Q0(motionEvent);
        }
        return this.f15594V == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        I.l.a("RV OnLayout");
        H();
        I.l.b();
        this.f15638v = true;
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        p pVar = this.f15622n;
        if (pVar == null) {
            C(i10, i11);
            return;
        }
        boolean z10 = false;
        if (pVar.w0()) {
            int mode = View.MeasureSpec.getMode(i10);
            int mode2 = View.MeasureSpec.getMode(i11);
            this.f15622n.d1(this.f15600c, this.f15627p0, i10, i11);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z10 = true;
            }
            this.f15581E0 = z10;
            if (z10 || this.f15620m == null) {
                return;
            }
            if (this.f15627p0.f15667e == 1) {
                I();
            }
            this.f15622n.E1(i10, i11);
            this.f15627p0.f15672j = true;
            J();
            this.f15622n.H1(i10, i11);
            if (this.f15622n.K1()) {
                this.f15622n.E1(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                this.f15627p0.f15672j = true;
                J();
                this.f15622n.H1(i10, i11);
            }
            this.f15583F0 = getMeasuredWidth();
            this.f15585G0 = getMeasuredHeight();
            return;
        }
        if (this.f15634t) {
            this.f15622n.d1(this.f15600c, this.f15627p0, i10, i11);
            return;
        }
        if (this.f15574B) {
            A1();
            N0();
            V0();
            O0();
            B b10 = this.f15627p0;
            if (b10.f15674l) {
                b10.f15670h = true;
            } else {
                this.f15604e.j();
                this.f15627p0.f15670h = false;
            }
            this.f15574B = false;
            D1(false);
        } else if (this.f15627p0.f15674l) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        h hVar = this.f15620m;
        if (hVar != null) {
            this.f15627p0.f15668f = hVar.e();
        } else {
            this.f15627p0.f15668f = 0;
        }
        A1();
        this.f15622n.d1(this.f15600c, this.f15627p0, i10, i11);
        D1(false);
        this.f15627p0.f15670h = false;
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i10, Rect rect) {
        if (A0()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i10, rect);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof z)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        z zVar = (z) parcelable;
        this.f15602d = zVar;
        super.onRestoreInstanceState(zVar.d());
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        z zVar = new z(super.onSaveInstanceState());
        z zVar2 = this.f15602d;
        if (zVar2 != null) {
            zVar.j(zVar2);
            return zVar;
        }
        p pVar = this.f15622n;
        if (pVar != null) {
            zVar.f15775c = pVar.h1();
            return zVar;
        }
        zVar.f15775c = null;
        return zVar;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (i10 == i12 && i11 == i13) {
            return;
        }
        y0();
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00df A[PHI: r1
      0x00df: PHI (r1v46 int) = (r1v26 int), (r1v50 int) binds: [B:41:0x00c8, B:45:0x00db] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        if (this.f15644y || this.f15646z) {
            return false;
        }
        if (Q(motionEvent)) {
            t();
            return true;
        }
        p pVar = this.f15622n;
        if (pVar == null) {
            return false;
        }
        boolean zP = pVar.p();
        boolean zQ = this.f15622n.q();
        if (this.f15597a0 == null) {
            this.f15597a0 = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            int[] iArr = this.f15573A0;
            iArr[1] = 0;
            iArr[0] = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        int[] iArr2 = this.f15573A0;
        motionEventObtain.offsetLocation(iArr2[0], iArr2[1]);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                this.f15597a0.addMovement(motionEventObtain);
                this.f15597a0.computeCurrentVelocity(1000, this.f15613i0);
                float f10 = zP ? -this.f15597a0.getXVelocity(this.f15595W) : 0.0f;
                float f11 = zQ ? -this.f15597a0.getYVelocity(this.f15595W) : 0.0f;
                if ((f10 == 0.0f && f11 == 0.0f) || !g0((int) f10, (int) f11)) {
                    setScrollState(0);
                }
                l1();
            } else if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f15595W);
                if (iFindPointerIndex < 0) {
                    Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f15595W + " not found. Did any MotionEvents get skipped?");
                    return false;
                }
                int x10 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                int y10 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                int iMax = this.f15603d0 - x10;
                int iMax2 = this.f15605e0 - y10;
                if (this.f15594V != 1) {
                    if (zP) {
                        iMax = iMax > 0 ? Math.max(0, iMax - this.f15607f0) : Math.min(0, iMax + this.f15607f0);
                        if (iMax != 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    } else {
                        z10 = false;
                    }
                    if (zQ) {
                        iMax2 = iMax2 > 0 ? Math.max(0, iMax2 - this.f15607f0) : Math.min(0, iMax2 + this.f15607f0);
                        if (iMax2 != 0) {
                            z10 = true;
                        }
                    }
                    if (z10) {
                        setScrollState(1);
                    }
                }
                if (this.f15594V == 1) {
                    int[] iArr3 = this.f15575B0;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    int iB1 = iMax - b1(iMax, motionEvent.getY());
                    int iC1 = iMax2 - c1(iMax2, motionEvent.getX());
                    if (L(zP ? iB1 : 0, zQ ? iC1 : 0, this.f15575B0, this.f15647z0, 0)) {
                        int[] iArr4 = this.f15575B0;
                        iB1 -= iArr4[0];
                        iC1 -= iArr4[1];
                        int[] iArr5 = this.f15573A0;
                        int i10 = iArr5[0];
                        int[] iArr6 = this.f15647z0;
                        iArr5[0] = i10 + iArr6[0];
                        iArr5[1] = iArr5[1] + iArr6[1];
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    int[] iArr7 = this.f15647z0;
                    this.f15603d0 = x10 - iArr7[0];
                    this.f15605e0 = y10 - iArr7[1];
                    if (o1(zP ? iB1 : 0, zQ ? iC1 : 0, motionEvent, 0)) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    e eVar = this.f15623n0;
                    if (eVar != null && (iB1 != 0 || iC1 != 0)) {
                        eVar.f(this, iB1, iC1);
                    }
                }
            } else if (actionMasked == 3) {
                t();
            } else if (actionMasked == 5) {
                this.f15595W = motionEvent.getPointerId(actionIndex);
                int x11 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                this.f15603d0 = x11;
                this.f15599b0 = x11;
                int y11 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                this.f15605e0 = y11;
                this.f15601c0 = y11;
            } else if (actionMasked == 6) {
                Q0(motionEvent);
            }
            motionEventObtain.recycle();
            return true;
        }
        this.f15595W = motionEvent.getPointerId(0);
        int x12 = (int) (motionEvent.getX() + 0.5f);
        this.f15603d0 = x12;
        this.f15599b0 = x12;
        int y12 = (int) (motionEvent.getY() + 0.5f);
        this.f15605e0 = y12;
        this.f15601c0 = y12;
        int i11 = zP;
        if (zQ) {
            i11 = (zP ? 1 : 0) | 2;
        }
        B1(i11, 0);
        this.f15597a0.addMovement(motionEventObtain);
        motionEventObtain.recycle();
        return true;
    }

    Rect p0(View view) {
        q qVar = (q) view.getLayoutParams();
        if (!qVar.f15757c) {
            return qVar.f15756b;
        }
        if (this.f15627p0.e() && (qVar.b() || qVar.d())) {
            return qVar.f15756b;
        }
        Rect rect = qVar.f15756b;
        rect.set(0, 0, 0, 0);
        int size = this.f15626p.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f15614j.set(0, 0, 0, 0);
            ((o) this.f15626p.get(i10)).e(this.f15614j, view, this, this.f15627p0);
            int i11 = rect.left;
            Rect rect2 = this.f15614j;
            rect.left = i11 + rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        qVar.f15757c = false;
        return rect;
    }

    void p1(int i10, int i11, int[] iArr) {
        A1();
        N0();
        I.l.a("RV Scroll");
        W(this.f15627p0);
        int iA1 = i10 != 0 ? this.f15622n.A1(i10, this.f15600c, this.f15627p0) : 0;
        int iC1 = i11 != 0 ? this.f15622n.C1(i11, this.f15600c, this.f15627p0) : 0;
        I.l.b();
        i1();
        O0();
        D1(false);
        if (iArr != null) {
            iArr[0] = iA1;
            iArr[1] = iC1;
        }
    }

    void q(F f10, m.b bVar, m.b bVar2) {
        i(f10);
        f10.H(false);
        if (this.f15593U.c(f10, bVar, bVar2)) {
            T0();
        }
    }

    public void q1(int i10) {
        if (this.f15644y) {
            return;
        }
        F1();
        p pVar = this.f15622n;
        if (pVar == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            pVar.B1(i10);
            awakenScrollBars();
        }
    }

    void r(String str) {
        if (A0()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + V());
        }
        if (this.f15586H > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException("" + V()));
        }
    }

    @Override // android.view.ViewGroup
    protected void removeDetachedView(View view, boolean z10) {
        F fL0 = l0(view);
        if (fL0 != null) {
            if (fL0.y()) {
                fL0.f();
            } else if (!fL0.K()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + fL0 + V());
            }
        } else if (f15559I0) {
            throw new IllegalArgumentException("No ViewHolder found for child: " + view + V());
        }
        view.clearAnimation();
        F(view);
        super.removeDetachedView(view, z10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!this.f15622n.f1(this, this.f15627p0, view, view2) && view2 != null) {
            j1(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z10) {
        return this.f15622n.v1(this, view, rect, z10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        int size = this.f15628q.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((t) this.f15628q.get(i10)).c(z10);
        }
        super.requestDisallowInterceptTouchEvent(z10);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f15640w != 0 || this.f15644y) {
            this.f15642x = true;
        } else {
            super.requestLayout();
        }
    }

    boolean s(F f10) {
        m mVar = this.f15593U;
        return mVar == null || mVar.g(f10, f10.p());
    }

    public boolean s0() {
        return !this.f15638v || this.f15580E || this.f15604e.p();
    }

    boolean s1(F f10, int i10) {
        if (!A0()) {
            AbstractC1099b0.w0(f10.f15688a, i10);
            return true;
        }
        f10.f15704q = i10;
        this.f15577C0.add(f10);
        return false;
    }

    @Override // android.view.View
    public void scrollBy(int i10, int i11) {
        p pVar = this.f15622n;
        if (pVar == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f15644y) {
            return;
        }
        boolean zP = pVar.p();
        boolean zQ = this.f15622n.q();
        if (zP || zQ) {
            if (!zP) {
                i10 = 0;
            }
            if (!zQ) {
                i11 = 0;
            }
            o1(i10, i11, null, 0);
        }
    }

    @Override // android.view.View
    public void scrollTo(int i10, int i11) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (u1(accessibilityEvent)) {
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    public void setAccessibilityDelegateCompat(androidx.recyclerview.widget.k kVar) {
        this.f15641w0 = kVar;
        AbstractC1099b0.n0(this, kVar);
    }

    public void setAdapter(h hVar) {
        setLayoutFrozen(false);
        r1(hVar, false, true);
        W0(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(k kVar) {
        if (kVar == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(false);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z10) {
        if (z10 != this.f15610h) {
            y0();
        }
        this.f15610h = z10;
        super.setClipToPadding(z10);
        if (this.f15638v) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(l lVar) {
        L.g.g(lVar);
        this.f15588I = lVar;
        y0();
    }

    public void setHasFixedSize(boolean z10) {
        this.f15634t = z10;
    }

    public void setItemAnimator(m mVar) {
        m mVar2 = this.f15593U;
        if (mVar2 != null) {
            mVar2.k();
            this.f15593U.v(null);
        }
        this.f15593U = mVar;
        if (mVar != null) {
            mVar.v(this.f15637u0);
        }
    }

    public void setItemViewCacheSize(int i10) {
        this.f15600c.L(i10);
    }

    @Deprecated
    public void setLayoutFrozen(boolean z10) {
        suppressLayout(z10);
    }

    public void setLayoutManager(p pVar) {
        if (pVar == this.f15622n) {
            return;
        }
        F1();
        if (this.f15622n != null) {
            m mVar = this.f15593U;
            if (mVar != null) {
                mVar.k();
            }
            this.f15622n.o1(this.f15600c);
            this.f15622n.p1(this.f15600c);
            this.f15600c.c();
            if (this.f15632s) {
                this.f15622n.F(this, this.f15600c);
            }
            this.f15622n.I1(null);
            this.f15622n = null;
        } else {
            this.f15600c.c();
        }
        this.f15606f.o();
        this.f15622n = pVar;
        if (pVar != null) {
            if (pVar.f15732b != null) {
                throw new IllegalArgumentException("LayoutManager " + pVar + " is already attached to a RecyclerView:" + pVar.f15732b.V());
            }
            pVar.I1(this);
            if (this.f15632s) {
                this.f15622n.E(this);
            }
        }
        this.f15600c.P();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition != null) {
            throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
        super.setLayoutTransition(null);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z10) {
        getScrollingChildHelper().n(z10);
    }

    public void setOnFlingListener(s sVar) {
        this.f15609g0 = sVar;
    }

    @Deprecated
    public void setOnScrollListener(u uVar) {
        this.f15629q0 = uVar;
    }

    public void setPreserveFocusAfterLayout(boolean z10) {
        this.f15619l0 = z10;
    }

    public void setRecycledViewPool(v vVar) {
        this.f15600c.J(vVar);
    }

    @Deprecated
    public void setRecyclerListener(x xVar) {
    }

    void setScrollState(int i10) {
        if (i10 == this.f15594V) {
            return;
        }
        if (f15560J0) {
            Log.d("RecyclerView", "setting scroll state to " + i10 + " from " + this.f15594V, new Exception());
        }
        this.f15594V = i10;
        if (i10 != 2) {
            G1();
        }
        N(i10);
    }

    public void setScrollingTouchSlop(int i10) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i10 != 0) {
            if (i10 == 1) {
                this.f15607f0 = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i10 + "; using default value");
        }
        this.f15607f0 = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(D d10) {
        this.f15600c.K(d10);
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i10) {
        return getScrollingChildHelper().p(i10);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        getScrollingChildHelper().r();
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z10) {
        if (z10 != this.f15644y) {
            r("Do not suppressLayout in layout or scroll");
            if (z10) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
                this.f15644y = true;
                this.f15646z = true;
                F1();
                return;
            }
            this.f15644y = false;
            if (this.f15642x && this.f15622n != null && this.f15620m != null) {
                requestLayout();
            }
            this.f15642x = false;
        }
    }

    void u0() {
        this.f15604e = new a(new C1252f());
    }

    boolean u1(AccessibilityEvent accessibilityEvent) {
        if (!A0()) {
            return false;
        }
        int iA = accessibilityEvent != null ? AbstractC0810b.a(accessibilityEvent) : 0;
        this.f15572A |= iA != 0 ? iA : 0;
        return true;
    }

    void v() {
        int iJ = this.f15606f.j();
        for (int i10 = 0; i10 < iJ; i10++) {
            F fL0 = l0(this.f15606f.i(i10));
            if (!fL0.K()) {
                fL0.c();
            }
        }
        this.f15600c.d();
    }

    public void v1(int i10, int i11) {
        w1(i10, i11, null);
    }

    void w(int i10, int i11) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.f15589Q;
        if (edgeEffect == null || edgeEffect.isFinished() || i10 <= 0) {
            zIsFinished = false;
        } else {
            this.f15589Q.onRelease();
            zIsFinished = this.f15589Q.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f15591S;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i10 < 0) {
            this.f15591S.onRelease();
            zIsFinished |= this.f15591S.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f15590R;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i11 > 0) {
            this.f15590R.onRelease();
            zIsFinished |= this.f15590R.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f15592T;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i11 < 0) {
            this.f15592T.onRelease();
            zIsFinished |= this.f15592T.isFinished();
        }
        if (zIsFinished) {
            AbstractC1099b0.e0(this);
        }
    }

    public void w1(int i10, int i11, Interpolator interpolator) {
        x1(i10, i11, interpolator, androidx.customview.widget.a.INVALID_ID);
    }

    int x(int i10) {
        return y(i10, this.f15589Q, this.f15591S, getWidth());
    }

    void x0(StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2) {
        if (stateListDrawable != null && drawable != null && stateListDrawable2 != null && drawable2 != null) {
            Resources resources = getContext().getResources();
            new d(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(E1.b.f1853a), resources.getDimensionPixelSize(E1.b.f1855c), resources.getDimensionPixelOffset(E1.b.f1854b));
        } else {
            throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + V());
        }
    }

    public void x1(int i10, int i11, Interpolator interpolator, int i12) {
        y1(i10, i11, interpolator, i12, false);
    }

    void y0() {
        this.f15592T = null;
        this.f15590R = null;
        this.f15591S = null;
        this.f15589Q = null;
    }

    void y1(int i10, int i11, Interpolator interpolator, int i12, boolean z10) {
        p pVar = this.f15622n;
        if (pVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f15644y) {
            return;
        }
        if (!pVar.p()) {
            i10 = 0;
        }
        if (!this.f15622n.q()) {
            i11 = 0;
        }
        if (i10 == 0 && i11 == 0) {
            return;
        }
        if (i12 != Integer.MIN_VALUE && i12 <= 0) {
            scrollBy(i10, i11);
            return;
        }
        if (z10) {
            int i13 = i10 != 0 ? 1 : 0;
            if (i11 != 0) {
                i13 |= 2;
            }
            B1(i13, 1);
        }
        this.f15621m0.e(i10, i11, i12, interpolator);
    }

    int z(int i10) {
        return y(i10, this.f15590R, this.f15592T, getHeight());
    }

    boolean z0() {
        AccessibilityManager accessibilityManager = this.f15576C;
        return accessibilityManager != null && accessibilityManager.isEnabled();
    }

    public void z1(int i10) {
        if (this.f15644y) {
            return;
        }
        p pVar = this.f15622n;
        if (pVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            pVar.M1(this, this.f15627p0, i10);
        }
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, E1.a.f1852a);
    }

    public static class z extends R.a {
        public static final Parcelable.Creator<z> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Parcelable f15775c;

        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public z createFromParcel(Parcel parcel) {
                return new z(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public z createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new z(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public z[] newArray(int i10) {
                return new z[i10];
            }
        }

        z(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f15775c = parcel.readParcelable(classLoader == null ? p.class.getClassLoader() : classLoader);
        }

        void j(z zVar) {
            this.f15775c = zVar.f15775c;
        }

        @Override // R.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeParcelable(this.f15775c, 0);
        }

        z(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public RecyclerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f15598b = new y();
        this.f15600c = new w();
        this.f15608g = new androidx.recyclerview.widget.p();
        this.f15612i = new RunnableC1247a();
        this.f15614j = new Rect();
        this.f15616k = new Rect();
        this.f15618l = new RectF();
        this.f15624o = new ArrayList();
        this.f15626p = new ArrayList();
        this.f15628q = new ArrayList();
        this.f15640w = 0;
        this.f15580E = false;
        this.f15582F = false;
        this.f15584G = 0;
        this.f15586H = 0;
        this.f15588I = f15571U0;
        this.f15593U = new c();
        this.f15594V = 0;
        this.f15595W = -1;
        this.f15615j0 = Float.MIN_VALUE;
        this.f15617k0 = Float.MIN_VALUE;
        this.f15619l0 = true;
        this.f15621m0 = new E();
        this.f15625o0 = f15566P0 ? new e.b() : null;
        this.f15627p0 = new B();
        this.f15633s0 = false;
        this.f15635t0 = false;
        this.f15637u0 = new n();
        this.f15639v0 = false;
        this.f15643x0 = new int[2];
        this.f15647z0 = new int[2];
        this.f15573A0 = new int[2];
        this.f15575B0 = new int[2];
        this.f15577C0 = new ArrayList();
        this.f15579D0 = new RunnableC1248b();
        this.f15583F0 = 0;
        this.f15585G0 = 0;
        this.f15587H0 = new C1250d();
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f15607f0 = viewConfiguration.getScaledTouchSlop();
        this.f15615j0 = AbstractC1105e0.f(viewConfiguration, context);
        this.f15617k0 = AbstractC1105e0.j(viewConfiguration, context);
        this.f15611h0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f15613i0 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f15596a = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        setWillNotDraw(getOverScrollMode() == 2);
        this.f15593U.v(this.f15637u0);
        u0();
        w0();
        v0();
        if (AbstractC1099b0.x(this) == 0) {
            AbstractC1099b0.w0(this, 1);
        }
        this.f15576C = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new androidx.recyclerview.widget.k(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, E1.c.f1856a, i10, 0);
        AbstractC1099b0.l0(this, context, E1.c.f1856a, attributeSet, typedArrayObtainStyledAttributes, i10, 0);
        String string = typedArrayObtainStyledAttributes.getString(E1.c.f1865j);
        if (typedArrayObtainStyledAttributes.getInt(E1.c.f1859d, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.f15610h = typedArrayObtainStyledAttributes.getBoolean(E1.c.f1858c, true);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(E1.c.f1860e, false);
        this.f15636u = z10;
        if (z10) {
            x0((StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(E1.c.f1863h), typedArrayObtainStyledAttributes.getDrawable(E1.c.f1864i), (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(E1.c.f1861f), typedArrayObtainStyledAttributes.getDrawable(E1.c.f1862g));
        }
        typedArrayObtainStyledAttributes.recycle();
        B(context, string, attributeSet, i10, 0);
        int[] iArr = f15561K0;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i10, 0);
        AbstractC1099b0.l0(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes2, i10, 0);
        boolean z11 = typedArrayObtainStyledAttributes2.getBoolean(0, true);
        typedArrayObtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z11);
        Q.a.d(this, true);
    }

    public static class q extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        F f15755a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Rect f15756b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f15757c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f15758d;

        public q(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f15756b = new Rect();
            this.f15757c = true;
            this.f15758d = false;
        }

        public int a() {
            return this.f15755a.n();
        }

        public boolean b() {
            return this.f15755a.z();
        }

        public boolean c() {
            return this.f15755a.w();
        }

        public boolean d() {
            return this.f15755a.u();
        }

        public q(int i10, int i11) {
            super(i10, i11);
            this.f15756b = new Rect();
            this.f15757c = true;
            this.f15758d = false;
        }

        public q(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f15756b = new Rect();
            this.f15757c = true;
            this.f15758d = false;
        }

        public q(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f15756b = new Rect();
            this.f15757c = true;
            this.f15758d = false;
        }

        public q(q qVar) {
            super((ViewGroup.LayoutParams) qVar);
            this.f15756b = new Rect();
            this.f15757c = true;
            this.f15758d = false;
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        p pVar = this.f15622n;
        if (pVar != null) {
            return pVar.K(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + V());
    }

    public static abstract class p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        androidx.recyclerview.widget.b f15731a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        RecyclerView f15732b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final androidx.recyclerview.widget.o.b f15733c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final androidx.recyclerview.widget.o.b f15734d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        androidx.recyclerview.widget.o f15735e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        androidx.recyclerview.widget.o f15736f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        A f15737g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f15738h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        boolean f15739i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f15740j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f15741k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f15742l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f15743m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        boolean f15744n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f15745o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f15746p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f15747q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f15748r;

        class a implements androidx.recyclerview.widget.o.b {
            a() {
            }

            @Override // androidx.recyclerview.widget.o.b
            public int a(View view) {
                return p.this.V(view) - ((ViewGroup.MarginLayoutParams) ((q) view.getLayoutParams())).leftMargin;
            }

            @Override // androidx.recyclerview.widget.o.b
            public int b() {
                return p.this.i0();
            }

            @Override // androidx.recyclerview.widget.o.b
            public int c() {
                return p.this.s0() - p.this.j0();
            }

            @Override // androidx.recyclerview.widget.o.b
            public int d(View view) {
                return p.this.Y(view) + ((ViewGroup.MarginLayoutParams) ((q) view.getLayoutParams())).rightMargin;
            }

            @Override // androidx.recyclerview.widget.o.b
            public View getChildAt(int i10) {
                return p.this.N(i10);
            }
        }

        class b implements androidx.recyclerview.widget.o.b {
            b() {
            }

            @Override // androidx.recyclerview.widget.o.b
            public int a(View view) {
                return p.this.Z(view) - ((ViewGroup.MarginLayoutParams) ((q) view.getLayoutParams())).topMargin;
            }

            @Override // androidx.recyclerview.widget.o.b
            public int b() {
                return p.this.k0();
            }

            @Override // androidx.recyclerview.widget.o.b
            public int c() {
                return p.this.b0() - p.this.h0();
            }

            @Override // androidx.recyclerview.widget.o.b
            public int d(View view) {
                return p.this.T(view) + ((ViewGroup.MarginLayoutParams) ((q) view.getLayoutParams())).bottomMargin;
            }

            @Override // androidx.recyclerview.widget.o.b
            public View getChildAt(int i10) {
                return p.this.N(i10);
            }
        }

        public interface c {
            void a(int i10, int i11);
        }

        public static class d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f15751a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f15752b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public boolean f15753c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public boolean f15754d;
        }

        public p() {
            a aVar = new a();
            this.f15733c = aVar;
            b bVar = new b();
            this.f15734d = bVar;
            this.f15735e = new androidx.recyclerview.widget.o(aVar);
            this.f15736f = new androidx.recyclerview.widget.o(bVar);
            this.f15738h = false;
            this.f15739i = false;
            this.f15740j = false;
            this.f15741k = true;
            this.f15742l = true;
        }

        private static boolean A0(int i10, int i11, int i12) {
            int mode = View.MeasureSpec.getMode(i11);
            int size = View.MeasureSpec.getSize(i11);
            if (i12 > 0 && i10 != i12) {
                return false;
            }
            if (mode == Integer.MIN_VALUE) {
                return size >= i10;
            }
            if (mode != 0) {
                return mode == 1073741824 && size == i10;
            }
            return true;
        }

        private void D(int i10, View view) {
            this.f15731a.d(i10);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x001a  */
        /* JADX WARN: Code duplicated, block: B:14:0x0022  */
        /* JADX WARN: Code duplicated, block: B:5:0x0010  */
        public static int P(int i10, int i11, int i12, int i13, boolean z10) {
            int iMax = Math.max(0, i10 - i12);
            if (z10) {
                if (i13 >= 0) {
                    i11 = 1073741824;
                } else if (i13 != -1 || (i11 != Integer.MIN_VALUE && (i11 == 0 || i11 != 1073741824))) {
                    i11 = 0;
                    i13 = 0;
                } else {
                    i13 = iMax;
                }
            } else if (i13 >= 0) {
                i11 = 1073741824;
            } else if (i13 == -1) {
                i13 = iMax;
            } else if (i13 != -2) {
                i11 = 0;
                i13 = 0;
            } else if (i11 == Integer.MIN_VALUE || i11 == 1073741824) {
                i13 = iMax;
                i11 = Integer.MIN_VALUE;
            } else {
                i13 = iMax;
                i11 = 0;
            }
            return View.MeasureSpec.makeMeasureSpec(i13, i11);
        }

        private int[] Q(View view, Rect rect) {
            int iI0 = i0();
            int iK0 = k0();
            int iS0 = s0() - j0();
            int iB0 = b0() - h0();
            int left = (view.getLeft() + rect.left) - view.getScrollX();
            int top = (view.getTop() + rect.top) - view.getScrollY();
            int iWidth = rect.width() + left;
            int iHeight = rect.height() + top;
            int i10 = left - iI0;
            int iMin = Math.min(0, i10);
            int i11 = top - iK0;
            int iMin2 = Math.min(0, i11);
            int i12 = iWidth - iS0;
            int iMax = Math.max(0, i12);
            int iMax2 = Math.max(0, iHeight - iB0);
            if (d0() != 1) {
                if (iMin == 0) {
                    iMin = Math.min(i10, iMax);
                }
                iMax = iMin;
            } else if (iMax == 0) {
                iMax = Math.max(iMin, i12);
            }
            if (iMin2 == 0) {
                iMin2 = Math.min(i11, iMax2);
            }
            return new int[]{iMax, iMin2};
        }

        private void k(View view, int i10, boolean z10) {
            F fL0 = RecyclerView.l0(view);
            if (z10 || fL0.w()) {
                this.f15732b.f15608g.b(fL0);
            } else {
                this.f15732b.f15608g.p(fL0);
            }
            q qVar = (q) view.getLayoutParams();
            if (fL0.M() || fL0.x()) {
                if (fL0.x()) {
                    fL0.L();
                } else {
                    fL0.e();
                }
                this.f15731a.c(view, i10, view.getLayoutParams(), false);
            } else if (view.getParent() == this.f15732b) {
                int iM = this.f15731a.m(view);
                if (i10 == -1) {
                    i10 = this.f15731a.g();
                }
                if (iM == -1) {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.f15732b.indexOfChild(view) + this.f15732b.V());
                }
                if (iM != i10) {
                    this.f15732b.f15622n.F0(iM, i10);
                }
            } else {
                this.f15731a.a(view, i10, false);
                qVar.f15757c = true;
                A a10 = this.f15737g;
                if (a10 != null && a10.h()) {
                    this.f15737g.k(view);
                }
            }
            if (qVar.f15758d) {
                if (RecyclerView.f15560J0) {
                    Log.d("RecyclerView", "consuming pending invalidate on child " + qVar.f15755a);
                }
                fL0.f15688a.invalidate();
                qVar.f15758d = false;
            }
        }

        public static d m0(Context context, AttributeSet attributeSet, int i10, int i11) {
            d dVar = new d();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, E1.c.f1856a, i10, i11);
            dVar.f15751a = typedArrayObtainStyledAttributes.getInt(E1.c.f1857b, 1);
            dVar.f15752b = typedArrayObtainStyledAttributes.getInt(E1.c.f1867l, 1);
            dVar.f15753c = typedArrayObtainStyledAttributes.getBoolean(E1.c.f1866k, false);
            dVar.f15754d = typedArrayObtainStyledAttributes.getBoolean(E1.c.f1868m, false);
            typedArrayObtainStyledAttributes.recycle();
            return dVar;
        }

        public static int s(int i10, int i11, int i12) {
            int mode = View.MeasureSpec.getMode(i10);
            int size = View.MeasureSpec.getSize(i10);
            if (mode != Integer.MIN_VALUE) {
                return mode != 1073741824 ? Math.max(i11, i12) : size;
            }
            return Math.min(size, Math.max(i11, i12));
        }

        private boolean x0(RecyclerView recyclerView, int i10, int i11) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild == null) {
                return false;
            }
            int iI0 = i0();
            int iK0 = k0();
            int iS0 = s0() - j0();
            int iB0 = b0() - h0();
            Rect rect = this.f15732b.f15614j;
            U(focusedChild, rect);
            return rect.left - i10 < iS0 && rect.right - i10 > iI0 && rect.top - i11 < iB0 && rect.bottom - i11 > iK0;
        }

        private void z1(w wVar, int i10, View view) {
            F fL0 = RecyclerView.l0(view);
            if (fL0.K()) {
                if (RecyclerView.f15560J0) {
                    Log.d("RecyclerView", "ignoring view " + fL0);
                    return;
                }
                return;
            }
            if (fL0.u() && !fL0.w() && !this.f15732b.f15620m.i()) {
                u1(i10);
                wVar.H(fL0);
            } else {
                C(i10);
                wVar.I(view);
                this.f15732b.f15608g.k(fL0);
            }
        }

        public abstract int A(B b10);

        public abstract int A1(int i10, w wVar, B b10);

        public void B(w wVar) {
            for (int iO = O() - 1; iO >= 0; iO--) {
                z1(wVar, iO, N(iO));
            }
        }

        public boolean B0() {
            A a10 = this.f15737g;
            return a10 != null && a10.h();
        }

        public abstract void B1(int i10);

        public void C(int i10) {
            D(i10, N(i10));
        }

        public boolean C0(View view, boolean z10, boolean z11) {
            boolean z12 = this.f15735e.b(view, 24579) && this.f15736f.b(view, 24579);
            return z10 ? z12 : !z12;
        }

        public abstract int C1(int i10, w wVar, B b10);

        public void D0(View view, int i10, int i11, int i12, int i13) {
            q qVar = (q) view.getLayoutParams();
            Rect rect = qVar.f15756b;
            view.layout(i10 + rect.left + ((ViewGroup.MarginLayoutParams) qVar).leftMargin, i11 + rect.top + ((ViewGroup.MarginLayoutParams) qVar).topMargin, (i12 - rect.right) - ((ViewGroup.MarginLayoutParams) qVar).rightMargin, (i13 - rect.bottom) - ((ViewGroup.MarginLayoutParams) qVar).bottomMargin);
        }

        void D1(RecyclerView recyclerView) {
            E1(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
        }

        void E(RecyclerView recyclerView) {
            this.f15739i = true;
            K0(recyclerView);
        }

        public void E0(View view, int i10, int i11) {
            q qVar = (q) view.getLayoutParams();
            Rect rectP0 = this.f15732b.p0(view);
            int i12 = i10 + rectP0.left + rectP0.right;
            int i13 = i11 + rectP0.top + rectP0.bottom;
            int iP = P(s0(), t0(), i0() + j0() + ((ViewGroup.MarginLayoutParams) qVar).leftMargin + ((ViewGroup.MarginLayoutParams) qVar).rightMargin + i12, ((ViewGroup.MarginLayoutParams) qVar).width, p());
            int iP2 = P(b0(), c0(), k0() + h0() + ((ViewGroup.MarginLayoutParams) qVar).topMargin + ((ViewGroup.MarginLayoutParams) qVar).bottomMargin + i13, ((ViewGroup.MarginLayoutParams) qVar).height, q());
            if (J1(view, iP, iP2, qVar)) {
                view.measure(iP, iP2);
            }
        }

        void E1(int i10, int i11) {
            this.f15747q = View.MeasureSpec.getSize(i10);
            int mode = View.MeasureSpec.getMode(i10);
            this.f15745o = mode;
            if (mode == 0 && !RecyclerView.f15564N0) {
                this.f15747q = 0;
            }
            this.f15748r = View.MeasureSpec.getSize(i11);
            int mode2 = View.MeasureSpec.getMode(i11);
            this.f15746p = mode2;
            if (mode2 != 0 || RecyclerView.f15564N0) {
                return;
            }
            this.f15748r = 0;
        }

        void F(RecyclerView recyclerView, w wVar) {
            this.f15739i = false;
            M0(recyclerView, wVar);
        }

        public void F0(int i10, int i11) {
            View viewN = N(i10);
            if (viewN != null) {
                C(i10);
                m(viewN, i11);
            } else {
                throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i10 + this.f15732b.toString());
            }
        }

        public void F1(int i10, int i11) {
            this.f15732b.setMeasuredDimension(i10, i11);
        }

        public View G(View view) {
            View viewX;
            RecyclerView recyclerView = this.f15732b;
            if (recyclerView == null || (viewX = recyclerView.X(view)) == null || this.f15731a.n(viewX)) {
                return null;
            }
            return viewX;
        }

        public void G0(int i10) {
            RecyclerView recyclerView = this.f15732b;
            if (recyclerView != null) {
                recyclerView.G0(i10);
            }
        }

        public void G1(Rect rect, int i10, int i11) {
            F1(s(i10, rect.width() + i0() + j0(), g0()), s(i11, rect.height() + k0() + h0(), f0()));
        }

        public View H(int i10) {
            int iO = O();
            for (int i11 = 0; i11 < iO; i11++) {
                View viewN = N(i11);
                F fL0 = RecyclerView.l0(viewN);
                if (fL0 != null && fL0.n() == i10 && !fL0.K() && (this.f15732b.f15627p0.e() || !fL0.w())) {
                    return viewN;
                }
            }
            return null;
        }

        public void H0(int i10) {
            RecyclerView recyclerView = this.f15732b;
            if (recyclerView != null) {
                recyclerView.H0(i10);
            }
        }

        void H1(int i10, int i11) {
            int iO = O();
            if (iO == 0) {
                this.f15732b.C(i10, i11);
                return;
            }
            int i12 = androidx.customview.widget.a.INVALID_ID;
            int i13 = Integer.MAX_VALUE;
            int i14 = Integer.MIN_VALUE;
            int i15 = Integer.MAX_VALUE;
            for (int i16 = 0; i16 < iO; i16++) {
                View viewN = N(i16);
                Rect rect = this.f15732b.f15614j;
                U(viewN, rect);
                int i17 = rect.left;
                if (i17 < i15) {
                    i15 = i17;
                }
                int i18 = rect.right;
                if (i18 > i12) {
                    i12 = i18;
                }
                int i19 = rect.top;
                if (i19 < i13) {
                    i13 = i19;
                }
                int i20 = rect.bottom;
                if (i20 > i14) {
                    i14 = i20;
                }
            }
            this.f15732b.f15614j.set(i15, i13, i12, i14);
            G1(this.f15732b.f15614j, i10, i11);
        }

        public abstract q I();

        public void I0(h hVar, h hVar2) {
        }

        void I1(RecyclerView recyclerView) {
            if (recyclerView == null) {
                this.f15732b = null;
                this.f15731a = null;
                this.f15747q = 0;
                this.f15748r = 0;
            } else {
                this.f15732b = recyclerView;
                this.f15731a = recyclerView.f15606f;
                this.f15747q = recyclerView.getWidth();
                this.f15748r = recyclerView.getHeight();
            }
            this.f15745o = 1073741824;
            this.f15746p = 1073741824;
        }

        public q J(Context context, AttributeSet attributeSet) {
            return new q(context, attributeSet);
        }

        public boolean J0(RecyclerView recyclerView, ArrayList arrayList, int i10, int i11) {
            return false;
        }

        boolean J1(View view, int i10, int i11, q qVar) {
            return (!view.isLayoutRequested() && this.f15741k && A0(view.getWidth(), i10, ((ViewGroup.MarginLayoutParams) qVar).width) && A0(view.getHeight(), i11, ((ViewGroup.MarginLayoutParams) qVar).height)) ? false : true;
        }

        public q K(ViewGroup.LayoutParams layoutParams) {
            if (layoutParams instanceof q) {
                return new q((q) layoutParams);
            }
            return layoutParams instanceof ViewGroup.MarginLayoutParams ? new q((ViewGroup.MarginLayoutParams) layoutParams) : new q(layoutParams);
        }

        public void K0(RecyclerView recyclerView) {
        }

        boolean K1() {
            return false;
        }

        public int L() {
            return -1;
        }

        public void L0(RecyclerView recyclerView) {
        }

        boolean L1(View view, int i10, int i11, q qVar) {
            return (this.f15741k && A0(view.getMeasuredWidth(), i10, ((ViewGroup.MarginLayoutParams) qVar).width) && A0(view.getMeasuredHeight(), i11, ((ViewGroup.MarginLayoutParams) qVar).height)) ? false : true;
        }

        public int M(View view) {
            return ((q) view.getLayoutParams()).f15756b.bottom;
        }

        public void M0(RecyclerView recyclerView, w wVar) {
            L0(recyclerView);
        }

        public abstract void M1(RecyclerView recyclerView, B b10, int i10);

        public View N(int i10) {
            androidx.recyclerview.widget.b bVar = this.f15731a;
            if (bVar != null) {
                return bVar.f(i10);
            }
            return null;
        }

        public abstract View N0(View view, int i10, w wVar, B b10);

        public void N1(A a10) {
            A a11 = this.f15737g;
            if (a11 != null && a10 != a11 && a11.h()) {
                this.f15737g.r();
            }
            this.f15737g = a10;
            a10.q(this.f15732b, this);
        }

        public int O() {
            androidx.recyclerview.widget.b bVar = this.f15731a;
            if (bVar != null) {
                return bVar.g();
            }
            return 0;
        }

        public void O0(AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f15732b;
            P0(recyclerView.f15600c, recyclerView.f15627p0, accessibilityEvent);
        }

        void O1() {
            A a10 = this.f15737g;
            if (a10 != null) {
                a10.r();
            }
        }

        public void P0(w wVar, B b10, AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f15732b;
            if (recyclerView == null || accessibilityEvent == null) {
                return;
            }
            boolean z10 = true;
            if (!recyclerView.canScrollVertically(1) && !this.f15732b.canScrollVertically(-1) && !this.f15732b.canScrollHorizontally(-1) && !this.f15732b.canScrollHorizontally(1)) {
                z10 = false;
            }
            accessibilityEvent.setScrollable(z10);
            h hVar = this.f15732b.f15620m;
            if (hVar != null) {
                accessibilityEvent.setItemCount(hVar.e());
            }
        }

        public boolean P1() {
            return false;
        }

        void Q0(M.A a10) {
            RecyclerView recyclerView = this.f15732b;
            R0(recyclerView.f15600c, recyclerView.f15627p0, a10);
        }

        public boolean R() {
            RecyclerView recyclerView = this.f15732b;
            return recyclerView != null && recyclerView.f15610h;
        }

        public void R0(w wVar, B b10, M.A a10) {
            if (this.f15732b.canScrollVertically(-1) || this.f15732b.canScrollHorizontally(-1)) {
                a10.a(8192);
                a10.M0(true);
            }
            if (this.f15732b.canScrollVertically(1) || this.f15732b.canScrollHorizontally(1)) {
                a10.a(4096);
                a10.M0(true);
            }
            a10.t0(M.A.e.b(o0(wVar, b10), S(wVar, b10), z0(wVar, b10), p0(wVar, b10)));
        }

        public int S(w wVar, B b10) {
            return -1;
        }

        void S0(View view, M.A a10) {
            F fL0 = RecyclerView.l0(view);
            if (fL0 == null || fL0.w() || this.f15731a.n(fL0.f15688a)) {
                return;
            }
            RecyclerView recyclerView = this.f15732b;
            T0(recyclerView.f15600c, recyclerView.f15627p0, view, a10);
        }

        public int T(View view) {
            return view.getBottom() + M(view);
        }

        public void U(View view, Rect rect) {
            RecyclerView.m0(view, rect);
        }

        public View U0(View view, int i10) {
            return null;
        }

        public int V(View view) {
            return view.getLeft() - e0(view);
        }

        public void V0(RecyclerView recyclerView, int i10, int i11) {
        }

        public int W(View view) {
            Rect rect = ((q) view.getLayoutParams()).f15756b;
            return view.getMeasuredHeight() + rect.top + rect.bottom;
        }

        public void W0(RecyclerView recyclerView) {
        }

        public int X(View view) {
            Rect rect = ((q) view.getLayoutParams()).f15756b;
            return view.getMeasuredWidth() + rect.left + rect.right;
        }

        public void X0(RecyclerView recyclerView, int i10, int i11, int i12) {
        }

        public int Y(View view) {
            return view.getRight() + n0(view);
        }

        public void Y0(RecyclerView recyclerView, int i10, int i11) {
        }

        public int Z(View view) {
            return view.getTop() - q0(view);
        }

        public void Z0(RecyclerView recyclerView, int i10, int i11) {
        }

        public View a0() {
            View focusedChild;
            RecyclerView recyclerView = this.f15732b;
            if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.f15731a.n(focusedChild)) {
                return null;
            }
            return focusedChild;
        }

        public void a1(RecyclerView recyclerView, int i10, int i11, Object obj) {
            Z0(recyclerView, i10, i11);
        }

        public int b0() {
            return this.f15748r;
        }

        public abstract void b1(w wVar, B b10);

        public int c0() {
            return this.f15746p;
        }

        public void c1(B b10) {
        }

        public int d0() {
            return AbstractC1099b0.z(this.f15732b);
        }

        public void d1(w wVar, B b10, int i10, int i11) {
            this.f15732b.C(i10, i11);
        }

        public int e() {
            RecyclerView recyclerView = this.f15732b;
            h adapter = recyclerView != null ? recyclerView.getAdapter() : null;
            if (adapter != null) {
                return adapter.e();
            }
            return 0;
        }

        public int e0(View view) {
            return ((q) view.getLayoutParams()).f15756b.left;
        }

        public boolean e1(RecyclerView recyclerView, View view, View view2) {
            return B0() || recyclerView.A0();
        }

        public int f0() {
            return AbstractC1099b0.A(this.f15732b);
        }

        public boolean f1(RecyclerView recyclerView, B b10, View view, View view2) {
            return e1(recyclerView, view, view2);
        }

        public void g(View view) {
            h(view, -1);
        }

        public int g0() {
            return AbstractC1099b0.B(this.f15732b);
        }

        public void g1(Parcelable parcelable) {
        }

        public void h(View view, int i10) {
            k(view, i10, true);
        }

        public int h0() {
            RecyclerView recyclerView = this.f15732b;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        public Parcelable h1() {
            return null;
        }

        public void i(View view) {
            j(view, -1);
        }

        public int i0() {
            RecyclerView recyclerView = this.f15732b;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        public void i1(int i10) {
        }

        public void j(View view, int i10) {
            k(view, i10, false);
        }

        public int j0() {
            RecyclerView recyclerView = this.f15732b;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        void j1(A a10) {
            if (this.f15737g == a10) {
                this.f15737g = null;
            }
        }

        public int k0() {
            RecyclerView recyclerView = this.f15732b;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        boolean k1(int i10, Bundle bundle) {
            RecyclerView recyclerView = this.f15732b;
            return l1(recyclerView.f15600c, recyclerView.f15627p0, i10, bundle);
        }

        public void l(String str) {
            RecyclerView recyclerView = this.f15732b;
            if (recyclerView != null) {
                recyclerView.r(str);
            }
        }

        public int l0(View view) {
            return ((q) view.getLayoutParams()).a();
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0067 A[PHI: r9
          0x0067: PHI (r9v8 int) = (r9v5 int), (r9v11 int) binds: [B:29:0x0084, B:20:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
        public boolean l1(w wVar, B b10, int i10, Bundle bundle) {
            int iK0;
            int iI0;
            int i11;
            int i12;
            if (this.f15732b == null) {
                return false;
            }
            int iB0 = b0();
            int iS0 = s0();
            Rect rect = new Rect();
            if (this.f15732b.getMatrix().isIdentity() && this.f15732b.getGlobalVisibleRect(rect)) {
                iB0 = rect.height();
                iS0 = rect.width();
            }
            if (i10 == 4096) {
                iK0 = this.f15732b.canScrollVertically(1) ? (iB0 - k0()) - h0() : 0;
                if (this.f15732b.canScrollHorizontally(1)) {
                    iI0 = (iS0 - i0()) - j0();
                    i11 = iK0;
                    i12 = iI0;
                } else {
                    i11 = iK0;
                    i12 = 0;
                }
            } else if (i10 != 8192) {
                i12 = 0;
                i11 = 0;
            } else {
                iK0 = this.f15732b.canScrollVertically(-1) ? -((iB0 - k0()) - h0()) : 0;
                if (this.f15732b.canScrollHorizontally(-1)) {
                    iI0 = -((iS0 - i0()) - j0());
                    i11 = iK0;
                    i12 = iI0;
                } else {
                    i11 = iK0;
                    i12 = 0;
                }
            }
            if (i11 == 0 && i12 == 0) {
                return false;
            }
            this.f15732b.y1(i12, i11, null, androidx.customview.widget.a.INVALID_ID, true);
            return true;
        }

        public void m(View view, int i10) {
            n(view, i10, (q) view.getLayoutParams());
        }

        boolean m1(View view, int i10, Bundle bundle) {
            RecyclerView recyclerView = this.f15732b;
            return n1(recyclerView.f15600c, recyclerView.f15627p0, view, i10, bundle);
        }

        public void n(View view, int i10, q qVar) {
            F fL0 = RecyclerView.l0(view);
            if (fL0.w()) {
                this.f15732b.f15608g.b(fL0);
            } else {
                this.f15732b.f15608g.p(fL0);
            }
            this.f15731a.c(view, i10, qVar, fL0.w());
        }

        public int n0(View view) {
            return ((q) view.getLayoutParams()).f15756b.right;
        }

        public boolean n1(w wVar, B b10, View view, int i10, Bundle bundle) {
            return false;
        }

        public void o(View view, Rect rect) {
            RecyclerView recyclerView = this.f15732b;
            if (recyclerView == null) {
                rect.set(0, 0, 0, 0);
            } else {
                rect.set(recyclerView.p0(view));
            }
        }

        public int o0(w wVar, B b10) {
            return -1;
        }

        public void o1(w wVar) {
            for (int iO = O() - 1; iO >= 0; iO--) {
                if (!RecyclerView.l0(N(iO)).K()) {
                    r1(iO, wVar);
                }
            }
        }

        public abstract boolean p();

        public int p0(w wVar, B b10) {
            return 0;
        }

        void p1(w wVar) {
            int iJ = wVar.j();
            for (int i10 = iJ - 1; i10 >= 0; i10--) {
                View viewN = wVar.n(i10);
                F fL0 = RecyclerView.l0(viewN);
                if (!fL0.K()) {
                    fL0.H(false);
                    if (fL0.y()) {
                        this.f15732b.removeDetachedView(viewN, false);
                    }
                    m mVar = this.f15732b.f15593U;
                    if (mVar != null) {
                        mVar.j(fL0);
                    }
                    fL0.H(true);
                    wVar.D(viewN);
                }
            }
            wVar.e();
            if (iJ > 0) {
                this.f15732b.invalidate();
            }
        }

        public abstract boolean q();

        public int q0(View view) {
            return ((q) view.getLayoutParams()).f15756b.top;
        }

        public void q1(View view, w wVar) {
            t1(view);
            wVar.G(view);
        }

        public boolean r(q qVar) {
            return qVar != null;
        }

        public void r0(View view, boolean z10, Rect rect) {
            Matrix matrix;
            if (z10) {
                Rect rect2 = ((q) view.getLayoutParams()).f15756b;
                rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            } else {
                rect.set(0, 0, view.getWidth(), view.getHeight());
            }
            if (this.f15732b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
                RectF rectF = this.f15732b.f15618l;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        public void r1(int i10, w wVar) {
            View viewN = N(i10);
            u1(i10);
            wVar.G(viewN);
        }

        public int s0() {
            return this.f15747q;
        }

        public boolean s1(Runnable runnable) {
            RecyclerView recyclerView = this.f15732b;
            if (recyclerView != null) {
                return recyclerView.removeCallbacks(runnable);
            }
            return false;
        }

        public void t(int i10, int i11, B b10, c cVar) {
        }

        public int t0() {
            return this.f15745o;
        }

        public void t1(View view) {
            this.f15731a.p(view);
        }

        public void u(int i10, c cVar) {
        }

        boolean u0() {
            int iO = O();
            for (int i10 = 0; i10 < iO; i10++) {
                ViewGroup.LayoutParams layoutParams = N(i10).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
            return false;
        }

        public void u1(int i10) {
            if (N(i10) != null) {
                this.f15731a.q(i10);
            }
        }

        public abstract int v(B b10);

        public boolean v0() {
            return this.f15739i;
        }

        public boolean v1(RecyclerView recyclerView, View view, Rect rect, boolean z10) {
            return w1(recyclerView, view, rect, z10, false);
        }

        public abstract int w(B b10);

        public abstract boolean w0();

        public boolean w1(RecyclerView recyclerView, View view, Rect rect, boolean z10, boolean z11) {
            int[] iArrQ = Q(view, rect);
            int i10 = iArrQ[0];
            int i11 = iArrQ[1];
            if ((z11 && !x0(recyclerView, i10, i11)) || (i10 == 0 && i11 == 0)) {
                return false;
            }
            if (z10) {
                recyclerView.scrollBy(i10, i11);
            } else {
                recyclerView.v1(i10, i11);
            }
            return true;
        }

        public abstract int x(B b10);

        public void x1() {
            RecyclerView recyclerView = this.f15732b;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        public abstract int y(B b10);

        public final boolean y0() {
            return this.f15742l;
        }

        public void y1() {
            this.f15738h = true;
        }

        public abstract int z(B b10);

        public boolean z0(w wVar, B b10) {
            return false;
        }

        public void T0(w wVar, B b10, View view, M.A a10) {
        }
    }
}
