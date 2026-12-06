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
public final class BackendStoredEvent$Ad$$serializer implements C {
    public static final BackendStoredEvent$Ad$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        BackendStoredEvent$Ad$$serializer backendStoredEvent$Ad$$serializer = new BackendStoredEvent$Ad$$serializer();
        INSTANCE = backendStoredEvent$Ad$$serializer;
        C2038b0 c2038b0 = new C2038b0("ad", backendStoredEvent$Ad$$serializer, 1);
        c2038b0.l("event", false);
        descriptor = c2038b0;
    }

    private BackendStoredEvent$Ad$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        return new b[]{BackendEvent$Ad$$serializer.INSTANCE};
    }

    @Override // p069ec.a
    public BackendStoredEvent.Ad deserialize(e decoder) {
        BackendEvent.Ad ad;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        int i10 = 1;
        if (cVarB.o()) {
            ad = (BackendEvent.Ad) cVarB.C(descriptor2, 0, BackendEvent$Ad$$serializer.INSTANCE, null);
        } else {
            boolean z10 = true;
            int i11 = 0;
            ad = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else {
                    if (iQ != 0) {
                        throw new j(iQ);
                    }
                    ad = (BackendEvent.Ad) cVarB.C(descriptor2, 0, BackendEvent$Ad$$serializer.INSTANCE, ad);
                    i11 = 1;
                }
            }
            i10 = i11;
        }
        cVarB.c(descriptor2);
        return new BackendStoredEvent.Ad(i10, ad, null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, BackendStoredEvent.Ad value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        BackendStoredEvent.Ad.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
