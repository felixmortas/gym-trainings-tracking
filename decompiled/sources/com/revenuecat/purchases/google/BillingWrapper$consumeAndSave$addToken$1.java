package com.revenuecat.purchases.google;

import com.revenuecat.purchases.models.StoreTransaction;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.H;

/* JADX INFO: loaded from: classes2.dex */
final class BillingWrapper$consumeAndSave$addToken$1 extends r implements Function1 {
    final /* synthetic */ StoreTransaction $purchase;
    final /* synthetic */ BillingWrapper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BillingWrapper$consumeAndSave$addToken$1(BillingWrapper billingWrapper, StoreTransaction storeTransaction) {
        super(1);
        this.this$0 = billingWrapper;
        this.$purchase = storeTransaction;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((String) obj);
        return H.f36859a;
    }

    public final void invoke(String token) {
        q.g(token, "token");
        this.this$0.deviceCache.addSuccessfullyPostedToken(token, this.$purchase.isAutoRenewing());
    }
}
