package com.android.billingclient.api;

import com.google.android.gms.internal.play_billing.InterfaceC1730z0;
import com.google.android.gms.internal.play_billing.R2;
import java.util.Objects;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
final class P implements InterfaceC1730z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ L.a f18497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Runnable f18498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ T f18499c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ int f18500d;

    P(T t10, int i10, L.a aVar, Runnable runnable) {
        this.f18500d = i10;
        this.f18497a = aVar;
        this.f18498b = runnable;
        Objects.requireNonNull(t10);
        this.f18499c = t10;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1730z0
    public final /* bridge */ /* synthetic */ void a(Object obj) {
        Integer num = (Integer) obj;
        int iIntValue = num.intValue();
        T t10 = this.f18499c;
        if (!T.Y0(iIntValue)) {
            this.f18498b.run();
        } else {
            this.f18497a.accept(t10.Z0(this.f18500d, num.intValue()));
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1730z0
    public final void b(Throwable th) {
        if (th instanceof TimeoutException) {
            this.f18499c.b1(R2.BILLING_OVERRIDE_SERVICE_CALL_TIMEOUT, 28, W.f18530F);
            com.google.android.gms.internal.play_billing.V.n("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            this.f18499c.b1(R2.BILLING_OVERRIDE_SERVICE_CALL_EXCEPTION, 28, W.f18530F);
            com.google.android.gms.internal.play_billing.V.n("BillingClientTesting", "An error occurred while retrieving billing override.", th);
        }
        this.f18498b.run();
    }
}
