package com.revenuecat.purchases;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.r;
import p293vb.H;

/* JADX INFO: loaded from: classes2.dex */
final class CoroutinesExtensionsKt$awaitCreateSupportTicket$2$1 extends r implements Function1 {
    final /* synthetic */ Ab.d $continuation;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CoroutinesExtensionsKt$awaitCreateSupportTicket$2$1(Ab.d dVar) {
        super(1);
        this.$continuation = dVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Boolean) obj).booleanValue());
        return H.f36859a;
    }

    public final void invoke(boolean z10) {
        Ab.d dVar = this.$continuation;
        vb.r.a aVar = p293vb.r.f36884b;
        dVar.resumeWith(p293vb.r.b(new CreateSupportTicketResult(z10)));
    }
}
