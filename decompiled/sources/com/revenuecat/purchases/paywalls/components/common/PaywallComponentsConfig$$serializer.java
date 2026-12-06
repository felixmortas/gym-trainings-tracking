package com.revenuecat.purchases.paywalls.components.common;

import com.facebook.react.devsupport.StackTraceHelper;
import com.facebook.react.modules.appstate.AppStateModule;
import com.revenuecat.purchases.paywalls.components.StackComponent;
import com.revenuecat.purchases.paywalls.components.StackComponent$$serializer;
import com.revenuecat.purchases.paywalls.components.StickyFooterComponent;
import com.revenuecat.purchases.paywalls.components.StickyFooterComponent$$serializer;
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
public final class PaywallComponentsConfig$$serializer implements C {
    public static final PaywallComponentsConfig$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        PaywallComponentsConfig$$serializer paywallComponentsConfig$$serializer = new PaywallComponentsConfig$$serializer();
        INSTANCE = paywallComponentsConfig$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.components.common.PaywallComponentsConfig", paywallComponentsConfig$$serializer, 3);
        c2038b0.l(StackTraceHelper.STACK_KEY, false);
        c2038b0.l(AppStateModule.APP_STATE_BACKGROUND, false);
        c2038b0.l("sticky_footer", true);
        descriptor = c2038b0;
    }

    private PaywallComponentsConfig$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        return new b[]{StackComponent$$serializer.INSTANCE, BackgroundDeserializer.INSTANCE, a.p(StickyFooterComponent$$serializer.INSTANCE)};
    }

    @Override // p069ec.a
    public PaywallComponentsConfig deserialize(e decoder) {
        int i10;
        StackComponent stackComponent;
        Background background;
        StickyFooterComponent stickyFooterComponent;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        StackComponent stackComponent2 = null;
        if (cVarB.o()) {
            StackComponent stackComponent3 = (StackComponent) cVarB.C(descriptor2, 0, StackComponent$$serializer.INSTANCE, null);
            Background background2 = (Background) cVarB.C(descriptor2, 1, BackgroundDeserializer.INSTANCE, null);
            stackComponent = stackComponent3;
            stickyFooterComponent = (StickyFooterComponent) cVarB.j(descriptor2, 2, StickyFooterComponent$$serializer.INSTANCE, null);
            background = background2;
            i10 = 7;
        } else {
            boolean z10 = true;
            int i11 = 0;
            Background background3 = null;
            StickyFooterComponent stickyFooterComponent2 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else if (iQ == 0) {
                    stackComponent2 = (StackComponent) cVarB.C(descriptor2, 0, StackComponent$$serializer.INSTANCE, stackComponent2);
                    i11 |= 1;
                } else if (iQ == 1) {
                    background3 = (Background) cVarB.C(descriptor2, 1, BackgroundDeserializer.INSTANCE, background3);
                    i11 |= 2;
                } else {
                    if (iQ != 2) {
                        throw new j(iQ);
                    }
                    stickyFooterComponent2 = (StickyFooterComponent) cVarB.j(descriptor2, 2, StickyFooterComponent$$serializer.INSTANCE, stickyFooterComponent2);
                    i11 |= 4;
                }
            }
            i10 = i11;
            stackComponent = stackComponent2;
            background = background3;
            stickyFooterComponent = stickyFooterComponent2;
        }
        cVarB.c(descriptor2);
        return new PaywallComponentsConfig(i10, stackComponent, background, stickyFooterComponent, (k0) null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, PaywallComponentsConfig value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        PaywallComponentsConfig.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
