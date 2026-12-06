package com.revenuecat.purchases.customercenter;

import ic.C;
import ic.C2038b0;
import ic.C2046h;
import ic.k0;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.j;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class CustomerCenterConfigData$Support$SupportTickets$$serializer implements C {
    public static final CustomerCenterConfigData$Support$SupportTickets$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        CustomerCenterConfigData$Support$SupportTickets$$serializer customerCenterConfigData$Support$SupportTickets$$serializer = new CustomerCenterConfigData$Support$SupportTickets$$serializer();
        INSTANCE = customerCenterConfigData$Support$SupportTickets$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.customercenter.CustomerCenterConfigData.Support.SupportTickets", customerCenterConfigData$Support$SupportTickets$$serializer, 3);
        c2038b0.l("allow_creation", true);
        c2038b0.l("customer_details", true);
        c2038b0.l("customer_type", true);
        descriptor = c2038b0;
    }

    private CustomerCenterConfigData$Support$SupportTickets$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        return new b[]{C2046h.f29720a, CustomerCenterConfigData$Support$SupportTickets$CustomerDetails$$serializer.INSTANCE, CustomerCenterConfigData.Support.SupportTickets.$childSerializers[2]};
    }

    @Override // p069ec.a
    public CustomerCenterConfigData.Support.SupportTickets deserialize(e decoder) {
        boolean zI;
        int i10;
        CustomerCenterConfigData.Support.SupportTickets.CustomerDetails customerDetails;
        CustomerCenterConfigData.Support.SupportTickets.CustomerType customerType;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        b[] bVarArr = CustomerCenterConfigData.Support.SupportTickets.$childSerializers;
        if (cVarB.o()) {
            zI = cVarB.i(descriptor2, 0);
            CustomerCenterConfigData.Support.SupportTickets.CustomerDetails customerDetails2 = (CustomerCenterConfigData.Support.SupportTickets.CustomerDetails) cVarB.C(descriptor2, 1, CustomerCenterConfigData$Support$SupportTickets$CustomerDetails$$serializer.INSTANCE, null);
            customerType = (CustomerCenterConfigData.Support.SupportTickets.CustomerType) cVarB.C(descriptor2, 2, bVarArr[2], null);
            i10 = 7;
            customerDetails = customerDetails2;
        } else {
            boolean z10 = true;
            zI = false;
            CustomerCenterConfigData.Support.SupportTickets.CustomerDetails customerDetails3 = null;
            CustomerCenterConfigData.Support.SupportTickets.CustomerType customerType2 = null;
            int i11 = 0;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else if (iQ == 0) {
                    zI = cVarB.i(descriptor2, 0);
                    i11 |= 1;
                } else if (iQ == 1) {
                    customerDetails3 = (CustomerCenterConfigData.Support.SupportTickets.CustomerDetails) cVarB.C(descriptor2, 1, CustomerCenterConfigData$Support$SupportTickets$CustomerDetails$$serializer.INSTANCE, customerDetails3);
                    i11 |= 2;
                } else {
                    if (iQ != 2) {
                        throw new j(iQ);
                    }
                    customerType2 = (CustomerCenterConfigData.Support.SupportTickets.CustomerType) cVarB.C(descriptor2, 2, bVarArr[2], customerType2);
                    i11 |= 4;
                }
            }
            i10 = i11;
            customerDetails = customerDetails3;
            customerType = customerType2;
        }
        boolean z11 = zI;
        cVarB.c(descriptor2);
        return new CustomerCenterConfigData.Support.SupportTickets(i10, z11, customerDetails, customerType, (k0) null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, CustomerCenterConfigData.Support.SupportTickets value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        CustomerCenterConfigData.Support.SupportTickets.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
