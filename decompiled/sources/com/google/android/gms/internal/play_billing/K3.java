package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes2.dex */
final class K3 extends H0 {
    K3() {
        super(null);
    }

    @Override // com.google.android.gms.internal.play_billing.H0
    final void a(L3 l10, L3 l11) {
        l10.f21464b = l11;
    }

    @Override // com.google.android.gms.internal.play_billing.H0
    final void b(L3 l10, Thread thread) {
        l10.f21463a = thread;
    }

    @Override // com.google.android.gms.internal.play_billing.H0
    final boolean c(N3 n10, C1701s2 c1701s2, C1701s2 c1701s3) {
        synchronized (n10) {
            try {
                if (n10.f21477b != c1701s2) {
                    return false;
                }
                n10.f21477b = c1701s3;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.H0
    final boolean d(N3 n10, Object obj, Object obj2) {
        synchronized (n10) {
            try {
                if (n10.f21476a != obj) {
                    return false;
                }
                n10.f21476a = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.H0
    final boolean e(N3 n10, L3 l10, L3 l11) {
        synchronized (n10) {
            try {
                if (n10.f21478c != l10) {
                    return false;
                }
                n10.f21478c = l11;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
