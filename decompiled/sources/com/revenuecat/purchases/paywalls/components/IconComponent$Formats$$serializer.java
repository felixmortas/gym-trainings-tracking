package com.revenuecat.purchases.paywalls.components;

import ic.C;
import ic.C2038b0;
import ic.o0;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.j;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class IconComponent$Formats$$serializer implements C {
    public static final IconComponent$Formats$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        IconComponent$Formats$$serializer iconComponent$Formats$$serializer = new IconComponent$Formats$$serializer();
        INSTANCE = iconComponent$Formats$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.components.IconComponent.Formats", iconComponent$Formats$$serializer, 1);
        c2038b0.l("webp", false);
        descriptor = c2038b0;
    }

    private IconComponent$Formats$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        return new b[]{o0.f29743a};
    }

    @Override // p069ec.a
    public IconComponent.Formats deserialize(e decoder) {
        String strP;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        int i10 = 1;
        if (cVarB.o()) {
            strP = cVarB.p(descriptor2, 0);
        } else {
            boolean z10 = true;
            int i11 = 0;
            strP = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else {
                    if (iQ != 0) {
                        throw new j(iQ);
                    }
                    strP = cVarB.p(descriptor2, 0);
                    i11 = 1;
                }
            }
            i10 = i11;
        }
        cVarB.c(descriptor2);
        return new IconComponent.Formats(i10, strP, null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, IconComponent.Formats value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        dVarB.j(descriptor2, 0, value.webp);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
