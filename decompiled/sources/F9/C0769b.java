package F9;

import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import com.revenuecat.purchases.common.networking.HTTPTimeoutManager;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: F9.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0769b extends AbstractC0771d {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final a f2677V = new a(null);

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private static final double f2678W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private static final double f2679X;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private Handler f2684R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private int f2685S;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private VelocityTracker f2687U;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private int f2680N = 1;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private int f2681O = 1;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private final long f2682P = 800;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private final long f2683Q = HTTPTimeoutManager.REDUCED_TIMEOUT_MS;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private final Runnable f2686T = new Runnable() { // from class: F9.a
        @Override // java.lang.Runnable
        public final void run() {
            C0769b.V0(this.f2676a);
        }
    };

    /* JADX INFO: renamed from: F9.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        k kVar = k.f2753a;
        f2678W = kVar.a(30.0d);
        f2679X = kVar.a(60.0d);
    }

    private final void T0(VelocityTracker velocityTracker, MotionEvent motionEvent) {
        float rawX = motionEvent.getRawX() - motionEvent.getX();
        float rawY = motionEvent.getRawY() - motionEvent.getY();
        motionEvent.offsetLocation(rawX, rawY);
        kotlin.jvm.internal.q.d(velocityTracker);
        velocityTracker.addMovement(motionEvent);
        motionEvent.offsetLocation(-rawX, -rawY);
    }

    private final void U0(MotionEvent motionEvent) {
        if (Z0(motionEvent)) {
            return;
        }
        B();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V0(C0769b c0769b) {
        c0769b.B();
    }

    private final void Y0(MotionEvent motionEvent) {
        this.f2687U = VelocityTracker.obtain();
        n();
        this.f2685S = 1;
        Handler handler = this.f2684R;
        if (handler == null) {
            this.f2684R = new Handler(Looper.getMainLooper());
        } else {
            kotlin.jvm.internal.q.d(handler);
            handler.removeCallbacksAndMessages(null);
        }
        Handler handler2 = this.f2684R;
        kotlin.jvm.internal.q.d(handler2);
        handler2.postDelayed(this.f2686T, this.f2682P);
    }

    private final boolean Z0(MotionEvent motionEvent) {
        boolean z10;
        boolean z11;
        T0(this.f2687U, motionEvent);
        C.a aVar = C.f2661f;
        VelocityTracker velocityTracker = this.f2687U;
        kotlin.jvm.internal.q.d(velocityTracker);
        C cB = aVar.b(velocityTracker);
        Integer[] numArr = {2, 1, 4, 8};
        ArrayList arrayList = new ArrayList(4);
        for (int i10 = 0; i10 < 4; i10++) {
            arrayList.add(Boolean.valueOf(a1(this, cB, numArr[i10].intValue(), f2678W)));
        }
        Integer[] numArr2 = {5, 9, 6, 10};
        ArrayList arrayList2 = new ArrayList(4);
        for (int i11 = 0; i11 < 4; i11++) {
            arrayList2.add(Boolean.valueOf(a1(this, cB, numArr2[i11].intValue(), f2679X)));
        }
        if (arrayList.isEmpty()) {
            z10 = false;
            break;
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                z10 = false;
                break;
            }
            if (((Boolean) it.next()).booleanValue()) {
                z10 = true;
                break;
            }
        }
        if (arrayList2.isEmpty()) {
            z11 = false;
            break;
        }
        Iterator it2 = arrayList2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                z11 = false;
                break;
            }
            if (((Boolean) it2.next()).booleanValue()) {
                z11 = true;
                break;
            }
        }
        boolean z12 = z10 | z11;
        boolean z13 = cB.k() > ((double) this.f2683Q);
        if (this.f2685S != this.f2680N || !z12 || !z13) {
            return false;
        }
        Handler handler = this.f2684R;
        kotlin.jvm.internal.q.d(handler);
        handler.removeCallbacksAndMessages(null);
        i();
        return true;
    }

    private static final boolean a1(C0769b c0769b, C c10, int i10, double d10) {
        return (c0769b.f2681O & i10) == i10 && c10.l(C.f2661f.a(i10), d10);
    }

    public final void W0(int i10) {
        this.f2681O = i10;
    }

    public final void X0(int i10) {
        this.f2680N = i10;
    }

    @Override // F9.AbstractC0771d
    protected void g0() {
        Handler handler = this.f2684R;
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
            if (iQ == 0) {
                Y0(sourceEvent);
            }
            if (iQ == 2) {
                Z0(sourceEvent);
                if (sourceEvent.getPointerCount() > this.f2685S) {
                    this.f2685S = sourceEvent.getPointerCount();
                }
                if (sourceEvent.getActionMasked() == 1) {
                    U0(sourceEvent);
                }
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
        VelocityTracker velocityTracker = this.f2687U;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.f2687U = null;
        Handler handler = this.f2684R;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    @Override // F9.AbstractC0771d
    public void o0() {
        super.o0();
        this.f2680N = 1;
        this.f2681O = 1;
    }
}
