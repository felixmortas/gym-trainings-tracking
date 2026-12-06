package com.revenuecat.purchases.paywalls.components.properties;

import ic.C;
import ic.C2038b0;
import ic.C2057t;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.j;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class CornerRadiuses$Dp$$serializer implements C {
    public static final CornerRadiuses$Dp$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        CornerRadiuses$Dp$$serializer cornerRadiuses$Dp$$serializer = new CornerRadiuses$Dp$$serializer();
        INSTANCE = cornerRadiuses$Dp$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.components.properties.CornerRadiuses.Dp", cornerRadiuses$Dp$$serializer, 4);
        c2038b0.l("top_leading", false);
        c2038b0.l("top_trailing", false);
        c2038b0.l("bottom_leading", false);
        c2038b0.l("bottom_trailing", false);
        descriptor = c2038b0;
    }

    private CornerRadiuses$Dp$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        C2057t c2057t = C2057t.f29761a;
        return new b[]{c2057t, c2057t, c2057t, c2057t};
    }

    @Override // p069ec.a
    public CornerRadiuses.Dp deserialize(e decoder) {
        int i10;
        double dA;
        double d10;
        double d11;
        double d12;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        if (cVarB.o()) {
            double dA2 = cVarB.A(descriptor2, 0);
            double dA3 = cVarB.A(descriptor2, 1);
            double dA4 = cVarB.A(descriptor2, 2);
            dA = cVarB.A(descriptor2, 3);
            d10 = dA4;
            d11 = dA2;
            d12 = dA3;
            i10 = 15;
        } else {
            double dA5 = 0.0d;
            boolean z10 = true;
            int i11 = 0;
            double dA6 = 0.0d;
            double dA7 = 0.0d;
            double dA8 = 0.0d;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else if (iQ == 0) {
                    dA7 = cVarB.A(descriptor2, 0);
                    i11 |= 1;
                } else if (iQ == 1) {
                    dA8 = cVarB.A(descriptor2, 1);
                    i11 |= 2;
                } else if (iQ == 2) {
                    dA6 = cVarB.A(descriptor2, 2);
                    i11 |= 4;
                } else {
                    if (iQ != 3) {
                        throw new j(iQ);
                    }
                    dA5 = cVarB.A(descriptor2, 3);
                    i11 |= 8;
                }
            }
            i10 = i11;
            dA = dA5;
            d10 = dA6;
            d11 = dA7;
            d12 = dA8;
        }
        cVarB.c(descriptor2);
        return new CornerRadiuses.Dp(i10, d11, d12, d10, dA, null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, CornerRadiuses.Dp value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        CornerRadiuses.Dp.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
