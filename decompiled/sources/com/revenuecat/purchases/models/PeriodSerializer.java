package com.revenuecat.purchases.models;

import kotlin.jvm.internal.q;
import p069ec.b;
import p097gc.e;
import p097gc.h;
import p111hc.c;
import p111hc.d;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class PeriodSerializer implements b {
    private static final int ISO8601_INDEX = 2;
    private static final int UNIT_INDEX = 1;
    private static final int VALUE_INDEX = 0;
    public static final PeriodSerializer INSTANCE = new PeriodSerializer();
    private static final e descriptor = h.b("Period", new e[0], PeriodSerializer$descriptor$1.INSTANCE);

    private PeriodSerializer() {
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.a
    public Period deserialize(p111hc.e decoder) {
        q.g(decoder, "decoder");
        e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        Period.Unit unitValueOf = Period.Unit.UNKNOWN;
        String strP = "";
        int iF = 0;
        while (true) {
            PeriodSerializer periodSerializer = INSTANCE;
            int iQ = cVarB.q(periodSerializer.getDescriptor());
            if (iQ == -1) {
                Period period = new Period(iF, unitValueOf, strP);
                cVarB.c(descriptor2);
                return period;
            }
            if (iQ == 0) {
                iF = cVarB.F(periodSerializer.getDescriptor(), 0);
            } else if (iQ == 1) {
                unitValueOf = Period.Unit.valueOf(cVarB.p(periodSerializer.getDescriptor(), 1));
            } else {
                if (iQ != 2) {
                    throw new IllegalStateException(("Unexpected index: " + iQ).toString());
                }
                strP = cVarB.p(periodSerializer.getDescriptor(), 2);
            }
        }
    }

    @Override // p069ec.h
    public void serialize(f encoder, Period value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        PeriodSerializer periodSerializer = INSTANCE;
        dVarB.C(periodSerializer.getDescriptor(), 0, value.getValue());
        dVarB.j(periodSerializer.getDescriptor(), 1, value.getUnit().name());
        dVarB.j(periodSerializer.getDescriptor(), 2, value.getIso8601());
        dVarB.c(descriptor2);
    }
}
