package Q0;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Choreographer;
import android.view.Display;
import android.view.Surface;
import p191o0.AbstractC2240a;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f6063a = new i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f6064b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f6065c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f6066d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Surface f6067e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f6068f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f6069g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f6070h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f6071i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f6072j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f6073k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f6074l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f6075m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f6076n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f6077o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f6078p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f6079q;

    private static final class a {
        public static void a(Surface surface, float f10) {
            try {
                surface.setFrameRate(f10, f10 == 0.0f ? 0 : 1);
            } catch (IllegalStateException e10) {
                p191o0.q.d("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e10);
            }
        }
    }

    private static final class c implements Choreographer.FrameCallback, Handler.Callback {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final c f6082f = new c();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public volatile long f6083a = -9223372036854775807L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Handler f6084b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final HandlerThread f6085c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Choreographer f6086d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f6087e;

        private c() {
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:FrameReleaseChoreographer");
            this.f6085c = handlerThread;
            handlerThread.start();
            Handler handlerZ = N.z(handlerThread.getLooper(), this);
            this.f6084b = handlerZ;
            handlerZ.sendEmptyMessage(1);
        }

        private void b() {
            Choreographer choreographer = this.f6086d;
            if (choreographer != null) {
                int i10 = this.f6087e + 1;
                this.f6087e = i10;
                if (i10 == 1) {
                    choreographer.postFrameCallback(this);
                }
            }
        }

        private void c() {
            try {
                this.f6086d = Choreographer.getInstance();
            } catch (RuntimeException e10) {
                p191o0.q.i("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e10);
            }
        }

        public static c d() {
            return f6082f;
        }

        private void f() {
            Choreographer choreographer = this.f6086d;
            if (choreographer != null) {
                int i10 = this.f6087e - 1;
                this.f6087e = i10;
                if (i10 == 0) {
                    choreographer.removeFrameCallback(this);
                    this.f6083a = -9223372036854775807L;
                }
            }
        }

        public void a() {
            this.f6084b.sendEmptyMessage(2);
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j10) {
            this.f6083a = j10;
            ((Choreographer) AbstractC2240a.e(this.f6086d)).postFrameCallbackDelayed(this, 500L);
        }

        public void e() {
            this.f6084b.sendEmptyMessage(3);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 1) {
                c();
                return true;
            }
            if (i10 == 2) {
                b();
                return true;
            }
            if (i10 != 3) {
                return false;
            }
            f();
            return true;
        }
    }

    public s(Context context) {
        b bVarF = f(context);
        this.f6064b = bVarF;
        this.f6065c = bVarF != null ? c.d() : null;
        this.f6073k = -9223372036854775807L;
        this.f6074l = -9223372036854775807L;
        this.f6068f = -1.0f;
        this.f6071i = 1.0f;
        this.f6072j = 0;
    }

    private static boolean c(long j10, long j11) {
        return Math.abs(j10 - j11) <= 20000000;
    }

    private void d() {
        Surface surface;
        if (N.f33109a < 30 || (surface = this.f6067e) == null || this.f6072j == Integer.MIN_VALUE || this.f6070h == 0.0f) {
            return;
        }
        this.f6070h = 0.0f;
        a.a(surface, 0.0f);
    }

    private static long e(long j10, long j11, long j12) {
        long j13;
        long j14 = j11 + (((j10 - j11) / j12) * j12);
        if (j10 <= j14) {
            j13 = j14 - j12;
        } else {
            long j15 = j12 + j14;
            j13 = j14;
            j14 = j15;
        }
        return j14 - j10 < j10 - j13 ? j14 : j13;
    }

    private b f(Context context) {
        DisplayManager displayManager;
        if (context == null || (displayManager = (DisplayManager) context.getSystemService("display")) == null) {
            return null;
        }
        return new b(displayManager);
    }

    private void n() {
        this.f6075m = 0L;
        this.f6078p = -1L;
        this.f6076n = -1L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(Display display) {
        if (display != null) {
            long refreshRate = (long) (1.0E9d / ((double) display.getRefreshRate()));
            this.f6073k = refreshRate;
            this.f6074l = (refreshRate * 80) / 100;
        } else {
            p191o0.q.h("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            this.f6073k = -9223372036854775807L;
            this.f6074l = -9223372036854775807L;
        }
    }

    private void q() {
        if (N.f33109a < 30 || this.f6067e == null) {
            return;
        }
        float fB = this.f6063a.e() ? this.f6063a.b() : this.f6068f;
        float f10 = this.f6069g;
        if (fB == f10) {
            return;
        }
        if (fB != -1.0f && f10 != -1.0f) {
            if (Math.abs(fB - this.f6069g) < ((!this.f6063a.e() || this.f6063a.d() < 5000000000L) ? 1.0f : 0.02f)) {
                return;
            }
        } else if (fB == -1.0f && this.f6063a.c() < 30) {
            return;
        }
        this.f6069g = fB;
        r(false);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0021  */
    private void r(boolean z10) {
        Surface surface;
        float f10;
        if (N.f33109a < 30 || (surface = this.f6067e) == null || this.f6072j == Integer.MIN_VALUE) {
            return;
        }
        if (this.f6066d) {
            float f11 = this.f6069g;
            if (f11 != -1.0f) {
                f10 = f11 * this.f6071i;
            } else {
                f10 = 0.0f;
            }
        } else {
            f10 = 0.0f;
        }
        if (z10 || this.f6070h != f10) {
            this.f6070h = f10;
            a.a(surface, f10);
        }
    }

    public long b(long j10) {
        long j11;
        if (this.f6078p == -1 || !this.f6063a.e()) {
            j11 = j10;
        } else {
            long jA = this.f6079q + ((long) ((this.f6063a.a() * (this.f6075m - this.f6078p)) / this.f6071i));
            if (c(j10, jA)) {
                j11 = jA;
            } else {
                n();
                j11 = j10;
            }
        }
        this.f6076n = this.f6075m;
        this.f6077o = j11;
        c cVar = this.f6065c;
        if (cVar != null && this.f6073k != -9223372036854775807L) {
            long j12 = cVar.f6083a;
            if (j12 != -9223372036854775807L) {
                return e(j11, j12, this.f6073k) - this.f6074l;
            }
        }
        return j11;
    }

    public void g(float f10) {
        this.f6068f = f10;
        this.f6063a.g();
        q();
    }

    public void h(long j10) {
        long j11 = this.f6076n;
        if (j11 != -1) {
            this.f6078p = j11;
            this.f6079q = this.f6077o;
        }
        this.f6075m++;
        this.f6063a.f(j10 * 1000);
        q();
    }

    public void i(float f10) {
        this.f6071i = f10;
        n();
        r(false);
    }

    public void j() {
        n();
    }

    public void k() {
        this.f6066d = true;
        n();
        if (this.f6064b != null) {
            ((c) AbstractC2240a.e(this.f6065c)).a();
            this.f6064b.b();
        }
        r(false);
    }

    public void l() {
        this.f6066d = false;
        b bVar = this.f6064b;
        if (bVar != null) {
            bVar.c();
            ((c) AbstractC2240a.e(this.f6065c)).e();
        }
        d();
    }

    public void m(Surface surface) {
        if (surface instanceof m) {
            surface = null;
        }
        if (this.f6067e == surface) {
            return;
        }
        d();
        this.f6067e = surface;
        r(true);
    }

    public void o(int i10) {
        if (this.f6072j == i10) {
            return;
        }
        this.f6072j = i10;
        r(true);
    }

    private final class b implements DisplayManager.DisplayListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final DisplayManager f6080a;

        public b(DisplayManager displayManager) {
            this.f6080a = displayManager;
        }

        private Display a() {
            return this.f6080a.getDisplay(0);
        }

        public void b() {
            this.f6080a.registerDisplayListener(this, N.A());
            s.this.p(a());
        }

        public void c() {
            this.f6080a.unregisterDisplayListener(this);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i10) {
            if (i10 == 0) {
                s.this.p(a());
            }
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i10) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i10) {
        }
    }
}
