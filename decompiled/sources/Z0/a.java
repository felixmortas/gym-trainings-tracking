package Z0;

import S0.I;
import S0.InterfaceC0884p;
import S0.InterfaceC0885q;
import S0.L;
import S0.r;
import p191o0.B;

/* JADX INFO: loaded from: classes.dex */
public final class a implements InterfaceC0884p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B f9966a = new B(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final L f9967b = new L(-1, -1, "image/heif");

    private boolean c(InterfaceC0885q interfaceC0885q, int i10) {
        this.f9966a.Q(4);
        interfaceC0885q.n(this.f9966a.e(), 0, 4);
        return this.f9966a.J() == ((long) i10);
    }

    @Override // S0.InterfaceC0884p
    public void a(long j10, long j11) {
        this.f9967b.a(j10, j11);
    }

    @Override // S0.InterfaceC0884p
    public void b(r rVar) {
        this.f9967b.b(rVar);
    }

    @Override // S0.InterfaceC0884p
    public int d(InterfaceC0885q interfaceC0885q, I i10) {
        return this.f9967b.d(interfaceC0885q, i10);
    }

    @Override // S0.InterfaceC0884p
    public boolean i(InterfaceC0885q interfaceC0885q) {
        interfaceC0885q.h(4);
        return c(interfaceC0885q, 1718909296) && c(interfaceC0885q, 1751476579);
    }

    @Override // S0.InterfaceC0884p
    public void release() {
    }
}
