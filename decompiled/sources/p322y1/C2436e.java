package p322y1;

import S0.AbstractC0871c;
import S0.I;
import S0.InterfaceC0884p;
import S0.InterfaceC0885q;
import S0.J;
import S0.r;
import S0.u;
import p191o0.B;

/* JADX INFO: renamed from: y1.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2436e implements InterfaceC0884p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final u f38542d = new u() { // from class: y1.d
        @Override // S0.u
        public final InterfaceC0884p[] e() {
            return C2436e.c();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2437f f38543a = new C2437f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B f38544b = new B(16384);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f38545c;

    public static /* synthetic */ InterfaceC0884p[] c() {
        return new InterfaceC0884p[]{new C2436e()};
    }

    @Override // S0.InterfaceC0884p
    public void a(long j10, long j11) {
        this.f38545c = false;
        this.f38543a.c();
    }

    @Override // S0.InterfaceC0884p
    public void b(r rVar) {
        this.f38543a.e(rVar, new K.d(0, 1));
        rVar.r();
        rVar.j(new J.b(-9223372036854775807L));
    }

    @Override // S0.InterfaceC0884p
    public int d(InterfaceC0885q interfaceC0885q, I i10) {
        int i11 = interfaceC0885q.read(this.f38544b.e(), 0, 16384);
        if (i11 == -1) {
            return -1;
        }
        this.f38544b.U(0);
        this.f38544b.T(i11);
        if (!this.f38545c) {
            this.f38543a.f(0L, 4);
            this.f38545c = true;
        }
        this.f38543a.b(this.f38544b);
        return 0;
    }

    @Override // S0.InterfaceC0884p
    public boolean i(InterfaceC0885q interfaceC0885q) {
        B b10 = new B(10);
        int i10 = 0;
        while (true) {
            interfaceC0885q.n(b10.e(), 0, 10);
            b10.U(0);
            if (b10.K() != 4801587) {
                break;
            }
            b10.V(3);
            int iG = b10.G();
            i10 += iG + 10;
            interfaceC0885q.h(iG);
        }
        interfaceC0885q.e();
        interfaceC0885q.h(i10);
        int i11 = 0;
        int i12 = i10;
        while (true) {
            interfaceC0885q.n(b10.e(), 0, 7);
            b10.U(0);
            int iN = b10.N();
            if (iN == 44096 || iN == 44097) {
                i11++;
                if (i11 >= 4) {
                    return true;
                }
                int iE = AbstractC0871c.e(b10.e(), iN);
                if (iE == -1) {
                    return false;
                }
                interfaceC0885q.h(iE - 7);
            } else {
                interfaceC0885q.e();
                i12++;
                if (i12 - i10 >= 8192) {
                    return false;
                }
                interfaceC0885q.h(i12);
                i11 = 0;
            }
        }
    }

    @Override // S0.InterfaceC0884p
    public void release() {
    }
}
