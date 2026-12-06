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
public final class Dimension$ZLayer$$serializer implements C {
    public static final Dimension$ZLayer$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        Dimension$ZLayer$$serializer dimension$ZLayer$$serializer = new Dimension$ZLayer$$serializer();
        INSTANCE = dimension$ZLayer$$serializer;
        C2038b0 c2038b0 = new C2038b0("zlayer", dimension$ZLayer$$serializer, 1);
        c2038b0.l("alignment", false);
        descriptor = c2038b0;
    }

    private Dimension$ZLayer$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        return new b[]{TwoDimensionalAlignmentDeserializer.INSTANCE};
    }

    @Override // p069ec.a
    public Dimension.ZLayer deserialize(e decoder) {
        TwoDimensionalAlignment twoDimensionalAlignment;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        int i10 = 1;
        k0 k0Var = null;
        if (cVarB.o()) {
            twoDimensionalAlignment = (TwoDimensionalAlignment) cVarB.C(descriptor2, 0, TwoDimensionalAlignmentDeserializer.INSTANCE, null);
        } else {
            boolean z10 = true;
            int i11 = 0;
            twoDimensionalAlignment = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else {
                    if (iQ != 0) {
                        throw new j(iQ);
                    }
                    twoDimensionalAlignment = (TwoDimensionalAlignment) cVarB.C(descriptor2, 0, TwoDimensionalAlignmentDeserializer.INSTANCE, twoDimensionalAlignment);
                    i11 = 1;
                }
            }
            i10 = i11;
        }
        cVarB.c(descriptor2);
        return new Dimension.ZLayer(i10, twoDimensionalAlignment, k0Var);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, Dimension.ZLayer value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        dVarB.e(descriptor2, 0, TwoDimensionalAlignmentDeserializer.INSTANCE, value.alignment);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
