package com.revenuecat.purchases.paywalls.events;

import com.revenuecat.purchases.utils.serializers.DateSerializer;
import com.revenuecat.purchases.utils.serializers.UUIDSerializer;
import ic.C;
import ic.C2038b0;
import java.util.Date;
import java.util.UUID;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.j;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class PaywallEvent$CreationData$$serializer implements C {
    public static final PaywallEvent$CreationData$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        PaywallEvent$CreationData$$serializer paywallEvent$CreationData$$serializer = new PaywallEvent$CreationData$$serializer();
        INSTANCE = paywallEvent$CreationData$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.events.PaywallEvent.CreationData", paywallEvent$CreationData$$serializer, 2);
        c2038b0.l("id", false);
        c2038b0.l("date", false);
        descriptor = c2038b0;
    }

    private PaywallEvent$CreationData$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        return new b[]{UUIDSerializer.INSTANCE, DateSerializer.INSTANCE};
    }

    @Override // p069ec.a
    public PaywallEvent.CreationData deserialize(e decoder) {
        UUID uuid;
        Date date;
        int i10;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        if (cVarB.o()) {
            uuid = (UUID) cVarB.C(descriptor2, 0, UUIDSerializer.INSTANCE, null);
            date = (Date) cVarB.C(descriptor2, 1, DateSerializer.INSTANCE, null);
            i10 = 3;
        } else {
            boolean z10 = true;
            int i11 = 0;
            uuid = null;
            Date date2 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else if (iQ == 0) {
                    uuid = (UUID) cVarB.C(descriptor2, 0, UUIDSerializer.INSTANCE, uuid);
                    i11 |= 1;
                } else {
                    if (iQ != 1) {
                        throw new j(iQ);
                    }
                    date2 = (Date) cVarB.C(descriptor2, 1, DateSerializer.INSTANCE, date2);
                    i11 |= 2;
                }
            }
            date = date2;
            i10 = i11;
        }
        cVarB.c(descriptor2);
        return new PaywallEvent.CreationData(i10, uuid, date, null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, PaywallEvent.CreationData value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        PaywallEvent.CreationData.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
