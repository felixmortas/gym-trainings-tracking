package com.revenuecat.purchases.paywalls.components.common;

import ic.C;
import ic.C2038b0;
import ic.o0;
import io.sentry.rrweb.RRWebVideoEvent;
import jc.y;
import jc.z;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.j;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class ComponentOverride$Condition$Variable$$serializer implements C {
    public static final ComponentOverride$Condition$Variable$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        ComponentOverride$Condition$Variable$$serializer componentOverride$Condition$Variable$$serializer = new ComponentOverride$Condition$Variable$$serializer();
        INSTANCE = componentOverride$Condition$Variable$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.components.common.ComponentOverride.Condition.Variable", componentOverride$Condition$Variable$$serializer, 3);
        c2038b0.l("operator", false);
        c2038b0.l(RRWebVideoEvent.REPLAY_FRAME_RATE_TYPE_VARIABLE, false);
        c2038b0.l("value", false);
        descriptor = c2038b0;
    }

    private ComponentOverride$Condition$Variable$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        return new b[]{ComponentOverride.Condition.Variable.$childSerializers[0], o0.f29743a, z.f30632a};
    }

    @Override // p069ec.a
    public ComponentOverride.Condition.Variable deserialize(e decoder) {
        int i10;
        ComponentOverride.EqualityOperator equalityOperator;
        String strP;
        y yVar;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        b[] bVarArr = ComponentOverride.Condition.Variable.$childSerializers;
        ComponentOverride.EqualityOperator equalityOperator2 = null;
        if (cVarB.o()) {
            equalityOperator = (ComponentOverride.EqualityOperator) cVarB.C(descriptor2, 0, bVarArr[0], null);
            strP = cVarB.p(descriptor2, 1);
            yVar = (y) cVarB.C(descriptor2, 2, z.f30632a, null);
            i10 = 7;
        } else {
            boolean z10 = true;
            int i11 = 0;
            String strP2 = null;
            y yVar2 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else if (iQ == 0) {
                    equalityOperator2 = (ComponentOverride.EqualityOperator) cVarB.C(descriptor2, 0, bVarArr[0], equalityOperator2);
                    i11 |= 1;
                } else if (iQ == 1) {
                    strP2 = cVarB.p(descriptor2, 1);
                    i11 |= 2;
                } else {
                    if (iQ != 2) {
                        throw new j(iQ);
                    }
                    yVar2 = (y) cVarB.C(descriptor2, 2, z.f30632a, yVar2);
                    i11 |= 4;
                }
            }
            i10 = i11;
            equalityOperator = equalityOperator2;
            strP = strP2;
            yVar = yVar2;
        }
        cVarB.c(descriptor2);
        return new ComponentOverride.Condition.Variable(i10, equalityOperator, strP, yVar, null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, ComponentOverride.Condition.Variable value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        ComponentOverride.Condition.Variable.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
