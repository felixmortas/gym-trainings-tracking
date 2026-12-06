package P5;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class A extends z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f5730b;

    A(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.f5730b = bArr;
    }

    @Override // P5.z
    final byte[] i0() {
        return this.f5730b;
    }
}
