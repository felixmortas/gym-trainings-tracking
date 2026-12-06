package com.revenuecat.purchases.paywalls.components;

import ic.C;
import ic.C2038b0;
import ic.H;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.j;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class PaywallAnimation$$serializer implements C {
    public static final PaywallAnimation$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        PaywallAnimation$$serializer paywallAnimation$$serializer = new PaywallAnimation$$serializer();
        INSTANCE = paywallAnimation$$serializer;
        C2038b0 c2038b0 = new C2038b0("animation", paywallAnimation$$serializer, 3);
        c2038b0.l("type", false);
        c2038b0.l("ms_delay", false);
        c2038b0.l("ms_duration", false);
        descriptor = c2038b0;
    }

    private PaywallAnimation$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        H h10 = H.f29665a;
        return new b[]{AnimationTypeSerializer.INSTANCE, h10, h10};
    }

    @Override // p069ec.a
    public PaywallAnimation deserialize(e decoder) {
        int iF;
        int i10;
        int i11;
        PaywallAnimation.AnimationType animationType;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        if (cVarB.o()) {
            PaywallAnimation.AnimationType animationType2 = (PaywallAnimation.AnimationType) cVarB.C(descriptor2, 0, AnimationTypeSerializer.INSTANCE, null);
            int iF2 = cVarB.F(descriptor2, 1);
            animationType = animationType2;
            iF = cVarB.F(descriptor2, 2);
            i10 = iF2;
            i11 = 7;
        } else {
            boolean z10 = true;
            int iF3 = 0;
            int i12 = 0;
            PaywallAnimation.AnimationType animationType3 = null;
            int iF4 = 0;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else if (iQ == 0) {
                    animationType3 = (PaywallAnimation.AnimationType) cVarB.C(descriptor2, 0, AnimationTypeSerializer.INSTANCE, animationType3);
                    i12 |= 1;
                } else if (iQ == 1) {
                    iF4 = cVarB.F(descriptor2, 1);
                    i12 |= 2;
                } else {
                    if (iQ != 2) {
                        throw new j(iQ);
                    }
                    iF3 = cVarB.F(descriptor2, 2);
                    i12 |= 4;
                }
            }
            iF = iF3;
            i10 = iF4;
            i11 = i12;
            animationType = animationType3;
        }
        cVarB.c(descriptor2);
        return new PaywallAnimation(i11, animationType, i10, iF, null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, PaywallAnimation value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        PaywallAnimation.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
