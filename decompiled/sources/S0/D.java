package S0;

import java.io.EOFException;

/* JADX INFO: loaded from: classes.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p191o0.B f6582a = new p191o0.B(10);

    public p152l0.A a(InterfaceC0885q interfaceC0885q, g1.h.a aVar) throws Throwable {
        p152l0.A aE = null;
        int i10 = 0;
        while (true) {
            try {
                interfaceC0885q.n(this.f6582a.e(), 0, 10);
                this.f6582a.U(0);
                if (this.f6582a.K() != 4801587) {
                    break;
                }
                this.f6582a.V(3);
                int iG = this.f6582a.G();
                int i11 = iG + 10;
                if (aE == null) {
                    byte[] bArr = new byte[i11];
                    System.arraycopy(this.f6582a.e(), 0, bArr, 0, 10);
                    interfaceC0885q.n(bArr, 10, iG);
                    aE = new p086g1.h(aVar).e(bArr, i11);
                } else {
                    interfaceC0885q.h(iG);
                }
                i10 += i11;
            } catch (EOFException unused) {
            }
        }
        interfaceC0885q.e();
        interfaceC0885q.h(i10);
        return aE;
    }
}
