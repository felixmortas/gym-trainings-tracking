package com.revenuecat.purchases.hybridcommon.mappers;

import Tb.G;
import Tb.Y;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.r;

/* JADX INFO: loaded from: classes2.dex */
final class MappersHelpersKt$mapperDispatcher$2 extends r implements Function0 {
    public static final MappersHelpersKt$mapperDispatcher$2 INSTANCE = new MappersHelpersKt$mapperDispatcher$2();

    MappersHelpersKt$mapperDispatcher$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final G invoke() {
        G overrideMapperDispatcher = MappersHelpersKt.getOverrideMapperDispatcher();
        return overrideMapperDispatcher == null ? Y.a() : overrideMapperDispatcher;
    }
}
