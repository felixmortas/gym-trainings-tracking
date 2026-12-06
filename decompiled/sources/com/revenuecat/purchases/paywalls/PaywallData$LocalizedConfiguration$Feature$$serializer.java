package com.revenuecat.purchases.paywalls;

import ic.C;
import ic.C2038b0;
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
public final class PaywallData$LocalizedConfiguration$Feature$$serializer implements C {
    public static final PaywallData$LocalizedConfiguration$Feature$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        PaywallData$LocalizedConfiguration$Feature$$serializer paywallData$LocalizedConfiguration$Feature$$serializer = new PaywallData$LocalizedConfiguration$Feature$$serializer();
        INSTANCE = paywallData$LocalizedConfiguration$Feature$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.PaywallData.LocalizedConfiguration.Feature", paywallData$LocalizedConfiguration$Feature$$serializer, 3);
        c2038b0.l("title", false);
        c2038b0.l("content", true);
        c2038b0.l("icon_id", true);
        descriptor = c2038b0;
    }

    private PaywallData$LocalizedConfiguration$Feature$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        o0 o0Var = o0.f29743a;
        return new b[]{o0Var, a.p(o0Var), a.p(o0Var)};
    }

    @Override // p069ec.a
    public PaywallData.LocalizedConfiguration.Feature deserialize(e decoder) {
        int i10;
        String str;
        String str2;
        String str3;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        String strP = null;
        if (cVarB.o()) {
            String strP2 = cVarB.p(descriptor2, 0);
            o0 o0Var = o0.f29743a;
            String str4 = (String) cVarB.j(descriptor2, 1, o0Var, null);
            str = strP2;
            str3 = (String) cVarB.j(descriptor2, 2, o0Var, null);
            str2 = str4;
            i10 = 7;
        } else {
            boolean z10 = true;
            int i11 = 0;
            String str5 = null;
            String str6 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else if (iQ == 0) {
                    strP = cVarB.p(descriptor2, 0);
                    i11 |= 1;
                } else if (iQ == 1) {
                    str5 = (String) cVarB.j(descriptor2, 1, o0.f29743a, str5);
                    i11 |= 2;
                } else {
                    if (iQ != 2) {
                        throw new j(iQ);
                    }
                    str6 = (String) cVarB.j(descriptor2, 2, o0.f29743a, str6);
                    i11 |= 4;
                }
            }
            i10 = i11;
            str = strP;
            str2 = str5;
            str3 = str6;
        }
        cVarB.c(descriptor2);
        return new PaywallData.LocalizedConfiguration.Feature(i10, str, str2, str3, (k0) null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, PaywallData.LocalizedConfiguration.Feature value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        PaywallData.LocalizedConfiguration.Feature.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
