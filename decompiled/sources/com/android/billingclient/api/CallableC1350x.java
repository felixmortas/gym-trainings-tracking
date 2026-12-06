package com.android.billingclient.api;

import android.text.TextUtils;
import com.google.android.gms.internal.play_billing.R2;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.android.billingclient.api.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class CallableC1350x implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ p167m2.l f18757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f18758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ C1329b f18759c;

    CallableC1350x(C1329b c1329b, p167m2.l lVar, String str, boolean z10) {
        this.f18757a = lVar;
        this.f18758b = str;
        Objects.requireNonNull(c1329b);
        this.f18759c = c1329b;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        C1329b c1329b = this.f18759c;
        if (!c1329b.P(30000L)) {
            R2 r10 = R2.SERVICE_CONNECTION_NOT_READY;
            C1332e c1332e = W.f18540j;
            c1329b.t0(r10, 9, c1332e);
            this.f18757a.a(c1332e, com.google.android.gms.internal.play_billing.N.n());
            return null;
        }
        String str = this.f18758b;
        if (TextUtils.isEmpty(str)) {
            com.google.android.gms.internal.play_billing.V.m("BillingClient", "Please provide a valid product type.");
            R2 r11 = R2.EMPTY_PRODUCT_TYPE;
            C1332e c1332e2 = W.f18535e;
            c1329b.t0(r11, 9, c1332e2);
            this.f18757a.a(c1332e2, com.google.android.gms.internal.play_billing.N.n());
            return null;
        }
        p167m2.F fR0 = c1329b.r0(str, false, 9);
        if (fR0.b() != null) {
            this.f18757a.a(fR0.a(), fR0.b());
            return null;
        }
        this.f18757a.a(fR0.a(), com.google.android.gms.internal.play_billing.N.n());
        return null;
    }
}
