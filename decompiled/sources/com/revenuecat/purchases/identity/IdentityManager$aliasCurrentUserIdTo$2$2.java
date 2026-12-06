package com.revenuecat.purchases.identity;

import Ab.d;
import com.revenuecat.purchases.PurchasesError;
import com.revenuecat.purchases.PurchasesException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
final class IdentityManager$aliasCurrentUserIdTo$2$2 extends r implements Function1 {
    final /* synthetic */ d $continuation;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IdentityManager$aliasCurrentUserIdTo$2$2(d dVar) {
        super(1);
        this.$continuation = dVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((PurchasesError) obj);
        return H.f36859a;
    }

    public final void invoke(PurchasesError error) {
        q.g(error, "error");
        d dVar = this.$continuation;
        vb.r.a aVar = p293vb.r.f36884b;
        dVar.resumeWith(p293vb.r.b(s.a(new PurchasesException(error))));
    }
}
