package com.google.android.gms.internal.auth;

/* JADX INFO: loaded from: classes2.dex */
final class M0 extends O0 {
    /* synthetic */ M0(L0 l10) {
        super(null);
    }

    @Override // com.google.android.gms.internal.auth.O0
    final void a(Object obj, long j10) {
        ((D0) z1.f(obj, j10)).k();
    }

    @Override // com.google.android.gms.internal.auth.O0
    final void b(Object obj, Object obj2, long j10) {
        D0 d0A = (D0) z1.f(obj, j10);
        D0 d10 = (D0) z1.f(obj2, j10);
        int size = d0A.size();
        int size2 = d10.size();
        if (size > 0 && size2 > 0) {
            if (!d0A.j()) {
                d0A = d0A.a(size2 + size);
            }
            d0A.addAll(d10);
        }
        if (size > 0) {
            d10 = d0A;
        }
        z1.p(obj, j10, d10);
    }
}
