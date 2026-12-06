package com.revenuecat.purchases.common.events;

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
public final class BackendStoredEvent$CustomPaywall$$serializer implements C {
    public static final BackendStoredEvent$CustomPaywall$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        BackendStoredEvent$CustomPaywall$$serializer backendStoredEvent$CustomPaywall$$serializer = new BackendStoredEvent$CustomPaywall$$serializer();
        INSTANCE = backendStoredEvent$CustomPaywall$$serializer;
        C2038b0 c2038b0 = new C2038b0("custom_paywall_event", backendStoredEvent$CustomPaywall$$serializer, 1);
        c2038b0.l("event", false);
        descriptor = c2038b0;
    }

    private BackendStoredEvent$CustomPaywall$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        return new b[]{BackendEvent$CustomPaywall$$serializer.INSTANCE};
    }

    @Override // p069ec.a
    public BackendStoredEvent.CustomPaywall deserialize(e decoder) {
        BackendEvent.CustomPaywall customPaywall;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        int i10 = 1;
        if (cVarB.o()) {
            customPaywall = (BackendEvent.CustomPaywall) cVarB.C(descriptor2, 0, BackendEvent$CustomPaywall$$serializer.INSTANCE, null);
        } else {
            boolean z10 = true;
            int i11 = 0;
            customPaywall = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else {
                    if (iQ != 0) {
                        throw new j(iQ);
                    }
                    customPaywall = (BackendEvent.CustomPaywall) cVarB.C(descriptor2, 0, BackendEvent$CustomPaywall$$serializer.INSTANCE, customPaywall);
                    i11 = 1;
                }
            }
            i10 = i11;
        }
        cVarB.c(descriptor2);
        return new BackendStoredEvent.CustomPaywall(i10, customPaywall, null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, BackendStoredEvent.CustomPaywall value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        BackendStoredEvent.CustomPaywall.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
