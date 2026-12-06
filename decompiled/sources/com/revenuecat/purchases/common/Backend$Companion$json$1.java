package com.revenuecat.purchases.common;

import jc.e;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.H;

/* JADX INFO: loaded from: classes2.dex */
final class Backend$Companion$json$1 extends r implements Function1 {
    public static final Backend$Companion$json$1 INSTANCE = new Backend$Companion$json$1();

    Backend$Companion$json$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((e) obj);
        return H.f36859a;
    }

    public final void invoke(e Json) {
        q.g(Json, "$this$Json");
        Json.g(true);
    }
}
