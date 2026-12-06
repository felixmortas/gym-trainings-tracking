package p322y1;

import S0.O;
import S0.r;
import java.util.Collections;
import java.util.List;
import p152l0.C2212t;
import p191o0.AbstractC2240a;
import p191o0.B;

/* JADX INFO: renamed from: y1.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2443l implements InterfaceC2444m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f38614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final O[] f38615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f38616c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f38617d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f38618e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f38619f = -9223372036854775807L;

    public C2443l(List list) {
        this.f38614a = list;
        this.f38615b = new O[list.size()];
    }

    private boolean a(B b10, int i10) {
        if (b10.a() == 0) {
            return false;
        }
        if (b10.H() != i10) {
            this.f38616c = false;
        }
        this.f38617d--;
        return this.f38616c;
    }

    @Override // p322y1.InterfaceC2444m
    public void b(B b10) {
        if (this.f38616c) {
            if (this.f38617d != 2 || a(b10, 32)) {
                if (this.f38617d != 1 || a(b10, 0)) {
                    int iF = b10.f();
                    int iA = b10.a();
                    for (O o10 : this.f38615b) {
                        b10.U(iF);
                        o10.c(b10, iA);
                    }
                    this.f38618e += iA;
                }
            }
        }
    }

    @Override // p322y1.InterfaceC2444m
    public void c() {
        this.f38616c = false;
        this.f38619f = -9223372036854775807L;
    }

    @Override // p322y1.InterfaceC2444m
    public void d(boolean z10) {
        if (this.f38616c) {
            AbstractC2240a.g(this.f38619f != -9223372036854775807L);
            for (O o10 : this.f38615b) {
                o10.a(this.f38619f, 1, this.f38618e, 0, null);
            }
            this.f38616c = false;
        }
    }

    @Override // p322y1.InterfaceC2444m
    public void e(r rVar, K.d dVar) {
        for (int i10 = 0; i10 < this.f38615b.length; i10++) {
            K.a aVar = (K.a) this.f38614a.get(i10);
            dVar.a();
            O oB = rVar.b(dVar.c(), 3);
            oB.d(new C2212t.b().a0(dVar.b()).o0("application/dvbsubs").b0(Collections.singletonList(aVar.f38512c)).e0(aVar.f38510a).K());
            this.f38615b[i10] = oB;
        }
    }

    @Override // p322y1.InterfaceC2444m
    public void f(long j10, int i10) {
        if ((i10 & 4) == 0) {
            return;
        }
        this.f38616c = true;
        this.f38619f = j10;
        this.f38618e = 0;
        this.f38617d = 2;
    }
}
