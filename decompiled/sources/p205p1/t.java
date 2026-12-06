package p205p1;

import S0.I;
import S0.InterfaceC0884p;
import S0.InterfaceC0885q;
import S0.r;

/* JADX INFO: loaded from: classes.dex */
public class t implements InterfaceC0884p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0884p f33613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s.a f33614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private u f33615c;

    public t(InterfaceC0884p interfaceC0884p, s.a aVar) {
        this.f33613a = interfaceC0884p;
        this.f33614b = aVar;
    }

    @Override // S0.InterfaceC0884p
    public void a(long j10, long j11) {
        u uVar = this.f33615c;
        if (uVar != null) {
            uVar.a();
        }
        this.f33613a.a(j10, j11);
    }

    @Override // S0.InterfaceC0884p
    public void b(r rVar) {
        u uVar = new u(rVar, this.f33614b);
        this.f33615c = uVar;
        this.f33613a.b(uVar);
    }

    @Override // S0.InterfaceC0884p
    public int d(InterfaceC0885q interfaceC0885q, I i10) {
        return this.f33613a.d(interfaceC0885q, i10);
    }

    @Override // S0.InterfaceC0884p
    public InterfaceC0884p f() {
        return this.f33613a;
    }

    @Override // S0.InterfaceC0884p
    public boolean i(InterfaceC0885q interfaceC0885q) {
        return this.f33613a.i(interfaceC0885q);
    }

    @Override // S0.InterfaceC0884p
    public void release() {
        this.f33613a.release();
    }
}
