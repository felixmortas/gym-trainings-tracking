package com.revenuecat.purchases.paywalls.components.common;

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
public final class PromoOfferConfig$$serializer implements C {
    public static final PromoOfferConfig$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        PromoOfferConfig$$serializer promoOfferConfig$$serializer = new PromoOfferConfig$$serializer();
        INSTANCE = promoOfferConfig$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.components.common.PromoOfferConfig", promoOfferConfig$$serializer, 1);
        c2038b0.l("offer_id", false);
        descriptor = c2038b0;
    }

    private PromoOfferConfig$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        return new b[]{o0.f29743a};
    }

    @Override // p069ec.a
    public PromoOfferConfig deserialize(e decoder) {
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
        return new PromoOfferConfig(i10, strP, null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, PromoOfferConfig value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        dVarB.j(descriptor2, 0, value.offerId);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
