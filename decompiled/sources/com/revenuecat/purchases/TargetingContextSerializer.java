package com.revenuecat.purchases;

import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class TargetingContextSerializer implements p069ec.b {
    private static final int REVISION_INDEX = 0;
    private static final int RULE_ID_INDEX = 1;
    public static final TargetingContextSerializer INSTANCE = new TargetingContextSerializer();
    private static final p097gc.e descriptor = p097gc.h.b("TargetingContext", new p097gc.e[0], TargetingContextSerializer$descriptor$1.INSTANCE);

    private TargetingContextSerializer() {
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.a
    public PresentedOfferingContext.TargetingContext deserialize(p111hc.e decoder) {
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        p111hc.c cVarB = decoder.b(descriptor2);
        String strP = "";
        int iF = 0;
        while (true) {
            TargetingContextSerializer targetingContextSerializer = INSTANCE;
            int iQ = cVarB.q(targetingContextSerializer.getDescriptor());
            if (iQ == -1) {
                PresentedOfferingContext.TargetingContext targetingContext = new PresentedOfferingContext.TargetingContext(iF, strP);
                cVarB.c(descriptor2);
                return targetingContext;
            }
            if (iQ == 0) {
                iF = cVarB.F(targetingContextSerializer.getDescriptor(), 0);
            } else {
                if (iQ != 1) {
                    throw new IllegalStateException(("Unexpected index: " + iQ).toString());
                }
                strP = cVarB.p(targetingContextSerializer.getDescriptor(), 1);
            }
        }
    }

    @Override // p069ec.h
    public void serialize(p111hc.f encoder, PresentedOfferingContext.TargetingContext value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        p111hc.d dVarB = encoder.b(descriptor2);
        TargetingContextSerializer targetingContextSerializer = INSTANCE;
        dVarB.C(targetingContextSerializer.getDescriptor(), 0, value.getRevision());
        dVarB.j(targetingContextSerializer.getDescriptor(), 1, value.getRuleId());
        dVarB.c(descriptor2);
    }
}
