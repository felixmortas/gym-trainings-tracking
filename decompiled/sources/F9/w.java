package F9;

import android.view.MotionEvent;

/* JADX INFO: loaded from: classes2.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f2830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f2831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f2832c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private double f2833d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private double f2834e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f2835f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f2836g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f2837h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int[] f2838i = new int[2];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f2839j;

    public interface a {
        void a(w wVar);

        boolean b(w wVar);

        boolean c(w wVar);
    }

    public w(a aVar) {
        this.f2830a = aVar;
    }

    private final void a() {
        if (this.f2837h) {
            this.f2839j = false;
            this.f2837h = false;
            a aVar = this.f2830a;
            if (aVar != null) {
                aVar.a(this);
            }
        }
    }

    private final void g() {
        if (this.f2839j) {
            return;
        }
        this.f2839j = true;
    }

    private final void h(double d10) {
        if (this.f2839j) {
            this.f2833d = d10;
            this.f2839j = false;
        }
    }

    private final void i(MotionEvent motionEvent) {
        this.f2832c = this.f2831b;
        this.f2831b = motionEvent.getEventTime();
        int iFindPointerIndex = motionEvent.findPointerIndex(this.f2838i[0]);
        int iFindPointerIndex2 = motionEvent.findPointerIndex(this.f2838i[1]);
        if (iFindPointerIndex == -1 || iFindPointerIndex2 == -1) {
            return;
        }
        float x10 = motionEvent.getX(iFindPointerIndex);
        float y10 = motionEvent.getY(iFindPointerIndex);
        float x11 = motionEvent.getX(iFindPointerIndex2);
        float y11 = motionEvent.getY(iFindPointerIndex2);
        this.f2835f = (x10 + x11) * 0.5f;
        this.f2836g = (y10 + y11) * 0.5f;
        double d10 = -Math.atan2(y11 - y10, x11 - x10);
        h(d10);
        double d11 = Double.isNaN(this.f2833d) ? 0.0d : this.f2833d - d10;
        this.f2834e = d11;
        this.f2833d = d10;
        if (d11 > 3.141592653589793d) {
            this.f2834e = d11 - 3.141592653589793d;
        } else if (d11 < -3.141592653589793d) {
            this.f2834e = d11 + 3.141592653589793d;
        }
        double d12 = this.f2834e;
        if (d12 > 1.5707963267948966d) {
            this.f2834e = d12 - 3.141592653589793d;
        } else if (d12 < -1.5707963267948966d) {
            this.f2834e = d12 + 3.141592653589793d;
        }
    }

    public final float b() {
        return this.f2835f;
    }

    public final float c() {
        return this.f2836g;
    }

    public final double d() {
        return this.f2834e;
    }

    public final long e() {
        return this.f2831b - this.f2832c;
    }

    public final boolean f(MotionEvent event) {
        a aVar;
        kotlin.jvm.internal.q.g(event, "event");
        int actionMasked = event.getActionMasked();
        if (actionMasked == 0) {
            this.f2837h = false;
            this.f2838i[0] = event.getPointerId(event.getActionIndex());
            this.f2838i[1] = -1;
        } else if (actionMasked == 1) {
            a();
        } else if (actionMasked != 2) {
            if (actionMasked == 5) {
                if (!this.f2837h || this.f2839j) {
                    this.f2838i[1] = event.getPointerId(event.getActionIndex());
                    i(event);
                }
                if (!this.f2837h) {
                    this.f2837h = true;
                    this.f2832c = event.getEventTime();
                    this.f2833d = Double.NaN;
                    a aVar2 = this.f2830a;
                    if (aVar2 != null) {
                        aVar2.c(this);
                    }
                }
            } else if (actionMasked == 6 && this.f2837h) {
                int pointerId = event.getPointerId(event.getActionIndex());
                int[] iArr = this.f2838i;
                if (pointerId == iArr[0]) {
                    iArr[0] = iArr[1];
                    iArr[1] = -1;
                    g();
                } else if (pointerId == iArr[1]) {
                    iArr[1] = -1;
                    g();
                }
            }
        } else if (this.f2837h) {
            i(event);
            if (!this.f2839j && (aVar = this.f2830a) != null) {
                aVar.b(this);
            }
        }
        return true;
    }
}
