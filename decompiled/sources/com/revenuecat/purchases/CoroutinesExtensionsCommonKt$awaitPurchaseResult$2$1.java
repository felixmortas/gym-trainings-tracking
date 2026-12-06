package com.revenuecat.purchases;

import com.revenuecat.purchases.models.StoreTransaction;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.H;

/* JADX INFO: loaded from: classes2.dex */
final class CoroutinesExtensionsCommonKt$awaitPurchaseResult$2$1 extends r implements Function2 {
    final /* synthetic */ Ab.d $continuation;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CoroutinesExtensionsCommonKt$awaitPurchaseResult$2$1(Ab.d dVar) {
        super(2);
        this.$continuation = dVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((StoreTransaction) obj, (CustomerInfo) obj2);
        return H.f36859a;
    }

    public final void invoke(StoreTransaction storeTransaction, CustomerInfo customerInfo) {
        q.g(storeTransaction, "storeTransaction");
        q.g(customerInfo, "customerInfo");
        Ab.d dVar = this.$continuation;
        vb.r.a aVar = p293vb.r.f36884b;
        dVar.resumeWith(p293vb.r.b(p293vb.r.a(p293vb.r.b(new PurchaseResult(storeTransaction, customerInfo)))));
    }
}
