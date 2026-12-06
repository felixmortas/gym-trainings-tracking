package com.revenuecat.purchases.paywalls.components;

import com.facebook.react.uimanager.ViewProps;
import com.revenuecat.purchases.paywalls.components.properties.Border;
import com.revenuecat.purchases.paywalls.components.properties.Border$$serializer;
import com.revenuecat.purchases.paywalls.components.properties.ColorScheme;
import com.revenuecat.purchases.paywalls.components.properties.ColorScheme$$serializer;
import com.revenuecat.purchases.paywalls.components.properties.MaskShape;
import com.revenuecat.purchases.paywalls.components.properties.MaskShapeDeserializer;
import com.revenuecat.purchases.paywalls.components.properties.Shadow;
import com.revenuecat.purchases.paywalls.components.properties.Shadow$$serializer;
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
public final class IconComponent$IconBackground$$serializer implements C {
    public static final IconComponent$IconBackground$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        IconComponent$IconBackground$$serializer iconComponent$IconBackground$$serializer = new IconComponent$IconBackground$$serializer();
        INSTANCE = iconComponent$IconBackground$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.components.IconComponent.IconBackground", iconComponent$IconBackground$$serializer, 4);
        c2038b0.l(ViewProps.COLOR, false);
        c2038b0.l("shape", false);
        c2038b0.l("border", true);
        c2038b0.l("shadow", true);
        descriptor = c2038b0;
    }

    private IconComponent$IconBackground$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        return new b[]{ColorScheme$$serializer.INSTANCE, MaskShapeDeserializer.INSTANCE, a.p(Border$$serializer.INSTANCE), a.p(Shadow$$serializer.INSTANCE)};
    }

    @Override // p069ec.a
    public IconComponent.IconBackground deserialize(e decoder) {
        int i10;
        ColorScheme colorScheme;
        MaskShape maskShape;
        Border border;
        Shadow shadow;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        ColorScheme colorScheme2 = null;
        if (cVarB.o()) {
            ColorScheme colorScheme3 = (ColorScheme) cVarB.C(descriptor2, 0, ColorScheme$$serializer.INSTANCE, null);
            MaskShape maskShape2 = (MaskShape) cVarB.C(descriptor2, 1, MaskShapeDeserializer.INSTANCE, null);
            Border border2 = (Border) cVarB.j(descriptor2, 2, Border$$serializer.INSTANCE, null);
            colorScheme = colorScheme3;
            shadow = (Shadow) cVarB.j(descriptor2, 3, Shadow$$serializer.INSTANCE, null);
            border = border2;
            maskShape = maskShape2;
            i10 = 15;
        } else {
            boolean z10 = true;
            int i11 = 0;
            MaskShape maskShape3 = null;
            Border border3 = null;
            Shadow shadow2 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else if (iQ == 0) {
                    colorScheme2 = (ColorScheme) cVarB.C(descriptor2, 0, ColorScheme$$serializer.INSTANCE, colorScheme2);
                    i11 |= 1;
                } else if (iQ == 1) {
                    maskShape3 = (MaskShape) cVarB.C(descriptor2, 1, MaskShapeDeserializer.INSTANCE, maskShape3);
                    i11 |= 2;
                } else if (iQ == 2) {
                    border3 = (Border) cVarB.j(descriptor2, 2, Border$$serializer.INSTANCE, border3);
                    i11 |= 4;
                } else {
                    if (iQ != 3) {
                        throw new j(iQ);
                    }
                    shadow2 = (Shadow) cVarB.j(descriptor2, 3, Shadow$$serializer.INSTANCE, shadow2);
                    i11 |= 8;
                }
            }
            i10 = i11;
            colorScheme = colorScheme2;
            maskShape = maskShape3;
            border = border3;
            shadow = shadow2;
        }
        cVarB.c(descriptor2);
        return new IconComponent.IconBackground(i10, colorScheme, maskShape, border, shadow, (k0) null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, IconComponent.IconBackground value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        IconComponent.IconBackground.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
