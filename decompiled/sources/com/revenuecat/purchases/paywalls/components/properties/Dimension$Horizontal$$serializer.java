package com.revenuecat.purchases.paywalls.components.properties;

import ic.C;
import ic.C2038b0;
import ic.k0;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.j;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class Dimension$Horizontal$$serializer implements C {
    public static final Dimension$Horizontal$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        Dimension$Horizontal$$serializer dimension$Horizontal$$serializer = new Dimension$Horizontal$$serializer();
        INSTANCE = dimension$Horizontal$$serializer;
        C2038b0 c2038b0 = new C2038b0("horizontal", dimension$Horizontal$$serializer, 2);
        c2038b0.l("alignment", false);
        c2038b0.l("distribution", false);
        descriptor = c2038b0;
    }

    private Dimension$Horizontal$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        return new b[]{VerticalAlignmentDeserializer.INSTANCE, FlexDistributionDeserializer.INSTANCE};
    }

    @Override // p069ec.a
    public Dimension.Horizontal deserialize(e decoder) {
        VerticalAlignment verticalAlignment;
        FlexDistribution flexDistribution;
        int i10;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        k0 k0Var = null;
        if (cVarB.o()) {
            verticalAlignment = (VerticalAlignment) cVarB.C(descriptor2, 0, VerticalAlignmentDeserializer.INSTANCE, null);
            flexDistribution = (FlexDistribution) cVarB.C(descriptor2, 1, FlexDistributionDeserializer.INSTANCE, null);
            i10 = 3;
        } else {
            boolean z10 = true;
            int i11 = 0;
            verticalAlignment = null;
            FlexDistribution flexDistribution2 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else if (iQ == 0) {
                    verticalAlignment = (VerticalAlignment) cVarB.C(descriptor2, 0, VerticalAlignmentDeserializer.INSTANCE, verticalAlignment);
                    i11 |= 1;
                } else {
                    if (iQ != 1) {
                        throw new j(iQ);
                    }
                    flexDistribution2 = (FlexDistribution) cVarB.C(descriptor2, 1, FlexDistributionDeserializer.INSTANCE, flexDistribution2);
                    i11 |= 2;
                }
            }
            flexDistribution = flexDistribution2;
            i10 = i11;
        }
        cVarB.c(descriptor2);
        return new Dimension.Horizontal(i10, verticalAlignment, flexDistribution, k0Var);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, Dimension.Horizontal value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        Dimension.Horizontal.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
