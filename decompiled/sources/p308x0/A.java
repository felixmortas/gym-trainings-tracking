package p308x0;

import android.media.AudioTrack;
import java.lang.reflect.Method;
import p191o0.AbstractC2240a;
import p191o0.InterfaceC2243d;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
final class A {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private long f37733A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f37734B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private long f37735C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private long f37736D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f37737E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private long f37738F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private long f37739G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f37740H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private long f37741I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private InterfaceC2243d f37742J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f37743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f37744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AudioTrack f37745c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f37746d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f37747e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private C2431z f37748f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f37749g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f37750h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f37751i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f37752j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f37753k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f37754l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f37755m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Method f37756n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f37757o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f37758p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f37759q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f37760r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f37761s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f37762t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f37763u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f37764v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f37765w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f37766x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f37767y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f37768z;

    public interface a {
        void a(long j10);

        void b(int i10, long j10);

        void c(long j10);

        void d(long j10, long j11, long j12, long j13);

        void e(long j10, long j11, long j12, long j13);
    }

    public A(a aVar) {
        this.f37743a = (a) AbstractC2240a.e(aVar);
        try {
            this.f37756n = AudioTrack.class.getMethod("getLatency", null);
        } catch (NoSuchMethodException unused) {
        }
        this.f37744b = new long[10];
        this.f37742J = InterfaceC2243d.f33130a;
    }

    private boolean b() {
        return this.f37750h && ((AudioTrack) AbstractC2240a.e(this.f37745c)).getPlayState() == 2 && e() == 0;
    }

    private long e() {
        long jC = this.f37742J.c();
        if (this.f37767y != -9223372036854775807L) {
            if (((AudioTrack) AbstractC2240a.e(this.f37745c)).getPlayState() == 2) {
                return this.f37733A;
            }
            return Math.min(this.f37734B, this.f37733A + N.F(N.j0(N.U0(jC) - this.f37767y, this.f37752j), this.f37749g));
        }
        if (jC - this.f37761s >= 5) {
            w(jC);
            this.f37761s = jC;
        }
        return this.f37762t + this.f37741I + (this.f37763u << 32);
    }

    private long f() {
        return N.g1(e(), this.f37749g);
    }

    private void l(long j10) {
        C2431z c2431z = (C2431z) AbstractC2240a.e(this.f37748f);
        if (c2431z.f(j10)) {
            long jD = c2431z.d();
            long jC = c2431z.c();
            long jF = f();
            if (Math.abs(jD - j10) > 5000000) {
                this.f37743a.e(jC, jD, j10, jF);
                c2431z.g();
            } else if (Math.abs(N.g1(jC, this.f37749g) - jF) <= 5000000) {
                c2431z.a();
            } else {
                this.f37743a.d(jC, jD, j10, jF);
                c2431z.g();
            }
        }
    }

    private void m() {
        long jB = this.f37742J.b() / 1000;
        if (jB - this.f37755m >= 30000) {
            long jF = f();
            if (jF != 0) {
                this.f37744b[this.f37765w] = N.o0(jF, this.f37752j) - jB;
                this.f37765w = (this.f37765w + 1) % 10;
                int i10 = this.f37766x;
                if (i10 < 10) {
                    this.f37766x = i10 + 1;
                }
                this.f37755m = jB;
                this.f37754l = 0L;
                int i11 = 0;
                while (true) {
                    int i12 = this.f37766x;
                    if (i11 >= i12) {
                        break;
                    }
                    this.f37754l += this.f37744b[i11] / ((long) i12);
                    i11++;
                }
            } else {
                return;
            }
        }
        if (this.f37750h) {
            return;
        }
        l(jB);
        n(jB);
    }

    private void n(long j10) {
        Method method;
        if (!this.f37759q || (method = this.f37756n) == null || j10 - this.f37760r < 500000) {
            return;
        }
        try {
            long jIntValue = (((long) ((Integer) N.i((Integer) method.invoke(AbstractC2240a.e(this.f37745c), new Object[0]))).intValue()) * 1000) - this.f37751i;
            this.f37757o = jIntValue;
            long jMax = Math.max(jIntValue, 0L);
            this.f37757o = jMax;
            if (jMax > 5000000) {
                this.f37743a.c(jMax);
                this.f37757o = 0L;
            }
        } catch (Exception unused) {
            this.f37756n = null;
        }
        this.f37760r = j10;
    }

    private static boolean o(int i10) {
        if (N.f33109a < 23) {
            return i10 == 5 || i10 == 6;
        }
        return false;
    }

    private void r() {
        this.f37754l = 0L;
        this.f37766x = 0;
        this.f37765w = 0;
        this.f37755m = 0L;
        this.f37736D = 0L;
        this.f37739G = 0L;
        this.f37753k = false;
    }

