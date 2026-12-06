package com.revenuecat.purchases.google.usecase;

import com.android.billingclient.api.C1338k;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;

/* JADX INFO: loaded from: classes2.dex */
final class QueryProductDetailsUseCase$onOk$4$1$1 extends r implements Function1 {
    public static final QueryProductDetailsUseCase$onOk$4$1$1 INSTANCE = new QueryProductDetailsUseCase$onOk$4$1$1();

    QueryProductDetailsUseCase$onOk$4$1$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final CharSequence invoke(C1338k c1338k) {
        String string = c1338k.toString();
        q.f(string, "it.toString()");
        return string;
    }
}
