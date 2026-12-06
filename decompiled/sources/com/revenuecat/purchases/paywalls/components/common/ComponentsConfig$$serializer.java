package com.revenuecat.purchases.paywalls.components.common;

import com.facebook.hermes.intl.Constants;
import ic.C;
import ic.C2038b0;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.j;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class ComponentsConfig$$serializer implements C {
    public static final ComponentsConfig$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        ComponentsConfig$$serializer componentsConfig$$serializer = new ComponentsConfig$$serializer();
        INSTANCE = componentsConfig$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.components.common.ComponentsConfig", componentsConfig$$serializer, 1);
        c2038b0.l(Constants.SENSITIVITY_BASE, false);
        descriptor = c2038b0;
    }

    private ComponentsConfig$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        return new b[]{PaywallComponentsConfig$$serializer.INSTANCE};
    }

    @Override // p069ec.a
    public ComponentsConfig deserialize(e decoder) {
        PaywallComponentsConfig paywallComponentsConfig;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        int i10 = 1;
        if (cVarB.o()) {
            paywallComponentsConfig = (PaywallComponentsConfig) cVarB.C(descriptor2, 0, PaywallComponentsConfig$$serializer.INSTANCE, null);
        } else {
            boolean z10 = true;
            int i11 = 0;
            paywallComponentsConfig = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else {
                    if (iQ != 0) {
                        throw new j(iQ);
                    }
                    paywallComponentsConfig = (PaywallComponentsConfig) cVarB.C(descriptor2, 0, PaywallComponentsConfig$$serializer.INSTANCE, paywallComponentsConfig);
                    i11 = 1;
                }
            }
            i10 = i11;
        }
        cVarB.c(descriptor2);
        return new ComponentsConfig(i10, paywallComponentsConfig, null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, ComponentsConfig value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        dVarB.e(descriptor2, 0, PaywallComponentsConfig$$serializer.INSTANCE, value.base);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
