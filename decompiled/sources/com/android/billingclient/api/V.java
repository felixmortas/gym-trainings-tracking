package com.android.billingclient.api;

import com.google.android.gms.internal.play_billing.C3;
import com.google.android.gms.internal.play_billing.G3;
import com.google.android.gms.internal.play_billing.J2;
import com.google.android.gms.internal.play_billing.O2;
import com.google.android.gms.internal.play_billing.W2;
import com.google.android.gms.internal.play_billing.Y2;

/* JADX INFO: loaded from: classes.dex */
interface V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f18524a = 0;

    static {
        com.google.android.gms.internal.play_billing.Q.c("com.android.vending.billing.PURCHASES_UPDATED", Y2.PURCHASES_UPDATED_ACTION, "com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED", Y2.LOCAL_PURCHASES_UPDATED_ACTION, "com.android.vending.billing.ALTERNATIVE_BILLING", Y2.ALTERNATIVE_BILLING_ACTION);
    }

    void a(J2 j10, int i10, long j11, boolean z10);

    void b(J2 j10);

    void c(J2 j10, long j11, boolean z10);

    void d(J2 j10, int i10, long j11);

    void e(W2 w10);

    void f(O2 o10, int i10);

    void g(C3 c10);

    void h(O2 o10, long j10, boolean z10);

    void i(O2 o10);

    void j(G3 g10);

    void k(J2 j10, int i10);
}
