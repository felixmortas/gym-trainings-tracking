package androidx.core.widget;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import androidx.core.view.AbstractC1099b0;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements View.OnTouchListener {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f13112r = ViewConfiguration.getTapTimeout();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final View f13115c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Runnable f13116d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f13119g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f13120h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f13124l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    boolean f13125m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    boolean f13126n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    boolean f13127o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f13128p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f13129q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final C0242a f13113a = new C0242a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Interpolator f13114b = new AccelerateInterpolator();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float[] f13117e = {0.0f, 0.0f};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float[] f13118f = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float[] f13121i = {0.0f, 0.0f};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float[] f13122j = {0.0f, 0.0f};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float[] f13123k = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* JADX INFO: renamed from: androidx.core.widget.a$a, reason: collision with other inner class name */
    private static class C0242a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f13130a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f13131b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f13132c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f13133d;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private float f13139j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f13140k;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f13134e = Long.MIN_VALUE;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f13138i = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f13135f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f13136g = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f13137h = 0;

        C0242a() {
        }

        private float e(long j10) {
            long j11 = this.f13134e;
            if (j10 < j11) {
                return 0.0f;
            }
            long j12 = this.f13138i;
            if (j12 < 0 || j10 < j12) {
                return a.e((j10 - j11) / this.f13130a, 0.0f, 1.0f) * 0.5f;
            }
            float f10 = this.f13139j;
            return (1.0f - f10) + (f10 * a.e((j10 - j12) / this.f13140k, 0.0f, 1.0f));
        }

        private float g(float f10) {
            return ((-4.0f) * f10 * f10) + (f10 * 4.0f);
        }

        public void a() {
            if (this.f13135f == 0) {
                throw new RuntimeException("Cannot compute scroll delta before calling start()");
            }
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float fG = g(e(jCurrentAnimationTimeMillis));
            long j10 = jCurrentAnimationTimeMillis - this.f13135f;
            this.f13135f = jCurrentAnimationTimeMillis;
            float f10 = j10 * fG;
            this.f13136g = (int) (this.f13132c * f10);
            this.f13137h = (int) (f10 * this.f13133d);
        }

        public int b() {
            return this.f13136g;
        }

        public int c() {
            return this.f13137h;
        }

        public int d() {
            float f10 = this.f13132c;
            return (int) (f10 / Math.abs(f10));
        }

        public int f() {
            float f10 = this.f13133d;
            return (int) (f10 / Math.abs(f10));
        }

        public boolean h() {
            return this.f13138i > 0 && AnimationUtils.currentAnimationTimeMillis() > this.f13138i + ((long) this.f13140k);
        }

        public void i() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f13140k = a.f((int) (jCurrentAnimationTimeMillis - this.f13134e), 0, this.f13131b);
            this.f13139j = e(jCurrentAnimationTimeMillis);
            this.f13138i = jCurrentAnimationTimeMillis;
        }

        public void j(int i10) {
            this.f13131b = i10;
        }

        public void k(int i10) {
            this.f13130a = i10;
        }

        public void l(float f10, float f11) {
            this.f13132c = f10;
            this.f13133d = f11;
        }

        public void m() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f13134e = jCurrentAnimationTimeMillis;
            this.f13138i = -1L;
            this.f13135f = jCurrentAnimationTimeMillis;
            this.f13139j = 0.5f;
            this.f13136g = 0;
            this.f13137h = 0;
        }
    }

    private class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = a.this;
            if (aVar.f13127o) {
                if (aVar.f13125m) {
                    aVar.f13125m = false;
                    aVar.f13113a.m();
                }
                C0242a c0242a = a.this.f13113a;
                if (c0242a.h() || !a.this.u()) {
                    a.this.f13127o = false;
                    return;
                }
                a aVar2 = a.this;
                if (aVar2.f13126n) {
                    aVar2.f13126n = false;
                    aVar2.c();
                }
                c0242a.a();
                a.this.j(c0242a.b(), c0242a.c());
                AbstractC1099b0.f0(a.this.f13115c, this);
            }
        }
    }

    public a(View view) {
        this.f13115c = view;
        float f10 = Resources.getSystem().getDisplayMetrics().density;
        float f11 = (int) ((1575.0f * f10) + 0.5f);
        o(f11, f11);
        float f12 = (int) ((f10 * 315.0f) + 0.5f);
        p(f12, f12);
        l(1);
        n(Float.MAX_VALUE, Float.MAX_VALUE);
        s(0.2f, 0.2f);
        t(1.0f, 1.0f);
        k(f13112r);
        r(500);
        q(500);
    }

    private float d(int i10, float f10, float f11, float f12) {
        float fH = h(this.f13117e[i10], f11, this.f13118f[i10], f10);
        if (fH == 0.0f) {
            return 0.0f;
        }
        float f13 = this.f13121i[i10];
        float f14 = this.f13122j[i10];
        float f15 = this.f13123k[i10];
        float f16 = f13 * f12;
        return fH > 0.0f ? e(fH * f16, f14, f15) : -e((-fH) * f16, f14, f15);
    }

    static float e(float f10, float f11, float f12) {
        if (f10 > f12) {
            return f12;
        }
        return f10 < f11 ? f11 : f10;
    }

    static int f(int i10, int i11, int i12) {
        if (i10 > i12) {
            return i12;
        }
        return i10 < i11 ? i11 : i10;
    }

    private float g(float f10, float f11) {
        if (f11 == 0.0f) {
            return 0.0f;
        }
        int i10 = this.f13119g;
        if (i10 == 0 || i10 == 1) {
            if (f10 < f11) {
                if (f10 >= 0.0f) {
                    return 1.0f - (f10 / f11);
                }
                if (this.f13127o && i10 == 1) {
                    return 1.0f;
                }
            }
        } else if (i10 == 2 && f10 < 0.0f) {
            return f10 / (-f11);
        }
        return 0.0f;
    }

    private float h(float f10, float f11, float f12, float f13) {
        float interpolation;
        float fE = e(f10 * f11, 0.0f, f12);
        float fG = g(f11 - f13, fE) - g(f13, fE);
        if (fG < 0.0f) {
            interpolation = -this.f13114b.getInterpolation(-fG);
        } else {
            if (fG <= 0.0f) {
                return 0.0f;
            }
            interpolation = this.f13114b.getInterpolation(fG);
        }
        return e(interpolation, -1.0f, 1.0f);
    }

    private void i() {
        if (this.f13125m) {
            this.f13127o = false;
        } else {
            this.f13113a.i();
        }
    }

    private void v() {
        int i10;
        if (this.f13116d == null) {
            this.f13116d = new b();
        }
        this.f13127o = true;
        this.f13125m = true;
        if (this.f13124l || (i10 = this.f13120h) <= 0) {
            this.f13116d.run();
        } else {
            AbstractC1099b0.g0(this.f13115c, this.f13116d, i10);
        }
        this.f13124l = true;
    }

    public abstract boolean a(int i10);

    public abstract boolean b(int i10);

    void c() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        this.f13115c.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    public abstract void j(int i10, int i11);

    public a k(int i10) {
        this.f13120h = i10;
        return this;
    }

    public a l(int i10) {
        this.f13119g = i10;
        return this;
    }

    public a m(boolean z10) {
        if (this.f13128p && !z10) {
            i();
        }
        this.f13128p = z10;
        return this;
    }

    public a n(float f10, float f11) {
        float[] fArr = this.f13118f;
        fArr[0] = f10;
        fArr[1] = f11;
        return this;
    }

    public a o(float f10, float f11) {
        float[] fArr = this.f13123k;
        fArr[0] = f10 / 1000.0f;
        fArr[1] = f11 / 1000.0f;
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0016  */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (!this.f13128p) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                i();
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    i();
                }
            }
            return !this.f13129q && this.f13127o;
        }
        this.f13126n = true;
        this.f13124l = false;
        this.f13113a.l(d(0, motionEvent.getX(), view.getWidth(), this.f13115c.getWidth()), d(1, motionEvent.getY(), view.getHeight(), this.f13115c.getHeight()));
        if (!this.f13127o && u()) {
            v();
        }
        if (this.f13129q) {
        }
    }

    public a p(float f10, float f11) {
        float[] fArr = this.f13122j;
        fArr[0] = f10 / 1000.0f;
        fArr[1] = f11 / 1000.0f;
        return this;
    }

    public a q(int i10) {
        this.f13113a.j(i10);
        return this;
    }

    public a r(int i10) {
        this.f13113a.k(i10);
        return this;
    }

    public a s(float f10, float f11) {
        float[] fArr = this.f13117e;
        fArr[0] = f10;
        fArr[1] = f11;
        return this;
    }

    public a t(float f10, float f11) {
        float[] fArr = this.f13121i;
        fArr[0] = f10 / 1000.0f;
        fArr[1] = f11 / 1000.0f;
        return this;
    }

    boolean u() {
        C0242a c0242a = this.f13113a;
        int iF = c0242a.f();
        int iD = c0242a.d();
        if (iF == 0 || !b(iF)) {
            return iD != 0 && a(iD);
        }
        return true;
    }
}
