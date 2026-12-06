package F9;

import android.graphics.PointF;
import android.view.MotionEvent;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class x extends AbstractC0771d {

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final a f2840T = new a(null);

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private w f2841N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private double f2842O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private double f2843P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private float f2844Q = Float.NaN;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private float f2845R = Float.NaN;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private final w.a f2846S;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public static final class b implements w.a {
        b() {
        }

        @Override // F9.w.a
        public void a(w detector) {
            kotlin.jvm.internal.q.g(detector, "detector");
            x.this.z();
        }

        @Override // F9.w.a
        public boolean b(w detector) {
            kotlin.jvm.internal.q.g(detector, "detector");
            double dW0 = x.this.W0();
            x xVar = x.this;
            xVar.f2842O = xVar.W0() + detector.d();
            long jE = detector.e();
            if (jE > 0) {
                x xVar2 = x.this;
                xVar2.f2843P = (xVar2.W0() - dW0) / jE;
            }
            if (Math.abs(x.this.W0()) < 0.08726646259971647d || x.this.Q() != 2) {
                return true;
            }
            x.this.i();
            return true;
        }

        @Override // F9.w.a
        public boolean c(w detector) {
            kotlin.jvm.internal.q.g(detector, "detector");
            return true;
        }
    }

    public x() {
        E0(false);
        this.f2846S = new b();
    }

    public final float U0() {
        return this.f2844Q;
    }

    public final float V0() {
        return this.f2845R;
    }

    public final double W0() {
        return this.f2842O;
    }

    public final double X0() {
        return this.f2843P;
    }

    @Override // F9.AbstractC0771d
    protected void h0(MotionEvent event, MotionEvent sourceEvent) {
        kotlin.jvm.internal.q.g(event, "event");
        kotlin.jvm.internal.q.g(sourceEvent, "sourceEvent");
        if (Q() == 0) {
            p0();
            this.f2841N = new w(this.f2846S);
            this.f2844Q = event.getX();
            this.f2845R = event.getY();
            n();
        }
        w wVar = this.f2841N;
        if (wVar != null) {
            wVar.f(sourceEvent);
        }
        w wVar2 = this.f2841N;
        if (wVar2 != null) {
            PointF pointFO0 = O0(new PointF(wVar2.b(), wVar2.c()));
            this.f2844Q = pointFO0.x;
            this.f2845R = pointFO0.y;
        }
        if (sourceEvent.getActionMasked() == 1) {
            if (Q() == 4) {
                z();
            } else {
                B();
            }
        }
    }

    @Override // F9.AbstractC0771d
    public void j(boolean z10) {
        if (Q() != 4) {
            p0();
        }
        super.j(z10);
    }

    @Override // F9.AbstractC0771d
    protected void k0() {
        this.f2841N = null;
        this.f2844Q = Float.NaN;
        this.f2845R = Float.NaN;
        p0();
    }

    @Override // F9.AbstractC0771d
    public void p0() {
        this.f2843P = 0.0d;
        this.f2842O = 0.0d;
    }
}
