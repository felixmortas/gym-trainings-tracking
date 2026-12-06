package com.revenuecat.purchases.common.networking;

import com.amazon.a.a.o.b;
import ic.C;
import ic.C2038b0;
import ic.H;
import ic.k0;
import ic.o0;
import kotlin.jvm.internal.q;
import p069ec.j;
import p083fc.a;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class WebBillingPhase$$serializer implements C {
    public static final WebBillingPhase$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        WebBillingPhase$$serializer webBillingPhase$$serializer = new WebBillingPhase$$serializer();
        INSTANCE = webBillingPhase$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.common.networking.WebBillingPhase", webBillingPhase$$serializer, 3);
        c2038b0.l(b.f17876x, true);
        c2038b0.l("period_duration", true);
        c2038b0.l("cycle_count", true);
        descriptor = c2038b0;
    }

    private WebBillingPhase$$serializer() {
    }

    @Override // ic.C
    public p069ec.b[] childSerializers() {
        return new p069ec.b[]{a.p(WebBillingPrice$$serializer.INSTANCE), a.p(o0.f29743a), H.f29665a};
    }

    @Override // p069ec.a
    public WebBillingPhase deserialize(e decoder) {
        int iF;
        int i10;
        WebBillingPrice webBillingPrice;
        String str;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        if (cVarB.o()) {
            WebBillingPrice webBillingPrice2 = (WebBillingPrice) cVarB.j(descriptor2, 0, WebBillingPrice$$serializer.INSTANCE, null);
            String str2 = (String) cVarB.j(descriptor2, 1, o0.f29743a, null);
            webBillingPrice = webBillingPrice2;
            iF = cVarB.F(descriptor2, 2);
            str = str2;
            i10 = 7;
        } else {
            boolean z10 = true;
            int iF2 = 0;
            WebBillingPrice webBillingPrice3 = null;
            String str3 = null;
            int i11 = 0;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else if (iQ == 0) {
                    webBillingPrice3 = (WebBillingPrice) cVarB.j(descriptor2, 0, WebBillingPrice$$serializer.INSTANCE, webBillingPrice3);
                    i11 |= 1;
                } else if (iQ == 1) {
                    str3 = (String) cVarB.j(descriptor2, 1, o0.f29743a, str3);
                    i11 |= 2;
                } else {
                    if (iQ != 2) {
                        throw new j(iQ);
                    }
                    iF2 = cVarB.F(descriptor2, 2);
                    i11 |= 4;
                }
            }
            iF = iF2;
            i10 = i11;
            webBillingPrice = webBillingPrice3;
            str = str3;
        }
        cVarB.c(descriptor2);
        return new WebBillingPhase(i10, webBillingPrice, str, iF, (k0) null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, WebBillingPhase value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        WebBillingPhase.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public p069ec.b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
