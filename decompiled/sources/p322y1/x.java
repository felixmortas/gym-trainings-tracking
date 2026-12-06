package p322y1;

import S0.O;
import S0.r;
import p152l0.C2212t;
import p191o0.AbstractC2240a;
import p191o0.B;
import p191o0.H;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public final class x implements D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private C2212t f38819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private H f38820b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private O f38821c;

    public x(String str) {
        this.f38819a = new C2212t.b().o0(str).K();
    }

    private void c() {
        AbstractC2240a.i(this.f38820b);
        N.i(this.f38821c);
    }

    @Override // p322y1.D
    public void a(H h10, r rVar, K.d dVar) {
        this.f38820b = h10;
        dVar.a();
        O oB = rVar.b(dVar.c(), 5);
        this.f38821c = oB;
        oB.d(this.f38819a);
    }

    @Override // p322y1.D
    public void b(B b10) {
        c();
        long jE = this.f38820b.e();
        long jF = this.f38820b.f();
        if (jE == -9223372036854775807L || jF == -9223372036854775807L) {
            return;
        }
        C2212t c2212t = this.f38819a;
        if (jF != c2212t.f31425s) {
            C2212t c2212tK = c2212t.a().s0(jF).K();
            this.f38819a = c2212tK;
            this.f38821c.d(c2212tK);
        }
        int iA = b10.a();
        this.f38821c.c(b10, iA);
        this.f38821c.a(jE, 1, iA, 0, null);
    }
}
