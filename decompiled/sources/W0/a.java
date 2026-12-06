package W0;

import S0.I;
import S0.InterfaceC0884p;
import S0.InterfaceC0885q;
import S0.L;
import S0.r;

/* JADX INFO: loaded from: classes.dex */
public final class a implements InterfaceC0884p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final L f8877a = new L(16973, 2, "image/bmp");

    @Override // S0.InterfaceC0884p
    public void a(long j10, long j11) {
        this.f8877a.a(j10, j11);
    }

    @Override // S0.InterfaceC0884p
    public void b(r rVar) {
        this.f8877a.b(rVar);
    }

    @Override // S0.InterfaceC0884p
    public int d(InterfaceC0885q interfaceC0885q, I i10) {
        return this.f8877a.d(interfaceC0885q, i10);
    }

    @Override // S0.InterfaceC0884p
    public boolean i(InterfaceC0885q interfaceC0885q) {
        return this.f8877a.i(interfaceC0885q);
    }

    @Override // S0.InterfaceC0884p
    public void release() {
    }
}
