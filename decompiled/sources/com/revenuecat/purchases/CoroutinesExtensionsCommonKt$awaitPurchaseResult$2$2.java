package com.revenuecat.purchases;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
final class CoroutinesExtensionsCommonKt$awaitPurchaseResult$2$2 extends r implements Function2 {
    final /* synthetic */ Ab.d $continuation;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CoroutinesExtensionsCommonKt$awaitPurchaseResult$2$2(Ab.d dVar) {
        super(2);
        this.$continuation = dVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((PurchasesError) obj, ((Boolean) obj2).booleanValue());
        return H.f36859a;
    }

    public final void invoke(PurchasesError purchasesError, boolean z10) {
        q.g(purchasesError, "purchasesError");
        Ab.d dVar = this.$continuation;
        vb.r.a aVar = p293vb.r.f36884b;
        dVar.resumeWith(p293vb.r.b(p293vb.r.a(p293vb.r.b(s.a(new PurchasesTransactionException(purchasesError, z10))))));
    }
}
