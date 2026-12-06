package A1;

import S0.I;
import S0.InterfaceC0884p;
import S0.InterfaceC0885q;
import S0.L;
import S0.r;
import p191o0.B;

/* JADX INFO: loaded from: classes.dex */
public final class a implements InterfaceC0884p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B f232a = new B(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final L f233b = new L(-1, -1, "image/webp");

    @Override // S0.InterfaceC0884p
    public void a(long j10, long j11) {
        this.f233b.a(j10, j11);
    }

    @Override // S0.InterfaceC0884p
    public void b(r rVar) {
        this.f233b.b(rVar);
    }

    @Override // S0.InterfaceC0884p
    public int d(InterfaceC0885q interfaceC0885q, I i10) {
        return this.f233b.d(interfaceC0885q, i10);
    }

    @Override // S0.InterfaceC0884p
    public boolean i(InterfaceC0885q interfaceC0885q) {
        this.f232a.Q(4);
        interfaceC0885q.n(this.f232a.e(), 0, 4);
        if (this.f232a.J() != 1380533830) {
            return false;
        }
        interfaceC0885q.h(4);
        this.f232a.Q(4);
        interfaceC0885q.n(this.f232a.e(), 0, 4);
        return this.f232a.J() == 1464156752;
    }

    @Override // S0.InterfaceC0884p
    public void release() {
    }
}
