package com.revenuecat.purchases.paywalls.components.properties;

import ic.C;
import ic.C2038b0;
import ic.H;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.j;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class CornerRadiuses$Percentage$$serializer implements C {
    public static final CornerRadiuses$Percentage$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        CornerRadiuses$Percentage$$serializer cornerRadiuses$Percentage$$serializer = new CornerRadiuses$Percentage$$serializer();
        INSTANCE = cornerRadiuses$Percentage$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.components.properties.CornerRadiuses.Percentage", cornerRadiuses$Percentage$$serializer, 4);
        c2038b0.l("top_leading", false);
        c2038b0.l("top_trailing", false);
        c2038b0.l("bottom_leading", false);
        c2038b0.l("bottom_trailing", false);
        descriptor = c2038b0;
    }

    private CornerRadiuses$Percentage$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        H h10 = H.f29665a;
        return new b[]{h10, h10, h10, h10};
    }

    @Override // p069ec.a
    public CornerRadiuses.Percentage deserialize(e decoder) {
        int iF;
        int iF2;
        int i10;
        int i11;
        int i12;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        if (cVarB.o()) {
            iF = cVarB.F(descriptor2, 0);
            int iF3 = cVarB.F(descriptor2, 1);
            int iF4 = cVarB.F(descriptor2, 2);
            iF2 = cVarB.F(descriptor2, 3);
            i10 = iF4;
            i11 = iF3;
            i12 = 15;
        } else {
            boolean z10 = true;
            iF = 0;
            int iF5 = 0;
            int iF6 = 0;
            int iF7 = 0;
            int i13 = 0;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else if (iQ == 0) {
                    iF = cVarB.F(descriptor2, 0);
                    i13 |= 1;
                } else if (iQ == 1) {
                    iF7 = cVarB.F(descriptor2, 1);
                    i13 |= 2;
                } else if (iQ == 2) {
                    iF6 = cVarB.F(descriptor2, 2);
                    i13 |= 4;
                } else {
                    if (iQ != 3) {
                        throw new j(iQ);
                    }
                    iF5 = cVarB.F(descriptor2, 3);
                    i13 |= 8;
                }
            }
            iF2 = iF5;
            i10 = iF6;
            i11 = iF7;
            i12 = i13;
        }
        int i14 = iF;
        cVarB.c(descriptor2);
        return new CornerRadiuses.Percentage(i12, i14, i11, i10, iF2, null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, CornerRadiuses.Percentage value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        CornerRadiuses.Percentage.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
