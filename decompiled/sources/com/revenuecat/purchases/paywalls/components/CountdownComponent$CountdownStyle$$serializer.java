package com.revenuecat.purchases.paywalls.components;

import com.revenuecat.purchases.utils.serializers.ISO8601DateSerializer;
import ic.C;
import ic.C2038b0;
import ic.o0;
import java.util.Date;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.j;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class CountdownComponent$CountdownStyle$$serializer implements C {
    public static final CountdownComponent$CountdownStyle$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        CountdownComponent$CountdownStyle$$serializer countdownComponent$CountdownStyle$$serializer = new CountdownComponent$CountdownStyle$$serializer();
        INSTANCE = countdownComponent$CountdownStyle$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.components.CountdownComponent.CountdownStyle", countdownComponent$CountdownStyle$$serializer, 2);
        c2038b0.l("type", false);
        c2038b0.l("date", false);
        descriptor = c2038b0;
    }

    private CountdownComponent$CountdownStyle$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        return new b[]{o0.f29743a, ISO8601DateSerializer.INSTANCE};
    }

    @Override // p069ec.a
    public CountdownComponent.CountdownStyle deserialize(e decoder) {
        String strP;
        Date date;
        int i10;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        if (cVarB.o()) {
            strP = cVarB.p(descriptor2, 0);
            date = (Date) cVarB.C(descriptor2, 1, ISO8601DateSerializer.INSTANCE, null);
            i10 = 3;
        } else {
            boolean z10 = true;
            int i11 = 0;
            strP = null;
            Date date2 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else if (iQ == 0) {
                    strP = cVarB.p(descriptor2, 0);
                    i11 |= 1;
                } else {
                    if (iQ != 1) {
                        throw new j(iQ);
                    }
                    date2 = (Date) cVarB.C(descriptor2, 1, ISO8601DateSerializer.INSTANCE, date2);
                    i11 |= 2;
                }
            }
            date = date2;
            i10 = i11;
        }
        cVarB.c(descriptor2);
        return new CountdownComponent.CountdownStyle(i10, strP, date, null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, CountdownComponent.CountdownStyle value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        CountdownComponent.CountdownStyle.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
