package com.revenuecat.purchases.paywalls.components;

import com.facebook.react.devsupport.StackTraceHelper;
import com.revenuecat.purchases.paywalls.components.common.PromoOfferConfig;
import com.revenuecat.purchases.paywalls.components.common.ResilientPromoOfferConfigSerializer;
import ic.C;
import ic.C2038b0;
import ic.C2046h;
import ic.k0;
import ic.o0;
import io.sentry.protocol.SentryStackFrame;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.j;
import p083fc.a;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class PackageComponent$$serializer implements C {
    public static final PackageComponent$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        PackageComponent$$serializer packageComponent$$serializer = new PackageComponent$$serializer();
        INSTANCE = packageComponent$$serializer;
        C2038b0 c2038b0 = new C2038b0(SentryStackFrame.JsonKeys.PACKAGE, packageComponent$$serializer, 4);
        c2038b0.l("package_id", false);
        c2038b0.l("is_selected_by_default", false);
        c2038b0.l(StackTraceHelper.STACK_KEY, false);
        c2038b0.l("play_store_offer", true);
        descriptor = c2038b0;
    }

    private PackageComponent$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        return new b[]{o0.f29743a, C2046h.f29720a, StackComponent$$serializer.INSTANCE, a.p(ResilientPromoOfferConfigSerializer.INSTANCE)};
    }

    @Override // p069ec.a
    public PackageComponent deserialize(e decoder) {
        boolean z10;
        int i10;
        String str;
        StackComponent stackComponent;
        PromoOfferConfig promoOfferConfig;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        if (cVarB.o()) {
            String strP = cVarB.p(descriptor2, 0);
            boolean zI = cVarB.i(descriptor2, 1);
            StackComponent stackComponent2 = (StackComponent) cVarB.C(descriptor2, 2, StackComponent$$serializer.INSTANCE, null);
            str = strP;
            promoOfferConfig = (PromoOfferConfig) cVarB.j(descriptor2, 3, ResilientPromoOfferConfigSerializer.INSTANCE, null);
            stackComponent = stackComponent2;
            z10 = zI;
            i10 = 15;
        } else {
            boolean z11 = true;
            boolean zI2 = false;
            String strP2 = null;
            StackComponent stackComponent3 = null;
            PromoOfferConfig promoOfferConfig2 = null;
            int i11 = 0;
            while (z11) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z11 = false;
                } else if (iQ == 0) {
                    strP2 = cVarB.p(descriptor2, 0);
                    i11 |= 1;
                } else if (iQ == 1) {
                    zI2 = cVarB.i(descriptor2, 1);
                    i11 |= 2;
                } else if (iQ == 2) {
                    stackComponent3 = (StackComponent) cVarB.C(descriptor2, 2, StackComponent$$serializer.INSTANCE, stackComponent3);
                    i11 |= 4;
                } else {
                    if (iQ != 3) {
                        throw new j(iQ);
                    }
                    promoOfferConfig2 = (PromoOfferConfig) cVarB.j(descriptor2, 3, ResilientPromoOfferConfigSerializer.INSTANCE, promoOfferConfig2);
                    i11 |= 8;
                }
            }
            z10 = zI2;
            i10 = i11;
            str = strP2;
            stackComponent = stackComponent3;
            promoOfferConfig = promoOfferConfig2;
        }
        cVarB.c(descriptor2);
        return new PackageComponent(i10, str, z10, stackComponent, promoOfferConfig, (k0) null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, PackageComponent value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        PackageComponent.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
