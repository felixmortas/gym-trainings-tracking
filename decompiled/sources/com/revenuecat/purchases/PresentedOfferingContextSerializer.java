package com.revenuecat.purchases;

import kotlin.jvm.internal.N;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class PresentedOfferingContextSerializer implements p069ec.b {
    private static final int OFFERING_IDENTIFIER_INDEX = 0;
    private static final int PLACEMENT_IDENTIFIER_INDEX = 1;
    private static final int TARGETING_CONTEXT_INDEX = 2;
    public static final PresentedOfferingContextSerializer INSTANCE = new PresentedOfferingContextSerializer();
    private static final p069ec.b nullableStringSerializer = p083fc.a.p(p083fc.a.z(N.f30998a));
    private static final p069ec.b nullableTargetingContextSerializer = p083fc.a.p(TargetingContextSerializer.INSTANCE);
    private static final p097gc.e descriptor = p097gc.h.b("PresentedOfferingContext", new p097gc.e[0], PresentedOfferingContextSerializer$descriptor$1.INSTANCE);

    private PresentedOfferingContextSerializer() {
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.a
    public PresentedOfferingContext deserialize(p111hc.e decoder) {
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        p111hc.c cVarB = decoder.b(descriptor2);
        String strP = "";
        String str = null;
        PresentedOfferingContext.TargetingContext targetingContext = null;
        while (true) {
            PresentedOfferingContextSerializer presentedOfferingContextSerializer = INSTANCE;
            int iQ = cVarB.q(presentedOfferingContextSerializer.getDescriptor());
            if (iQ == -1) {
                PresentedOfferingContext presentedOfferingContext = new PresentedOfferingContext(strP, str, targetingContext);
                cVarB.c(descriptor2);
                return presentedOfferingContext;
            }
            if (iQ == 0) {
                strP = cVarB.p(presentedOfferingContextSerializer.getDescriptor(), 0);
            } else if (iQ == 1) {
                str = (String) hc.c.a.c(cVarB, presentedOfferingContextSerializer.getDescriptor(), 1, nullableStringSerializer, null, 8, null);
            } else {
                if (iQ != 2) {
                    throw new IllegalStateException(("Unexpected index: " + iQ).toString());
                }
                targetingContext = (PresentedOfferingContext.TargetingContext) hc.c.a.c(cVarB, presentedOfferingContextSerializer.getDescriptor(), 2, nullableTargetingContextSerializer, null, 8, null);
            }
        }
    }

    @Override // p069ec.h
    public void serialize(p111hc.f encoder, PresentedOfferingContext value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        p111hc.d dVarB = encoder.b(descriptor2);
        PresentedOfferingContextSerializer presentedOfferingContextSerializer = INSTANCE;
        dVarB.j(presentedOfferingContextSerializer.getDescriptor(), 0, value.getOfferingIdentifier());
        dVarB.e(presentedOfferingContextSerializer.getDescriptor(), 1, nullableStringSerializer, value.getPlacementIdentifier());
        dVarB.e(presentedOfferingContextSerializer.getDescriptor(), 2, nullableTargetingContextSerializer, value.getTargetingContext());
        dVarB.c(descriptor2);
    }
}
