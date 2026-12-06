package com.revenuecat.purchases.customercenter;

import com.revenuecat.purchases.paywalls.EmptyStringToNullSerializer;
import ic.C;
import ic.C2038b0;
import ic.C2046h;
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
public final class CustomerCenterConfigData$Support$$serializer implements C {
    public static final CustomerCenterConfigData$Support$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        CustomerCenterConfigData$Support$$serializer customerCenterConfigData$Support$$serializer = new CustomerCenterConfigData$Support$$serializer();
        INSTANCE = customerCenterConfigData$Support$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.customercenter.CustomerCenterConfigData.Support", customerCenterConfigData$Support$$serializer, 4);
        c2038b0.l("email", true);
        c2038b0.l("should_warn_customer_to_update", true);
        c2038b0.l("display_virtual_currencies", true);
        c2038b0.l("support_tickets", true);
        descriptor = c2038b0;
    }

    private CustomerCenterConfigData$Support$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        b bVarP = a.p(EmptyStringToNullSerializer.INSTANCE);
        C2046h c2046h = C2046h.f29720a;
        return new b[]{bVarP, a.p(c2046h), a.p(c2046h), CustomerCenterConfigData$Support$SupportTickets$$serializer.INSTANCE};
    }

    @Override // p069ec.a
    public CustomerCenterConfigData.Support deserialize(e decoder) {
        int i10;
        String str;
        Boolean bool;
        Boolean bool2;
        CustomerCenterConfigData.Support.SupportTickets supportTickets;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        String str2 = null;
        if (cVarB.o()) {
            String str3 = (String) cVarB.j(descriptor2, 0, EmptyStringToNullSerializer.INSTANCE, null);
            C2046h c2046h = C2046h.f29720a;
            Boolean bool3 = (Boolean) cVarB.j(descriptor2, 1, c2046h, null);
            Boolean bool4 = (Boolean) cVarB.j(descriptor2, 2, c2046h, null);
            str = str3;
            supportTickets = (CustomerCenterConfigData.Support.SupportTickets) cVarB.C(descriptor2, 3, CustomerCenterConfigData$Support$SupportTickets$$serializer.INSTANCE, null);
            bool2 = bool4;
            bool = bool3;
            i10 = 15;
        } else {
            boolean z10 = true;
            int i11 = 0;
            Boolean bool5 = null;
            Boolean bool6 = null;
            CustomerCenterConfigData.Support.SupportTickets supportTickets2 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else if (iQ == 0) {
                    str2 = (String) cVarB.j(descriptor2, 0, EmptyStringToNullSerializer.INSTANCE, str2);
                    i11 |= 1;
                } else if (iQ == 1) {
                    bool5 = (Boolean) cVarB.j(descriptor2, 1, C2046h.f29720a, bool5);
                    i11 |= 2;
                } else if (iQ == 2) {
                    bool6 = (Boolean) cVarB.j(descriptor2, 2, C2046h.f29720a, bool6);
                    i11 |= 4;
                } else {
                    if (iQ != 3) {
                        throw new j(iQ);
                    }
                    supportTickets2 = (CustomerCenterConfigData.Support.SupportTickets) cVarB.C(descriptor2, 3, CustomerCenterConfigData$Support$SupportTickets$$serializer.INSTANCE, supportTickets2);
                    i11 |= 8;
                }
            }
            i10 = i11;
            str = str2;
            bool = bool5;
            bool2 = bool6;
            supportTickets = supportTickets2;
        }
        cVarB.c(descriptor2);
        return new CustomerCenterConfigData.Support(i10, str, bool, bool2, supportTickets, (k0) null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, CustomerCenterConfigData.Support value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        CustomerCenterConfigData.Support.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
