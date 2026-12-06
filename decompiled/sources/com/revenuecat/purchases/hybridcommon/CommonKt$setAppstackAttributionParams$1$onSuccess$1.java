package com.revenuecat.purchases.hybridcommon;

import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.H;

/* JADX INFO: loaded from: classes2.dex */
final class CommonKt$setAppstackAttributionParams$1$onSuccess$1 extends r implements Function1 {
    final /* synthetic */ OnResult $onResult;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CommonKt$setAppstackAttributionParams$1$onSuccess$1(OnResult onResult) {
        super(1);
        this.$onResult = onResult;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Map<String, ? extends Object>) obj);
        return H.f36859a;
    }

    public final void invoke(Map<String, ? extends Object> map) {
        q.g(map, "map");
        this.$onResult.onReceived(map);
    }
}
