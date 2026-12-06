package F9;

import android.content.Context;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes2.dex */
public final class u extends AbstractC0771d {

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private double f2815N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private double f2816O;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private y f2819R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private float f2820S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private float f2821T;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private float f2817P = Float.NaN;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private float f2818Q = Float.NaN;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private final y.b f2822U = new a();

    public static final class a implements y.b {
        a() {
            u.this.E0(false);
        }

        @Override // F9.y.b
        public boolean a(y detector) {
            kotlin.jvm.internal.q.g(detector, "detector");
            double dZ0 = u.this.Z0();
            u uVar = u.this;
            uVar.f2815N = uVar.Z0() * ((double) detector.g());
            double dI = detector.i();
            if (dI > 0.0d) {
                u uVar2 = u.this;
                uVar2.f2816O = (uVar2.Z0() - dZ0) / dI;
            }
            if (Math.abs(u.this.f2820S - detector.d()) < u.this.f2821T || u.this.Q() != 2) {
                return true;
            }
            u.this.i();
            return true;
        }

        @Override // F9.y.b
        public void b(y detector) {
            kotlin.jvm.internal.q.g(detector, "detector");
        }

        @Override // F9.y.b
        public boolean c(y detector) {
            kotlin.jvm.internal.q.g(detector, "detector");
            u.this.f2820S = detector.d();
            return true;
        }
    }

    public final float X0() {
        return this.f2817P;
    }

    public final float Y0() {
        return this.f2818Q;
    }

    public final double Z0() {
        return this.f2815N;
    }

    public final double a1() {
        return this.f2816O;
    }

    @Override // F9.AbstractC0771d
    protected void h0(MotionEvent event, MotionEvent sourceEvent) {
        kotlin.jvm.internal.q.g(event, "event");
        kotlin.jvm.internal.q.g(sourceEvent, "sourceEvent");
        if (Q() == 0) {
            View viewU = U();
            kotlin.jvm.internal.q.d(viewU);
            Context context = viewU.getContext();
            p0();
            this.f2819R = new y(context, this.f2822U);
            this.f2821T = ViewConfiguration.get(context).getScaledTouchSlop();
            this.f2817P = event.getX();
            this.f2818Q = event.getY();
            n();
        }
        y yVar = this.f2819R;
        if (yVar != null) {
            yVar.k(sourceEvent);
        }
        y yVar2 = this.f2819R;
        if (yVar2 != null) {
            PointF pointFO0 = O0(new PointF(yVar2.e(), yVar2.f()));
            this.f2817P = pointFO0.x;
            this.f2818Q = pointFO0.y;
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
        this.f2819R = null;
        this.f2817P = Float.NaN;
        this.f2818Q = Float.NaN;
        p0();
    }

    @Override // F9.AbstractC0771d
    public void p0() {
        this.f2816O = 0.0d;
        this.f2815N = 1.0d;
    }
}
