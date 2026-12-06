package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.j1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1656j1 extends C1671m1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f21730d;

    C1656j1(byte[] bArr, int i10, int i11) {
        super(bArr);
        AbstractC1681o1.i(0, i11, bArr.length);
        this.f21730d = i11;
    }

    @Override // com.google.android.gms.internal.play_billing.C1671m1, com.google.android.gms.internal.play_billing.AbstractC1681o1
    public final byte b(int i10) {
        int i11 = this.f21730d;
        if (((i11 - (i10 + 1)) | i10) >= 0) {
            return this.f21743c[i10];
        }
        if (i10 < 0) {
            throw new ArrayIndexOutOfBoundsException("Index < 0: " + i10);
        }
        throw new ArrayIndexOutOfBoundsException("Index > length: " + i10 + ", " + i11);
    }

    @Override // com.google.android.gms.internal.play_billing.C1671m1, com.google.android.gms.internal.play_billing.AbstractC1681o1
    final byte c(int i10) {
        return this.f21743c[i10];
    }

    @Override // com.google.android.gms.internal.play_billing.C1671m1, com.google.android.gms.internal.play_billing.AbstractC1681o1
    public final int e() {
        return this.f21730d;
    }

    @Override // com.google.android.gms.internal.play_billing.C1671m1
    protected final int n() {
        return 0;
    }
}