    private void w(long j10) {
        AudioTrack audioTrack = (AudioTrack) AbstractC2240a.e(this.f37745c);
        int playState = audioTrack.getPlayState();
        if (playState == 1) {
            return;
        }
        long playbackHeadPosition = ((long) audioTrack.getPlaybackHeadPosition()) & 4294967295L;
        if (this.f37750h) {
            if (playState == 2 && playbackHeadPosition == 0) {
                this.f37764v = this.f37762t;
            }
            playbackHeadPosition += this.f37764v;
        }
        if (N.f33109a <= 29) {
            if (playbackHeadPosition == 0 && this.f37762t > 0 && playState == 3) {
                if (this.f37768z == -9223372036854775807L) {
                    this.f37768z = j10;
                    return;
                }
                return;
            }
            this.f37768z = -9223372036854775807L;
        }
        long j11 = this.f37762t;
        if (j11 > playbackHeadPosition) {
            if (this.f37740H) {
                this.f37741I += j11;
                this.f37740H = false;
            } else {
                this.f37763u++;
            }
        }
        this.f37762t = playbackHeadPosition;
    }

    public void a() {
        this.f37740H = true;
        C2431z c2431z = this.f37748f;
        if (c2431z != null) {
            c2431z.b();
        }
    }

    public int c(long j10) {
        return this.f37747e - ((int) (j10 - (e() * ((long) this.f37746d))));
    }

    public long d(boolean z10) {
        long jF;
        if (((AudioTrack) AbstractC2240a.e(this.f37745c)).getPlayState() == 3) {
            m();
        }
        long jB = this.f37742J.b() / 1000;
        C2431z c2431z = (C2431z) AbstractC2240a.e(this.f37748f);
        boolean zE = c2431z.e();
        if (zE) {
            jF = N.g1(c2431z.c(), this.f37749g) + N.j0(jB - c2431z.d(), this.f37752j);
        } else {
            jF = this.f37766x == 0 ? f() : N.j0(this.f37754l + jB, this.f37752j);
            if (!z10) {
                jF = Math.max(0L, jF - this.f37757o);
            }
        }
        if (this.f37737E != zE) {
            this.f37739G = this.f37736D;
            this.f37738F = this.f37735C;
        }
        long j10 = jB - this.f37739G;
        if (j10 < 1000000) {
            long jJ0 = this.f37738F + N.j0(j10, this.f37752j);
            long j11 = (j10 * 1000) / 1000000;
            jF = ((jF * j11) + ((1000 - j11) * jJ0)) / 1000;
        }
        if (!this.f37753k) {
            long j12 = this.f37735C;
            if (jF > j12) {
                this.f37753k = true;
                this.f37743a.a(this.f37742J.a() - N.A1(N.o0(N.A1(jF - j12), this.f37752j)));
            }
        }
        this.f37736D = jB;
        this.f37735C = jF;
        this.f37737E = zE;
        return jF;
    }

    public void g(long j10) {
        this.f37733A = e();
        this.f37767y = N.U0(this.f37742J.c());
        this.f37734B = j10;
    }

    public boolean h(long j10) {
        return j10 > N.F(d(false), this.f37749g) || b();
    }

    public boolean i() {
        return ((AudioTrack) AbstractC2240a.e(this.f37745c)).getPlayState() == 3;
    }

    public boolean j(long j10) {
        return this.f37768z != -9223372036854775807L && j10 > 0 && this.f37742J.c() - this.f37768z >= 200;
    }

    public boolean k(long j10) {
        int playState = ((AudioTrack) AbstractC2240a.e(this.f37745c)).getPlayState();
        if (this.f37750h) {
            if (playState == 2) {
                this.f37758p = false;
                return false;
            }
            if (playState == 1 && e() == 0) {
                return false;
            }
        }
        boolean z10 = this.f37758p;
        boolean zH = h(j10);
        this.f37758p = zH;
        if (z10 && !zH && playState != 1) {
            this.f37743a.b(this.f37747e, N.A1(this.f37751i));
        }
        return true;
    }

    public boolean p() {
        r();
        if (this.f37767y == -9223372036854775807L) {
            ((C2431z) AbstractC2240a.e(this.f37748f)).h();
            return true;
        }
        this.f37733A = e();
        return false;
    }

    public void q() {
        r();
        this.f37745c = null;
        this.f37748f = null;
    }

    public void s(AudioTrack audioTrack, boolean z10, int i10, int i11, int i12) {
        this.f37745c = audioTrack;
        this.f37746d = i11;
        this.f37747e = i12;
        this.f37748f = new C2431z(audioTrack);
        this.f37749g = audioTrack.getSampleRate();
        this.f37750h = z10 && o(i10);
        boolean zM0 = N.M0(i10);
        this.f37759q = zM0;
        this.f37751i = zM0 ? N.g1(i12 / i11, this.f37749g) : -9223372036854775807L;
        this.f37762t = 0L;
        this.f37763u = 0L;
        this.f37740H = false;
        this.f37741I = 0L;
        this.f37764v = 0L;
        this.f37758p = false;
        this.f37767y = -9223372036854775807L;
        this.f37768z = -9223372036854775807L;
        this.f37760r = 0L;
        this.f37757o = 0L;
        this.f37752j = 1.0f;
    }

    public void t(float f10) {
        this.f37752j = f10;
        C2431z c2431z = this.f37748f;
        if (c2431z != null) {
            c2431z.h();
        }
        r();
    }

    public void u(InterfaceC2243d interfaceC2243d) {
        this.f37742J = interfaceC2243d;
    }

    public void v() {
        if (this.f37767y != -9223372036854775807L) {
            this.f37767y = N.U0(this.f37742J.c());
        }
        ((C2431z) AbstractC2240a.e(this.f37748f)).h();
    }
}
