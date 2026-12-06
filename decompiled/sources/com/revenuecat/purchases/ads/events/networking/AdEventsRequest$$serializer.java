package com.revenuecat.purchases.ads.events.networking;

import ic.C;
import ic.C2038b0;
import java.util.List;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.j;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class AdEventsRequest$$serializer implements C {
    public static final AdEventsRequest$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        AdEventsRequest$$serializer adEventsRequest$$serializer = new AdEventsRequest$$serializer();
        INSTANCE = adEventsRequest$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.ads.events.networking.AdEventsRequest", adEventsRequest$$serializer, 1);
        c2038b0.l("events", false);
        descriptor = c2038b0;
    }

    private AdEventsRequest$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        return new b[]{AdEventsRequest.$childSerializers[0]};
    }

    @Override // p069ec.a
    public AdEventsRequest deserialize(e decoder) {
        List list;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        b[] bVarArr = AdEventsRequest.$childSerializers;
        int i10 = 1;
        if (cVarB.o()) {
            list = (List) cVarB.C(descriptor2, 0, bVarArr[0], null);
        } else {
            boolean z10 = true;
            int i11 = 0;
            List list2 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else {
                    if (iQ != 0) {
                        throw new j(iQ);
                    }
                    list2 = (List) cVarB.C(descriptor2, 0, bVarArr[0], list2);
                    i11 = 1;
                }
            }
            list = list2;
            i10 = i11;
        }
        cVarB.c(descriptor2);
        return new AdEventsRequest(i10, list, null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, AdEventsRequest value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        dVarB.e(descriptor2, 0, AdEventsRequest.$childSerializers[0], value.events);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
