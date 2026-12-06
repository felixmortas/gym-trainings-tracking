package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.o2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1682o2 implements InterfaceC1622c2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC1637f2 f21765a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f21766b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f21767c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f21768d;

    C1682o2(InterfaceC1637f2 interfaceC1637f2, String str, Object[] objArr) {
        this.f21765a = interfaceC1637f2;
        this.f21766b = str;
        this.f21767c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f21768d = cCharAt;
            return;
        }
        int i10 = cCharAt & 8191;
        int i11 = 1;
        int i12 = 13;
        while (true) {
            int i13 = i11 + 1;
            char cCharAt2 = str.charAt(i11);
            if (cCharAt2 < 55296) {
                this.f21768d = i10 | (cCharAt2 << i12);
                return;
            } else {
                i10 |= (cCharAt2 & 8191) << i12;
                i12 += 13;
                i11 = i13;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1622c2
    public final InterfaceC1637f2 a() {
        return this.f21765a;
    }

    final String b() {
        return this.f21766b;
    }

    final Object[] c() {
        return this.f21767c;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1622c2
    public final int j() {
        int i10 = this.f21768d;
        if ((i10 & 1) != 0) {
            return 1;
        }
        return (i10 & 4) == 4 ? 3 : 2;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1622c2
    public final boolean k() {
        return (this.f21768d & 2) == 2;
    }
}
