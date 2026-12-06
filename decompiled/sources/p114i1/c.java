package p114i1;

import java.nio.ByteBuffer;
import p016b1.b;
import p191o0.A;
import p191o0.B;
import p191o0.H;

/* JADX INFO: loaded from: classes.dex */
public final class c extends p016b1.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B f29447a = new B();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final A f29448b = new A();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private H f29449c;

    @Override // p016b1.c
    protected p152l0.A b(b bVar, ByteBuffer byteBuffer) {
        l0.A.b eVar;
        H h10 = this.f29449c;
        if (h10 == null || bVar.f16821j != h10.f()) {
            H h11 = new H(bVar.f36091f);
            this.f29449c = h11;
            h11.a(bVar.f36091f - bVar.f16821j);
        }
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        this.f29447a.S(bArrArray, iLimit);
        this.f29448b.o(bArrArray, iLimit);
        this.f29448b.r(39);
        long jH = (((long) this.f29448b.h(1)) << 32) | ((long) this.f29448b.h(32));
        this.f29448b.r(20);
        int iH = this.f29448b.h(12);
        int iH2 = this.f29448b.h(8);
        this.f29447a.V(14);
        if (iH2 == 0) {
            eVar = new e();
        } else if (iH2 == 255) {
            eVar = a.d(this.f29447a, iH, jH);
        } else if (iH2 == 4) {
            eVar = f.d(this.f29447a);
        } else if (iH2 != 5) {
            eVar = iH2 != 6 ? null : g.d(this.f29447a, jH, this.f29449c);
        } else {
            eVar = d.d(this.f29447a, jH, this.f29449c);
        }
        return eVar == null ? new p152l0.A(new l0.A.b[0]) : new p152l0.A(eVar);
    }
}
