package Q0;

import android.content.Context;
import android.view.Surface;
import p191o0.InterfaceC2243d;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f6049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s f6050b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f6051c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f6052d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f6055g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f6058j;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f6053e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f6054f = -9223372036854775807L;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f6056h = -9223372036854775807L;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f6057i = -9223372036854775807L;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f6059k = 1.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private InterfaceC2243d f6060l = InterfaceC2243d.f33130a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f6061a = -9223372036854775807L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f6062b = -9223372036854775807L;

        /* JADX INFO: Access modifiers changed from: private */
        public void h() {
            this.f6061a = -9223372036854775807L;
            this.f6062b = -9223372036854775807L;
        }

        public long f() {
            return this.f6061a;
        }

        public long g() {
            return this.f6062b;
        }
    }

    public interface b {
        boolean B(long j10, long j11, long j12, boolean z10, boolean z11);

        boolean J(long j10, long j11, boolean z10);

        boolean y(long j10, long j11);
    }

    public q(Context context, b bVar, long j10) {
        this.f6049a = bVar;
        this.f6051c = j10;
        this.f6050b = new s(context);
    }

    private long b(long j10, long j11, long j12) {
        long j13 = (long) ((j12 - j10) / ((double) this.f6059k));
        return this.f6052d ? j13 - (N.U0(this.f6060l.c()) - j11) : j13;
    }

    private void f(int i10) {
        this.f6053e = Math.min(this.f6053e, i10);
    }

    private boolean s(long j10, long j11, long j12) {
        if (this.f6057i != -9223372036854775807L && !this.f6058j) {
            return false;
        }
        int i10 = this.f6053e;
        if (i10 == 0) {
            return this.f6052d;
        }
        if (i10 == 1) {
            return true;
        }
        if (i10 == 2) {
            return j10 >= j12;
        }
        if (i10 == 3) {
            return this.f6052d && this.f6049a.y(j11, N.U0(this.f6060l.c()) - this.f6055g);
        }
        throw new IllegalStateException();
    }

    public void a() {
        if (this.f6053e == 0) {
            this.f6053e = 1;
        }
    }

    public int c(long j10, long j11, long j12, long j13, boolean z10, a aVar) {
        aVar.h();
        if (this.f6054f == -9223372036854775807L) {
            this.f6054f = j11;
        }
        if (this.f6056h != j10) {
            this.f6050b.h(j10);
            this.f6056h = j10;
        }
        aVar.f6061a = b(j11, j12, j10);
        if (s(j11, aVar.f6061a, j13)) {
            return 0;
        }
        if (!this.f6052d || j11 == this.f6054f) {
            return 5;
        }
        long jB = this.f6060l.b();
        aVar.f6062b = this.f6050b.b((aVar.f6061a * 1000) + jB);
        aVar.f6061a = (aVar.f6062b - jB) / 1000;
        boolean z11 = (this.f6057i == -9223372036854775807L || this.f6058j) ? false : true;
        if (this.f6049a.B(aVar.f6061a, j11, j12, z10, z11)) {
            return 4;
        }
        if (this.f6049a.J(aVar.f6061a, j12, z10)) {
            return z11 ? 3 : 2;
        }
        return aVar.f6061a > 50000 ? 5 : 1;
    }

    public boolean d(boolean z10) {
        if (z10 && this.f6053e == 3) {
            this.f6057i = -9223372036854775807L;
            return true;
        }
        if (this.f6057i == -9223372036854775807L) {
            return false;
        }
        if (this.f6060l.c() < this.f6057i) {
            return true;
        }
        this.f6057i = -9223372036854775807L;
        return false;
    }

    public void e(boolean z10) {
        this.f6058j = z10;
        this.f6057i = this.f6051c > 0 ? this.f6060l.c() + this.f6051c : -9223372036854775807L;
    }

    public void g() {
        f(0);
    }

    public void h(boolean z10) {
        this.f6053e = z10 ? 1 : 0;
    }

    public boolean i() {
        boolean z10 = this.f6053e != 3;
        this.f6053e = 3;
        this.f6055g = N.U0(this.f6060l.c());
        return z10;
    }

    public void j() {
        f(2);
    }

    public void k() {
        this.f6052d = true;
        this.f6055g = N.U0(this.f6060l.c());
        this.f6050b.k();
    }

    public void l() {
        this.f6052d = false;
        this.f6057i = -9223372036854775807L;
        this.f6050b.l();
    }

    public void m() {
        this.f6050b.j();
        this.f6056h = -9223372036854775807L;
        this.f6054f = -9223372036854775807L;
        f(1);
        this.f6057i = -9223372036854775807L;
    }

    public void n(int i10) {
        this.f6050b.o(i10);
    }

    public void o(InterfaceC2243d interfaceC2243d) {
        this.f6060l = interfaceC2243d;
    }

    public void p(float f10) {
        this.f6050b.g(f10);
    }

    public void q(Surface surface) {
        this.f6050b.m(surface);
        f(1);
    }

    public void r(float f10) {
        if (f10 == this.f6059k) {
            return;
        }
        this.f6059k = f10;
        this.f6050b.i(f10);
    }
}
