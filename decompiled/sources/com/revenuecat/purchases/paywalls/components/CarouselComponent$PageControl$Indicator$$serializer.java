package com.revenuecat.purchases.paywalls.components;

import com.facebook.react.uimanager.ViewProps;
import com.revenuecat.purchases.paywalls.components.properties.ColorScheme;
import com.revenuecat.purchases.paywalls.components.properties.ColorScheme$$serializer;
import ic.C;
import ic.C2038b0;
import ic.w0;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.j;
import p083fc.a;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;
import p293vb.z;

/* JADX INFO: loaded from: classes2.dex */
public final class CarouselComponent$PageControl$Indicator$$serializer implements C {
    public static final CarouselComponent$PageControl$Indicator$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        CarouselComponent$PageControl$Indicator$$serializer carouselComponent$PageControl$Indicator$$serializer = new CarouselComponent$PageControl$Indicator$$serializer();
        INSTANCE = carouselComponent$PageControl$Indicator$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.components.CarouselComponent.PageControl.Indicator", carouselComponent$PageControl$Indicator$$serializer, 5);
        c2038b0.l("width", false);
        c2038b0.l("height", false);
        c2038b0.l(ViewProps.COLOR, false);
        c2038b0.l("stroke_color", true);
        c2038b0.l("stroke_width", true);
        descriptor = c2038b0;
    }

    private CarouselComponent$PageControl$Indicator$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        w0 w0Var = w0.f29781a;
        ColorScheme$$serializer colorScheme$$serializer = ColorScheme$$serializer.INSTANCE;
        return new b[]{w0Var, w0Var, colorScheme$$serializer, a.p(colorScheme$$serializer), a.p(w0Var)};
    }

    @Override // p069ec.a
    public CarouselComponent.PageControl.Indicator deserialize(e decoder) {
        int i10;
        z zVar;
        z zVar2;
        ColorScheme colorScheme;
        ColorScheme colorScheme2;
        z zVar3;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        z zVar4 = null;
        if (cVarB.o()) {
            w0 w0Var = w0.f29781a;
            z zVar5 = (z) cVarB.C(descriptor2, 0, w0Var, null);
            z zVar6 = (z) cVarB.C(descriptor2, 1, w0Var, null);
            ColorScheme$$serializer colorScheme$$serializer = ColorScheme$$serializer.INSTANCE;
            ColorScheme colorScheme3 = (ColorScheme) cVarB.C(descriptor2, 2, colorScheme$$serializer, null);
            ColorScheme colorScheme4 = (ColorScheme) cVarB.j(descriptor2, 3, colorScheme$$serializer, null);
            zVar3 = (z) cVarB.j(descriptor2, 4, w0Var, null);
            colorScheme2 = colorScheme4;
            i10 = 31;
            colorScheme = colorScheme3;
            zVar2 = zVar6;
            zVar = zVar5;
        } else {
            boolean z10 = true;
            int i11 = 0;
            z zVar7 = null;
            ColorScheme colorScheme5 = null;
            ColorScheme colorScheme6 = null;
            z zVar8 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else if (iQ == 0) {
                    zVar4 = (z) cVarB.C(descriptor2, 0, w0.f29781a, zVar4);
                    i11 |= 1;
                } else if (iQ == 1) {
                    zVar7 = (z) cVarB.C(descriptor2, 1, w0.f29781a, zVar7);
                    i11 |= 2;
                } else if (iQ == 2) {
                    colorScheme5 = (ColorScheme) cVarB.C(descriptor2, 2, ColorScheme$$serializer.INSTANCE, colorScheme5);
                    i11 |= 4;
                } else if (iQ == 3) {
                    colorScheme6 = (ColorScheme) cVarB.j(descriptor2, 3, ColorScheme$$serializer.INSTANCE, colorScheme6);
                    i11 |= 8;
                } else {
                    if (iQ != 4) {
                        throw new j(iQ);
                    }
                    zVar8 = (z) cVarB.j(descriptor2, 4, w0.f29781a, zVar8);
                    i11 |= 16;
                }
            }
            i10 = i11;
            zVar = zVar4;
            zVar2 = zVar7;
            colorScheme = colorScheme5;
            colorScheme2 = colorScheme6;
            zVar3 = zVar8;
        }
        cVarB.c(descriptor2);
        return new CarouselComponent.PageControl.Indicator(i10, zVar, zVar2, colorScheme, colorScheme2, zVar3, null, null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, CarouselComponent.PageControl.Indicator value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        CarouselComponent.PageControl.Indicator.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
