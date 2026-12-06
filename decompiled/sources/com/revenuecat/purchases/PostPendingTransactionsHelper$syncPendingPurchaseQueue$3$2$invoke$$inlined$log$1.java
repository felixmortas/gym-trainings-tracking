package com.revenuecat.purchases;

import com.revenuecat.purchases.common.LogIntent;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.r;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class PostPendingTransactionsHelper$syncPendingPurchaseQueue$3$2$invoke$$inlined$log$1 extends r implements Function0 {
    final /* synthetic */ PurchasesError $error$inlined;
    final /* synthetic */ LogIntent $intent;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PostPendingTransactionsHelper$syncPendingPurchaseQueue$3$2$invoke$$inlined$log$1(LogIntent logIntent, PurchasesError purchasesError) {
        super(0);
        this.$intent = logIntent;
        this.$error$inlined = purchasesError;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return AbstractC2399p.k0(this.$intent.getEmojiList(), "", null, null, 0, null, null, 62, null) + ' ' + this.$error$inlined.toString();
    }
}
