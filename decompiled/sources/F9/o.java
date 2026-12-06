package F9;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p306wb.AbstractC2399p;
import p306wb.I;

/* JADX INFO: loaded from: classes2.dex */
public final class o extends AbstractC0771d {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public static final a f2761X = new a(null);

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private long f2762N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private final float f2763O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private float f2764P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private int f2765Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private float f2766R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private float f2767S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private long f2768T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private long f2769U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private Handler f2770V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private int f2771W;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public o(Context context) {
        kotlin.jvm.internal.q.g(context, "context");
        this.f2762N = 500L;
        E0(true);
        float f10 = context.getResources().getDisplayMetrics().density * 10.0f;
        float f11 = f10 * f10;
        this.f2763O = f11;
        this.f2764P = f11;
        this.f2765Q = 1;
    }

    private final p293vb.q T0(MotionEvent motionEvent, boolean z10) {
        if (z10) {
            int pointerCount = motionEvent.getPointerCount();
            float x10 = 0.0f;
            float y10 = 0.0f;
            for (int i10 = 0; i10 < pointerCount; i10++) {
                if (i10 != motionEvent.getActionIndex()) {
                    x10 += motionEvent.getX(i10);
                    y10 += motionEvent.getY(i10);
                }
            }
            return new p293vb.q(Float.valueOf(x10 / (motionEvent.getPointerCount() - 1)), Float.valueOf(y10 / (motionEvent.getPointerCount() - 1)));
        }
        Ob.g gVarQ = Ob.k.q(0, motionEvent.getPointerCount());
        ArrayList arrayList = new ArrayList(AbstractC2399p.u(gVarQ, 10));
        Iterator it = gVarQ.iterator();
        while (it.hasNext()) {
            arrayList.add(Float.valueOf(motionEvent.getX(((I) it).b())));
        }
        float fU = (float) AbstractC2399p.U(arrayList);
        Ob.g gVarQ2 = Ob.k.q(0, motionEvent.getPointerCount());
        ArrayList arrayList2 = new ArrayList(AbstractC2399p.u(gVarQ2, 10));
        Iterator it2 = gVarQ2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Float.valueOf(motionEvent.getY(((I) it2).b())));
        }
        return new p293vb.q(Float.valueOf(fU), Float.valueOf((float) AbstractC2399p.U(arrayList2)));
    }

    static /* synthetic */ p293vb.q U0(o oVar, MotionEvent motionEvent, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return oVar.T0(motionEvent, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W0(o oVar) {
        oVar.i();
    }

    public final int V0() {
        return (int) (this.f2769U - this.f2768T);
    }

    public final o X0(float f10) {
        this.f2764P = f10 * f10;
        return this;
    }

    public final void Y0(long j10) {
        this.f2762N = j10;
    }

    public final o Z0(int i10) {
        this.f2765Q = i10;
        return this;
    }

    @Override // F9.AbstractC0771d
    protected void h0(MotionEvent event, MotionEvent sourceEvent) {
        kotlin.jvm.internal.q.g(event, "event");
        kotlin.jvm.internal.q.g(sourceEvent, "sourceEvent");
        if (H0(sourceEvent)) {
            if (Q() == 0) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                this.f2769U = jUptimeMillis;
                this.f2768T = jUptimeMillis;
                n();
                p293vb.q qVarU0 = U0(this, sourceEvent, false, 2, null);
                float fFloatValue = ((Number) qVarU0.a()).floatValue();
                float fFloatValue2 = ((Number) qVarU0.b()).floatValue();
                this.f2766R = fFloatValue;
                this.f2767S = fFloatValue2;
                this.f2771W++;
            }
            if (sourceEvent.getActionMasked() == 5) {
                this.f2771W++;
                p293vb.q qVarU1 = U0(this, sourceEvent, false, 2, null);
                float fFloatValue3 = ((Number) qVarU1.a()).floatValue();
                float fFloatValue4 = ((Number) qVarU1.b()).floatValue();
                this.f2766R = fFloatValue3;
                this.f2767S = fFloatValue4;
                if (this.f2771W > this.f2765Q) {
                    B();
                    this.f2771W = 0;
                }
            }
            if (Q() == 2 && this.f2771W == this.f2765Q && (sourceEvent.getActionMasked() == 0 || sourceEvent.getActionMasked() == 5)) {
                Handler handler = new Handler(Looper.getMainLooper());
                this.f2770V = handler;
                long j10 = this.f2762N;
                if (j10 > 0) {
                    kotlin.jvm.internal.q.d(handler);
                    handler.postDelayed(new Runnable() { // from class: F9.n
                        @Override // java.lang.Runnable
                        public final void run() {
                            o.W0(this.f2760a);
                        }
                    }, this.f2762N);
                } else if (j10 == 0) {
                    i();
                }
            }
            if (sourceEvent.getActionMasked() == 1 || sourceEvent.getActionMasked() == 12) {
                this.f2771W--;
                Handler handler2 = this.f2770V;
                if (handler2 != null) {
                    handler2.removeCallbacksAndMessages(null);
                    this.f2770V = null;
                }
                if (Q() == 4) {
                    z();
                    return;
                } else {
                    B();
                    return;
                }
            }
            if (sourceEvent.getActionMasked() != 6) {
                p293vb.q qVarU2 = U0(this, sourceEvent, false, 2, null);
                float fFloatValue5 = ((Number) qVarU2.a()).floatValue();
                float fFloatValue6 = ((Number) qVarU2.b()).floatValue();
                float f10 = fFloatValue5 - this.f2766R;
                float f11 = fFloatValue6 - this.f2767S;
                if ((f10 * f10) + (f11 * f11) > this.f2764P) {
                    if (Q() == 4) {
                        o();
                        return;
                    } else {
                        B();
                        return;
                    }
                }
                return;
            }
            int i10 = this.f2771W - 1;
            this.f2771W = i10;
            if (i10 < this.f2765Q && Q() != 4) {
                B();
                this.f2771W = 0;
                return;
            }
            p293vb.q qVarT0 = T0(sourceEvent, true);
            float fFloatValue7 = ((Number) qVarT0.a()).floatValue();
            float fFloatValue8 = ((Number) qVarT0.b()).floatValue();
            this.f2766R = fFloatValue7;
            this.f2767S = fFloatValue8;
        }
    }

    @Override // F9.AbstractC0771d
    protected void k0() {
        super.k0();
        this.f2771W = 0;
    }

    @Override // F9.AbstractC0771d
    protected void l0(int i10, int i11) {
        Handler handler = this.f2770V;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f2770V = null;
        }
    }

    @Override // F9.AbstractC0771d
    public void o0() {
        super.o0();
        this.f2762N = 500L;
        this.f2764P = this.f2763O;
    }

    @Override // F9.AbstractC0771d
    public void t(MotionEvent event) {
        kotlin.jvm.internal.q.g(event, "event");
        this.f2769U = SystemClock.uptimeMillis();
        super.t(event);
    }

    @Override // F9.AbstractC0771d
    public void u(int i10, int i11) {
        this.f2769U = SystemClock.uptimeMillis();
        super.u(i10, i11);
    }
}
