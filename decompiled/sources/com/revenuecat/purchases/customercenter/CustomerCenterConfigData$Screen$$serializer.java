package com.revenuecat.purchases.customercenter;

import com.revenuecat.purchases.paywalls.EmptyStringToNullSerializer;
import ic.C;
import ic.C2038b0;
import ic.k0;
import ic.o0;
import java.util.List;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.j;
import p083fc.a;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class CustomerCenterConfigData$Screen$$serializer implements C {
    public static final CustomerCenterConfigData$Screen$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        CustomerCenterConfigData$Screen$$serializer customerCenterConfigData$Screen$$serializer = new CustomerCenterConfigData$Screen$$serializer();
        INSTANCE = customerCenterConfigData$Screen$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.customercenter.CustomerCenterConfigData.Screen", customerCenterConfigData$Screen$$serializer, 5);
        c2038b0.l("type", false);
        c2038b0.l("title", false);
        c2038b0.l("subtitle", true);
        c2038b0.l("paths", false);
        c2038b0.l("offering", true);
        descriptor = c2038b0;
    }

    private CustomerCenterConfigData$Screen$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        return new b[]{CustomerCenterConfigData.Screen.$childSerializers[0], o0.f29743a, a.p(EmptyStringToNullSerializer.INSTANCE), HelpPathsSerializer.INSTANCE, a.p(CustomerCenterConfigData$ScreenOffering$$serializer.INSTANCE)};
    }

    @Override // p069ec.a
    public CustomerCenterConfigData.Screen deserialize(e decoder) {
        int i10;
        CustomerCenterConfigData.Screen.ScreenType screenType;
        String str;
        String str2;
        List list;
        CustomerCenterConfigData.ScreenOffering screenOffering;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        b[] bVarArr = CustomerCenterConfigData.Screen.$childSerializers;
        int i11 = 0;
        CustomerCenterConfigData.Screen.ScreenType screenType2 = null;
        if (cVarB.o()) {
            CustomerCenterConfigData.Screen.ScreenType screenType3 = (CustomerCenterConfigData.Screen.ScreenType) cVarB.C(descriptor2, 0, bVarArr[0], null);
            String strP = cVarB.p(descriptor2, 1);
            String str3 = (String) cVarB.j(descriptor2, 2, EmptyStringToNullSerializer.INSTANCE, null);
            screenType = screenType3;
            str = strP;
            list = (List) cVarB.C(descriptor2, 3, HelpPathsSerializer.INSTANCE, null);
            screenOffering = (CustomerCenterConfigData.ScreenOffering) cVarB.j(descriptor2, 4, CustomerCenterConfigData$ScreenOffering$$serializer.INSTANCE, null);
            str2 = str3;
            i10 = 31;
        } else {
            int i12 = 1;
            int i13 = 0;
            String strP2 = null;
            String str4 = null;
            List list2 = null;
            CustomerCenterConfigData.ScreenOffering screenOffering2 = null;
            while (i12 != 0) {
                int iQ = cVarB.q(descriptor2);
                int i14 = i11;
                if (iQ == -1) {
                    i11 = i14;
                    i12 = i11;
                } else if (iQ != 0) {
                    if (iQ == 1) {
                        strP2 = cVarB.p(descriptor2, 1);
                        i13 |= 2;
                    } else if (iQ == 2) {
                        str4 = (String) cVarB.j(descriptor2, 2, EmptyStringToNullSerializer.INSTANCE, str4);
                        i13 |= 4;
                    } else if (iQ == 3) {
                        list2 = (List) cVarB.C(descriptor2, 3, HelpPathsSerializer.INSTANCE, list2);
                        i13 |= 8;
                    } else {
                        if (iQ != 4) {
                            throw new j(iQ);
                        }
                        screenOffering2 = (CustomerCenterConfigData.ScreenOffering) cVarB.j(descriptor2, 4, CustomerCenterConfigData$ScreenOffering$$serializer.INSTANCE, screenOffering2);
                        i13 |= 16;
                    }
                    i11 = i14;
                } else {
                    screenType2 = (CustomerCenterConfigData.Screen.ScreenType) cVarB.C(descriptor2, i14, bVarArr[i14], screenType2);
                    i13 |= 1;
                    i11 = i14;
                }
            }
            i10 = i13;
            screenType = screenType2;
            str = strP2;
            str2 = str4;
            list = list2;
            screenOffering = screenOffering2;
        }
        cVarB.c(descriptor2);
        return new CustomerCenterConfigData.Screen(i10, screenType, str, str2, list, screenOffering, (k0) null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, CustomerCenterConfigData.Screen value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        CustomerCenterConfigData.Screen.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
