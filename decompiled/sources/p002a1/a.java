package p002a1;

import S0.I;
import S0.InterfaceC0884p;
import S0.InterfaceC0885q;
import S0.L;
import S0.r;

/* JADX INFO: loaded from: classes.dex */
public final class a implements InterfaceC0884p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0884p f10196a;

    public a(int i10) {
        if ((i10 & 1) != 0) {
            this.f10196a = new L(65496, 2, "image/jpeg");
        } else {
            this.f10196a = new b();
        }
    }

    @Override // S0.InterfaceC0884p
    public void a(long j10, long j11) {
        this.f10196a.a(j10, j11);
    }

    @Override // S0.InterfaceC0884p
    public void b(r rVar) {
        this.f10196a.b(rVar);
    }

    @Override // S0.InterfaceC0884p
    public int d(InterfaceC0885q interfaceC0885q, I i10) {
        return this.f10196a.d(interfaceC0885q, i10);
    }

    @Override // S0.InterfaceC0884p
    public boolean i(InterfaceC0885q interfaceC0885q) {
        return this.f10196a.i(interfaceC0885q);
    }

    @Override // S0.InterfaceC0884p
    public void release() {
        this.f10196a.release();
    }
}
