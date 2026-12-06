package F9;

import android.content.Context;
import android.os.Handler;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes2.dex */
public class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f2848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f2849b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f2850c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f2851d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f2852e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f2853f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f2854g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f2855h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f2856i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f2857j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f2858k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f2859l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f2860m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f2861n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f2862o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f2863p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f2864q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f2865r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Handler f2866s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f2867t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f2868u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f2869v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private GestureDetector f2870w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f2871x;

    class a extends GestureDetector.SimpleOnGestureListener {
        a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            y.this.f2867t = motionEvent.getX();
            y.this.f2868u = motionEvent.getY();
            y.this.f2869v = 1;
            return true;
        }
    }

    public interface b {
        boolean a(y yVar);

        void b(y yVar);

        boolean c(y yVar);
    }

    public y(Context context, b bVar) {
        this(context, bVar, null);
    }

    private boolean j() {
        return this.f2869v != 0;
    }

    public float d() {
        return this.f2854g;
    }

    public float e() {
        return this.f2850c;
    }

    public float f() {
        return this.f2851d;
    }

    public float g() {
        if (!j()) {
            float f10 = this.f2855h;
            if (f10 > 0.0f) {
                return this.f2854g / f10;
            }
            return 1.0f;
        }
        boolean z10 = this.f2871x;
        boolean z11 = (z10 && this.f2854g < this.f2855h) || (!z10 && this.f2854g > this.f2855h);
        float fAbs = Math.abs(1.0f - (this.f2854g / this.f2855h)) * 0.5f;
        if (this.f2855h <= this.f2864q) {
            return 1.0f;
        }
        return z11 ? fAbs + 1.0f : 1.0f - fAbs;
    }

    public long h() {
        return this.f2861n - this.f2862o;
    }

    public double i() {
        return h() / 1000.0d;
    }

    public boolean k(MotionEvent motionEvent) {
        float f10;
        float f11;
        this.f2861n = motionEvent.getEventTime();
        int actionMasked = motionEvent.getActionMasked();
        if (this.f2852e) {
            this.f2870w.onTouchEvent(motionEvent);
        }
        int pointerCount = motionEvent.getPointerCount();
        boolean z10 = (motionEvent.getButtonState() & 32) != 0;
        boolean z11 = this.f2869v == 2 && !z10;
        boolean z12 = actionMasked == 1 || actionMasked == 3 || z11;
        float fAbs = 0.0f;
        if (actionMasked == 0 || z12) {
            if (this.f2863p) {
                this.f2849b.b(this);
                this.f2863p = false;
                this.f2856i = 0.0f;
                this.f2869v = 0;
            } else if (j() && z12) {
                this.f2863p = false;
                this.f2856i = 0.0f;
                this.f2869v = 0;
            }
            if (z12) {
                return true;
            }
        }
        if (!this.f2863p && this.f2853f && !j() && !z12 && z10) {
            this.f2867t = motionEvent.getX();
            this.f2868u = motionEvent.getY();
            this.f2869v = 2;
            this.f2856i = 0.0f;
        }
        boolean z13 = actionMasked == 0 || actionMasked == 6 || actionMasked == 5 || z11;
        boolean z14 = actionMasked == 6;
        int actionIndex = z14 ? motionEvent.getActionIndex() : -1;
        int i10 = z14 ? pointerCount - 1 : pointerCount;
        if (j()) {
            f11 = this.f2867t;
            f10 = this.f2868u;
            if (motionEvent.getY() < f10) {
                this.f2871x = true;
            } else {
                this.f2871x = false;
            }
        } else {
            float x10 = 0.0f;
            float y10 = 0.0f;
            for (int i11 = 0; i11 < pointerCount; i11++) {
                if (actionIndex != i11) {
                    x10 += motionEvent.getX(i11);
                    y10 += motionEvent.getY(i11);
                }
            }
            float f12 = i10;
            float f13 = x10 / f12;
            f10 = y10 / f12;
            f11 = f13;
        }
        float fAbs2 = 0.0f;
        for (int i12 = 0; i12 < pointerCount; i12++) {
            if (actionIndex != i12) {
                fAbs += Math.abs(motionEvent.getX(i12) - f11);
                fAbs2 += Math.abs(motionEvent.getY(i12) - f10);
            }
        }
        float f14 = i10;
        float f15 = (fAbs / f14) * 2.0f;
        float f16 = (fAbs2 / f14) * 2.0f;
        float fHypot = j() ? f16 : (float) Math.hypot(f15, f16);
        boolean z15 = this.f2863p;
        this.f2850c = f11;
        this.f2851d = f10;
        if (!j() && this.f2863p && (fHypot < this.f2865r || z13)) {
            this.f2849b.b(this);
            this.f2863p = false;
            this.f2856i = fHypot;
        }
        if (z13) {
            this.f2857j = f15;
            this.f2859l = f15;
            this.f2858k = f16;
            this.f2860m = f16;
            this.f2854g = fHypot;
            this.f2855h = fHypot;
            this.f2856i = fHypot;
        }
        int i13 = j() ? this.f2864q : this.f2865r;
        if (!this.f2863p && fHypot >= i13 && (z15 || Math.abs(fHypot - this.f2856i) > this.f2864q)) {
            this.f2857j = f15;
            this.f2859l = f15;
            this.f2858k = f16;
            this.f2860m = f16;
            this.f2854g = fHypot;
            this.f2855h = fHypot;
            this.f2862o = this.f2861n;
            this.f2863p = this.f2849b.c(this);
        }
        if (actionMasked == 2) {
            this.f2857j = f15;
            this.f2858k = f16;
            this.f2854g = fHypot;
            if (this.f2863p ? this.f2849b.a(this) : true) {
                this.f2859l = this.f2857j;
                this.f2860m = this.f2858k;
                this.f2855h = this.f2854g;
                this.f2862o = this.f2861n;
            }
        }
        return true;
    }

    public void l(boolean z10) {
        this.f2852e = z10;
        if (z10 && this.f2870w == null) {
            this.f2870w = new GestureDetector(this.f2848a, new a(), this.f2866s);
        }
    }

    public void m(boolean z10) {
        this.f2853f = z10;
    }

    public y(Context context, b bVar, Handler handler) {
        this.f2869v = 0;
        this.f2848a = context;
        this.f2849b = bVar;
        this.f2864q = ViewConfiguration.get(context).getScaledTouchSlop() * 2;
        this.f2865r = 0;
        this.f2866s = handler;
        int i10 = context.getApplicationInfo().targetSdkVersion;
        if (i10 > 18) {
            l(true);
        }
        if (i10 > 22) {
            m(true);
        }
    }
}
