package com.android.billingclient.api;

import android.os.Bundle;
import com.google.android.gms.internal.play_billing.AbstractBinderC1614b;
import com.google.android.gms.internal.play_billing.R2;
import com.google.android.gms.internal.play_billing.Y2;
import org.json.JSONException;
import p167m2.InterfaceC2217e;

/* JADX INFO: loaded from: classes.dex */
final class F extends AbstractBinderC1614b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final InterfaceC2217e f18472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final V f18473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f18474c;

    /* synthetic */ F(InterfaceC2217e interfaceC2217e, V v10, int i10, p167m2.t tVar) {
        this.f18472a = interfaceC2217e;
        this.f18473b = v10;
        this.f18474c = i10;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1619c
    public final void e(Bundle bundle) {
        if (bundle == null) {
            V v10 = this.f18473b;
            R2 r10 = R2.NULL_BUNDLE_FROM_GET_BILLING_CONFIG_SERVICE_CALL;
            C1332e c1332e = W.f18538h;
            int i10 = U.f18523a;
            v10.k(U.b(r10, 13, c1332e, null, Y2.BROADCAST_ACTION_UNSPECIFIED), this.f18474c);
            this.f18472a.a(c1332e, null);
            return;
        }
        int iB = com.google.android.gms.internal.play_billing.V.b(bundle, "BillingClient");
        String strI = com.google.android.gms.internal.play_billing.V.i(bundle, "BillingClient");
        C1332e.a aVarD = C1332e.d();
        aVarD.d(iB);
        aVarD.b(strI);
        if (iB != 0) {
            com.google.android.gms.internal.play_billing.V.m("BillingClient", "getBillingConfig() failed. Response code: " + iB);
            C1332e c1332eA = aVarD.a();
            V v11 = this.f18473b;
            R2 r11 = R2.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
            int i11 = U.f18523a;
            v11.k(U.b(r11, 13, c1332eA, null, Y2.BROADCAST_ACTION_UNSPECIFIED), this.f18474c);
            this.f18472a.a(c1332eA, null);
            return;
        }
        if (!bundle.containsKey("BILLING_CONFIG")) {
            com.google.android.gms.internal.play_billing.V.m("BillingClient", "getBillingConfig() returned a bundle with neither an error nor a billing config response");
            aVarD.d(6);
            C1332e c1332eA2 = aVarD.a();
            V v12 = this.f18473b;
            R2 r12 = R2.MISSING_BILLING_CONFIG_IN_GET_BILLING_CONFIG_RESPONSE;
            int i12 = U.f18523a;
            v12.k(U.b(r12, 13, c1332eA2, null, Y2.BROADCAST_ACTION_UNSPECIFIED), this.f18474c);
            this.f18472a.a(c1332eA2, null);
            return;
        }
        try {
            this.f18472a.a(aVarD.a(), new C1330c(bundle.getString("BILLING_CONFIG")));
        } catch (JSONException e10) {
            com.google.android.gms.internal.play_billing.V.n("BillingClient", "Got a JSON exception trying to decode BillingConfig. \n Exception: ", e10);
            V v13 = this.f18473b;
            R2 r13 = R2.ERROR_DECODING_BILLING_CONFIG_DATA;
            C1332e c1332e2 = W.f18538h;
            int i13 = U.f18523a;
            v13.k(U.b(r13, 13, c1332e2, null, Y2.BROADCAST_ACTION_UNSPECIFIED), this.f18474c);
            this.f18472a.a(c1332e2, null);
        }
    }
}
