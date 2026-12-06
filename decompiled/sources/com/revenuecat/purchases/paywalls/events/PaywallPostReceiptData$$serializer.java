package com.revenuecat.purchases.paywalls.events;

import ic.C;
import ic.C2038b0;
import ic.C2046h;
import ic.H;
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
public final class PaywallPostReceiptData$$serializer implements C {
    public static final PaywallPostReceiptData$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        PaywallPostReceiptData$$serializer paywallPostReceiptData$$serializer = new PaywallPostReceiptData$$serializer();
        INSTANCE = paywallPostReceiptData$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.events.PaywallPostReceiptData", paywallPostReceiptData$$serializer, 7);
        c2038b0.l("paywall_id", false);
        c2038b0.l("session_id", false);
        c2038b0.l("revision", false);
        c2038b0.l("display_mode", false);
        c2038b0.l("dark_mode", false);
        c2038b0.l("locale", false);
        c2038b0.l("offering_id", false);
        descriptor = c2038b0;
    }

    private PaywallPostReceiptData$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        o0 o0Var = o0.f29743a;
        return new b[]{a.p(o0Var), o0Var, H.f29665a, o0Var, C2046h.f29720a, o0Var, o0Var};
    }

    @Override // p069ec.a
    public PaywallPostReceiptData deserialize(e decoder) {
        boolean z10;
        int i10;
        int i11;
        String str;
        String str2;
        String str3;
        String str4;
        String strP;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        int i12 = 6;
        if (cVarB.o()) {
            String str5 = (String) cVarB.j(descriptor2, 0, o0.f29743a, null);
            String strP2 = cVarB.p(descriptor2, 1);
            int iF = cVarB.F(descriptor2, 2);
            String strP3 = cVarB.p(descriptor2, 3);
            boolean zI = cVarB.i(descriptor2, 4);
            String strP4 = cVarB.p(descriptor2, 5);
            str = str5;
            strP = cVarB.p(descriptor2, 6);
            str4 = strP4;
            str3 = strP3;
            z10 = zI;
            i10 = iF;
            str2 = strP2;
            i11 = 127;
        } else {
            boolean z11 = true;
            boolean zI2 = false;
            int i13 = 0;
            String str6 = null;
            String strP5 = null;
            String strP6 = null;
            String strP7 = null;
            String strP8 = null;
            int iF2 = 0;
            while (z11) {
                int iQ = cVarB.q(descriptor2);
                switch (iQ) {
                    case -1:
                        z11 = false;
                        i12 = 6;
                        break;
                    case 0:
                        str6 = (String) cVarB.j(descriptor2, 0, o0.f29743a, str6);
                        i13 |= 1;
                        i12 = 6;
                        break;
                    case 1:
                        strP5 = cVarB.p(descriptor2, 1);
                        i13 |= 2;
                        break;
                    case 2:
                        iF2 = cVarB.F(descriptor2, 2);
                        i13 |= 4;
                        break;
                    case 3:
                        strP6 = cVarB.p(descriptor2, 3);
                        i13 |= 8;
                        break;
                    case 4:
                        zI2 = cVarB.i(descriptor2, 4);
                        i13 |= 16;
                        break;
                    case 5:
                        strP7 = cVarB.p(descriptor2, 5);
                        i13 |= 32;
                        break;
                    case 6:
                        strP8 = cVarB.p(descriptor2, i12);
                        i13 |= 64;
                        break;
                    default:
                        throw new j(iQ);
                }
            }
            z10 = zI2;
            i10 = iF2;
            i11 = i13;
            str = str6;
            str2 = strP5;
            str3 = strP6;
            str4 = strP7;
            strP = strP8;
        }
        cVarB.c(descriptor2);
        return new PaywallPostReceiptData(i11, str, str2, i10, str3, z10, str4, strP, null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, PaywallPostReceiptData value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        PaywallPostReceiptData.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
