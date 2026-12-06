package com.revenuecat.purchases.google;

import com.android.billingclient.api.Purchase;
import com.revenuecat.purchases.common.PurchaseExtensionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;

/* JADX INFO: loaded from: classes2.dex */
final class BillingWrapper$onPurchasesUpdated$2$2$1 extends r implements Function1 {
    public static final BillingWrapper$onPurchasesUpdated$2$2$1 INSTANCE = new BillingWrapper$onPurchasesUpdated$2$2$1();

    BillingWrapper$onPurchasesUpdated$2$2$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final CharSequence invoke(Purchase it) {
        q.g(it, "it");
        return PurchaseExtensionsKt.toHumanReadableDescription(it);
    }
}
