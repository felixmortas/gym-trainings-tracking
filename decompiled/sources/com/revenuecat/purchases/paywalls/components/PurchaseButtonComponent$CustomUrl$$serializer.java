package com.revenuecat.purchases.paywalls.components;

import com.revenuecat.purchases.paywalls.components.common.LocalizationKey;
import com.revenuecat.purchases.paywalls.components.common.LocalizationKey$$serializer;
import ic.C;
import ic.C2038b0;
import ic.o0;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.j;
import p083fc.a;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class PurchaseButtonComponent$CustomUrl$$serializer implements C {
    public static final PurchaseButtonComponent$CustomUrl$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        PurchaseButtonComponent$CustomUrl$$serializer purchaseButtonComponent$CustomUrl$$serializer = new PurchaseButtonComponent$CustomUrl$$serializer();
        INSTANCE = purchaseButtonComponent$CustomUrl$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.components.PurchaseButtonComponent.CustomUrl", purchaseButtonComponent$CustomUrl$$serializer, 2);
        c2038b0.l("url_lid", false);
        c2038b0.l("package_param", true);
        descriptor = c2038b0;
    }

    private PurchaseButtonComponent$CustomUrl$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        return new b[]{LocalizationKey$$serializer.INSTANCE, a.p(o0.f29743a)};
    }

    @Override // p069ec.a
    public PurchaseButtonComponent.CustomUrl deserialize(e decoder) {
        String strM285unboximpl;
        String str;
        int i10;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        if (cVarB.o()) {
            LocalizationKey localizationKey = (LocalizationKey) cVarB.C(descriptor2, 0, LocalizationKey$$serializer.INSTANCE, null);
            strM285unboximpl = localizationKey != null ? localizationKey.m285unboximpl() : null;
            str = (String) cVarB.j(descriptor2, 1, o0.f29743a, null);
            i10 = 3;
        } else {
            boolean z10 = true;
            int i11 = 0;
            strM285unboximpl = null;
            String str2 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else if (iQ == 0) {
                    LocalizationKey localizationKey2 = (LocalizationKey) cVarB.C(descriptor2, 0, LocalizationKey$$serializer.INSTANCE, strM285unboximpl != null ? LocalizationKey.m279boximpl(strM285unboximpl) : null);
                    strM285unboximpl = localizationKey2 != null ? localizationKey2.m285unboximpl() : null;
                    i11 |= 1;
                } else {
                    if (iQ != 1) {
                        throw new j(iQ);
                    }
                    str2 = (String) cVarB.j(descriptor2, 1, o0.f29743a, str2);
                    i11 |= 2;
                }
            }
            str = str2;
            i10 = i11;
        }
        String str3 = strM285unboximpl;
        cVarB.c(descriptor2);
        return new PurchaseButtonComponent.CustomUrl(i10, str3, str, null, null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, PurchaseButtonComponent.CustomUrl value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        PurchaseButtonComponent.CustomUrl.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
