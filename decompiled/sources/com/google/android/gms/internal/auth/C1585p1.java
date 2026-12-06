package com.google.android.gms.internal.auth;

import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.gms.internal.auth.p1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1585p1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final C1585p1 f21323e = new C1585p1(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f21324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f21325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f21326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f21327d;

    private C1585p1(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.f21324a = i10;
        this.f21325b = iArr;
        this.f21326c = objArr;
        this.f21327d = z10;
    }

    public static C1585p1 a() {
        return f21323e;
    }

    static C1585p1 b(C1585p1 c1585p1, C1585p1 c1585p2) {
        int i10 = c1585p1.f21324a + c1585p2.f21324a;
        int[] iArrCopyOf = Arrays.copyOf(c1585p1.f21325b, i10);
        System.arraycopy(c1585p2.f21325b, 0, iArrCopyOf, c1585p1.f21324a, c1585p2.f21324a);
        Object[] objArrCopyOf = Arrays.copyOf(c1585p1.f21326c, i10);
        System.arraycopy(c1585p2.f21326c, 0, objArrCopyOf, c1585p1.f21324a, c1585p2.f21324a);
        return new C1585p1(i10, iArrCopyOf, objArrCopyOf, true);
    }

    static C1585p1 c() {
        return new C1585p1(0, new int[8], new Object[8], true);
    }

    public final void d() {
        this.f21327d = false;
    }

    final void e(StringBuilder sb2, int i10) {
        for (int i11 = 0; i11 < this.f21324a; i11++) {
            AbstractC1540a1.b(sb2, i10, String.valueOf(this.f21325b[i11] >>> 3), this.f21326c[i11]);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C1585p1)) {
            return false;
        }
        C1585p1 c1585p1 = (C1585p1) obj;
        int i10 = this.f21324a;
        if (i10 == c1585p1.f21324a) {
            int[] iArr = this.f21325b;
            int[] iArr2 = c1585p1.f21325b;
            for (int i11 = 0; i11 < i10; i11++) {
                if (iArr[i11] == iArr2[i11]) {
                }
            }
            Object[] objArr = this.f21326c;
            Object[] objArr2 = c1585p1.f21326c;
            int i12 = this.f21324a;
            for (int i13 = 0; i13 < i12; i13++) {
                if (objArr[i13].equals(objArr2[i13])) {
                }
            }
            return true;
        }
        return false;
    }

    final void f(int i10, Object obj) {
        if (!this.f21327d) {
            throw new UnsupportedOperationException();
        }
        int i11 = this.f21324a;
        int[] iArr = this.f21325b;
        if (i11 == iArr.length) {
            int i12 = i11 + (i11 < 4 ? 8 : i11 >> 1);
            this.f21325b = Arrays.copyOf(iArr, i12);
            this.f21326c = Arrays.copyOf(this.f21326c, i12);
        }
        int[] iArr2 = this.f21325b;
        int i13 = this.f21324a;
        iArr2[i13] = i10;
        this.f21326c[i13] = obj;
        this.f21324a = i13 + 1;
    }

    public final int hashCode() {
        int i10 = this.f21324a;
        int i11 = (i10 + 527) * 31;
        int[] iArr = this.f21325b;
        int iHashCode = 17;
        int i12 = 17;
        for (int i13 = 0; i13 < i10; i13++) {
            i12 = (i12 * 31) + iArr[i13];
        }
        int i14 = (i11 + i12) * 31;
        Object[] objArr = this.f21326c;
        int i15 = this.f21324a;
        for (int i16 = 0; i16 < i15; i16++) {
            iHashCode = (iHashCode * 31) + objArr[i16].hashCode();
        }
        return i14 + iHashCode;
    }
}
