package com.revenuecat.purchases.paywalls.events;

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
public final class PaywallEvent$$serializer implements C {
    public static final PaywallEvent$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        PaywallEvent$$serializer paywallEvent$$serializer = new PaywallEvent$$serializer();
        INSTANCE = paywallEvent$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.events.PaywallEvent", paywallEvent$$serializer, 3);
        c2038b0.l("creationData", false);
        c2038b0.l("data", false);
        c2038b0.l("type", false);
        descriptor = c2038b0;
    }

    private PaywallEvent$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        return new b[]{PaywallEvent$CreationData$$serializer.INSTANCE, PaywallEventDataSerializer.INSTANCE, PaywallEvent.$childSerializers[2]};
    }

    @Override // p069ec.a
    public PaywallEvent deserialize(e decoder) {
        int i10;
        PaywallEvent.CreationData creationData;
        PaywallEvent.Data data;
        PaywallEventType paywallEventType;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        b[] bVarArr = PaywallEvent.$childSerializers;
        PaywallEvent.CreationData creationData2 = null;
        if (cVarB.o()) {
            PaywallEvent.CreationData creationData3 = (PaywallEvent.CreationData) cVarB.C(descriptor2, 0, PaywallEvent$CreationData$$serializer.INSTANCE, null);
            PaywallEvent.Data data2 = (PaywallEvent.Data) cVarB.C(descriptor2, 1, PaywallEventDataSerializer.INSTANCE, null);
            paywallEventType = (PaywallEventType) cVarB.C(descriptor2, 2, bVarArr[2], null);
            creationData = creationData3;
            i10 = 7;
            data = data2;
        } else {
            boolean z10 = true;
            int i11 = 0;
            PaywallEvent.Data data3 = null;
            PaywallEventType paywallEventType2 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else if (iQ == 0) {
                    creationData2 = (PaywallEvent.CreationData) cVarB.C(descriptor2, 0, PaywallEvent$CreationData$$serializer.INSTANCE, creationData2);
                    i11 |= 1;
                } else if (iQ == 1) {
                    data3 = (PaywallEvent.Data) cVarB.C(descriptor2, 1, PaywallEventDataSerializer.INSTANCE, data3);
                    i11 |= 2;
                } else {
                    if (iQ != 2) {
                        throw new j(iQ);
                    }
                    paywallEventType2 = (PaywallEventType) cVarB.C(descriptor2, 2, bVarArr[2], paywallEventType2);
                    i11 |= 4;
                }
            }
            i10 = i11;
            creationData = creationData2;
            data = data3;
            paywallEventType = paywallEventType2;
        }
        cVarB.c(descriptor2);
        return new PaywallEvent(i10, creationData, data, paywallEventType, null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, PaywallEvent value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        PaywallEvent.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
