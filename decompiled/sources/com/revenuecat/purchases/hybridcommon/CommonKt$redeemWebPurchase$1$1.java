package com.revenuecat.purchases.hybridcommon;

import com.revenuecat.purchases.interfaces.RedeemWebPurchaseListener;
import io.sentry.protocol.FeatureFlag;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.H;
import p293vb.w;
import p306wb.L;

/* JADX INFO: loaded from: classes2.dex */
final class CommonKt$redeemWebPurchase$1$1 extends r implements Function1 {
    final /* synthetic */ OnResult $onResult;
    final /* synthetic */ RedeemWebPurchaseListener.Result $result;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CommonKt$redeemWebPurchase$1$1(OnResult onResult, RedeemWebPurchaseListener.Result result) {
        super(1);
        this.$onResult = onResult;
        this.$result = result;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Map<String, ? extends Object>) obj);
        return H.f36859a;
    }

    public final void invoke(Map<String, ? extends Object> map) {
        q.g(map, "map");
        this.$onResult.onReceived(L.m(w.a(FeatureFlag.JsonKeys.RESULT, CommonKt.toResultName(this.$result)), w.a("customerInfo", map)));
    }
}
