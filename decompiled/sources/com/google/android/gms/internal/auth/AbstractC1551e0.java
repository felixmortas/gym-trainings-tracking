package com.google.android.gms.internal.auth;

/* JADX INFO: renamed from: com.google.android.gms.internal.auth.e0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC1551e0 {
    static int a(byte[] bArr, int i10, C1548d0 c1548d0) {
        int iJ = j(bArr, i10, c1548d0);
        int i11 = c1548d0.f21207a;
        if (i11 < 0) {
            throw G0.c();
        }
        if (i11 > bArr.length - iJ) {
            throw G0.f();
        }
        if (i11 == 0) {
            c1548d0.f21209c = AbstractC1584p0.f21319b;
            return iJ;
        }
        c1548d0.f21209c = AbstractC1584p0.n(bArr, iJ, i11);
        return iJ + i11;
    }

    static int b(byte[] bArr, int i10) {
        return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    static int c(InterfaceC1567j1 interfaceC1567j1, byte[] bArr, int i10, int i11, int i12, C1548d0 c1548d0) {
        C1543b1 c1543b1 = (C1543b1) interfaceC1567j1;
        Object objL = c1543b1.l();
        int iR = c1543b1.r(objL, bArr, i10, i11, i12, c1548d0);
        c1543b1.c(objL);
        c1548d0.f21209c = objL;
        return iR;
    }

    static int d(InterfaceC1567j1 interfaceC1567j1, byte[] bArr, int i10, int i11, C1548d0 c1548d0) {
        int iK = i10 + 1;
        int i12 = bArr[i10];
        if (i12 < 0) {
            iK = k(i12, bArr, iK, c1548d0);
            i12 = c1548d0.f21207a;
        }
        int i13 = iK;
        if (i12 < 0 || i12 > i11 - i13) {
            throw G0.f();
        }
        Object objL = interfaceC1567j1.l();
        int i14 = i13 + i12;
        interfaceC1567j1.e(objL, bArr, i13, i14, c1548d0);
        interfaceC1567j1.c(objL);
        c1548d0.f21209c = objL;
        return i14;
    }

    static int e(InterfaceC1567j1 interfaceC1567j1, int i10, byte[] bArr, int i11, int i12, D0 d10, C1548d0 c1548d0) {
        int iD = d(interfaceC1567j1, bArr, i11, i12, c1548d0);
        d10.add(c1548d0.f21209c);
        while (iD < i12) {
            int iJ = j(bArr, iD, c1548d0);
            if (i10 != c1548d0.f21207a) {
                break;
            }
            iD = d(interfaceC1567j1, bArr, iJ, i12, c1548d0);
            d10.add(c1548d0.f21209c);
        }
        return iD;
    }

    static int f(byte[] bArr, int i10, D0 d10, C1548d0 c1548d0) {
        android.support.v4.media.session.b.a(d10);
        int iJ = j(bArr, i10, c1548d0);
        int i11 = c1548d0.f21207a + iJ;
        if (iJ < i11) {
            j(bArr, iJ, c1548d0);
            throw null;
        }
        if (iJ == i11) {
            return iJ;
        }
        throw G0.f();
    }

    static int g(byte[] bArr, int i10, C1548d0 c1548d0) {
        int iJ = j(bArr, i10, c1548d0);
        int i11 = c1548d0.f21207a;
        if (i11 < 0) {
            throw G0.c();
        }
        if (i11 == 0) {
            c1548d0.f21209c = "";
            return iJ;
        }
        c1548d0.f21209c = new String(bArr, iJ, i11, E0.f21106b);
        return iJ + i11;
    }

    static int h(byte[] bArr, int i10, C1548d0 c1548d0) {
        int iJ = j(bArr, i10, c1548d0);
        int i11 = c1548d0.f21207a;
        if (i11 < 0) {
            throw G0.c();
        }
        if (i11 == 0) {
            c1548d0.f21209c = "";
            return iJ;
        }
        c1548d0.f21209c = D1.b(bArr, iJ, i11);
        return iJ + i11;
    }

    static int i(int i10, byte[] bArr, int i11, int i12, C1585p1 c1585p1, C1548d0 c1548d0) {
        if ((i10 >>> 3) == 0) {
            throw G0.a();
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            int iM = m(bArr, i11, c1548d0);
            c1585p1.f(i10, Long.valueOf(c1548d0.f21208b));
            return iM;
        }
        if (i13 == 1) {
            c1585p1.f(i10, Long.valueOf(n(bArr, i11)));
            return i11 + 8;
        }
        if (i13 == 2) {
            int iJ = j(bArr, i11, c1548d0);
            int i14 = c1548d0.f21207a;
            if (i14 < 0) {
                throw G0.c();
            }
            if (i14 > bArr.length - iJ) {
                throw G0.f();
            }
            if (i14 == 0) {
                c1585p1.f(i10, AbstractC1584p0.f21319b);
            } else {
                c1585p1.f(i10, AbstractC1584p0.n(bArr, iJ, i14));
            }
            return iJ + i14;
        }
        if (i13 != 3) {
            if (i13 != 5) {
                throw G0.a();
            }
            c1585p1.f(i10, Integer.valueOf(b(bArr, i11)));
            return i11 + 4;
        }
        int i15 = (i10 & (-8)) | 4;
        C1585p1 c1585p1C = C1585p1.c();
        int i16 = 0;
        while (i11 < i12) {
            int iJ2 = j(bArr, i11, c1548d0);
            i16 = c1548d0.f21207a;
            if (i16 == i15) {
                i11 = iJ2;
                break;
            }
            i11 = i(i16, bArr, iJ2, i12, c1585p1C, c1548d0);
        }
        if (i11 > i12 || i16 != i15) {
            throw G0.d();
        }
        c1585p1.f(i10, c1585p1C);
        return i11;
    }

    static int j(byte[] bArr, int i10, C1548d0 c1548d0) {
        int i11 = i10 + 1;
        byte b10 = bArr[i10];
        if (b10 < 0) {
            return k(b10, bArr, i11, c1548d0);
        }
        c1548d0.f21207a = b10;
        return i11;
    }

    static int k(int i10, byte[] bArr, int i11, C1548d0 c1548d0) {
        int i12 = i10 & 127;
        int i13 = i11 + 1;
        byte b10 = bArr[i11];
        if (b10 >= 0) {
            c1548d0.f21207a = i12 | (b10 << 7);
            return i13;
        }
        int i14 = i12 | ((b10 & 127) << 7);
        int i15 = i11 + 2;
        byte b11 = bArr[i13];
        if (b11 >= 0) {
            c1548d0.f21207a = i14 | (b11 << 14);
            return i15;
        }
        int i16 = i14 | ((b11 & 127) << 14);
        int i17 = i11 + 3;
        byte b12 = bArr[i15];
        if (b12 >= 0) {
            c1548d0.f21207a = i16 | (b12 << 21);
            return i17;
        }
        int i18 = i16 | ((b12 & 127) << 21);
        int i19 = i11 + 4;
        byte b13 = bArr[i17];
        if (b13 >= 0) {
            c1548d0.f21207a = i18 | (b13 << 28);
            return i19;
        }
        int i20 = i18 | ((b13 & 127) << 28);
        while (true) {
            int i21 = i19 + 1;
            if (bArr[i19] >= 0) {
                c1548d0.f21207a = i20;
                return i21;
            }
            i19 = i21;
        }
    }

    static int l(int i10, byte[] bArr, int i11, int i12, D0 d10, C1548d0 c1548d0) {
        android.support.v4.media.session.b.a(d10);
        j(bArr, i11, c1548d0);
        int i13 = c1548d0.f21207a;
        throw null;
    }

    static int m(byte[] bArr, int i10, C1548d0 c1548d0) {
        int i11 = i10 + 1;
        long j10 = bArr[i10];
        if (j10 >= 0) {
            c1548d0.f21208b = j10;
            return i11;
        }
        int i12 = i10 + 2;
        byte b10 = bArr[i11];
        long j11 = (j10 & 127) | (((long) (b10 & 127)) << 7);
        int i13 = 7;
        while (b10 < 0) {
            int i14 = i12 + 1;
            byte b11 = bArr[i12];
            i13 += 7;
            j11 |= ((long) (b11 & 127)) << i13;
            b10 = b11;
            i12 = i14;
        }
        c1548d0.f21208b = j11;
        return i12;
    }

    static long n(byte[] bArr, int i10) {
        return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
    }
}
