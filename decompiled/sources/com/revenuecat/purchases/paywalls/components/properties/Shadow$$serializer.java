package com.revenuecat.purchases.paywalls.components.properties;

import com.facebook.react.uimanager.ViewProps;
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
public final class Shadow$$serializer implements C {
    public static final Shadow$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        Shadow$$serializer shadow$$serializer = new Shadow$$serializer();
        INSTANCE = shadow$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.components.properties.Shadow", shadow$$serializer, 4);
        c2038b0.l(ViewProps.COLOR, false);
        c2038b0.l("radius", false);
        c2038b0.l("x", false);
        c2038b0.l("y", false);
        descriptor = c2038b0;
    }

    private Shadow$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        C2057t c2057t = C2057t.f29761a;
        return new b[]{ColorScheme$$serializer.INSTANCE, c2057t, c2057t, c2057t};
    }

    @Override // p069ec.a
    public Shadow deserialize(e decoder) {
        int i10;
        ColorScheme colorScheme;
        double dA;
        double d10;
        double d11;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        ColorScheme colorScheme2 = null;
        if (cVarB.o()) {
            ColorScheme colorScheme3 = (ColorScheme) cVarB.C(descriptor2, 0, ColorScheme$$serializer.INSTANCE, null);
            double dA2 = cVarB.A(descriptor2, 1);
            double dA3 = cVarB.A(descriptor2, 2);
            colorScheme = colorScheme3;
            dA = cVarB.A(descriptor2, 3);
            d10 = dA2;
            d11 = dA3;
            i10 = 15;
        } else {
            double dA4 = 0.0d;
            boolean z10 = true;
            int i11 = 0;
            double dA5 = 0.0d;
            double dA6 = 0.0d;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else if (iQ == 0) {
                    colorScheme2 = (ColorScheme) cVarB.C(descriptor2, 0, ColorScheme$$serializer.INSTANCE, colorScheme2);
                    i11 |= 1;
                } else if (iQ == 1) {
                    dA5 = cVarB.A(descriptor2, 1);
                    i11 |= 2;
                } else if (iQ == 2) {
                    dA6 = cVarB.A(descriptor2, 2);
                    i11 |= 4;
                } else {
                    if (iQ != 3) {
                        throw new j(iQ);
                    }
                    dA4 = cVarB.A(descriptor2, 3);
                    i11 |= 8;
                }
            }
            i10 = i11;
            colorScheme = colorScheme2;
            dA = dA4;
            d10 = dA5;
            d11 = dA6;
        }
        cVarB.c(descriptor2);
        return new Shadow(i10, colorScheme, d10, d11, dA, null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, Shadow value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        Shadow.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
