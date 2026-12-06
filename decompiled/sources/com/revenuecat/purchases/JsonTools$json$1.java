package com.revenuecat.purchases;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.H;

/* JADX INFO: loaded from: classes2.dex */
final class JsonTools$json$1 extends r implements Function1 {
    public static final JsonTools$json$1 INSTANCE = new JsonTools$json$1();

    JsonTools$json$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((jc.e) obj);
        return H.f36859a;
    }

    public final void invoke(jc.e Json) {
        q.g(Json, "$this$Json");
        Json.g(true);
        Json.f(false);
    }
}
