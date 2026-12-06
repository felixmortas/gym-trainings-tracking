package com.revenuecat.purchases.google;

import com.android.billingclient.api.C1335h;
import com.revenuecat.purchases.common.LogIntent;
import com.revenuecat.purchases.strings.PurchaseStrings;
import java.util.Arrays;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class StoreProductConversionsKt$toStoreProducts$lambda$10$lambda$7$$inlined$log$1 extends r implements Function0 {
    final /* synthetic */ LogIntent $intent;
    final /* synthetic */ C1335h $productDetails$inlined;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoreProductConversionsKt$toStoreProducts$lambda$10$lambda$7$$inlined$log$1(LogIntent logIntent, C1335h c1335h) {
        super(0);
        this.$intent = logIntent;
        this.$productDetails$inlined = c1335h;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(AbstractC2399p.k0(this.$intent.getEmojiList(), "", null, null, 0, null, null, 62, null));
        sb2.append(' ');
        String str = String.format(PurchaseStrings.INVALID_PRODUCT_NO_PRICE, Arrays.copyOf(new Object[]{this.$productDetails$inlined.e()}, 1));
        q.f(str, "format(...)");
        sb2.append(str);
        return sb2.toString();
    }
}
