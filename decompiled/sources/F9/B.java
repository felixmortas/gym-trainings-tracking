package F9;

import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class B extends AbstractC0771d {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final a f2643e0 = new a(null);

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private float f2652V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private float f2653W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private float f2654X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private float f2655Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private float f2656Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private float f2657a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private Handler f2658b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private int f2659c0;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private float f2644N = Float.MIN_VALUE;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private float f2645O = Float.MIN_VALUE;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private float f2646P = Float.MIN_VALUE;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private long f2647Q = 500;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private long f2648R = 200;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private int f2649S = 1;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private int f2650T = 1;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private int f2651U = 1;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private final Runnable f2660d0 = new Runnable() { // from class: F9.A
        @Override // java.lang.Runnable
        public final void run() {
            B.U0(this.f2642a);
        }
    };

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public B() {
        E0(true);
    }

    private final void T0() {
        Handler handler = this.f2658b0;
        if (handler == null) {
            this.f2658b0 = new Handler(Looper.getMainLooper());
        } else {
            kotlin.jvm.internal.q.d(handler);
            handler.removeCallbacksAndMessages(null);
        }
        int i10 = this.f2659c0 + 1;
        this.f2659c0 = i10;
        if (i10 == this.f2649S && this.f2651U >= this.f2650T) {
            i();
            return;
        }
        Handler handler2 = this.f2658b0;
        kotlin.jvm.internal.q.d(handler2);
        handler2.postDelayed(this.f2660d0, this.f2648R);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U0(B b10) {
        b10.B();
    }

    private final boolean c1() {
        float f10 = (this.f2656Z - this.f2652V) + this.f2654X;
        if (this.f2644N != Float.MIN_VALUE && Math.abs(f10) > this.f2644N) {
            return true;
        }
        float f11 = (this.f2657a0 - this.f2653W) + this.f2655Y;
        if (this.f2645O != Float.MIN_VALUE && Math.abs(f11) > this.f2645O) {
            return true;
        }
        float f12 = (f11 * f11) + (f10 * f10);
        float f13 = this.f2646P;
        return f13 != Float.MIN_VALUE && f12 > f13;
    }

    private final void d1() {
        Handler handler = this.f2658b0;
        if (handler == null) {
            this.f2658b0 = new Handler(Looper.getMainLooper());
        } else {
            kotlin.jvm.internal.q.d(handler);
            handler.removeCallbacksAndMessages(null);
        }
        Handler handler2 = this.f2658b0;
        kotlin.jvm.internal.q.d(handler2);
        handler2.postDelayed(this.f2660d0, this.f2647Q);
    }

    public final B V0(long j10) {
        this.f2648R = j10;
        return this;
    }

    public final B W0(float f10) {
        this.f2646P = f10 * f10;
        return this;
    }

    public final B X0(long j10) {
        this.f2647Q = j10;
        return this;
    }

    public final B Y0(float f10) {
        this.f2644N = f10;
        return this;
    }

    public final B Z0(float f10) {
        this.f2645O = f10;
        return this;
    }

    public final B a1(int i10) {
        this.f2650T = i10;
        return this;
    }

    public final B b1(int i10) {
        this.f2649S = i10;
        return this;
    }

    @Override // F9.AbstractC0771d
    protected void g0() {
        Handler handler = this.f2658b0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    @Override // F9.AbstractC0771d
    protected void h0(MotionEvent event, MotionEvent sourceEvent) {
        kotlin.jvm.internal.q.g(event, "event");
        kotlin.jvm.internal.q.g(sourceEvent, "sourceEvent");
        if (H0(sourceEvent)) {
            int iQ = Q();
            int actionMasked = sourceEvent.getActionMasked();
            if (iQ == 0) {
                this.f2654X = 0.0f;
                this.f2655Y = 0.0f;
                k kVar = k.f2753a;
                this.f2652V = kVar.b(sourceEvent, true);
                this.f2653W = kVar.c(sourceEvent, true);
            }
            if (actionMasked == 5 || actionMasked == 6) {
                this.f2654X += this.f2656Z - this.f2652V;
                this.f2655Y += this.f2657a0 - this.f2653W;
                k kVar2 = k.f2753a;
                this.f2656Z = kVar2.b(sourceEvent, true);
                float fC = kVar2.c(sourceEvent, true);
                this.f2657a0 = fC;
                this.f2652V = this.f2656Z;
                this.f2653W = fC;
            } else {
                k kVar3 = k.f2753a;
                this.f2656Z = kVar3.b(sourceEvent, true);
                this.f2657a0 = kVar3.c(sourceEvent, true);
            }
            if (this.f2651U < sourceEvent.getPointerCount()) {
                this.f2651U = sourceEvent.getPointerCount();
            }
            if (c1()) {
                B();
                return;
            }
            if (iQ == 0) {
                if (actionMasked == 0 || actionMasked == 11) {
                    n();
                }
                d1();
                return;
            }
            if (iQ == 2) {
                if (actionMasked != 0) {
                    if (actionMasked != 1) {
                        if (actionMasked != 11) {
                            if (actionMasked != 12) {
                                return;
                            }
                        }
                    }
                    T0();
                    return;
                }
                d1();
            }
        }
    }

    @Override // F9.AbstractC0771d
    public void j(boolean z10) {
        super.j(z10);
        z();
    }

    @Override // F9.AbstractC0771d
    protected void k0() {
        this.f2659c0 = 0;
        this.f2651U = 0;
        Handler handler = this.f2658b0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    @Override // F9.AbstractC0771d
    public void o0() {
        super.o0();
        this.f2644N = Float.MIN_VALUE;
        this.f2645O = Float.MIN_VALUE;
        this.f2646P = Float.MIN_VALUE;
        this.f2647Q = 500L;
        this.f2648R = 200L;
        this.f2649S = 1;
        this.f2650T = 1;
    }
}
