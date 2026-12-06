package com.revenuecat.purchases;

import com.BV.LinearGradient.LinearGradientManager;
import ic.C;
import ic.C2038b0;
import ic.k0;
import java.util.Map;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class UiConfig$AppConfig$$serializer implements C {
    public static final UiConfig$AppConfig$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        UiConfig$AppConfig$$serializer uiConfig$AppConfig$$serializer = new UiConfig$AppConfig$$serializer();
        INSTANCE = uiConfig$AppConfig$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.UiConfig.AppConfig", uiConfig$AppConfig$$serializer, 2);
        c2038b0.l(LinearGradientManager.PROP_COLORS, true);
        c2038b0.l("fonts", true);
        descriptor = c2038b0;
    }

    private UiConfig$AppConfig$$serializer() {
    }

    @Override // ic.C
    public p069ec.b[] childSerializers() {
        p069ec.b[] bVarArr = UiConfig.AppConfig.$childSerializers;
        return new p069ec.b[]{bVarArr[0], bVarArr[1]};
    }

    @Override // p069ec.a
    public UiConfig.AppConfig deserialize(p111hc.e decoder) {
        Map map;
        Map map2;
        int i10;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        p111hc.c cVarB = decoder.b(descriptor2);
        p069ec.b[] bVarArr = UiConfig.AppConfig.$childSerializers;
        if (cVarB.o()) {
            map2 = (Map) cVarB.C(descriptor2, 0, bVarArr[0], null);
            map = (Map) cVarB.C(descriptor2, 1, bVarArr[1], null);
            i10 = 3;
        } else {
            boolean z10 = true;
            int i11 = 0;
            Map map3 = null;
            Map map4 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else if (iQ == 0) {
                    map4 = (Map) cVarB.C(descriptor2, 0, bVarArr[0], map4);
                    i11 |= 1;
                } else {
                    if (iQ != 1) {
                        throw new p069ec.j(iQ);
                    }
                    map3 = (Map) cVarB.C(descriptor2, 1, bVarArr[1], map3);
                    i11 |= 2;
                }
            }
            map = map3;
            map2 = map4;
            i10 = i11;
        }
        cVarB.c(descriptor2);
        return new UiConfig.AppConfig(i10, map2, map, (k0) null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(p111hc.f encoder, UiConfig.AppConfig value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        p111hc.d dVarB = encoder.b(descriptor2);
        UiConfig.AppConfig.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public p069ec.b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
