package com.revenuecat.purchases.paywalls.events;

import ic.C;
import ic.C2038b0;
import ic.o0;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.j;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class PaywallStoredEvent$$serializer implements C {
    public static final PaywallStoredEvent$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        PaywallStoredEvent$$serializer paywallStoredEvent$$serializer = new PaywallStoredEvent$$serializer();
        INSTANCE = paywallStoredEvent$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.events.PaywallStoredEvent", paywallStoredEvent$$serializer, 2);
        c2038b0.l("event", false);
        c2038b0.l("userID", false);
        descriptor = c2038b0;
    }

    private PaywallStoredEvent$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        return new b[]{PaywallEvent$$serializer.INSTANCE, o0.f29743a};
    }

    @Override // p069ec.a
    public PaywallStoredEvent deserialize(e decoder) {
        PaywallEvent paywallEvent;
        String strP;
        int i10;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        if (cVarB.o()) {
            paywallEvent = (PaywallEvent) cVarB.C(descriptor2, 0, PaywallEvent$$serializer.INSTANCE, null);
            strP = cVarB.p(descriptor2, 1);
            i10 = 3;
        } else {
            boolean z10 = true;
            int i11 = 0;
            paywallEvent = null;
            String strP2 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else if (iQ == 0) {
                    paywallEvent = (PaywallEvent) cVarB.C(descriptor2, 0, PaywallEvent$$serializer.INSTANCE, paywallEvent);
                    i11 |= 1;
                } else {
                    if (iQ != 1) {
                        throw new j(iQ);
                    }
                    strP2 = cVarB.p(descriptor2, 1);
                    i11 |= 2;
                }
            }
            strP = strP2;
            i10 = i11;
        }
        cVarB.c(descriptor2);
        return new PaywallStoredEvent(i10, paywallEvent, strP, null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, PaywallStoredEvent value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        PaywallStoredEvent.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
