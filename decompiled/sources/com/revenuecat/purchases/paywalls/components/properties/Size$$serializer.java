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
public final class Size$$serializer implements C {
    public static final Size$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        Size$$serializer size$$serializer = new Size$$serializer();
        INSTANCE = size$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.components.properties.Size", size$$serializer, 2);
        c2038b0.l("width", false);
        c2038b0.l("height", false);
        descriptor = c2038b0;
    }

    private Size$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        SizeConstraintDeserializer sizeConstraintDeserializer = SizeConstraintDeserializer.INSTANCE;
        return new b[]{sizeConstraintDeserializer, sizeConstraintDeserializer};
    }

    @Override // p069ec.a
    public Size deserialize(e decoder) {
        SizeConstraint sizeConstraint;
        int i10;
        SizeConstraint sizeConstraint2;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        k0 k0Var = null;
        if (cVarB.o()) {
            SizeConstraintDeserializer sizeConstraintDeserializer = SizeConstraintDeserializer.INSTANCE;
            sizeConstraint2 = (SizeConstraint) cVarB.C(descriptor2, 0, sizeConstraintDeserializer, null);
            sizeConstraint = (SizeConstraint) cVarB.C(descriptor2, 1, sizeConstraintDeserializer, null);
            i10 = 3;
        } else {
            boolean z10 = true;
            int i11 = 0;
            sizeConstraint = null;
            SizeConstraint sizeConstraint3 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else if (iQ == 0) {
                    sizeConstraint3 = (SizeConstraint) cVarB.C(descriptor2, 0, SizeConstraintDeserializer.INSTANCE, sizeConstraint3);
                    i11 |= 1;
                } else {
                    if (iQ != 1) {
                        throw new j(iQ);
                    }
                    sizeConstraint = (SizeConstraint) cVarB.C(descriptor2, 1, SizeConstraintDeserializer.INSTANCE, sizeConstraint);
                    i11 |= 2;
                }
            }
            i10 = i11;
            sizeConstraint2 = sizeConstraint3;
        }
        cVarB.c(descriptor2);
        return new Size(i10, sizeConstraint2, sizeConstraint, k0Var);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, Size value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        Size.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
