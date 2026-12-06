package com.revenuecat.purchases.common.caching;

import com.revenuecat.purchases.common.SharedPreferencesManager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.r;

/* JADX INFO: loaded from: classes2.dex */
final class DeviceCache$apiKeyPrefix$2 extends r implements Function0 {
    final /* synthetic */ DeviceCache this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DeviceCache$apiKeyPrefix$2(DeviceCache deviceCache) {
        super(0);
        this.this$0 = deviceCache;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return SharedPreferencesManager.SHARED_PREFERENCES_PREFIX + this.this$0.apiKey;
    }
}
