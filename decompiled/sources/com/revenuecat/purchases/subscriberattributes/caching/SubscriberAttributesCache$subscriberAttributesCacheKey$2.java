package com.revenuecat.purchases.subscriberattributes.caching;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.r;

/* JADX INFO: loaded from: classes2.dex */
final class SubscriberAttributesCache$subscriberAttributesCacheKey$2 extends r implements Function0 {
    final /* synthetic */ SubscriberAttributesCache this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SubscriberAttributesCache$subscriberAttributesCacheKey$2(SubscriberAttributesCache subscriberAttributesCache) {
        super(0);
        this.this$0 = subscriberAttributesCache;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return this.this$0.getDeviceCache$purchases_defaultsBc8Release().newKey$purchases_defaultsBc8Release("subscriberAttributes");
    }
}
