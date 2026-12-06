package com.revenuecat.purchases.virtualcurrencies;

import ic.C;
import ic.C2038b0;
import ic.H;
import ic.k0;
import ic.o0;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.j;
import p083fc.a;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class VirtualCurrency$$serializer implements C {
    public static final VirtualCurrency$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        VirtualCurrency$$serializer virtualCurrency$$serializer = new VirtualCurrency$$serializer();
        INSTANCE = virtualCurrency$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.virtualcurrencies.VirtualCurrency", virtualCurrency$$serializer, 4);
        c2038b0.l("balance", false);
        c2038b0.l("name", false);
        c2038b0.l("code", false);
        c2038b0.l("description", true);
        descriptor = c2038b0;
    }

    private VirtualCurrency$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        o0 o0Var = o0.f29743a;
        return new b[]{H.f29665a, o0Var, o0Var, a.p(o0Var)};
    }

    @Override // p069ec.a
    public VirtualCurrency deserialize(e decoder) {
        int iF;
        int i10;
        String str;
        String str2;
        String str3;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        if (cVarB.o()) {
            iF = cVarB.F(descriptor2, 0);
            String strP = cVarB.p(descriptor2, 1);
            String strP2 = cVarB.p(descriptor2, 2);
            str3 = (String) cVarB.j(descriptor2, 3, o0.f29743a, null);
            str2 = strP2;
            str = strP;
            i10 = 15;
        } else {
            boolean z10 = true;
            iF = 0;
            String strP3 = null;
            String strP4 = null;
            String str4 = null;
            int i11 = 0;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else if (iQ == 0) {
                    iF = cVarB.F(descriptor2, 0);
                    i11 |= 1;
                } else if (iQ == 1) {
                    strP3 = cVarB.p(descriptor2, 1);
                    i11 |= 2;
                } else if (iQ == 2) {
                    strP4 = cVarB.p(descriptor2, 2);
                    i11 |= 4;
                } else {
                    if (iQ != 3) {
                        throw new j(iQ);
                    }
                    str4 = (String) cVarB.j(descriptor2, 3, o0.f29743a, str4);
                    i11 |= 8;
                }
            }
            i10 = i11;
            str = strP3;
            str2 = strP4;
            str3 = str4;
        }
        int i12 = iF;
        cVarB.c(descriptor2);
        return new VirtualCurrency(i10, i12, str, str2, str3, (k0) null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, VirtualCurrency value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        VirtualCurrency.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
