package com.revenuecat.purchases.common.networking;

import ic.C;
import ic.C2038b0;
import java.util.List;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.j;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class WebBillingProductsResponse$$serializer implements C {
    public static final WebBillingProductsResponse$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        WebBillingProductsResponse$$serializer webBillingProductsResponse$$serializer = new WebBillingProductsResponse$$serializer();
        INSTANCE = webBillingProductsResponse$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.common.networking.WebBillingProductsResponse", webBillingProductsResponse$$serializer, 1);
        c2038b0.l("product_details", false);
        descriptor = c2038b0;
    }

    private WebBillingProductsResponse$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        return new b[]{WebBillingProductsResponse.$childSerializers[0]};
    }

    @Override // p069ec.a
    public WebBillingProductsResponse deserialize(e decoder) {
        List list;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        b[] bVarArr = WebBillingProductsResponse.$childSerializers;
        int i10 = 1;
        if (cVarB.o()) {
            list = (List) cVarB.C(descriptor2, 0, bVarArr[0], null);
        } else {
            boolean z10 = true;
            int i11 = 0;
            List list2 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else {
                    if (iQ != 0) {
                        throw new j(iQ);
                    }
                    list2 = (List) cVarB.C(descriptor2, 0, bVarArr[0], list2);
                    i11 = 1;
                }
            }
            list = list2;
            i10 = i11;
        }
        cVarB.c(descriptor2);
        return new WebBillingProductsResponse(i10, list, null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, WebBillingProductsResponse value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        dVarB.e(descriptor2, 0, WebBillingProductsResponse.$childSerializers[0], value.productDetails);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
