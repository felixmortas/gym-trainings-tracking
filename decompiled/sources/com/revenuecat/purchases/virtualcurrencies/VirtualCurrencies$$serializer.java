package com.revenuecat.purchases.virtualcurrencies;

import ic.C;
import ic.C2038b0;
import java.util.Map;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.j;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class VirtualCurrencies$$serializer implements C {
    public static final VirtualCurrencies$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        VirtualCurrencies$$serializer virtualCurrencies$$serializer = new VirtualCurrencies$$serializer();
        INSTANCE = virtualCurrencies$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.virtualcurrencies.VirtualCurrencies", virtualCurrencies$$serializer, 1);
        c2038b0.l("virtual_currencies", false);
        descriptor = c2038b0;
    }

    private VirtualCurrencies$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        return new b[]{VirtualCurrencies.$childSerializers[0]};
    }

    @Override // p069ec.a
    public VirtualCurrencies deserialize(e decoder) {
        Map map;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        b[] bVarArr = VirtualCurrencies.$childSerializers;
        int i10 = 1;
        if (cVarB.o()) {
            map = (Map) cVarB.C(descriptor2, 0, bVarArr[0], null);
        } else {
            boolean z10 = true;
            int i11 = 0;
            Map map2 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else {
                    if (iQ != 0) {
                        throw new j(iQ);
                    }
                    map2 = (Map) cVarB.C(descriptor2, 0, bVarArr[0], map2);
                    i11 = 1;
                }
            }
            map = map2;
            i10 = i11;
        }
        cVarB.c(descriptor2);
        return new VirtualCurrencies(i10, map, null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, VirtualCurrencies value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        dVarB.e(descriptor2, 0, VirtualCurrencies.$childSerializers[0], value.all);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
