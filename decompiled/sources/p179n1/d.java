package p179n1;

import S0.I;
import S0.InterfaceC0884p;
import S0.InterfaceC0885q;
import S0.O;
import S0.r;
import S0.u;
import p152l0.C;
import p191o0.AbstractC2240a;
import p191o0.B;

/* JADX INFO: loaded from: classes.dex */
public class d implements InterfaceC0884p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final u f32414d = new u() { // from class: n1.c
        @Override // S0.u
        public final InterfaceC0884p[] e() {
            return d.c();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private r f32415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private i f32416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f32417c;

    public static /* synthetic */ InterfaceC0884p[] c() {
        return new InterfaceC0884p[]{new d()};
    }

    private static B e(B b10) {
        b10.U(0);
        return b10;
    }

    private boolean g(InterfaceC0885q interfaceC0885q) {
        f fVar = new f();
        if (fVar.a(interfaceC0885q, true) && (fVar.f32424b & 2) == 2) {
            int iMin = Math.min(fVar.f32431i, 8);
            B b10 = new B(iMin);
            interfaceC0885q.n(b10.e(), 0, iMin);
            if (b.p(e(b10))) {
                this.f32416b = new b();
            } else if (j.r(e(b10))) {
                this.f32416b = new j();
            } else if (h.o(e(b10))) {
                this.f32416b = new h();
            }
            return true;
        }
        return false;
    }

    @Override // S0.InterfaceC0884p
    public void a(long j10, long j11) {
        i iVar = this.f32416b;
        if (iVar != null) {
            iVar.m(j10, j11);
        }
    }

    @Override // S0.InterfaceC0884p
    public void b(r rVar) {
        this.f32415a = rVar;
    }

    @Override // S0.InterfaceC0884p
    public int d(InterfaceC0885q interfaceC0885q, I i10) throws C {
        AbstractC2240a.i(this.f32415a);
        if (this.f32416b == null) {
            if (!g(interfaceC0885q)) {
                throw C.a("Failed to determine bitstream type", null);
            }
            interfaceC0885q.e();
        }
        if (!this.f32417c) {
            O oB = this.f32415a.b(0, 1);
            this.f32415a.r();
            this.f32416b.d(this.f32415a, oB);
            this.f32417c = true;
        }
        return this.f32416b.g(interfaceC0885q, i10);
    }

    @Override // S0.InterfaceC0884p
    public boolean i(InterfaceC0885q interfaceC0885q) {
        try {
            return g(interfaceC0885q);
        } catch (C unused) {
            return false;
        }
    }

    @Override // S0.InterfaceC0884p
    public void release() {
    }
}
