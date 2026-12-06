package p322y1;

import S0.O;
import p152l0.C2212t;
import p191o0.AbstractC2240a;
import p191o0.B;
import p191o0.q;

/* JADX INFO: loaded from: classes.dex */
public final class r implements InterfaceC2444m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private O f38746b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f38747c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f38749e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f38750f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B f38745a = new B(10);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f38748d = -9223372036854775807L;

    @Override // p322y1.InterfaceC2444m
    public void b(B b10) {
        AbstractC2240a.i(this.f38746b);
        if (this.f38747c) {
            int iA = b10.a();
            int i10 = this.f38750f;
            if (i10 < 10) {
                int iMin = Math.min(iA, 10 - i10);
                System.arraycopy(b10.e(), b10.f(), this.f38745a.e(), this.f38750f, iMin);
                if (this.f38750f + iMin == 10) {
                    this.f38745a.U(0);
                    if (73 != this.f38745a.H() || 68 != this.f38745a.H() || 51 != this.f38745a.H()) {
                        q.h("Id3Reader", "Discarding invalid ID3 tag");
                        this.f38747c = false;
                        return;
                    } else {
                        this.f38745a.V(3);
                        this.f38749e = this.f38745a.G() + 10;
                    }
                }
            }
            int iMin2 = Math.min(iA, this.f38749e - this.f38750f);
            this.f38746b.c(b10, iMin2);
            this.f38750f += iMin2;
        }
    }

    @Override // p322y1.InterfaceC2444m
    public void c() {
        this.f38747c = false;
        this.f38748d = -9223372036854775807L;
    }

    @Override // p322y1.InterfaceC2444m
    public void d(boolean z10) {
        int i10;
        AbstractC2240a.i(this.f38746b);
        if (this.f38747c && (i10 = this.f38749e) != 0 && this.f38750f == i10) {
            AbstractC2240a.g(this.f38748d != -9223372036854775807L);
            this.f38746b.a(this.f38748d, 1, this.f38749e, 0, null);
            this.f38747c = false;
        }
    }

    @Override // p322y1.InterfaceC2444m
    public void e(S0.r rVar, K.d dVar) {
        dVar.a();
        O oB = rVar.b(dVar.c(), 5);
        this.f38746b = oB;
        oB.d(new C2212t.b().a0(dVar.b()).o0("application/id3").K());
    }

    @Override // p322y1.InterfaceC2444m
    public void f(long j10, int i10) {
        if ((i10 & 4) == 0) {
            return;
        }
        this.f38747c = true;
        this.f38748d = j10;
        this.f38749e = 0;
        this.f38750f = 0;
    }
}
