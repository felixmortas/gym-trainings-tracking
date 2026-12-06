package p341z7;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b[] f39206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f39207b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f39208c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f39209d;

    a(int i10, int i11) {
        b[] bVarArr = new b[i10];
        this.f39206a = bVarArr;
        int length = bVarArr.length;
        for (int i12 = 0; i12 < length; i12++) {
            this.f39206a[i12] = new b(((i11 + 4) * 17) + 1);
        }
        this.f39209d = i11 * 17;
        this.f39208c = i10;
        this.f39207b = -1;
    }

    b a() {
        return this.f39206a[this.f39207b];
    }

    public byte[][] b(int i10, int i11) {
        byte[][] bArr = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, this.f39208c * i11, this.f39209d * i10);
        int i12 = this.f39208c * i11;
        for (int i13 = 0; i13 < i12; i13++) {
            bArr[(i12 - i13) - 1] = this.f39206a[i13 / i11].b(i10);
        }
        return bArr;
    }

    void c() {
        this.f39207b++;
    }
}
