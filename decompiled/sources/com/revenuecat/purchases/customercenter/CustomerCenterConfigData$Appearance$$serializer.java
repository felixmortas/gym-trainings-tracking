package com.revenuecat.purchases.customercenter;

import ic.C;
import ic.C2038b0;
import ic.k0;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.j;
import p083fc.a;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class CustomerCenterConfigData$Appearance$$serializer implements C {
    public static final CustomerCenterConfigData$Appearance$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        CustomerCenterConfigData$Appearance$$serializer customerCenterConfigData$Appearance$$serializer = new CustomerCenterConfigData$Appearance$$serializer();
        INSTANCE = customerCenterConfigData$Appearance$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.customercenter.CustomerCenterConfigData.Appearance", customerCenterConfigData$Appearance$$serializer, 2);
        c2038b0.l("light", true);
        c2038b0.l("dark", true);
        descriptor = c2038b0;
    }

    private CustomerCenterConfigData$Appearance$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        CustomerCenterConfigData$Appearance$ColorInformation$$serializer customerCenterConfigData$Appearance$ColorInformation$$serializer = CustomerCenterConfigData$Appearance$ColorInformation$$serializer.INSTANCE;
        return new b[]{a.p(customerCenterConfigData$Appearance$ColorInformation$$serializer), a.p(customerCenterConfigData$Appearance$ColorInformation$$serializer)};
    }

    @Override // p069ec.a
    public CustomerCenterConfigData.Appearance deserialize(e decoder) {
        CustomerCenterConfigData.Appearance.ColorInformation colorInformation;
        int i10;
        CustomerCenterConfigData.Appearance.ColorInformation colorInformation2;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        if (cVarB.o()) {
            CustomerCenterConfigData$Appearance$ColorInformation$$serializer customerCenterConfigData$Appearance$ColorInformation$$serializer = CustomerCenterConfigData$Appearance$ColorInformation$$serializer.INSTANCE;
            colorInformation2 = (CustomerCenterConfigData.Appearance.ColorInformation) cVarB.j(descriptor2, 0, customerCenterConfigData$Appearance$ColorInformation$$serializer, null);
            colorInformation = (CustomerCenterConfigData.Appearance.ColorInformation) cVarB.j(descriptor2, 1, customerCenterConfigData$Appearance$ColorInformation$$serializer, null);
            i10 = 3;
        } else {
            boolean z10 = true;
            int i11 = 0;
            colorInformation = null;
            CustomerCenterConfigData.Appearance.ColorInformation colorInformation3 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else if (iQ == 0) {
                    colorInformation3 = (CustomerCenterConfigData.Appearance.ColorInformation) cVarB.j(descriptor2, 0, CustomerCenterConfigData$Appearance$ColorInformation$$serializer.INSTANCE, colorInformation3);
                    i11 |= 1;
                } else {
                    if (iQ != 1) {
                        throw new j(iQ);
                    }
                    colorInformation = (CustomerCenterConfigData.Appearance.ColorInformation) cVarB.j(descriptor2, 1, CustomerCenterConfigData$Appearance$ColorInformation$$serializer.INSTANCE, colorInformation);
                    i11 |= 2;
                }
            }
            i10 = i11;
            colorInformation2 = colorInformation3;
        }
        cVarB.c(descriptor2);
        return new CustomerCenterConfigData.Appearance(i10, colorInformation2, colorInformation, (k0) null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, CustomerCenterConfigData.Appearance value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        CustomerCenterConfigData.Appearance.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
