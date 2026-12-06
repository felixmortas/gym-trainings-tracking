package C7;

import java.lang.reflect.Array;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[][] f1337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f1338b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f1339c;

    public b(int i10, int i11) {
        this.f1337a = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i11, i10);
        this.f1338b = i10;
        this.f1339c = i11;
    }

    public void a(byte b10) {
        for (byte[] bArr : this.f1337a) {
            Arrays.fill(bArr, b10);
        }
    }

    public byte b(int i10, int i11) {
        return this.f1337a[i11][i10];
    }

    public byte[][] c() {
        return this.f1337a;
    }

    public int d() {
        return this.f1339c;
    }

    public int e() {
        return this.f1338b;
    }

    public void f(int i10, int i11, int i12) {
        this.f1337a[i11][i10] = (byte) i12;
    }

    public void g(int i10, int i11, boolean z10) {
        this.f1337a[i11][i10] = z10 ? (byte) 1 : (byte) 0;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder((this.f1338b * 2 * this.f1339c) + 2);
        for (int i10 = 0; i10 < this.f1339c; i10++) {
            byte[] bArr = this.f1337a[i10];
            for (int i11 = 0; i11 < this.f1338b; i11++) {
                byte b10 = bArr[i11];
                if (b10 == 0) {
                    sb2.append(" 0");
                } else if (b10 != 1) {
                    sb2.append("  ");
                } else {
                    sb2.append(" 1");
                }
            }
            sb2.append('\n');
        }
        return sb2.toString();
    }
}
