package com.revenuecat.purchases.paywalls.components.properties;

import com.facebook.react.devsupport.StackTraceHelper;
import com.revenuecat.purchases.paywalls.components.StackComponent;
import com.revenuecat.purchases.paywalls.components.StackComponent$$serializer;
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
public final class Badge$$serializer implements C {
    public static final Badge$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        Badge$$serializer badge$$serializer = new Badge$$serializer();
        INSTANCE = badge$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.components.properties.Badge", badge$$serializer, 3);
        c2038b0.l(StackTraceHelper.STACK_KEY, false);
        c2038b0.l("style", false);
        c2038b0.l("alignment", false);
        descriptor = c2038b0;
    }

    private Badge$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        return new b[]{StackComponent$$serializer.INSTANCE, BadgeStyleSerializer.INSTANCE, TwoDimensionalAlignmentDeserializer.INSTANCE};
    }

    @Override // p069ec.a
    public Badge deserialize(e decoder) {
        int i10;
        StackComponent stackComponent;
        Badge.Style style;
        TwoDimensionalAlignment twoDimensionalAlignment;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        StackComponent stackComponent2 = null;
        if (cVarB.o()) {
            StackComponent stackComponent3 = (StackComponent) cVarB.C(descriptor2, 0, StackComponent$$serializer.INSTANCE, null);
            Badge.Style style2 = (Badge.Style) cVarB.C(descriptor2, 1, BadgeStyleSerializer.INSTANCE, null);
            stackComponent = stackComponent3;
            twoDimensionalAlignment = (TwoDimensionalAlignment) cVarB.C(descriptor2, 2, TwoDimensionalAlignmentDeserializer.INSTANCE, null);
            style = style2;
            i10 = 7;
        } else {
            boolean z10 = true;
            int i11 = 0;
            Badge.Style style3 = null;
            TwoDimensionalAlignment twoDimensionalAlignment2 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else if (iQ == 0) {
                    stackComponent2 = (StackComponent) cVarB.C(descriptor2, 0, StackComponent$$serializer.INSTANCE, stackComponent2);
                    i11 |= 1;
                } else if (iQ == 1) {
                    style3 = (Badge.Style) cVarB.C(descriptor2, 1, BadgeStyleSerializer.INSTANCE, style3);
                    i11 |= 2;
                } else {
                    if (iQ != 2) {
                        throw new j(iQ);
                    }
                    twoDimensionalAlignment2 = (TwoDimensionalAlignment) cVarB.C(descriptor2, 2, TwoDimensionalAlignmentDeserializer.INSTANCE, twoDimensionalAlignment2);
                    i11 |= 4;
                }
            }
            i10 = i11;
            stackComponent = stackComponent2;
            style = style3;
            twoDimensionalAlignment = twoDimensionalAlignment2;
        }
        cVarB.c(descriptor2);
        return new Badge(i10, stackComponent, style, twoDimensionalAlignment, null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, Badge value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        Badge.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
