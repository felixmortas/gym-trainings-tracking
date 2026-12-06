package com.revenuecat.purchases.customercenter;

import com.revenuecat.purchases.paywalls.PaywallColor;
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
public final class CustomerCenterConfigData$Appearance$ColorInformation$$serializer implements C {
    public static final CustomerCenterConfigData$Appearance$ColorInformation$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        CustomerCenterConfigData$Appearance$ColorInformation$$serializer customerCenterConfigData$Appearance$ColorInformation$$serializer = new CustomerCenterConfigData$Appearance$ColorInformation$$serializer();
        INSTANCE = customerCenterConfigData$Appearance$ColorInformation$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.customercenter.CustomerCenterConfigData.Appearance.ColorInformation", customerCenterConfigData$Appearance$ColorInformation$$serializer, 5);
        c2038b0.l("accent_color", true);
        c2038b0.l("text_color", true);
        c2038b0.l("background_color", true);
        c2038b0.l("button_text_color", true);
        c2038b0.l("button_background_color", true);
        descriptor = c2038b0;
    }

    private CustomerCenterConfigData$Appearance$ColorInformation$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        PaywallColor.Serializer serializer = PaywallColor.Serializer.INSTANCE;
        return new b[]{a.p(serializer), a.p(serializer), a.p(serializer), a.p(serializer), a.p(serializer)};
    }

    @Override // p069ec.a
    public CustomerCenterConfigData.Appearance.ColorInformation deserialize(e decoder) {
        int i10;
        PaywallColor paywallColor;
        PaywallColor paywallColor2;
        PaywallColor paywallColor3;
        PaywallColor paywallColor4;
        PaywallColor paywallColor5;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        PaywallColor paywallColor6 = null;
        if (cVarB.o()) {
            PaywallColor.Serializer serializer = PaywallColor.Serializer.INSTANCE;
            PaywallColor paywallColor7 = (PaywallColor) cVarB.j(descriptor2, 0, serializer, null);
            PaywallColor paywallColor8 = (PaywallColor) cVarB.j(descriptor2, 1, serializer, null);
            PaywallColor paywallColor9 = (PaywallColor) cVarB.j(descriptor2, 2, serializer, null);
            PaywallColor paywallColor10 = (PaywallColor) cVarB.j(descriptor2, 3, serializer, null);
            paywallColor5 = (PaywallColor) cVarB.j(descriptor2, 4, serializer, null);
            paywallColor4 = paywallColor10;
            i10 = 31;
            paywallColor3 = paywallColor9;
            paywallColor2 = paywallColor8;
            paywallColor = paywallColor7;
        } else {
            boolean z10 = true;
            int i11 = 0;
            PaywallColor paywallColor11 = null;
            PaywallColor paywallColor12 = null;
            PaywallColor paywallColor13 = null;
            PaywallColor paywallColor14 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else if (iQ == 0) {
                    paywallColor6 = (PaywallColor) cVarB.j(descriptor2, 0, PaywallColor.Serializer.INSTANCE, paywallColor6);
                    i11 |= 1;
                } else if (iQ == 1) {
                    paywallColor11 = (PaywallColor) cVarB.j(descriptor2, 1, PaywallColor.Serializer.INSTANCE, paywallColor11);
                    i11 |= 2;
                } else if (iQ == 2) {
                    paywallColor12 = (PaywallColor) cVarB.j(descriptor2, 2, PaywallColor.Serializer.INSTANCE, paywallColor12);
                    i11 |= 4;
                } else if (iQ == 3) {
                    paywallColor13 = (PaywallColor) cVarB.j(descriptor2, 3, PaywallColor.Serializer.INSTANCE, paywallColor13);
                    i11 |= 8;
                } else {
                    if (iQ != 4) {
                        throw new j(iQ);
                    }
                    paywallColor14 = (PaywallColor) cVarB.j(descriptor2, 4, PaywallColor.Serializer.INSTANCE, paywallColor14);
                    i11 |= 16;
                }
            }
            i10 = i11;
            paywallColor = paywallColor6;
            paywallColor2 = paywallColor11;
            paywallColor3 = paywallColor12;
            paywallColor4 = paywallColor13;
            paywallColor5 = paywallColor14;
        }
        cVarB.c(descriptor2);
        return new CustomerCenterConfigData.Appearance.ColorInformation(i10, paywallColor, paywallColor2, paywallColor3, paywallColor4, paywallColor5, (k0) null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, CustomerCenterConfigData.Appearance.ColorInformation value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        CustomerCenterConfigData.Appearance.ColorInformation.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
