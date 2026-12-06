package F9;

import android.view.VelocityTracker;
import com.facebook.react.uimanager.Spacing;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class C {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f2661f = new a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final C f2662g = new C(-1.0d, 0.0d);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final C f2663h = new C(1.0d, 0.0d);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final C f2664i = new C(0.0d, -1.0d);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final C f2665j = new C(0.0d, 1.0d);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final C f2666k = new C(1.0d, -1.0d);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final C f2667l = new C(1.0d, 1.0d);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final C f2668m = new C(-1.0d, -1.0d);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final C f2669n = new C(-1.0d, 1.0d);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final C f2670o = new C(0.0d, 0.0d);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final double f2671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f2672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final double f2673c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final double f2674d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final double f2675e;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final C a(int i10) {
            switch (i10) {
                case 1:
                    return C.f2663h;
                case 2:
                    return C.f2662g;
                case 3:
                case 7:
                default:
                    return C.f2670o;
                case 4:
                    return C.f2664i;
                case 5:
                    return C.f2666k;
                case 6:
                    return C.f2668m;
                case 8:
                    return C.f2665j;
                case Spacing.BLOCK /* 9 */:
                    return C.f2667l;
                case Spacing.BLOCK_END /* 10 */:
                    return C.f2669n;
            }
        }

        public final C b(VelocityTracker tracker) {
            kotlin.jvm.internal.q.g(tracker, "tracker");
            tracker.computeCurrentVelocity(1000);
            return new C(tracker.getXVelocity(), tracker.getYVelocity());
        }

        private a() {
        }
    }

    public C(double d10, double d11) {
        this.f2671a = d10;
        this.f2672b = d11;
        double dHypot = Math.hypot(d10, d11);
        this.f2675e = dHypot;
        boolean z10 = dHypot > 0.1d;
        this.f2673c = z10 ? d10 / dHypot : 0.0d;
        this.f2674d = z10 ? d11 / dHypot : 0.0d;
    }

    private final double j(C c10) {
        return (this.f2673c * c10.f2673c) + (this.f2674d * c10.f2674d);
    }

    public final double k() {
        return this.f2675e;
    }

    public final boolean l(C vector, double d10) {
        kotlin.jvm.internal.q.g(vector, "vector");
        return j(vector) > d10;
    }
}
