package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.m1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C1671m1 extends AbstractC1666l1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final byte[] f21743c;

    C1671m1(byte[] bArr) {
        super(null);
        bArr.getClass();
        this.f21743c = bArr;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1681o1
    public byte b(int i10) {
        return this.f21743c[i10];
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1681o1
    byte c(int i10) {
        return this.f21743c[i10];
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1681o1
    public int e() {
        return this.f21743c.length;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1681o1
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC1681o1) || e() != ((AbstractC1681o1) obj).e()) {
            return false;
        }
        if (e() == 0) {
            return true;
        }
        if (!(obj instanceof C1671m1)) {
            return obj.equals(this);
        }
        C1671m1 c1671m1 = (C1671m1) obj;
        int iL = l();
        int iL2 = c1671m1.l();
        if (iL != 0 && iL2 != 0 && iL != iL2) {
            return false;
        }
        int iE = e();
        if (iE > c1671m1.e()) {
            throw new IllegalArgumentException("Length too large: " + iE + e());
        }
        if (iE > c1671m1.e()) {
            throw new IllegalArgumentException("Ran off end of other: 0, " + iE + ", " + c1671m1.e());
        }
        byte[] bArr = this.f21743c;
        byte[] bArr2 = c1671m1.f21743c;
        c1671m1.n();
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

    @Override // com.google.android.gms.internal.play_billing.AbstractC1681o1
    protected final int f(int i10, int i11, int i12) {
        return P1.b(i10, this.f21743c, 0, i12);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1681o1
    public final AbstractC1681o1 g(int i10, int i11) {
        int i12 = AbstractC1681o1.i(0, i11, e());
        return i12 == 0 ? AbstractC1681o1.f21763b : new C1656j1(this.f21743c, 0, i12);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1681o1
    final void h(AbstractC1636f1 abstractC1636f1) {
        ((C1700s1) abstractC1636f1).A(this.f21743c, 0, e());
    }

    protected int n() {
        return 0;
    }
}
