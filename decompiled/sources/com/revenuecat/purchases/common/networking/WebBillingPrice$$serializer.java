package com.revenuecat.purchases.common.networking;

import com.amazon.a.a.o.b;
import ic.C;
import ic.C2038b0;
import ic.O;
import ic.o0;
import kotlin.jvm.internal.q;
import p069ec.j;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class WebBillingPrice$$serializer implements C {
    public static final WebBillingPrice$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        WebBillingPrice$$serializer webBillingPrice$$serializer = new WebBillingPrice$$serializer();
        INSTANCE = webBillingPrice$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.common.networking.WebBillingPrice", webBillingPrice$$serializer, 2);
        c2038b0.l("amount_micros", false);
        c2038b0.l(b.f17850a, false);
        descriptor = c2038b0;
    }

    private WebBillingPrice$$serializer() {
    }

    @Override // ic.C
    public p069ec.b[] childSerializers() {
        return new p069ec.b[]{O.f29673a, o0.f29743a};
    }

    @Override // p069ec.a
    public WebBillingPrice deserialize(e decoder) {
        String strP;
        int i10;
        long j10;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        if (cVarB.o()) {
            long jX = cVarB.x(descriptor2, 0);
            strP = cVarB.p(descriptor2, 1);
            i10 = 3;
            j10 = jX;
        } else {
            strP = null;
            boolean z10 = true;
            long jX2 = 0;
            int i11 = 0;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else if (iQ == 0) {
                    jX2 = cVarB.x(descriptor2, 0);
                    i11 |= 1;
                } else {
                    if (iQ != 1) {
                        throw new j(iQ);
                    }
                    strP = cVarB.p(descriptor2, 1);
                    i11 |= 2;
                }
            }
            i10 = i11;
            j10 = jX2;
        }
        String str = strP;
        cVarB.c(descriptor2);
        return new WebBillingPrice(i10, j10, str, null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, WebBillingPrice value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        WebBillingPrice.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public p069ec.b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
