package com.revenuecat.purchases.google;

import com.revenuecat.purchases.PurchasesError;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.H;

/* JADX INFO: loaded from: classes2.dex */
final class BillingWrapper$consumePurchase$2 extends r implements Function1 {
    public static final BillingWrapper$consumePurchase$2 INSTANCE = new BillingWrapper$consumePurchase$2();

    BillingWrapper$consumePurchase$2() {
        super(1);
    }

    public final void invoke(PurchasesError purchasesError) {
        q.g(purchasesError, "<anonymous parameter 0>");
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((PurchasesError) obj);
        return H.f36859a;
    }
}
