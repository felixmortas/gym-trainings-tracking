package com.revenuecat.purchases.models;

import kotlin.jvm.internal.p;
import kotlin.jvm.internal.q;
import p069ec.b;
import p083fc.a;
import p097gc.e;
import p097gc.h;
import p111hc.c;
import p111hc.d;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class PricingPhaseSerializer implements b {
    private static final int BILLING_CYCLE_COUNT_INDEX = 2;
    private static final int BILLING_PERIOD_INDEX = 0;
    private static final int PRICE_INDEX = 3;
    private static final int RECURRENCE_MODE_INDEX = 1;
    public static final PricingPhaseSerializer INSTANCE = new PricingPhaseSerializer();
    private static final b nullableIntSerializer = a.p(a.w(p.f31015a));
    private static final e descriptor = h.b("PricingPhase", new e[0], PricingPhaseSerializer$descriptor$1.INSTANCE);

    private PricingPhaseSerializer() {
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.a
    public PricingPhase deserialize(p111hc.e decoder) {
        q.g(decoder, "decoder");
        e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        Period period = null;
        RecurrenceMode recurrenceMode = null;
        Integer num = null;
        Price price = null;
        while (true) {
            PricingPhaseSerializer pricingPhaseSerializer = INSTANCE;
            int iQ = cVarB.q(pricingPhaseSerializer.getDescriptor());
            if (iQ == -1) {
                q.d(period);
                q.d(recurrenceMode);
                q.d(price);
                PricingPhase pricingPhase = new PricingPhase(period, recurrenceMode, num, price);
                cVarB.c(descriptor2);
                return pricingPhase;
            }
            if (iQ == 0) {
                period = (Period) c.a.c(cVarB, pricingPhaseSerializer.getDescriptor(), 0, PeriodSerializer.INSTANCE, null, 8, null);
            } else if (iQ == 1) {
                recurrenceMode = (RecurrenceMode) c.a.c(cVarB, pricingPhaseSerializer.getDescriptor(), 1, RecurrenceModeSerializer.INSTANCE, null, 8, null);
            } else if (iQ == 2) {
                num = (Integer) c.a.c(cVarB, pricingPhaseSerializer.getDescriptor(), 2, nullableIntSerializer, null, 8, null);
            } else {
                if (iQ != 3) {
                    throw new IllegalStateException(("Unexpected index: " + iQ).toString());
                }
                price = (Price) c.a.c(cVarB, pricingPhaseSerializer.getDescriptor(), 3, PriceSerializer.INSTANCE, null, 8, null);
            }
        }
    }

    @Override // p069ec.h
    public void serialize(f encoder, PricingPhase value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        PricingPhaseSerializer pricingPhaseSerializer = INSTANCE;
        dVarB.e(pricingPhaseSerializer.getDescriptor(), 0, PeriodSerializer.INSTANCE, value.getBillingPeriod());
        dVarB.e(pricingPhaseSerializer.getDescriptor(), 1, RecurrenceModeSerializer.INSTANCE, value.getRecurrenceMode());
        dVarB.e(pricingPhaseSerializer.getDescriptor(), 2, nullableIntSerializer, value.getBillingCycleCount());
        dVarB.e(pricingPhaseSerializer.getDescriptor(), 3, PriceSerializer.INSTANCE, value.getPrice());
        dVarB.c(descriptor2);
    }
}
