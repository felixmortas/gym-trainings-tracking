package com.revenuecat.purchases.common.caching;

import Sb.a;
import Sb.c;
import Sb.d;
import kotlin.jvm.internal.N;
import p069ec.b;

/* JADX INFO: loaded from: classes2.dex */
public final class DeviceCacheKt {
    public static final int CUSTOMER_INFO_SCHEMA_VERSION = 3;
    private static final long PRODUCT_ENTITLEMENT_MAPPING_CACHE_REFRESH_PERIOD;
    private static final String SHARED_PREFERENCES_PREFIX = "com.revenuecat.purchases.";
    private static final b tokenMapSerializer;

    static {
        a.C0152a c0152a = a.f7295b;
        PRODUCT_ENTITLEMENT_MAPPING_CACHE_REFRESH_PERIOD = c.s(25, d.HOURS);
        tokenMapSerializer = p083fc.a.i(p083fc.a.z(N.f30998a), TokenCacheEntry.Companion.serializer());
    }
}
