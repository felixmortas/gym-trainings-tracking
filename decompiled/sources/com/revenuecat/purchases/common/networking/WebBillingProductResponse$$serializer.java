package com.revenuecat.purchases.common.networking;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsTracker;
import ic.C;
import ic.C2038b0;
import ic.k0;
import ic.o0;
import io.sentry.protocol.ViewHierarchyNode;
import java.util.Map;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.j;
import p083fc.a;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class WebBillingProductResponse$$serializer implements C {
    public static final WebBillingProductResponse$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        WebBillingProductResponse$$serializer webBillingProductResponse$$serializer = new WebBillingProductResponse$$serializer();
        INSTANCE = webBillingProductResponse$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.common.networking.WebBillingProductResponse", webBillingProductResponse$$serializer, 6);
        c2038b0.l(ViewHierarchyNode.JsonKeys.IDENTIFIER, false);
        c2038b0.l(DiagnosticsTracker.PRODUCT_TYPE_KEY, false);
        c2038b0.l("title", false);
        c2038b0.l("description", true);
        c2038b0.l("default_purchase_option_id", true);
        c2038b0.l("purchase_options", false);
        descriptor = c2038b0;
    }

    private WebBillingProductResponse$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        b[] bVarArr = WebBillingProductResponse.$childSerializers;
        o0 o0Var = o0.f29743a;
        return new b[]{o0Var, o0Var, o0Var, a.p(o0Var), a.p(o0Var), bVarArr[5]};
    }

    @Override // p069ec.a
    public WebBillingProductResponse deserialize(e decoder) {
        int i10;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        Map map;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        b[] bVarArr = WebBillingProductResponse.$childSerializers;
        String strP = null;
        if (cVarB.o()) {
            String strP2 = cVarB.p(descriptor2, 0);
            String strP3 = cVarB.p(descriptor2, 1);
            String strP4 = cVarB.p(descriptor2, 2);
            o0 o0Var = o0.f29743a;
            String str6 = (String) cVarB.j(descriptor2, 3, o0Var, null);
            String str7 = (String) cVarB.j(descriptor2, 4, o0Var, null);
            map = (Map) cVarB.C(descriptor2, 5, bVarArr[5], null);
            str = strP2;
            str4 = str6;
            str5 = str7;
            str3 = strP4;
            i10 = 63;
            str2 = strP3;
        } else {
            boolean z10 = true;
            int i11 = 0;
            String strP5 = null;
            String strP6 = null;
            String str8 = null;
            String str9 = null;
            Map map2 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                switch (iQ) {
                    case -1:
                        z10 = false;
                        continue;
                    case 0:
                        strP = cVarB.p(descriptor2, 0);
                        i11 |= 1;
                        continue;
                    case 1:
                        strP5 = cVarB.p(descriptor2, 1);
                        i11 |= 2;
                        break;
                    case 2:
                        strP6 = cVarB.p(descriptor2, 2);
                        i11 |= 4;
                        break;
                    case 3:
                        str8 = (String) cVarB.j(descriptor2, 3, o0.f29743a, str8);
                        i11 |= 8;
                        break;
                    case 4:
                        str9 = (String) cVarB.j(descriptor2, 4, o0.f29743a, str9);
                        i11 |= 16;
                        break;
                    case 5:
                        map2 = (Map) cVarB.C(descriptor2, 5, bVarArr[5], map2);
                        i11 |= 32;
                        break;
                    default:
                        throw new j(iQ);
                }
            }
            i10 = i11;
            str = strP;
            str2 = strP5;
            str3 = strP6;
            str4 = str8;
            str5 = str9;
            map = map2;
        }
        cVarB.c(descriptor2);
        return new WebBillingProductResponse(i10, str, str2, str3, str4, str5, map, (k0) null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, WebBillingProductResponse value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        WebBillingProductResponse.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
