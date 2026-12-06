package com.revenuecat.purchases.paywalls.components.properties;

import com.revenuecat.purchases.ColorAlias;
import com.revenuecat.purchases.ColorAlias$$serializer;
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
public final class ColorInfo$Alias$$serializer implements C {
    public static final ColorInfo$Alias$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        ColorInfo$Alias$$serializer colorInfo$Alias$$serializer = new ColorInfo$Alias$$serializer();
        INSTANCE = colorInfo$Alias$$serializer;
        C2038b0 c2038b0 = new C2038b0("alias", colorInfo$Alias$$serializer, 1);
        c2038b0.l("value", false);
        descriptor = c2038b0;
    }

    private ColorInfo$Alias$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        return new b[]{ColorAlias$$serializer.INSTANCE};
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p069ec.a
    public ColorInfo.Alias deserialize(e decoder) {
        String strM56unboximpl;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        int i10 = 1;
        k0 k0Var = null;
        Object[] objArr = 0;
        if (cVarB.o()) {
            ColorAlias colorAlias = (ColorAlias) cVarB.C(descriptor2, 0, ColorAlias$$serializer.INSTANCE, null);
            strM56unboximpl = colorAlias != null ? colorAlias.m56unboximpl() : null;
        } else {
            Object[] objArr2 = true;
            int i11 = 0;
            strM56unboximpl = null;
            while (objArr2 != false) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    objArr2 = false;
                } else {
                    if (iQ != 0) {
                        throw new j(iQ);
                    }
                    ColorAlias colorAlias2 = (ColorAlias) cVarB.C(descriptor2, 0, ColorAlias$$serializer.INSTANCE, strM56unboximpl != null ? ColorAlias.m50boximpl(strM56unboximpl) : null);
                    strM56unboximpl = colorAlias2 != null ? colorAlias2.m56unboximpl() : null;
                    i11 = 1;
                }
            }
            i10 = i11;
        }
        cVarB.c(descriptor2);
        return new ColorInfo.Alias(i10, strM56unboximpl, k0Var, objArr == true ? 1 : 0);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, ColorInfo.Alias value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        dVarB.e(descriptor2, 0, ColorAlias$$serializer.INSTANCE, ColorAlias.m50boximpl(value.value));
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
