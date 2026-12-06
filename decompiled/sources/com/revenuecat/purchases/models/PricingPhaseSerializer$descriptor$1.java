package com.revenuecat.purchases.models;

import com.amazon.a.a.o.b;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p097gc.a;
import p293vb.H;

/* JADX INFO: loaded from: classes2.dex */
final class PricingPhaseSerializer$descriptor$1 extends r implements Function1 {
    public static final PricingPhaseSerializer$descriptor$1 INSTANCE = new PricingPhaseSerializer$descriptor$1();

    PricingPhaseSerializer$descriptor$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((a) obj);
        return H.f36859a;
    }

    public final void invoke(a buildClassSerialDescriptor) {
        q.g(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
        a.b(buildClassSerialDescriptor, "billing_period", PeriodSerializer.INSTANCE.getDescriptor(), null, false, 12, null);
        a.b(buildClassSerialDescriptor, "recurrence_mode", RecurrenceModeSerializer.INSTANCE.getDescriptor(), null, false, 12, null);
        a.b(buildClassSerialDescriptor, "billing_cycle_count", PricingPhaseSerializer.nullableIntSerializer.getDescriptor(), null, false, 12, null);
        a.b(buildClassSerialDescriptor, b.f17876x, PriceSerializer.INSTANCE.getDescriptor(), null, false, 12, null);
    }
}
