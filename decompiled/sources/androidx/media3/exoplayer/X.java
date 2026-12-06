package androidx.media3.exoplayer;

import J0.C0788e;
import J0.C0801s;
import java.io.IOException;
import p191o0.AbstractC2240a;

/* JADX INFO: loaded from: classes.dex */
final class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final J0.C f14422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f14423b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final J0.b0[] f14424c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f14425d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f14426e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Y f14427f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f14428g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean[] f14429h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final u0[] f14430i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final N0.D f14431j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final p0 f14432k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private X f14433l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private J0.l0 f14434m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private N0.E f14435n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f14436o;

    interface a {
        X a(Y y10, long j10);
    }

    public X(u0[] u0VarArr, long j10, N0.D d10, O0.b bVar, p0 p0Var, Y y10, N0.E e10) {
        this.f14430i = u0VarArr;
        this.f14436o = j10;
        this.f14431j = d10;
        this.f14432k = p0Var;
        J0.D.b bVar2 = y10.f14437a;
        this.f14423b = bVar2.f3729a;
        this.f14427f = y10;
        this.f14434m = J0.l0.f4044d;
        this.f14435n = e10;
        this.f14424c = new J0.b0[u0VarArr.length];
        this.f14429h = new boolean[u0VarArr.length];
        this.f14422a = f(bVar2, p0Var, bVar, y10.f14438b, y10.f14440d);
    }

    private void c(J0.b0[] b0VarArr) {
        int i10 = 0;
        while (true) {
            u0[] u0VarArr = this.f14430i;
            if (i10 >= u0VarArr.length) {
                return;
            }
            if (u0VarArr[i10].g() == -2 && this.f14435n.c(i10)) {
                b0VarArr[i10] = new C0801s();
            }
            i10++;
        }
    }

    private static J0.C f(J0.D.b bVar, p0 p0Var, O0.b bVar2, long j10, long j11) {
        J0.C cH = p0Var.h(bVar, bVar2, j10);
        return j11 != -9223372036854775807L ? new C0788e(cH, true, 0L, j11) : cH;
    }

    private void g() {
        if (!t()) {
            return;
        }
        int i10 = 0;
        while (true) {
            N0.E e10 = this.f14435n;
            if (i10 >= e10.f4949a) {
                return;
            }
            boolean zC = e10.c(i10);
            N0.x xVar = this.f14435n.f4951c[i10];
            if (zC && xVar != null) {
                xVar.disable();
            }
            i10++;
        }
    }

    private void h(J0.b0[] b0VarArr) {
        int i10 = 0;
        while (true) {
            u0[] u0VarArr = this.f14430i;
            if (i10 >= u0VarArr.length) {
                return;
            }
            if (u0VarArr[i10].g() == -2) {
                b0VarArr[i10] = null;
            }
            i10++;
        }
    }

    private void i() {
        if (!t()) {
            return;
        }
        int i10 = 0;
        while (true) {
            N0.E e10 = this.f14435n;
            if (i10 >= e10.f4949a) {
                return;
            }
            boolean zC = e10.c(i10);
            N0.x xVar = this.f14435n.f4951c[i10];
            if (zC && xVar != null) {
                xVar.enable();
            }
            i10++;
        }
    }

    private boolean t() {
        return this.f14433l == null;
    }

    private static void w(p0 p0Var, J0.C c10) {
        try {
            if (c10 instanceof C0788e) {
                p0Var.y(((C0788e) c10).f3941a);
            } else {
                p0Var.y(c10);
            }
        } catch (RuntimeException e10) {
            p191o0.q.d("MediaPeriodHolder", "Period release failed.", e10);
        }
    }

    public long A(long j10) {
        return j10 - m();
    }

    public long B(long j10) {
        return j10 + m();
    }

    public void C() {
        J0.C c10 = this.f14422a;
        if (c10 instanceof C0788e) {
            long j10 = this.f14427f.f14440d;
            if (j10 == -9223372036854775807L) {
                j10 = Long.MIN_VALUE;
            }
            ((C0788e) c10).w(0L, j10);
        }
    }

    public long a(N0.E e10, long j10, boolean z10) {
        return b(e10, j10, z10, new boolean[this.f14430i.length]);
    }

    public long b(N0.E e10, long j10, boolean z10, boolean[] zArr) {
        int i10 = 0;
        while (true) {
            boolean z11 = true;
            if (i10 >= e10.f4949a) {
                break;
            }
            boolean[] zArr2 = this.f14429h;
            if (z10 || !e10.b(this.f14435n, i10)) {
                z11 = false;
            }
            zArr2[i10] = z11;
            i10++;
        }
        h(this.f14424c);
        g();
        this.f14435n = e10;
        i();
        long jN = this.f14422a.n(e10.f4951c, this.f14429h, this.f14424c, zArr, j10);
        c(this.f14424c);
        this.f14426e = false;
        int i11 = 0;
        while (true) {
            J0.b0[] b0VarArr = this.f14424c;
            if (i11 >= b0VarArr.length) {
                return jN;
            }
            if (b0VarArr[i11] != null) {
                AbstractC2240a.g(e10.c(i11));
                if (this.f14430i[i11].g() != -2) {
                    this.f14426e = true;
                }
            } else {
                AbstractC2240a.g(e10.f4951c[i11] == null);
            }
            i11++;
        }
    }

    public boolean d(Y y10) {
        if (!a0.d(this.f14427f.f14441e, y10.f14441e)) {
            return false;
        }
        Y y11 = this.f14427f;
        return y11.f14438b == y10.f14438b && y11.f14437a.equals(y10.f14437a);
    }

    public void e(long j10, float f10, long j11) {
        AbstractC2240a.g(t());
        this.f14422a.a(new W.b().f(A(j10)).g(f10).e(j11).d());
    }

    public long j() {
        if (!this.f14425d) {
            return this.f14427f.f14438b;
        }
        long jF = this.f14426e ? this.f14422a.f() : Long.MIN_VALUE;
        return jF == Long.MIN_VALUE ? this.f14427f.f14441e : jF;
    }

    public X k() {
        return this.f14433l;
    }

    public long l() {
        if (this.f14425d) {
            return this.f14422a.d();
        }
        return 0L;
    }

    public long m() {
        return this.f14436o;
    }

    public long n() {
        return this.f14427f.f14438b + this.f14436o;
    }

    public J0.l0 o() {
        return this.f14434m;
    }

    public N0.E p() {
        return this.f14435n;
    }

    public void q(float f10, p152l0.K k10) {
        this.f14425d = true;
        this.f14434m = this.f14422a.t();
        N0.E eX = x(f10, k10);
        Y y10 = this.f14427f;
        long jMax = y10.f14438b;
        long j10 = y10.f14441e;
        if (j10 != -9223372036854775807L && jMax >= j10) {
            jMax = Math.max(0L, j10 - 1);
        }
        long jA = a(eX, jMax, false);
        long j11 = this.f14436o;
        Y y11 = this.f14427f;
        this.f14436o = j11 + (y11.f14438b - jA);
        this.f14427f = y11.b(jA);
    }

    public boolean r() {
        try {
            if (this.f14425d) {
                for (J0.b0 b0Var : this.f14424c) {
                    if (b0Var != null) {
                        b0Var.c();
                    }
                }
            } else {
                this.f14422a.q();
            }
            return false;
        } catch (IOException unused) {
            return true;
        }
    }

    public boolean s() {
        if (this.f14425d) {
            return !this.f14426e || this.f14422a.f() == Long.MIN_VALUE;
        }
        return false;
    }

    public void u(long j10) {
        AbstractC2240a.g(t());
        if (this.f14425d) {
            this.f14422a.h(A(j10));
        }
    }

    public void v() {
        g();
        w(this.f14432k, this.f14422a);
    }

    public N0.E x(float f10, p152l0.K k10) {
        N0.E eK = this.f14431j.k(this.f14430i, o(), this.f14427f.f14437a, k10);
        for (int i10 = 0; i10 < eK.f4949a; i10++) {
            boolean z10 = true;
            if (eK.c(i10)) {
                if (eK.f4951c[i10] == null && this.f14430i[i10].g() != -2) {
                    z10 = false;
                }
                AbstractC2240a.g(z10);
            } else {
                AbstractC2240a.g(eK.f4951c[i10] == null);
            }
        }
        for (N0.x xVar : eK.f4951c) {
            if (xVar != null) {
                xVar.i(f10);
            }
        }
        return eK;
    }

    public void y(X x10) {
        if (x10 == this.f14433l) {
            return;
        }
        g();
        this.f14433l = x10;
        i();
    }

    public void z(long j10) {
        this.f14436o = j10;
    }
}
