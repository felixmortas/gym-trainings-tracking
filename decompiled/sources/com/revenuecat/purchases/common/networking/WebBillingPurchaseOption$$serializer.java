package com.revenuecat.purchases.common.networking;

import com.facebook.hermes.intl.Constants;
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
public final class WebBillingPurchaseOption$$serializer implements C {
    public static final WebBillingPurchaseOption$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        WebBillingPurchaseOption$$serializer webBillingPurchaseOption$$serializer = new WebBillingPurchaseOption$$serializer();
        INSTANCE = webBillingPurchaseOption$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.common.networking.WebBillingPurchaseOption", webBillingPurchaseOption$$serializer, 4);
        c2038b0.l("base_price", true);
        c2038b0.l(Constants.SENSITIVITY_BASE, true);
        c2038b0.l("trial", true);
        c2038b0.l("intro_price", true);
        descriptor = c2038b0;
    }

    private WebBillingPurchaseOption$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        b bVarP = a.p(WebBillingPrice$$serializer.INSTANCE);
        WebBillingPhase$$serializer webBillingPhase$$serializer = WebBillingPhase$$serializer.INSTANCE;
        return new b[]{bVarP, a.p(webBillingPhase$$serializer), a.p(webBillingPhase$$serializer), a.p(webBillingPhase$$serializer)};
    }

    @Override // p069ec.a
    public WebBillingPurchaseOption deserialize(e decoder) {
        int i10;
        WebBillingPrice webBillingPrice;
        WebBillingPhase webBillingPhase;
        WebBillingPhase webBillingPhase2;
        WebBillingPhase webBillingPhase3;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        WebBillingPrice webBillingPrice2 = null;
        if (cVarB.o()) {
            WebBillingPrice webBillingPrice3 = (WebBillingPrice) cVarB.j(descriptor2, 0, WebBillingPrice$$serializer.INSTANCE, null);
            WebBillingPhase$$serializer webBillingPhase$$serializer = WebBillingPhase$$serializer.INSTANCE;
            WebBillingPhase webBillingPhase4 = (WebBillingPhase) cVarB.j(descriptor2, 1, webBillingPhase$$serializer, null);
            WebBillingPhase webBillingPhase5 = (WebBillingPhase) cVarB.j(descriptor2, 2, webBillingPhase$$serializer, null);
            webBillingPrice = webBillingPrice3;
            webBillingPhase3 = (WebBillingPhase) cVarB.j(descriptor2, 3, webBillingPhase$$serializer, null);
            webBillingPhase2 = webBillingPhase5;
            webBillingPhase = webBillingPhase4;
            i10 = 15;
        } else {
            boolean z10 = true;
            int i11 = 0;
            WebBillingPhase webBillingPhase6 = null;
            WebBillingPhase webBillingPhase7 = null;
            WebBillingPhase webBillingPhase8 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else if (iQ == 0) {
                    webBillingPrice2 = (WebBillingPrice) cVarB.j(descriptor2, 0, WebBillingPrice$$serializer.INSTANCE, webBillingPrice2);
                    i11 |= 1;
                } else if (iQ == 1) {
                    webBillingPhase6 = (WebBillingPhase) cVarB.j(descriptor2, 1, WebBillingPhase$$serializer.INSTANCE, webBillingPhase6);
                    i11 |= 2;
                } else if (iQ == 2) {
                    webBillingPhase7 = (WebBillingPhase) cVarB.j(descriptor2, 2, WebBillingPhase$$serializer.INSTANCE, webBillingPhase7);
                    i11 |= 4;
                } else {
                    if (iQ != 3) {
                        throw new j(iQ);
                    }
                    webBillingPhase8 = (WebBillingPhase) cVarB.j(descriptor2, 3, WebBillingPhase$$serializer.INSTANCE, webBillingPhase8);
                    i11 |= 8;
                }
            }
            i10 = i11;
            webBillingPrice = webBillingPrice2;
            webBillingPhase = webBillingPhase6;
            webBillingPhase2 = webBillingPhase7;
            webBillingPhase3 = webBillingPhase8;
        }
        cVarB.c(descriptor2);
        return new WebBillingPurchaseOption(i10, webBillingPrice, webBillingPhase, webBillingPhase2, webBillingPhase3, (k0) null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, WebBillingPurchaseOption value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        WebBillingPurchaseOption.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
