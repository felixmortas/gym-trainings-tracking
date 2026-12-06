package com.revenuecat.purchases.paywalls.components;

import com.revenuecat.purchases.paywalls.components.properties.ColorScheme;
import com.revenuecat.purchases.paywalls.components.properties.ColorScheme$$serializer;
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
public final class TabControlToggleComponent$$serializer implements C {
    public static final TabControlToggleComponent$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        TabControlToggleComponent$$serializer tabControlToggleComponent$$serializer = new TabControlToggleComponent$$serializer();
        INSTANCE = tabControlToggleComponent$$serializer;
        C2038b0 c2038b0 = new C2038b0("tab_control_toggle", tabControlToggleComponent$$serializer, 5);
        c2038b0.l("default_value", false);
        c2038b0.l("thumb_color_on", false);
        c2038b0.l("thumb_color_off", false);
        c2038b0.l("track_color_on", false);
        c2038b0.l("track_color_off", false);
        descriptor = c2038b0;
    }

    private TabControlToggleComponent$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        ColorScheme$$serializer colorScheme$$serializer = ColorScheme$$serializer.INSTANCE;
        return new b[]{C2046h.f29720a, colorScheme$$serializer, colorScheme$$serializer, colorScheme$$serializer, colorScheme$$serializer};
    }

    @Override // p069ec.a
    public TabControlToggleComponent deserialize(e decoder) {
        boolean zI;
        int i10;
        ColorScheme colorScheme;
        ColorScheme colorScheme2;
        ColorScheme colorScheme3;
        ColorScheme colorScheme4;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        if (cVarB.o()) {
            zI = cVarB.i(descriptor2, 0);
            ColorScheme$$serializer colorScheme$$serializer = ColorScheme$$serializer.INSTANCE;
            ColorScheme colorScheme5 = (ColorScheme) cVarB.C(descriptor2, 1, colorScheme$$serializer, null);
            ColorScheme colorScheme6 = (ColorScheme) cVarB.C(descriptor2, 2, colorScheme$$serializer, null);
            colorScheme3 = (ColorScheme) cVarB.C(descriptor2, 3, colorScheme$$serializer, null);
            colorScheme4 = (ColorScheme) cVarB.C(descriptor2, 4, colorScheme$$serializer, null);
            colorScheme2 = colorScheme6;
            colorScheme = colorScheme5;
            i10 = 31;
        } else {
            boolean z10 = true;
            zI = false;
            ColorScheme colorScheme7 = null;
            ColorScheme colorScheme8 = null;
            ColorScheme colorScheme9 = null;
            ColorScheme colorScheme10 = null;
            int i11 = 0;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else if (iQ == 0) {
                    zI = cVarB.i(descriptor2, 0);
                    i11 |= 1;
                } else if (iQ == 1) {
                    colorScheme7 = (ColorScheme) cVarB.C(descriptor2, 1, ColorScheme$$serializer.INSTANCE, colorScheme7);
                    i11 |= 2;
                } else if (iQ == 2) {
                    colorScheme8 = (ColorScheme) cVarB.C(descriptor2, 2, ColorScheme$$serializer.INSTANCE, colorScheme8);
                    i11 |= 4;
                } else if (iQ == 3) {
                    colorScheme9 = (ColorScheme) cVarB.C(descriptor2, 3, ColorScheme$$serializer.INSTANCE, colorScheme9);
                    i11 |= 8;
                } else {
                    if (iQ != 4) {
                        throw new j(iQ);
                    }
                    colorScheme10 = (ColorScheme) cVarB.C(descriptor2, 4, ColorScheme$$serializer.INSTANCE, colorScheme10);
                    i11 |= 16;
                }
            }
            i10 = i11;
            colorScheme = colorScheme7;
            colorScheme2 = colorScheme8;
            colorScheme3 = colorScheme9;
            colorScheme4 = colorScheme10;
        }
        boolean z11 = zI;
        cVarB.c(descriptor2);
        return new TabControlToggleComponent(i10, z11, colorScheme, colorScheme2, colorScheme3, colorScheme4, null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, TabControlToggleComponent value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        TabControlToggleComponent.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
