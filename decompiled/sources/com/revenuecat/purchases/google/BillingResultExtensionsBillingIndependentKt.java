package com.revenuecat.purchases.google;

import com.android.billingclient.api.C1332e;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class BillingResultExtensionsBillingIndependentKt {
    private static final String getOnPurchasesUpdatedSubResponseCodeName(int i10) {
        if (i10 == 0) {
            return "NO_APPLICABLE_SUB_RESPONSE_CODE";
        }
        if (i10 == 1) {
            return "PAYMENT_DECLINED_DUE_TO_INSUFFICIENT_FUNDS";
        }
        if (i10 == 2) {
            return "USER_INELIGIBLE";
        }
        return "UNKNOWN_SUB_RESPONSE_CODE (" + i10 + ')';
    }

    public static final String toHumanReadableDescription(C1332e c1332e) {
        q.g(c1332e, "<this>");
        return "DebugMessage: " + c1332e.a() + ". ErrorCode: " + ErrorsKt.getBillingResponseCodeName(c1332e.c()) + ". SubResponseCode: " + getOnPurchasesUpdatedSubResponseCodeName(c1332e.b()) + com.amazon.a.a.o.c.a.b.f17916a;
    }
}
