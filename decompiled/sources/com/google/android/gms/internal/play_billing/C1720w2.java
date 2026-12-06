package com.google.android.gms.internal.play_billing;

import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.w2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1720w2 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final C1720w2 f21824f = new C1720w2(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f21825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f21826b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f21827c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f21828d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f21829e;

    private C1720w2(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.f21825a = i10;
        this.f21826b = iArr;
        this.f21827c = objArr;
        this.f21829e = z10;
    }

    public static C1720w2 c() {
        return f21824f;
    }

    static C1720w2 e(C1720w2 c1720w2, C1720w2 c1720w3) {
        int i10 = c1720w2.f21825a + c1720w3.f21825a;
        int[] iArrCopyOf = Arrays.copyOf(c1720w2.f21826b, i10);
        System.arraycopy(c1720w3.f21826b, 0, iArrCopyOf, c1720w2.f21825a, c1720w3.f21825a);
        Object[] objArrCopyOf = Arrays.copyOf(c1720w2.f21827c, i10);
        System.arraycopy(c1720w3.f21827c, 0, objArrCopyOf, c1720w2.f21825a, c1720w3.f21825a);
        return new C1720w2(i10, iArrCopyOf, objArrCopyOf, true);
    }

    static C1720w2 f() {
        return new C1720w2(0, new int[8], new Object[8], true);
    }

    private final void l(int i10) {
        int[] iArr = this.f21826b;
        if (i10 > iArr.length) {
            int i11 = this.f21825a;
            int i12 = i11 + (i11 / 2);
            if (i12 >= i10) {
                i10 = i12;
            }
            if (i10 < 8) {
                i10 = 8;
            }
            this.f21826b = Arrays.copyOf(iArr, i10);
            this.f21827c = Arrays.copyOf(this.f21827c, i10);
        }
    }

    public final int a() {
        int iC;
        int iD;
        int iC2;
        int i10 = this.f21828d;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f21825a; i12++) {
            int i13 = this.f21826b[i12];
            int i14 = i13 >>> 3;
            int i15 = i13 & 7;
            if (i15 != 0) {
                if (i15 == 1) {
                    ((Long) this.f21827c[i12]).getClass();
                    iC2 = AbstractC1715v1.c(i14 << 3) + 8;
                } else if (i15 == 2) {
                    int i16 = i14 << 3;
                    AbstractC1681o1 abstractC1681o1 = (AbstractC1681o1) this.f21827c[i12];
                    int iC3 = AbstractC1715v1.c(i16);
                    int iE = abstractC1681o1.e();
                    iC2 = iC3 + AbstractC1715v1.c(iE) + iE;
                } else if (i15 == 3) {
                    int iC4 = AbstractC1715v1.c(i14 << 3);
                    iC = iC4 + iC4;
                    iD = ((C1720w2) this.f21827c[i12]).a();
                } else {
                    if (i15 != 5) {
                        throw new IllegalStateException(new Q1("Protocol message tag had invalid wire type."));
                    }
                    ((Integer) this.f21827c[i12]).getClass();
                    iC2 = AbstractC1715v1.c(i14 << 3) + 4;
                }
                i11 += iC2;
            } else {
                int i17 = i14 << 3;
                long jLongValue = ((Long) this.f21827c[i12]).longValue();
                iC = AbstractC1715v1.c(i17);
                iD = AbstractC1715v1.d(jLongValue);
            }
            iC2 = iC + iD;
            i11 += iC2;
        }
        this.f21828d = i11;
        return i11;
    }

    public final int b() {
        int i10 = this.f21828d;
        if (i10 != -1) {
            return i10;
        }
        int iC = 0;
        for (int i11 = 0; i11 < this.f21825a; i11++) {
            int i12 = this.f21826b[i11] >>> 3;
            AbstractC1681o1 abstractC1681o1 = (AbstractC1681o1) this.f21827c[i11];
            int iC2 = AbstractC1715v1.c(8);
            int iC3 = AbstractC1715v1.c(16) + AbstractC1715v1.c(i12);
            int iC4 = AbstractC1715v1.c(24);
            int iE = abstractC1681o1.e();
            iC += iC2 + iC2 + iC3 + iC4 + AbstractC1715v1.c(iE) + iE;
        }
        this.f21828d = iC;
        return iC;
    }

    final C1720w2 d(C1720w2 c1720w2) {
        if (c1720w2.equals(f21824f)) {
            return this;
        }
        g();
        int i10 = this.f21825a + c1720w2.f21825a;
        l(i10);
        System.arraycopy(c1720w2.f21826b, 0, this.f21826b, this.f21825a, c1720w2.f21825a);
        System.arraycopy(c1720w2.f21827c, 0, this.f21827c, this.f21825a, c1720w2.f21825a);
        this.f21825a = i10;
        return this;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C1720w2)) {
            return false;
        }
        C1720w2 c1720w2 = (C1720w2) obj;
        int i10 = this.f21825a;
        if (i10 == c1720w2.f21825a) {
            int[] iArr = this.f21826b;
            int[] iArr2 = c1720w2.f21826b;
            for (int i11 = 0; i11 < i10; i11++) {
                if (iArr[i11] == iArr2[i11]) {
                }
            }
            Object[] objArr = this.f21827c;
            Object[] objArr2 = c1720w2.f21827c;
            int i12 = this.f21825a;
            for (int i13 = 0; i13 < i12; i13++) {
                if (objArr[i13].equals(objArr2[i13])) {
                }
            }
            return true;
        }
        return false;
    }

    final void g() {
        if (!this.f21829e) {
            throw new UnsupportedOperationException();
        }
    }

    public final void h() {
        if (this.f21829e) {
            this.f21829e = false;
        }
    }

    public final int hashCode() {
        int i10 = this.f21825a;
        int i11 = i10 + 527;
        int[] iArr = this.f21826b;
        int iHashCode = 17;
        int i12 = 17;
        for (int i13 = 0; i13 < i10; i13++) {
            i12 = (i12 * 31) + iArr[i13];
        }
        int i14 = ((i11 * 31) + i12) * 31;
        Object[] objArr = this.f21827c;
        int i15 = this.f21825a;
        for (int i16 = 0; i16 < i15; i16++) {
            iHashCode = (iHashCode * 31) + objArr[i16].hashCode();
        }
        return i14 + iHashCode;
    }

    final void i(StringBuilder sb2, int i10) {
        for (int i11 = 0; i11 < this.f21825a; i11++) {
            AbstractC1647h2.b(sb2, i10, String.valueOf(this.f21826b[i11] >>> 3), this.f21827c[i11]);
        }
    }

    final void j(int i10, Object obj) {
        g();
        l(this.f21825a + 1);
        int[] iArr = this.f21826b;
        int i11 = this.f21825a;
        iArr[i11] = i10;
        this.f21827c[i11] = obj;
        this.f21825a = i11 + 1;
    }

    public final void k(G2 g10) {
        if (this.f21825a != 0) {
            for (int i10 = 0; i10 < this.f21825a; i10++) {
                int i11 = this.f21826b[i10];
                Object obj = this.f21827c[i10];
                int i12 = i11 & 7;
                int i13 = i11 >>> 3;
                if (i12 == 0) {
                    g10.f(i13, ((Long) obj).longValue());
                } else if (i12 == 1) {
                    g10.H(i13, ((Long) obj).longValue());
                } else if (i12 == 2) {
                    g10.e(i13, (AbstractC1681o1) obj);
                } else if (i12 == 3) {
                    g10.s(i13);
                    ((C1720w2) obj).k(g10);
                    g10.r(i13);
                } else {
                    if (i12 != 5) {
                        throw new RuntimeException(new Q1("Protocol message tag had invalid wire type."));
                    }
                    g10.v(i13, ((Integer) obj).intValue());
                }
            }
        }
    }
}
