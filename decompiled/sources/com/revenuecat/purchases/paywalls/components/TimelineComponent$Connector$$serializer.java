package com.revenuecat.purchases.paywalls.components;

import com.facebook.react.uimanager.ViewProps;
import com.revenuecat.purchases.paywalls.components.properties.ColorScheme;
import com.revenuecat.purchases.paywalls.components.properties.ColorScheme$$serializer;
import com.revenuecat.purchases.paywalls.components.properties.Padding;
import com.revenuecat.purchases.paywalls.components.properties.Padding$$serializer;
import ic.C;
import ic.C2038b0;
import ic.H;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.j;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class TimelineComponent$Connector$$serializer implements C {
    public static final TimelineComponent$Connector$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        TimelineComponent$Connector$$serializer timelineComponent$Connector$$serializer = new TimelineComponent$Connector$$serializer();
        INSTANCE = timelineComponent$Connector$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.components.TimelineComponent.Connector", timelineComponent$Connector$$serializer, 3);
        c2038b0.l("width", false);
        c2038b0.l(ViewProps.MARGIN, false);
        c2038b0.l(ViewProps.COLOR, false);
        descriptor = c2038b0;
    }

    private TimelineComponent$Connector$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        return new b[]{H.f29665a, Padding$$serializer.INSTANCE, ColorScheme$$serializer.INSTANCE};
    }

    @Override // p069ec.a
    public TimelineComponent.Connector deserialize(e decoder) {
        int iF;
        int i10;
        Padding padding;
        ColorScheme colorScheme;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        if (cVarB.o()) {
            iF = cVarB.F(descriptor2, 0);
            Padding padding2 = (Padding) cVarB.C(descriptor2, 1, Padding$$serializer.INSTANCE, null);
            colorScheme = (ColorScheme) cVarB.C(descriptor2, 2, ColorScheme$$serializer.INSTANCE, null);
            padding = padding2;
            i10 = 7;
        } else {
            boolean z10 = true;
            iF = 0;
            Padding padding3 = null;
            ColorScheme colorScheme2 = null;
            int i11 = 0;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else if (iQ == 0) {
                    iF = cVarB.F(descriptor2, 0);
                    i11 |= 1;
                } else if (iQ == 1) {
                    padding3 = (Padding) cVarB.C(descriptor2, 1, Padding$$serializer.INSTANCE, padding3);
                    i11 |= 2;
                } else {
                    if (iQ != 2) {
                        throw new j(iQ);
                    }
                    colorScheme2 = (ColorScheme) cVarB.C(descriptor2, 2, ColorScheme$$serializer.INSTANCE, colorScheme2);
                    i11 |= 4;
                }
            }
            i10 = i11;
            padding = padding3;
            colorScheme = colorScheme2;
        }
        int i12 = iF;
        cVarB.c(descriptor2);
        return new TimelineComponent.Connector(i10, i12, padding, colorScheme, null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, TimelineComponent.Connector value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        TimelineComponent.Connector.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
