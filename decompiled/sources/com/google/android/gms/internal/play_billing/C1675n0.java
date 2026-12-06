package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.n0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1675n0 extends AbstractC1665l0 {
    /* synthetic */ C1675n0(AbstractC1714v0 abstractC1714v0) {
        super(null);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1665l0
    final C1650i0 a(AbstractC1690q0 abstractC1690q0, C1650i0 c1650i0) {
        C1650i0 c1650i1;
        synchronized (abstractC1690q0) {
            try {
                c1650i1 = abstractC1690q0.f21780b;
                if (c1650i1 != c1650i0) {
                    abstractC1690q0.f21780b = c1650i0;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1650i1;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1665l0
    final C1685p0 b(AbstractC1690q0 abstractC1690q0, C1685p0 c1685p0) {
        C1685p0 c1685p1;
        synchronized (abstractC1690q0) {
            try {
                c1685p1 = abstractC1690q0.f21781c;
                if (c1685p1 != c1685p0) {
                    abstractC1690q0.f21781c = c1685p0;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1685p1;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1665l0
    final void c(C1685p0 c1685p0, C1685p0 c1685p1) {
        c1685p0.f21771b = c1685p1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.play_billing.AbstractC1665l0
    public final void d(C1685p0 c1685p0, Thread thread) {
        c1685p0.f21770a = thread;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1665l0
    final boolean e(AbstractC1690q0 abstractC1690q0, C1650i0 c1650i0, C1650i0 c1650i1) {
        synchronized (abstractC1690q0) {
            try {
                if (abstractC1690q0.f21780b != c1650i0) {
                    return false;
                }
                abstractC1690q0.f21780b = c1650i1;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1665l0
    final boolean f(AbstractC1690q0 abstractC1690q0, Object obj, Object obj2) {
        synchronized (abstractC1690q0) {
            try {
                if (abstractC1690q0.f21779a != obj) {
                    return false;
                }
                abstractC1690q0.f21779a = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1665l0
    final boolean g(AbstractC1690q0 abstractC1690q0, C1685p0 c1685p0, C1685p0 c1685p1) {
        synchronized (abstractC1690q0) {
            try {
                if (abstractC1690q0.f21781c != c1685p0) {
                    return false;
                }
                abstractC1690q0.f21781c = c1685p1;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
