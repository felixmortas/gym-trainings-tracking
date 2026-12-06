package F9;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class t extends AbstractC0771d {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final a f2785q0 = new a(null);

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private float f2786N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private float f2787O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private final float f2788P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private float f2789Q;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private float f2803e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private float f2804f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private float f2805g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private float f2806h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private float f2807i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private float f2808j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private VelocityTracker f2809k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private boolean f2810l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private long f2811m0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private Handler f2813o0;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private float f2790R = Float.MAX_VALUE;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private float f2791S = Float.MIN_VALUE;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private float f2792T = Float.MIN_VALUE;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private float f2793U = Float.MAX_VALUE;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private float f2794V = Float.MAX_VALUE;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private float f2795W = Float.MIN_VALUE;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private float f2796X = Float.MIN_VALUE;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private float f2797Y = Float.MAX_VALUE;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private float f2798Z = Float.MAX_VALUE;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private float f2799a0 = Float.MAX_VALUE;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private float f2800b0 = Float.MAX_VALUE;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private int f2801c0 = 1;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private int f2802d0 = 10;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private final Runnable f2812n0 = new Runnable() { // from class: F9.s
        @Override // java.lang.Runnable
        public final void run() {
            t.T0(this.f2784a);
        }
    };

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private z f2814p0 = new z(0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 31, null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void b(VelocityTracker velocityTracker, MotionEvent motionEvent) {
            float rawX = motionEvent.getRawX() - motionEvent.getX();
            float rawY = motionEvent.getRawY() - motionEvent.getY();
            motionEvent.offsetLocation(rawX, rawY);
            kotlin.jvm.internal.q.d(velocityTracker);
            velocityTracker.addMovement(motionEvent);
            motionEvent.offsetLocation(-rawX, -rawY);
        }

        private a() {
        }
    }

    public t(Context context) {
        this.f2789Q = Float.MIN_VALUE;
        kotlin.jvm.internal.q.d(context);
        int scaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        float f10 = scaledTouchSlop * scaledTouchSlop;
        this.f2788P = f10;
        this.f2789Q = f10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T0(t tVar) {
        tVar.i();
    }

    private final boolean p1() {
        float f10 = (this.f2807i0 - this.f2803e0) + this.f2805g0;
        float f11 = this.f2790R;
        if (f11 != Float.MAX_VALUE && f10 < f11) {
            return true;
        }
        float f12 = this.f2791S;
        if (f12 != Float.MIN_VALUE && f10 > f12) {
            return true;
        }
        float f13 = (this.f2808j0 - this.f2804f0) + this.f2806h0;
        float f14 = this.f2794V;
        if (f14 != Float.MAX_VALUE && f13 < f14) {
            return true;
        }
        float f15 = this.f2795W;
        if (f15 != Float.MIN_VALUE && f13 > f15) {
            return true;
        }
        float f16 = (f10 * f10) + (f13 * f13);
        float f17 = this.f2789Q;
        if (f17 != Float.MAX_VALUE && f16 >= f17) {
            return true;
        }
        float f18 = this.f2786N;
        float f19 = this.f2798Z;
        if (f19 != Float.MAX_VALUE && ((f19 < 0.0f && f18 <= f19) || (0.0f <= f19 && f19 <= f18))) {
            return true;
        }
        float f20 = this.f2787O;
        float f21 = this.f2799a0;
        if (f21 != Float.MAX_VALUE && ((f21 < 0.0f && f18 <= f21) || (0.0f <= f21 && f21 <= f18))) {
            return true;
        }
        float f22 = (f18 * f18) + (f20 * f20);
        float f23 = this.f2800b0;
        return f23 != Float.MAX_VALUE && f22 >= f23;
    }

    private final boolean q1() {
        float f10 = (this.f2807i0 - this.f2803e0) + this.f2805g0;
        float f11 = (this.f2808j0 - this.f2804f0) + this.f2806h0;
        if (this.f2811m0 > 0 && (f10 * f10) + (f11 * f11) > this.f2788P) {
            Handler handler = this.f2813o0;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            return true;
        }
        float f12 = this.f2792T;
        if (f12 != Float.MIN_VALUE && f10 < f12) {
            return true;
        }
        float f13 = this.f2793U;
        if (f13 != Float.MAX_VALUE && f10 > f13) {
            return true;
        }
        float f14 = this.f2796X;
        if (f14 != Float.MIN_VALUE && f11 < f14) {
            return true;
        }
        float f15 = this.f2797Y;
        return f15 != Float.MAX_VALUE && f11 > f15;
    }

    public final z U0() {
        return this.f2814p0;
    }

    public final float V0() {
        return (this.f2807i0 - this.f2803e0) + this.f2805g0;
    }

    public final float W0() {
        return (this.f2808j0 - this.f2804f0) + this.f2806h0;
    }

    public final float X0() {
        return this.f2786N;
    }

    public final float Y0() {
        return this.f2787O;
    }

    public final t Z0(long j10) {
        this.f2811m0 = j10;
        return this;
    }

    public final t a1(float f10) {
        this.f2791S = f10;
        return this;
    }

    public final t b1(float f10) {
        this.f2790R = f10;
        return this;
    }

    public final t c1(float f10) {
        this.f2795W = f10;
        return this;
    }

    public final t d1(float f10) {
        this.f2794V = f10;
        return this;
    }

    public final t e1(boolean z10) {
        this.f2810l0 = z10;
        return this;
    }

    public final t f1(float f10) {
        this.f2793U = f10;
        return this;
    }

    @Override // F9.AbstractC0771d
    protected void g0() {
        Handler handler = this.f2813o0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    public final t g1(float f10) {
        this.f2792T = f10;
        return this;
    }

    @Override // F9.AbstractC0771d
    protected void h0(MotionEvent event, MotionEvent sourceEvent) {
        kotlin.jvm.internal.q.g(event, "event");
        kotlin.jvm.internal.q.g(sourceEvent, "sourceEvent");
        if (H0(sourceEvent)) {
            if (event.getToolType(0) == 2) {
                this.f2814p0 = z.f2873f.a(event);
            }
            int iQ = Q();
            int actionMasked = sourceEvent.getActionMasked();
            if (actionMasked == 5 || actionMasked == 6) {
                this.f2805g0 += this.f2807i0 - this.f2803e0;
                this.f2806h0 += this.f2808j0 - this.f2804f0;
                k kVar = k.f2753a;
                this.f2807i0 = kVar.b(sourceEvent, this.f2810l0);
                float fC = kVar.c(sourceEvent, this.f2810l0);
                this.f2808j0 = fC;
                this.f2803e0 = this.f2807i0;
                this.f2804f0 = fC;
            } else {
                k kVar2 = k.f2753a;
                this.f2807i0 = kVar2.b(sourceEvent, this.f2810l0);
                this.f2808j0 = kVar2.c(sourceEvent, this.f2810l0);
            }
            if (iQ != 0 || sourceEvent.getPointerCount() < this.f2801c0) {
                VelocityTracker velocityTracker = this.f2809k0;
                if (velocityTracker != null) {
                    f2785q0.b(velocityTracker, sourceEvent);
                    VelocityTracker velocityTracker2 = this.f2809k0;
                    kotlin.jvm.internal.q.d(velocityTracker2);
                    velocityTracker2.computeCurrentVelocity(1000);
                    VelocityTracker velocityTracker3 = this.f2809k0;
                    kotlin.jvm.internal.q.d(velocityTracker3);
                    this.f2786N = velocityTracker3.getXVelocity();
                    VelocityTracker velocityTracker4 = this.f2809k0;
                    kotlin.jvm.internal.q.d(velocityTracker4);
                    this.f2787O = velocityTracker4.getYVelocity();
                }
            } else {
                p0();
                this.f2805g0 = 0.0f;
                this.f2806h0 = 0.0f;
                this.f2786N = 0.0f;
                this.f2787O = 0.0f;
                VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
                this.f2809k0 = velocityTrackerObtain;
                f2785q0.b(velocityTrackerObtain, sourceEvent);
                n();
                if (this.f2811m0 > 0) {
                    if (this.f2813o0 == null) {
                        this.f2813o0 = new Handler(Looper.getMainLooper());
                    }
                    Handler handler = this.f2813o0;
                    kotlin.jvm.internal.q.d(handler);
                    handler.postDelayed(this.f2812n0, this.f2811m0);
                }
            }
            if (actionMasked == 1 || actionMasked == 12) {
                if (iQ == 4) {
                    z();
                    return;
                } else {
                    B();
                    return;
                }
            }
            if (actionMasked == 5 && sourceEvent.getPointerCount() > this.f2802d0) {
                if (iQ == 4) {
                    o();
                    return;
                } else {
                    B();
                    return;
                }
            }
            if (actionMasked == 6 && iQ == 4 && sourceEvent.getPointerCount() < this.f2801c0) {
                B();
                return;
            }
            if (iQ == 2) {
                if (q1()) {
                    B();
                } else if (p1()) {
                    i();
                }
            }
        }
    }

    public final t h1(float f10) {
        this.f2797Y = f10;
        return this;
    }

    public final t i1(float f10) {
        this.f2796X = f10;
        return this;
    }

    @Override // F9.AbstractC0771d
    public void j(boolean z10) {
        if (Q() != 4) {
            p0();
        }
        super.j(z10);
    }

    public final t j1(int i10) {
        this.f2802d0 = i10;
        return this;
    }

    @Override // F9.AbstractC0771d
    protected void k0() {
        Handler handler = this.f2813o0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        VelocityTracker velocityTracker = this.f2809k0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f2809k0 = null;
        }
        this.f2814p0 = new z(0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 31, null);
    }

    public final t k1(float f10) {
        this.f2789Q = f10 * f10;
        return this;
    }

    public final t l1(int i10) {
        this.f2801c0 = i10;
        return this;
    }

    public final t m1(float f10) {
        this.f2800b0 = f10 * f10;
        return this;
    }

    public final t n1(float f10) {
        this.f2798Z = f10;
        return this;
    }

    @Override // F9.AbstractC0771d
    public void o0() {
        super.o0();
        this.f2790R = Float.MAX_VALUE;
        this.f2791S = Float.MIN_VALUE;
        this.f2792T = Float.MIN_VALUE;
        this.f2793U = Float.MAX_VALUE;
        this.f2794V = Float.MAX_VALUE;
        this.f2795W = Float.MIN_VALUE;
        this.f2796X = Float.MIN_VALUE;
        this.f2797Y = Float.MAX_VALUE;
        this.f2798Z = Float.MAX_VALUE;
        this.f2799a0 = Float.MAX_VALUE;
        this.f2800b0 = Float.MAX_VALUE;
        this.f2789Q = this.f2788P;
        this.f2801c0 = 1;
        this.f2802d0 = 10;
        this.f2811m0 = 0L;
        this.f2810l0 = false;
    }

    public final t o1(float f10) {
        this.f2799a0 = f10;
        return this;
    }

    @Override // F9.AbstractC0771d
    public void p0() {
        this.f2803e0 = this.f2807i0;
        this.f2804f0 = this.f2808j0;
    }
}
