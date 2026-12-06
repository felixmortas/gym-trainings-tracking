package com.revenuecat.purchases.hybridcommon;

import com.revenuecat.purchases.hybridcommon.mappers.StoreTransactionMapperKt;
import com.revenuecat.purchases.models.StoreTransaction;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.H;
import p293vb.w;
import p306wb.L;

/* JADX INFO: loaded from: classes2.dex */
final class CommonKt$getPurchaseCompletedFunction$1$1$1 extends r implements Function1 {
    final /* synthetic */ OnResult $onResult;
    final /* synthetic */ StoreTransaction $transaction;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CommonKt$getPurchaseCompletedFunction$1$1$1(OnResult onResult, StoreTransaction storeTransaction) {
        super(1);
        this.$onResult = onResult;
        this.$transaction = storeTransaction;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Map<String, ? extends Object>) obj);
        return H.f36859a;
    }

    public final void invoke(Map<String, ? extends Object> map) {
        q.g(map, "map");
        this.$onResult.onReceived(L.k(w.a("productIdentifier", this.$transaction.getProductIds().get(0)), w.a("customerInfo", map), w.a("transaction", StoreTransactionMapperKt.map(this.$transaction))));
    }
}
