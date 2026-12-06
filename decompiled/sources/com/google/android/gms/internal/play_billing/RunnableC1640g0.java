package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.g0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class RunnableC1640g0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final AbstractC1660k0 f21699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final G0 f21700b;

    RunnableC1640g0(AbstractC1660k0 abstractC1660k0, G0 g10) {
        this.f21699a = abstractC1660k0;
        this.f21700b = g10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f21699a.f21779a != this) {
            return;
        }
        if (AbstractC1690q0.k(this.f21699a, this, AbstractC1660k0.t(this.f21700b))) {
            AbstractC1660k0.w(this.f21699a, false);
        }
    }
}
