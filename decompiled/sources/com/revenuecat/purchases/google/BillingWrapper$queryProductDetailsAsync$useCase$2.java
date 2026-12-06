package com.revenuecat.purchases.google;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC2192n;
import kotlin.jvm.internal.q;
import p293vb.H;

/* JADX INFO: loaded from: classes2.dex */
/* synthetic */ class BillingWrapper$queryProductDetailsAsync$useCase$2 extends AbstractC2192n implements Function2 {
    BillingWrapper$queryProductDetailsAsync$useCase$2(Object obj) {
        super(2, obj, BillingWrapper.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((Long) obj, (Function1) obj2);
        return H.f36859a;
    }

    public final void invoke(Long l10, Function1 p10) {
        q.g(p10, "p1");
        ((BillingWrapper) this.receiver).executeRequestOnUIThread(l10, p10);
    }
}
