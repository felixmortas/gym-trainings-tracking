package com.revenuecat.purchases.paywalls;

import ic.C;
import ic.C2038b0;
import ic.o0;
import io.sentry.protocol.SdkVersion;
import java.util.List;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.j;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class PaywallData$Configuration$Tier$$serializer implements C {
    public static final PaywallData$Configuration$Tier$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        PaywallData$Configuration$Tier$$serializer paywallData$Configuration$Tier$$serializer = new PaywallData$Configuration$Tier$$serializer();
        INSTANCE = paywallData$Configuration$Tier$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.PaywallData.Configuration.Tier", paywallData$Configuration$Tier$$serializer, 3);
        c2038b0.l("id", false);
        c2038b0.l(SdkVersion.JsonKeys.PACKAGES, false);
        c2038b0.l("default_package", false);
        descriptor = c2038b0;
    }

    private PaywallData$Configuration$Tier$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        b bVar = PaywallData.Configuration.Tier.$childSerializers[1];
        o0 o0Var = o0.f29743a;
        return new b[]{o0Var, bVar, o0Var};
    }

    @Override // p069ec.a
    public PaywallData.Configuration.Tier deserialize(e decoder) {
        int i10;
        String str;
        List list;
        String strP;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        b[] bVarArr = PaywallData.Configuration.Tier.$childSerializers;
        String strP2 = null;
        if (cVarB.o()) {
            String strP3 = cVarB.p(descriptor2, 0);
            list = (List) cVarB.C(descriptor2, 1, bVarArr[1], null);
            str = strP3;
            strP = cVarB.p(descriptor2, 2);
            i10 = 7;
        } else {
            boolean z10 = true;
            int i11 = 0;
            List list2 = null;
            String strP4 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else if (iQ == 0) {
                    strP2 = cVarB.p(descriptor2, 0);
                    i11 |= 1;
                } else if (iQ == 1) {
                    list2 = (List) cVarB.C(descriptor2, 1, bVarArr[1], list2);
                    i11 |= 2;
                } else {
                    if (iQ != 2) {
                        throw new j(iQ);
                    }
                    strP4 = cVarB.p(descriptor2, 2);
                    i11 |= 4;
                }
            }
            i10 = i11;
            str = strP2;
            list = list2;
            strP = strP4;
        }
        cVarB.c(descriptor2);
        return new PaywallData.Configuration.Tier(i10, str, list, strP, null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, PaywallData.Configuration.Tier value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        PaywallData.Configuration.Tier.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
