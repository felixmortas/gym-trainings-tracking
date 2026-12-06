package Oa;

import Ma.AbstractC0816d;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
final class n extends Ma.o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f5551b;

    private n(byte[] bArr) {
        super(e(bArr));
        this.f5551b = bArr;
    }

    private static int e(byte[] bArr) {
        return Ua.a.f8519g.e() + AbstractC0816d.c(bArr);
    }

    static Ma.o f(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr);
        return new n(bArr);
    }

    @Override // Ma.AbstractC0818f
    public void d(Ma.w wVar) {
        wVar.R0(Ua.a.f8519g, this.f5551b);
    }
}
