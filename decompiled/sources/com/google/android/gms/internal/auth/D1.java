package com.google.android.gms.internal.auth;

/* JADX INFO: loaded from: classes2.dex */
abstract class D1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final B1 f21104a;

    static {
        if (z1.u() && z1.v()) {
            int i10 = AbstractC1545c0.f21205a;
        }
        f21104a = new C1();
    }

    static /* bridge */ /* synthetic */ int a(byte[] bArr, int i10, int i11) {
        byte b10 = bArr[i10 - 1];
        int i12 = i11 - i10;
        if (i12 == 0) {
            if (b10 > -12) {
                return -1;
            }
            return b10;
        }
        if (i12 == 1) {
            byte b11 = bArr[i10];
            if (b10 > -12 || b11 > -65) {
                return -1;
            }
            return (b11 << 8) ^ b10;
        }
        if (i12 != 2) {
            throw new AssertionError();
        }
        byte b12 = bArr[i10];
        byte b13 = bArr[i10 + 1];
        if (b10 > -12 || b12 > -65 || b13 > -65) {
            return -1;
        }
        return (b13 << 16) ^ ((b12 << 8) ^ b10);
    }

    static String b(byte[] bArr, int i10, int i11) throws G0 {
        int length = bArr.length;
        if ((i10 | i11 | ((length - i10) - i11)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(i10), Integer.valueOf(i11)));
        }
        int i12 = i10 + i11;
        char[] cArr = new char[i11];
        int i13 = 0;
        while (i10 < i12) {
            byte b10 = bArr[i10];
            if (!A1.d(b10)) {
                break;
            }
            i10++;
            cArr[i13] = (char) b10;
            i13++;
        }
        int i14 = i13;
        while (i10 < i12) {
            int i15 = i10 + 1;
            byte b11 = bArr[i10];
            if (A1.d(b11)) {
                cArr[i14] = (char) b11;
                i14++;
                i10 = i15;
                while (i10 < i12) {
                    byte b12 = bArr[i10];
                    if (!A1.d(b12)) {
                        break;
                    }
                    i10++;
                    cArr[i14] = (char) b12;
                    i14++;
                }
            } else if (b11 < -32) {
                if (i15 >= i12) {
                    throw G0.b();
                }
                i10 += 2;
                A1.c(b11, bArr[i15], cArr, i14);
                i14++;
            } else if (b11 < -16) {
                if (i15 >= i12 - 1) {
                    throw G0.b();
                }
                int i16 = i10 + 2;
                i10 += 3;
                A1.b(b11, bArr[i15], bArr[i16], cArr, i14);
                i14++;
            } else {
                if (i15 >= i12 - 2) {
                    throw G0.b();
                }
                int i17 = i10 + 2;
                int i18 = i10 + 3;
                i10 += 4;
                A1.a(b11, bArr[i15], bArr[i17], bArr[i18], cArr, i14);
                i14 += 2;
            }
        }
        return new String(cArr, 0, i14);
    }

    static boolean c(byte[] bArr) {
        return f21104a.b(bArr, 0, bArr.length);
    }

    static boolean d(byte[] bArr, int i10, int i11) {
        return f21104a.b(bArr, i10, i11);
    }
}
