package com.revenuecat.purchases;

import com.revenuecat.purchases.virtualcurrencies.VirtualCurrencies;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.H;

/* JADX INFO: loaded from: classes2.dex */
final class CoroutinesExtensionsKt$awaitGetVirtualCurrencies$2$2 extends r implements Function1 {
    final /* synthetic */ Ab.d $continuation;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CoroutinesExtensionsKt$awaitGetVirtualCurrencies$2$2(Ab.d dVar) {
        super(1);
        this.$continuation = dVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((VirtualCurrencies) obj);
        return H.f36859a;
    }

    public final void invoke(VirtualCurrencies it) {
        q.g(it, "it");
        this.$continuation.resumeWith(p293vb.r.b(it));
    }
}
