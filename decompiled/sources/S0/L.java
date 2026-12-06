package S0;

import p152l0.C2212t;
import p191o0.AbstractC2240a;

/* JADX INFO: loaded from: classes.dex */
public final class L implements InterfaceC0884p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f6609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f6610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f6611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f6612d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f6613e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private r f6614f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private O f6615g;

    public L(int i10, int i11, String str) {
        this.f6609a = i10;
        this.f6610b = i11;
        this.f6611c = str;
    }

    private void c(String str) {
        O oB = this.f6614f.b(1024, 4);
        this.f6615g = oB;
        oB.d(new C2212t.b().o0(str).K());
        this.f6614f.r();
        this.f6614f.j(new M(-9223372036854775807L));
        this.f6613e = 1;
    }

    private void e(InterfaceC0885q interfaceC0885q) {
        int iF = ((O) AbstractC2240a.e(this.f6615g)).f(interfaceC0885q, 1024, true);
        if (iF != -1) {
            this.f6612d += iF;
            return;
        }
        this.f6613e = 2;
        this.f6615g.a(0L, 1, this.f6612d, 0, null);
        this.f6612d = 0;
    }

    @Override // S0.InterfaceC0884p
    public void a(long j10, long j11) {
        if (j10 == 0 || this.f6613e == 1) {
            this.f6613e = 1;
            this.f6612d = 0;
        }
    }

    @Override // S0.InterfaceC0884p
    public void b(r rVar) {
        this.f6614f = rVar;
        c(this.f6611c);
    }

    @Override // S0.InterfaceC0884p
    public int d(InterfaceC0885q interfaceC0885q, I i10) {
        int i11 = this.f6613e;
        if (i11 == 1) {
            e(interfaceC0885q);
            return 0;
        }
        if (i11 == 2) {
            return -1;
        }
        throw new IllegalStateException();
    }

    @Override // S0.InterfaceC0884p
    public boolean i(InterfaceC0885q interfaceC0885q) {
        AbstractC2240a.g((this.f6609a == -1 || this.f6610b == -1) ? false : true);
        p191o0.B b10 = new p191o0.B(this.f6610b);
        interfaceC0885q.n(b10.e(), 0, this.f6610b);
        return b10.N() == this.f6609a;
    }

    @Override // S0.InterfaceC0884p
    public void release() {
    }
}
