package com.revenuecat.purchases.paywalls.components.common;

import ic.C;
import ic.C2038b0;
import io.sentry.protocol.SdkVersion;
import java.util.List;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.j;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class ComponentOverride$Condition$SelectedPackage$$serializer implements C {
    public static final ComponentOverride$Condition$SelectedPackage$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        ComponentOverride$Condition$SelectedPackage$$serializer componentOverride$Condition$SelectedPackage$$serializer = new ComponentOverride$Condition$SelectedPackage$$serializer();
        INSTANCE = componentOverride$Condition$SelectedPackage$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.components.common.ComponentOverride.Condition.SelectedPackage", componentOverride$Condition$SelectedPackage$$serializer, 2);
        c2038b0.l("operator", false);
        c2038b0.l(SdkVersion.JsonKeys.PACKAGES, false);
        descriptor = c2038b0;
    }

    private ComponentOverride$Condition$SelectedPackage$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        b[] bVarArr = ComponentOverride.Condition.SelectedPackage.$childSerializers;
        return new b[]{bVarArr[0], bVarArr[1]};
    }

    @Override // p069ec.a
    public ComponentOverride.Condition.SelectedPackage deserialize(e decoder) {
        List list;
        ComponentOverride.ArrayOperator arrayOperator;
        int i10;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        b[] bVarArr = ComponentOverride.Condition.SelectedPackage.$childSerializers;
        if (cVarB.o()) {
            arrayOperator = (ComponentOverride.ArrayOperator) cVarB.C(descriptor2, 0, bVarArr[0], null);
            list = (List) cVarB.C(descriptor2, 1, bVarArr[1], null);
            i10 = 3;
        } else {
            boolean z10 = true;
            int i11 = 0;
            List list2 = null;
            ComponentOverride.ArrayOperator arrayOperator2 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else if (iQ == 0) {
                    arrayOperator2 = (ComponentOverride.ArrayOperator) cVarB.C(descriptor2, 0, bVarArr[0], arrayOperator2);
                    i11 |= 1;
                } else {
                    if (iQ != 1) {
                        throw new j(iQ);
                    }
                    list2 = (List) cVarB.C(descriptor2, 1, bVarArr[1], list2);
                    i11 |= 2;
                }
            }
            list = list2;
            arrayOperator = arrayOperator2;
            i10 = i11;
        }
        cVarB.c(descriptor2);
        return new ComponentOverride.Condition.SelectedPackage(i10, arrayOperator, list, null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, ComponentOverride.Condition.SelectedPackage value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        ComponentOverride.Condition.SelectedPackage.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
