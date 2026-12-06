package com.revenuecat.purchases.common.offerings;

import com.revenuecat.purchases.PurchasesError;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.H;

/* JADX INFO: loaded from: classes2.dex */
final class OfferingsFactory$getStoreProductsById$1$1$2 extends r implements Function1 {
    final /* synthetic */ Function1 $onError;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OfferingsFactory$getStoreProductsById$1$1$2(Function1 function1) {
        super(1);
        this.$onError = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((PurchasesError) obj);
        return H.f36859a;
    }

    public final void invoke(PurchasesError it) {
        q.g(it, "it");
        this.$onError.invoke(it);
    }
}
