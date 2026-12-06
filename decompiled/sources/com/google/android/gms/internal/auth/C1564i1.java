package com.google.android.gms.internal.auth;

/* JADX INFO: renamed from: com.google.android.gms.internal.auth.i1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1564i1 implements V0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Y0 f21290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f21291b = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f21292c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f21293d;

    C1564i1(Y0 y10, String str, Object[] objArr) {
        this.f21290a = y10;
        this.f21292c = objArr;
        char cCharAt = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(0);
        if (cCharAt < 55296) {
            this.f21293d = cCharAt;
            return;
        }
        int i10 = cCharAt & 8191;
        int i11 = 13;
        int i12 = 1;
        while (true) {
            int i13 = i12 + 1;
            char cCharAt2 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i12);
            if (cCharAt2 < 55296) {
                this.f21293d = (cCharAt2 << i11) | i10;
                return;
            } else {
                i10 |= (cCharAt2 & 8191) << i11;
                i11 += 13;
                i12 = i13;
            }
        }
    }

    @Override // com.google.android.gms.internal.auth.V0
    public final Y0 a() {
        return this.f21290a;
    }

    final String b() {
        return this.f21291b;
    }

    final Object[] c() {
        return this.f21292c;
    }

    @Override // com.google.android.gms.internal.auth.V0
    public final int j() {
        return (this.f21293d & 1) == 1 ? 1 : 2;
    }

    @Override // com.google.android.gms.internal.auth.V0
    public final boolean k() {
        return (this.f21293d & 2) == 2;
    }
}
