package com.revenuecat.purchases;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC2192n;
import kotlin.jvm.internal.q;
import p293vb.H;
import p293vb.r;

/* JADX INFO: loaded from: classes2.dex */
/* synthetic */ class CoroutinesExtensionsKt$awaitSyncAttributesAndOfferingsIfNeeded$2$1 extends AbstractC2192n implements Function1 {
    CoroutinesExtensionsKt$awaitSyncAttributesAndOfferingsIfNeeded$2$1(Object obj) {
        super(1, obj, Ab.f.class, "resume", "resume(Lkotlin/coroutines/Continuation;Ljava/lang/Object;)V", 1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Offerings) obj);
        return H.f36859a;
    }

    public final void invoke(Offerings p10) {
        q.g(p10, "p0");
        ((Ab.d) this.receiver).resumeWith(r.b(p10));
    }
}
