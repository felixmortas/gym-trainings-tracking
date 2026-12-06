package E0;

import java.nio.ByteBuffer;
import p191o0.AbstractC2240a;

/* JADX INFO: renamed from: E0.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0742h extends p269u0.f {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f1745j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f1746k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f1747l;

    public C0742h() {
        super(2);
        this.f1747l = 32;
    }

    private boolean y(p269u0.f fVar) {
        ByteBuffer byteBuffer;
        if (!C()) {
            return true;
        }
        if (this.f1746k >= this.f1747l) {
            return false;
        }
        ByteBuffer byteBuffer2 = fVar.f36089d;
        return byteBuffer2 == null || (byteBuffer = this.f36089d) == null || byteBuffer.position() + byteBuffer2.remaining() <= 3072000;
    }

    public long A() {
        return this.f1745j;
    }

    public int B() {
        return this.f1746k;
    }

    public boolean C() {
        return this.f1746k > 0;
    }

    public void D(int i10) {
        AbstractC2240a.a(i10 > 0);
        this.f1747l = i10;
    }

    @Override // p269u0.f, p269u0.a
    public void g() {
        super.g();
        this.f1746k = 0;
    }

    public boolean x(p269u0.f fVar) {
        AbstractC2240a.a(!fVar.t());
        AbstractC2240a.a(!fVar.i());
        AbstractC2240a.a(!fVar.k());
        if (!y(fVar)) {
            return false;
        }
        int i10 = this.f1746k;
        this.f1746k = i10 + 1;
        if (i10 == 0) {
            this.f36091f = fVar.f36091f;
            if (fVar.m()) {
                p(1);
            }
        }
        ByteBuffer byteBuffer = fVar.f36089d;
        if (byteBuffer != null) {
            r(byteBuffer.remaining());
            this.f36089d.put(byteBuffer);
        }
        this.f1745j = fVar.f36091f;
        return true;
    }

    public long z() {
        return this.f36091f;
    }
}
