package com.revenuecat.purchases.paywalls.components.properties;

import ic.B;
import ic.C;
import ic.C2038b0;
import ic.k0;
import java.util.List;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.j;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class ColorInfo$Gradient$Linear$$serializer implements C {
    public static final ColorInfo$Gradient$Linear$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        ColorInfo$Gradient$Linear$$serializer colorInfo$Gradient$Linear$$serializer = new ColorInfo$Gradient$Linear$$serializer();
        INSTANCE = colorInfo$Gradient$Linear$$serializer;
        C2038b0 c2038b0 = new C2038b0("linear", colorInfo$Gradient$Linear$$serializer, 2);
        c2038b0.l("degrees", false);
        c2038b0.l("points", false);
        descriptor = c2038b0;
    }

    private ColorInfo$Gradient$Linear$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        return new b[]{B.f29653a, ColorInfo.Gradient.Linear.$childSerializers[1]};
    }

    @Override // p069ec.a
    public ColorInfo.Gradient.Linear deserialize(e decoder) {
        List list;
        float f10;
        int i10;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        b[] bVarArr = ColorInfo.Gradient.Linear.$childSerializers;
        k0 k0Var = null;
        if (cVarB.o()) {
            f10 = cVarB.f(descriptor2, 0);
            list = (List) cVarB.C(descriptor2, 1, bVarArr[1], null);
            i10 = 3;
        } else {
            float f11 = 0.0f;
            boolean z10 = true;
            int i11 = 0;
            List list2 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else if (iQ == 0) {
                    f11 = cVarB.f(descriptor2, 0);
                    i11 |= 1;
                } else {
                    if (iQ != 1) {
                        throw new j(iQ);
                    }
                    list2 = (List) cVarB.C(descriptor2, 1, bVarArr[1], list2);
                    i11 |= 2;
                }
            }
            list = list2;
            f10 = f11;
            i10 = i11;
        }
        cVarB.c(descriptor2);
        return new ColorInfo.Gradient.Linear(i10, f10, list, k0Var);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, ColorInfo.Gradient.Linear value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        ColorInfo.Gradient.Linear.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
