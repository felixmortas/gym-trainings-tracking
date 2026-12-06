package com.revenuecat.purchases.google.usecase;

import com.android.billingclient.api.C1337j;
import com.revenuecat.purchases.common.LogIntent;
import com.revenuecat.purchases.strings.OfferingStrings;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class QueryProductDetailsUseCase$onOk$lambda$6$$inlined$log$1 extends r implements Function0 {
    final /* synthetic */ LogIntent $intent;
    final /* synthetic */ C1337j $received$inlined;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QueryProductDetailsUseCase$onOk$lambda$6$$inlined$log$1(LogIntent logIntent, C1337j c1337j) {
        super(0);
        this.$intent = logIntent;
        this.$received$inlined = c1337j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(AbstractC2399p.k0(this.$intent.getEmojiList(), "", null, null, 0, null, null, 62, null));
        sb2.append(' ');
        List listB = this.$received$inlined.b();
        q.f(listB, "received.unfetchedProductList");
        String str = String.format(OfferingStrings.MISSING_PRODUCT_DETAILS, Arrays.copyOf(new Object[]{AbstractC2399p.k0(listB, null, null, null, 0, null, QueryProductDetailsUseCase$onOk$4$1$1.INSTANCE, 31, null)}, 1));
        q.f(str, "format(...)");
        sb2.append(str);
        return sb2.toString();
    }
}
