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
public final class Border$$serializer implements C {
    public static final Border$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        Border$$serializer border$$serializer = new Border$$serializer();
        INSTANCE = border$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.components.properties.Border", border$$serializer, 2);
        c2038b0.l(ViewProps.COLOR, false);
        c2038b0.l("width", false);
        descriptor = c2038b0;
    }

    private Border$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        return new b[]{ColorScheme$$serializer.INSTANCE, C2057t.f29761a};
    }

    @Override // p069ec.a
    public Border deserialize(e decoder) {
        ColorScheme colorScheme;
        int i10;
        double dA;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        if (cVarB.o()) {
            colorScheme = (ColorScheme) cVarB.C(descriptor2, 0, ColorScheme$$serializer.INSTANCE, null);
            i10 = 3;
            dA = cVarB.A(descriptor2, 1);
        } else {
            double dA2 = 0.0d;
            boolean z10 = true;
            colorScheme = null;
            i10 = 0;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else if (iQ == 0) {
                    colorScheme = (ColorScheme) cVarB.C(descriptor2, 0, ColorScheme$$serializer.INSTANCE, colorScheme);
                    i10 |= 1;
                } else {
                    if (iQ != 1) {
                        throw new j(iQ);
                    }
                    dA2 = cVarB.A(descriptor2, 1);
                    i10 |= 2;
                }
            }
            dA = dA2;
        }
        ColorScheme colorScheme2 = colorScheme;
        int i11 = i10;
        cVarB.c(descriptor2);
        return new Border(i11, colorScheme2, dA, null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, Border value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        Border.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
