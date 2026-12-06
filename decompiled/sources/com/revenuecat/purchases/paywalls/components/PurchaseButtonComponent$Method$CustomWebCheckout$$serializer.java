package com.revenuecat.purchases.paywalls.components;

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
public final class PurchaseButtonComponent$Method$CustomWebCheckout$$serializer implements C {
    public static final PurchaseButtonComponent$Method$CustomWebCheckout$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        PurchaseButtonComponent$Method$CustomWebCheckout$$serializer purchaseButtonComponent$Method$CustomWebCheckout$$serializer = new PurchaseButtonComponent$Method$CustomWebCheckout$$serializer();
        INSTANCE = purchaseButtonComponent$Method$CustomWebCheckout$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.components.PurchaseButtonComponent.Method.CustomWebCheckout", purchaseButtonComponent$Method$CustomWebCheckout$$serializer, 3);
        c2038b0.l("custom_url", false);
        c2038b0.l("auto_dismiss", true);
        c2038b0.l("open_method", true);
        descriptor = c2038b0;
    }

    private PurchaseButtonComponent$Method$CustomWebCheckout$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        return new b[]{PurchaseButtonComponent$CustomUrl$$serializer.INSTANCE, a.p(C2046h.f29720a), a.p(UrlMethodDeserializer.INSTANCE)};
    }

    @Override // p069ec.a
    public PurchaseButtonComponent.Method.CustomWebCheckout deserialize(e decoder) {
        int i10;
        PurchaseButtonComponent.CustomUrl customUrl;
        Boolean bool;
        ButtonComponent.UrlMethod urlMethod;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        PurchaseButtonComponent.CustomUrl customUrl2 = null;
        if (cVarB.o()) {
            PurchaseButtonComponent.CustomUrl customUrl3 = (PurchaseButtonComponent.CustomUrl) cVarB.C(descriptor2, 0, PurchaseButtonComponent$CustomUrl$$serializer.INSTANCE, null);
            Boolean bool2 = (Boolean) cVarB.j(descriptor2, 1, C2046h.f29720a, null);
            customUrl = customUrl3;
            urlMethod = (ButtonComponent.UrlMethod) cVarB.j(descriptor2, 2, UrlMethodDeserializer.INSTANCE, null);
            bool = bool2;
            i10 = 7;
        } else {
            boolean z10 = true;
            int i11 = 0;
            Boolean bool3 = null;
            ButtonComponent.UrlMethod urlMethod2 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else if (iQ == 0) {
                    customUrl2 = (PurchaseButtonComponent.CustomUrl) cVarB.C(descriptor2, 0, PurchaseButtonComponent$CustomUrl$$serializer.INSTANCE, customUrl2);
                    i11 |= 1;
                } else if (iQ == 1) {
                    bool3 = (Boolean) cVarB.j(descriptor2, 1, C2046h.f29720a, bool3);
                    i11 |= 2;
                } else {
                    if (iQ != 2) {
                        throw new j(iQ);
                    }
                    urlMethod2 = (ButtonComponent.UrlMethod) cVarB.j(descriptor2, 2, UrlMethodDeserializer.INSTANCE, urlMethod2);
                    i11 |= 4;
                }
            }
            i10 = i11;
            customUrl = customUrl2;
            bool = bool3;
            urlMethod = urlMethod2;
        }
        cVarB.c(descriptor2);
        return new PurchaseButtonComponent.Method.CustomWebCheckout(i10, customUrl, bool, urlMethod, (k0) null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, PurchaseButtonComponent.Method.CustomWebCheckout value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        PurchaseButtonComponent.Method.CustomWebCheckout.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
