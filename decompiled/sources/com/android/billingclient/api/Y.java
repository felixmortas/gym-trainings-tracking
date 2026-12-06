package com.android.billingclient.api;

import android.content.Context;
import com.google.android.gms.internal.play_billing.w3;

/* JADX INFO: loaded from: classes.dex */
final class Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f18559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p222q5.h f18560b;

    Y(Context context) {
        try {
            p248s5.t.f(context);
            this.f18560b = p248s5.t.c().g(com.google.android.datatransport.cct.a.f20758g).a("PLAY_BILLING_LIBRARY", w3.class, p222q5.c.b("proto"), new p222q5.g() { // from class: m2.A
                @Override // p222q5.g
                public final Object apply(Object obj) {
                    return ((w3) obj).f();
                }
            });
        } catch (Throwable unused) {
            this.f18559a = true;
        }
    }

    public final void a(w3 w3Var) {
        if (this.f18559a) {
            com.google.android.gms.internal.play_billing.V.m("BillingLogger", "Skipping logging since initialization failed.");
            return;
        }
        try {
            this.f18560b.a(p222q5.d.e(w3Var));
        } catch (Throwable unused) {
            com.google.android.gms.internal.play_billing.V.m("BillingLogger", "logging failed.");
        }
    }
}
