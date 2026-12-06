package com.google.android.gms.internal.auth;

import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.google.android.gms.internal.auth.m0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C1575m0 extends AbstractC1572l0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final byte[] f21314e;

    C1575m0(byte[] bArr) {
        bArr.getClass();
        this.f21314e = bArr;
    }

    @Override // com.google.android.gms.internal.auth.AbstractC1584p0
    public byte b(int i10) {
        return this.f21314e[i10];
    }

    @Override // com.google.android.gms.internal.auth.AbstractC1584p0
    byte c(int i10) {
        return this.f21314e[i10];
    }

    @Override // com.google.android.gms.internal.auth.AbstractC1584p0
    public int e() {
        return this.f21314e.length;
    }

    @Override // com.google.android.gms.internal.auth.AbstractC1584p0
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC1584p0) || e() != ((AbstractC1584p0) obj).e()) {
            return false;
        }
        if (e() == 0) {
            return true;
        }
        if (!(obj instanceof C1575m0)) {
            return obj.equals(this);
        }
        C1575m0 c1575m0 = (C1575m0) obj;
        int iM = m();
        int iM2 = c1575m0.m();
        if (iM != 0 && iM2 != 0 && iM != iM2) {
            return false;
        }
        int iE = e();
        if (iE > c1575m0.e()) {
            throw new IllegalArgumentException("Length too large: " + iE + e());
        }
        if (iE > c1575m0.e()) {
            throw new IllegalArgumentException("Ran off end of other: 0, " + iE + ", " + c1575m0.e());
        }
        byte[] bArr = this.f21314e;
        byte[] bArr2 = c1575m0.f21314e;
        c1575m0.r();
        int i10 = 0;
        int i11 = 0;
        while (i10 < iE) {
            if (bArr[i10] != bArr2[i11]) {
                return false;
            }
            i10++;
            i11++;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.auth.AbstractC1584p0
    protected final int f(int i10, int i11, int i12) {
        return E0.d(i10, this.f21314e, 0, i12);
    }

    @Override // com.google.android.gms.internal.auth.AbstractC1584p0
    public final AbstractC1584p0 g(int i10, int i11) {
        int iL = AbstractC1584p0.l(0, i11, e());
        return iL == 0 ? AbstractC1584p0.f21319b : new C1563i0(this.f21314e, 0, iL);
    }

    @Override // com.google.android.gms.internal.auth.AbstractC1584p0
    protected final String h(Charset charset) {
        return new String(this.f21314e, 0, e(), charset);
    }

    @Override // com.google.android.gms.internal.auth.AbstractC1584p0
    public final boolean i() {
        return D1.d(this.f21314e, 0, e());
    }

    protected int r() {
        return 0;
    }
}
