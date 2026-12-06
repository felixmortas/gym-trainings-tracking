package p322y1;

import S0.AbstractC0870b;
import S0.I;
import S0.InterfaceC0884p;
import S0.InterfaceC0885q;
import S0.J;
import S0.r;
import S0.u;
import p191o0.B;

/* JADX INFO: renamed from: y1.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2433b implements InterfaceC0884p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final u f38525d = new u() { // from class: y1.a
        @Override // S0.u
        public final InterfaceC0884p[] e() {
            return C2433b.c();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2434c f38526a = new C2434c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B f38527b = new B(2786);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f38528c;

    public static /* synthetic */ InterfaceC0884p[] c() {
        return new InterfaceC0884p[]{new C2433b()};
    }

    @Override // S0.InterfaceC0884p
    public void a(long j10, long j11) {
        this.f38528c = false;
        this.f38526a.c();
    }

    @Override // S0.InterfaceC0884p
    public void b(r rVar) {
        this.f38526a.e(rVar, new K.d(0, 1));
        rVar.r();
        rVar.j(new J.b(-9223372036854775807L));
    }

    @Override // S0.InterfaceC0884p
    public int d(InterfaceC0885q interfaceC0885q, I i10) {
        int i11 = interfaceC0885q.read(this.f38527b.e(), 0, 2786);
        if (i11 == -1) {
            return -1;
        }
        this.f38527b.U(0);
        this.f38527b.T(i11);
        if (!this.f38528c) {
            this.f38526a.f(0L, 4);
            this.f38528c = true;
        }
        this.f38526a.b(this.f38527b);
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
            interfaceC0885q.n(b10.e(), 0, 6);
            b10.U(0);
            if (b10.N() != 2935) {
                interfaceC0885q.e();
                i12++;
                if (i12 - i10 >= 8192) {
                    return false;
                }
                interfaceC0885q.h(i12);
                i11 = 0;
            } else {
                i11++;
                if (i11 >= 4) {
                    return true;
                }
                int iG2 = AbstractC0870b.g(b10.e());
                if (iG2 == -1) {
                    return false;
                }
                interfaceC0885q.h(iG2 - 6);
            }
        }
    }

    @Override // S0.InterfaceC0884p
    public void release() {
    }
}
