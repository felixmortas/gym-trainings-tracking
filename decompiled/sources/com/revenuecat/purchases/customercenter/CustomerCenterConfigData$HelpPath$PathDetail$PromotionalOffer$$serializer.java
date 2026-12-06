package com.revenuecat.purchases.customercenter;

import ic.C;
import ic.C2038b0;
import ic.C2046h;
import ic.k0;
import ic.o0;
import java.util.Map;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.j;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$$serializer implements C {
    public static final CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$$serializer customerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$$serializer = new CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$$serializer();
        INSTANCE = customerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.customercenter.CustomerCenterConfigData.HelpPath.PathDetail.PromotionalOffer", customerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$$serializer, 6);
        c2038b0.l("android_offer_id", false);
        c2038b0.l("eligible", false);
        c2038b0.l("title", false);
        c2038b0.l("subtitle", false);
        c2038b0.l("product_mapping", false);
        c2038b0.l("cross_product_promotions", true);
        descriptor = c2038b0;
    }

    private CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        b[] bVarArr = CustomerCenterConfigData.HelpPath.PathDetail.PromotionalOffer.$childSerializers;
        b bVar = bVarArr[4];
        b bVar2 = bVarArr[5];
        o0 o0Var = o0.f29743a;
        return new b[]{o0Var, C2046h.f29720a, o0Var, o0Var, bVar, bVar2};
    }

    @Override // p069ec.a
    public CustomerCenterConfigData.HelpPath.PathDetail.PromotionalOffer deserialize(e decoder) {
        int i10;
        boolean z10;
        String str;
        String str2;
        String str3;
        Map map;
        Map map2;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        b[] bVarArr = CustomerCenterConfigData.HelpPath.PathDetail.PromotionalOffer.$childSerializers;
        if (cVarB.o()) {
            String strP = cVarB.p(descriptor2, 0);
            boolean zI = cVarB.i(descriptor2, 1);
            String strP2 = cVarB.p(descriptor2, 2);
            String strP3 = cVarB.p(descriptor2, 3);
            Map map3 = (Map) cVarB.C(descriptor2, 4, bVarArr[4], null);
            map2 = (Map) cVarB.C(descriptor2, 5, bVarArr[5], null);
            str = strP;
            str3 = strP3;
            str2 = strP2;
            i10 = 63;
            map = map3;
            z10 = zI;
        } else {
            boolean z11 = true;
            int i11 = 0;
            String strP4 = null;
            String strP5 = null;
            String strP6 = null;
            Map map4 = null;
            Map map5 = null;
            boolean zI2 = false;
            while (z11) {
                int iQ = cVarB.q(descriptor2);
                switch (iQ) {
                    case -1:
                        z11 = false;
                        continue;
                    case 0:
                        strP4 = cVarB.p(descriptor2, 0);
                        i11 |= 1;
                        continue;
                    case 1:
                        zI2 = cVarB.i(descriptor2, 1);
                        i11 |= 2;
                        break;
                    case 2:
                        strP5 = cVarB.p(descriptor2, 2);
                        i11 |= 4;
                        break;
                    case 3:
                        strP6 = cVarB.p(descriptor2, 3);
                        i11 |= 8;
                        break;
                    case 4:
                        map4 = (Map) cVarB.C(descriptor2, 4, bVarArr[4], map4);
                        i11 |= 16;
                        break;
                    case 5:
                        map5 = (Map) cVarB.C(descriptor2, 5, bVarArr[5], map5);
                        i11 |= 32;
                        break;
                    default:
                        throw new j(iQ);
                }
            }
            i10 = i11;
            z10 = zI2;
            str = strP4;
            str2 = strP5;
            str3 = strP6;
            map = map4;
            map2 = map5;
        }
        cVarB.c(descriptor2);
        return new CustomerCenterConfigData.HelpPath.PathDetail.PromotionalOffer(i10, str, z10, str2, str3, map, map2, (k0) null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, CustomerCenterConfigData.HelpPath.PathDetail.PromotionalOffer value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        CustomerCenterConfigData.HelpPath.PathDetail.PromotionalOffer.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
