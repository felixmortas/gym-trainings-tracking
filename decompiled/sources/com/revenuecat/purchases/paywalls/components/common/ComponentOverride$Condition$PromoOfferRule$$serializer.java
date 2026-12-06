package com.revenuecat.purchases.paywalls.components.common;

import ic.C;
import ic.C2038b0;
import ic.C2046h;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.j;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class ComponentOverride$Condition$PromoOfferRule$$serializer implements C {
    public static final ComponentOverride$Condition$PromoOfferRule$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        ComponentOverride$Condition$PromoOfferRule$$serializer componentOverride$Condition$PromoOfferRule$$serializer = new ComponentOverride$Condition$PromoOfferRule$$serializer();
        INSTANCE = componentOverride$Condition$PromoOfferRule$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.components.common.ComponentOverride.Condition.PromoOfferRule", componentOverride$Condition$PromoOfferRule$$serializer, 2);
        c2038b0.l("operator", false);
        c2038b0.l("value", false);
        descriptor = c2038b0;
    }

    private ComponentOverride$Condition$PromoOfferRule$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        return new b[]{ComponentOverride.Condition.PromoOfferRule.$childSerializers[0], C2046h.f29720a};
    }

    @Override // p069ec.a
    public ComponentOverride.Condition.PromoOfferRule deserialize(e decoder) {
        ComponentOverride.EqualityOperator equalityOperator;
        boolean zI;
        int i10;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        b[] bVarArr = ComponentOverride.Condition.PromoOfferRule.$childSerializers;
        if (cVarB.o()) {
            equalityOperator = (ComponentOverride.EqualityOperator) cVarB.C(descriptor2, 0, bVarArr[0], null);
            zI = cVarB.i(descriptor2, 1);
            i10 = 3;
        } else {
            boolean z10 = true;
            boolean zI2 = false;
            int i11 = 0;
            ComponentOverride.EqualityOperator equalityOperator2 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else if (iQ == 0) {
                    equalityOperator2 = (ComponentOverride.EqualityOperator) cVarB.C(descriptor2, 0, bVarArr[0], equalityOperator2);
                    i11 |= 1;
                } else {
                    if (iQ != 1) {
                        throw new j(iQ);
                    }
                    zI2 = cVarB.i(descriptor2, 1);
                    i11 |= 2;
                }
            }
            equalityOperator = equalityOperator2;
            zI = zI2;
            i10 = i11;
        }
        cVarB.c(descriptor2);
        return new ComponentOverride.Condition.PromoOfferRule(i10, equalityOperator, zI, null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, ComponentOverride.Condition.PromoOfferRule value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        ComponentOverride.Condition.PromoOfferRule.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
