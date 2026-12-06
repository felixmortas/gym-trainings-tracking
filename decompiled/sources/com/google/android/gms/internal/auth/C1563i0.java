package com.google.android.gms.internal.auth;

/* JADX INFO: renamed from: com.google.android.gms.internal.auth.i0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1563i0 extends C1575m0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f21289f;

    C1563i0(byte[] bArr, int i10, int i11) {
        super(bArr);
        AbstractC1584p0.l(0, i11, bArr.length);
        this.f21289f = i11;
    }

    @Override // com.google.android.gms.internal.auth.C1575m0, com.google.android.gms.internal.auth.AbstractC1584p0
    public final byte b(int i10) {
        int i11 = this.f21289f;
        if (((i11 - (i10 + 1)) | i10) >= 0) {
            return this.f21314e[i10];
        }
        if (i10 < 0) {
            throw new ArrayIndexOutOfBoundsException("Index < 0: " + i10);
        }
        throw new ArrayIndexOutOfBoundsException("Index > length: " + i10 + ", " + i11);
    }

    @Override // com.google.android.gms.internal.auth.C1575m0, com.google.android.gms.internal.auth.AbstractC1584p0
    final byte c(int i10) {
        return this.f21314e[i10];
    }

    @Override // com.google.android.gms.internal.auth.C1575m0, com.google.android.gms.internal.auth.AbstractC1584p0
    public final int e() {
        return this.f21289f;
    }

    @Override // com.google.android.gms.internal.auth.C1575m0
    protected final int r() {
        return 0;
    }
}
