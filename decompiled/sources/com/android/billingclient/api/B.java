package com.android.billingclient.api;

import com.google.android.gms.internal.play_billing.O3;
import java.util.Objects;
import p167m2.InterfaceC2216d;

/* JADX INFO: loaded from: classes.dex */
final class B implements InterfaceC2216d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ O3 f18463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ C1329b f18464b;

    B(C1329b c1329b, O3 o10) {
        this.f18463a = o10;
        Objects.requireNonNull(c1329b);
        this.f18464b = c1329b;
    }

    @Override // p167m2.InterfaceC2216d
    public final void onBillingServiceDisconnected() {
        com.google.android.gms.internal.play_billing.V.l("BillingClient", "Reconnection attempt failed.");
        try {
            this.f18463a.b(W.f18540j);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.V.n("BillingClient", "Exception setting completer.", th);
        }
        C1329b c1329b = this.f18464b;
        if (c1329b.f18574G != null) {
            c1329b.Y(new Runnable() { // from class: com.android.billingclient.api.z
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        this.f18761a.f18464b.f18574G.onBillingServiceDisconnected();
                    } catch (Throwable th2) {
                        com.google.android.gms.internal.play_billing.V.n("BillingClient", "Exception calling onBillingServiceDisconnected.", th2);
                    }
                }
            });
        }
    }

    @Override // p167m2.InterfaceC2216d
    public final void onBillingSetupFinished(final C1332e c1332e) {
        com.google.android.gms.internal.play_billing.V.l("BillingClient", "Reconnection finished with result: " + c1332e.c());
        try {
            this.f18463a.b(c1332e);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.V.n("BillingClient", "Exception setting completer.", th);
        }
        C1329b c1329b = this.f18464b;
        if (c1329b.f18574G != null) {
            c1329b.Y(new Runnable() { // from class: com.android.billingclient.api.A
                @Override // java.lang.Runnable
                public final void run() {
                    B b10 = this.f18461a;
                    try {
                        b10.f18464b.f18574G.onBillingSetupFinished(c1332e);
                    } catch (Throwable th2) {
                        com.google.android.gms.internal.play_billing.V.n("BillingClient", "Exception calling onBillingSetupFinished.", th2);
                    }
                }
            });
        }
    }
}
