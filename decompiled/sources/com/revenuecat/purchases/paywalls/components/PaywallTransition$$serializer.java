package com.revenuecat.purchases.paywalls.components;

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
public final class PaywallTransition$$serializer implements C {
    public static final PaywallTransition$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        PaywallTransition$$serializer paywallTransition$$serializer = new PaywallTransition$$serializer();
        INSTANCE = paywallTransition$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.components.PaywallTransition", paywallTransition$$serializer, 3);
        c2038b0.l("type", true);
        c2038b0.l("displacement_strategy", false);
        c2038b0.l("animation", true);
        descriptor = c2038b0;
    }

    private PaywallTransition$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        return new b[]{TransitionTypeSerializer.INSTANCE, DisplacementStrategyDeserializer.INSTANCE, a.p(PaywallAnimation$$serializer.INSTANCE)};
    }

    @Override // p069ec.a
    public PaywallTransition deserialize(e decoder) {
        int i10;
        PaywallTransition.TransitionType transitionType;
        PaywallTransition.DisplacementStrategy displacementStrategy;
        PaywallAnimation paywallAnimation;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        PaywallTransition.TransitionType transitionType2 = null;
        if (cVarB.o()) {
            PaywallTransition.TransitionType transitionType3 = (PaywallTransition.TransitionType) cVarB.C(descriptor2, 0, TransitionTypeSerializer.INSTANCE, null);
            PaywallTransition.DisplacementStrategy displacementStrategy2 = (PaywallTransition.DisplacementStrategy) cVarB.C(descriptor2, 1, DisplacementStrategyDeserializer.INSTANCE, null);
            transitionType = transitionType3;
            paywallAnimation = (PaywallAnimation) cVarB.j(descriptor2, 2, PaywallAnimation$$serializer.INSTANCE, null);
            displacementStrategy = displacementStrategy2;
            i10 = 7;
        } else {
            boolean z10 = true;
            int i11 = 0;
            PaywallTransition.DisplacementStrategy displacementStrategy3 = null;
            PaywallAnimation paywallAnimation2 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else if (iQ == 0) {
                    transitionType2 = (PaywallTransition.TransitionType) cVarB.C(descriptor2, 0, TransitionTypeSerializer.INSTANCE, transitionType2);
                    i11 |= 1;
                } else if (iQ == 1) {
                    displacementStrategy3 = (PaywallTransition.DisplacementStrategy) cVarB.C(descriptor2, 1, DisplacementStrategyDeserializer.INSTANCE, displacementStrategy3);
                    i11 |= 2;
                } else {
                    if (iQ != 2) {
                        throw new j(iQ);
                    }
                    paywallAnimation2 = (PaywallAnimation) cVarB.j(descriptor2, 2, PaywallAnimation$$serializer.INSTANCE, paywallAnimation2);
                    i11 |= 4;
                }
            }
            i10 = i11;
            transitionType = transitionType2;
            displacementStrategy = displacementStrategy3;
            paywallAnimation = paywallAnimation2;
        }
        cVarB.c(descriptor2);
        return new PaywallTransition(i10, transitionType, displacementStrategy, paywallAnimation, (k0) null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, PaywallTransition value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        PaywallTransition.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
