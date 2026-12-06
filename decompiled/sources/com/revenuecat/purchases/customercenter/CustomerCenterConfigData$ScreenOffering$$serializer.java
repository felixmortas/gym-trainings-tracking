package com.revenuecat.purchases.customercenter;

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
public final class CustomerCenterConfigData$ScreenOffering$$serializer implements C {
    public static final CustomerCenterConfigData$ScreenOffering$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        CustomerCenterConfigData$ScreenOffering$$serializer customerCenterConfigData$ScreenOffering$$serializer = new CustomerCenterConfigData$ScreenOffering$$serializer();
        INSTANCE = customerCenterConfigData$ScreenOffering$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.customercenter.CustomerCenterConfigData.ScreenOffering", customerCenterConfigData$ScreenOffering$$serializer, 3);
        c2038b0.l("type", false);
        c2038b0.l("offering_id", true);
        c2038b0.l("button_text", true);
        descriptor = c2038b0;
    }

    private CustomerCenterConfigData$ScreenOffering$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        b bVar = CustomerCenterConfigData.ScreenOffering.$childSerializers[0];
        o0 o0Var = o0.f29743a;
        return new b[]{bVar, a.p(o0Var), a.p(o0Var)};
    }

    @Override // p069ec.a
    public CustomerCenterConfigData.ScreenOffering deserialize(e decoder) {
        int i10;
        CustomerCenterConfigData.ScreenOffering.ScreenOfferingType screenOfferingType;
        String str;
        String str2;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        b[] bVarArr = CustomerCenterConfigData.ScreenOffering.$childSerializers;
        CustomerCenterConfigData.ScreenOffering.ScreenOfferingType screenOfferingType2 = null;
        if (cVarB.o()) {
            CustomerCenterConfigData.ScreenOffering.ScreenOfferingType screenOfferingType3 = (CustomerCenterConfigData.ScreenOffering.ScreenOfferingType) cVarB.C(descriptor2, 0, bVarArr[0], null);
            o0 o0Var = o0.f29743a;
            String str3 = (String) cVarB.j(descriptor2, 1, o0Var, null);
            screenOfferingType = screenOfferingType3;
            str2 = (String) cVarB.j(descriptor2, 2, o0Var, null);
            i10 = 7;
            str = str3;
        } else {
            boolean z10 = true;
            int i11 = 0;
            String str4 = null;
            String str5 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else if (iQ == 0) {
                    screenOfferingType2 = (CustomerCenterConfigData.ScreenOffering.ScreenOfferingType) cVarB.C(descriptor2, 0, bVarArr[0], screenOfferingType2);
                    i11 |= 1;
                } else if (iQ == 1) {
                    str4 = (String) cVarB.j(descriptor2, 1, o0.f29743a, str4);
                    i11 |= 2;
                } else {
                    if (iQ != 2) {
                        throw new j(iQ);
                    }
                    str5 = (String) cVarB.j(descriptor2, 2, o0.f29743a, str5);
                    i11 |= 4;
                }
            }
            i10 = i11;
            screenOfferingType = screenOfferingType2;
            str = str4;
            str2 = str5;
        }
        cVarB.c(descriptor2);
        return new CustomerCenterConfigData.ScreenOffering(i10, screenOfferingType, str, str2, (k0) null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, CustomerCenterConfigData.ScreenOffering value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        CustomerCenterConfigData.ScreenOffering.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
