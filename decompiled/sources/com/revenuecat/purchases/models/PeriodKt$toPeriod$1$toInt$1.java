package com.revenuecat.purchases.models;

import Rb.m;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;

/* JADX INFO: loaded from: classes2.dex */
final class PeriodKt$toPeriod$1$toInt$1 extends r implements Function1 {
    public static final PeriodKt$toPeriod$1$toInt$1 INSTANCE = new PeriodKt$toPeriod$1$toInt$1();

    PeriodKt$toPeriod$1$toInt$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Integer invoke(String part) {
        q.g(part, "part");
        Integer numL = m.l(m.W0(part, 1));
        return Integer.valueOf(numL != null ? numL.intValue() : 0);
    }
}
