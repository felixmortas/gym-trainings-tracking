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
public final class CountdownComponent$$serializer implements C {
    public static final CountdownComponent$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        CountdownComponent$$serializer countdownComponent$$serializer = new CountdownComponent$$serializer();
        INSTANCE = countdownComponent$$serializer;
        C2038b0 c2038b0 = new C2038b0("countdown", countdownComponent$$serializer, 5);
        c2038b0.l("style", false);
        c2038b0.l("count_from", true);
        c2038b0.l("countdown_stack", false);
        c2038b0.l("end_stack", true);
        c2038b0.l("fallback", true);
        descriptor = c2038b0;
    }

    private CountdownComponent$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        b bVar = CountdownComponent.$childSerializers[1];
        StackComponent$$serializer stackComponent$$serializer = StackComponent$$serializer.INSTANCE;
        return new b[]{CountdownComponent$CountdownStyle$$serializer.INSTANCE, bVar, stackComponent$$serializer, a.p(stackComponent$$serializer), a.p(stackComponent$$serializer)};
    }

    @Override // p069ec.a
    public CountdownComponent deserialize(e decoder) {
        int i10;
        CountdownComponent.CountdownStyle countdownStyle;
        CountdownComponent.CountFrom countFrom;
        StackComponent stackComponent;
        StackComponent stackComponent2;
        StackComponent stackComponent3;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        b[] bVarArr = CountdownComponent.$childSerializers;
        CountdownComponent.CountdownStyle countdownStyle2 = null;
        if (cVarB.o()) {
            CountdownComponent.CountdownStyle countdownStyle3 = (CountdownComponent.CountdownStyle) cVarB.C(descriptor2, 0, CountdownComponent$CountdownStyle$$serializer.INSTANCE, null);
            CountdownComponent.CountFrom countFrom2 = (CountdownComponent.CountFrom) cVarB.C(descriptor2, 1, bVarArr[1], null);
            StackComponent$$serializer stackComponent$$serializer = StackComponent$$serializer.INSTANCE;
            StackComponent stackComponent4 = (StackComponent) cVarB.C(descriptor2, 2, stackComponent$$serializer, null);
            countFrom = countFrom2;
            countdownStyle = countdownStyle3;
            stackComponent2 = (StackComponent) cVarB.j(descriptor2, 3, stackComponent$$serializer, null);
            stackComponent3 = (StackComponent) cVarB.j(descriptor2, 4, stackComponent$$serializer, null);
            stackComponent = stackComponent4;
            i10 = 31;
        } else {
            boolean z10 = true;
            int i11 = 0;
            CountdownComponent.CountFrom countFrom3 = null;
            StackComponent stackComponent5 = null;
            StackComponent stackComponent6 = null;
            StackComponent stackComponent7 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else if (iQ == 0) {
                    countdownStyle2 = (CountdownComponent.CountdownStyle) cVarB.C(descriptor2, 0, CountdownComponent$CountdownStyle$$serializer.INSTANCE, countdownStyle2);
                    i11 |= 1;
                } else if (iQ == 1) {
                    countFrom3 = (CountdownComponent.CountFrom) cVarB.C(descriptor2, 1, bVarArr[1], countFrom3);
                    i11 |= 2;
                } else if (iQ == 2) {
                    stackComponent5 = (StackComponent) cVarB.C(descriptor2, 2, StackComponent$$serializer.INSTANCE, stackComponent5);
                    i11 |= 4;
                } else if (iQ == 3) {
                    stackComponent6 = (StackComponent) cVarB.j(descriptor2, 3, StackComponent$$serializer.INSTANCE, stackComponent6);
                    i11 |= 8;
                } else {
                    if (iQ != 4) {
                        throw new j(iQ);
                    }
                    stackComponent7 = (StackComponent) cVarB.j(descriptor2, 4, StackComponent$$serializer.INSTANCE, stackComponent7);
                    i11 |= 16;
                }
            }
            i10 = i11;
            countdownStyle = countdownStyle2;
            countFrom = countFrom3;
            stackComponent = stackComponent5;
            stackComponent2 = stackComponent6;
            stackComponent3 = stackComponent7;
        }
        cVarB.c(descriptor2);
        return new CountdownComponent(i10, countdownStyle, countFrom, stackComponent, stackComponent2, stackComponent3, (k0) null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, CountdownComponent value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        CountdownComponent.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
