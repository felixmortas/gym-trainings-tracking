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
public final class PaywallData$LocalizedConfiguration$OfferOverride$$serializer implements C {
    public static final PaywallData$LocalizedConfiguration$OfferOverride$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        PaywallData$LocalizedConfiguration$OfferOverride$$serializer paywallData$LocalizedConfiguration$OfferOverride$$serializer = new PaywallData$LocalizedConfiguration$OfferOverride$$serializer();
        INSTANCE = paywallData$LocalizedConfiguration$OfferOverride$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.PaywallData.LocalizedConfiguration.OfferOverride", paywallData$LocalizedConfiguration$OfferOverride$$serializer, 5);
        c2038b0.l("offer_name", false);
        c2038b0.l("offer_details", false);
        c2038b0.l("offer_details_with_intro_offer", true);
        c2038b0.l("offer_details_with_multiple_intro_offers", true);
        c2038b0.l("offer_badge", true);
        descriptor = c2038b0;
    }

    private PaywallData$LocalizedConfiguration$OfferOverride$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        EmptyStringToNullSerializer emptyStringToNullSerializer = EmptyStringToNullSerializer.INSTANCE;
        b bVarP = a.p(emptyStringToNullSerializer);
        b bVarP2 = a.p(emptyStringToNullSerializer);
        b bVarP3 = a.p(emptyStringToNullSerializer);
        o0 o0Var = o0.f29743a;
        return new b[]{o0Var, o0Var, bVarP, bVarP2, bVarP3};
    }

    @Override // p069ec.a
    public PaywallData.LocalizedConfiguration.OfferOverride deserialize(e decoder) {
        int i10;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        String strP = null;
        if (cVarB.o()) {
            String strP2 = cVarB.p(descriptor2, 0);
            String strP3 = cVarB.p(descriptor2, 1);
            EmptyStringToNullSerializer emptyStringToNullSerializer = EmptyStringToNullSerializer.INSTANCE;
            String str6 = (String) cVarB.j(descriptor2, 2, emptyStringToNullSerializer, null);
            str = strP2;
            str4 = (String) cVarB.j(descriptor2, 3, emptyStringToNullSerializer, null);
            str5 = (String) cVarB.j(descriptor2, 4, emptyStringToNullSerializer, null);
            str3 = str6;
            str2 = strP3;
            i10 = 31;
        } else {
            boolean z10 = true;
            int i11 = 0;
            String strP4 = null;
            String str7 = null;
            String str8 = null;
            String str9 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else if (iQ == 0) {
                    strP = cVarB.p(descriptor2, 0);
                    i11 |= 1;
                } else if (iQ == 1) {
                    strP4 = cVarB.p(descriptor2, 1);
                    i11 |= 2;
                } else if (iQ == 2) {
                    str7 = (String) cVarB.j(descriptor2, 2, EmptyStringToNullSerializer.INSTANCE, str7);
                    i11 |= 4;
                } else if (iQ == 3) {
                    str8 = (String) cVarB.j(descriptor2, 3, EmptyStringToNullSerializer.INSTANCE, str8);
                    i11 |= 8;
                } else {
                    if (iQ != 4) {
                        throw new j(iQ);
                    }
                    str9 = (String) cVarB.j(descriptor2, 4, EmptyStringToNullSerializer.INSTANCE, str9);
                    i11 |= 16;
                }
            }
            i10 = i11;
            str = strP;
            str2 = strP4;
            str3 = str7;
            str4 = str8;
            str5 = str9;
        }
        cVarB.c(descriptor2);
        return new PaywallData.LocalizedConfiguration.OfferOverride(i10, str, str2, str3, str4, str5, (k0) null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, PaywallData.LocalizedConfiguration.OfferOverride value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        PaywallData.LocalizedConfiguration.OfferOverride.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
