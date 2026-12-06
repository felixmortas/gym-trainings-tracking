package com.revenuecat.purchases.paywalls.components.common;

import com.revenuecat.purchases.paywalls.components.properties.ColorScheme;
import com.revenuecat.purchases.paywalls.components.properties.ColorScheme$$serializer;
import com.revenuecat.purchases.paywalls.components.properties.FitMode;
import com.revenuecat.purchases.paywalls.components.properties.FitModeDeserializer;
import com.revenuecat.purchases.paywalls.components.properties.ThemeImageUrls;
import com.revenuecat.purchases.paywalls.components.properties.ThemeImageUrls$$serializer;
import com.revenuecat.purchases.paywalls.components.properties.ThemeVideoUrls;
import com.revenuecat.purchases.paywalls.components.properties.ThemeVideoUrls$$serializer;
import ic.C;
import ic.C2038b0;
import ic.C2046h;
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
public final class Background$Video$$serializer implements C {
    public static final Background$Video$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        Background$Video$$serializer background$Video$$serializer = new Background$Video$$serializer();
        INSTANCE = background$Video$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.components.common.Background.Video", background$Video$$serializer, 6);
        c2038b0.l("value", false);
        c2038b0.l("fallback_image", false);
        c2038b0.l("loop", false);
        c2038b0.l("mute_audio", false);
        c2038b0.l("fit_mode", true);
        c2038b0.l("color_overlay", true);
        descriptor = c2038b0;
    }

    private Background$Video$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        b bVarP = a.p(ColorScheme$$serializer.INSTANCE);
        C2046h c2046h = C2046h.f29720a;
        return new b[]{ThemeVideoUrls$$serializer.INSTANCE, ThemeImageUrls$$serializer.INSTANCE, c2046h, c2046h, FitModeDeserializer.INSTANCE, bVarP};
    }

    @Override // p069ec.a
    public Background.Video deserialize(e decoder) {
        boolean z10;
        boolean z11;
        int i10;
        ThemeVideoUrls themeVideoUrls;
        ThemeImageUrls themeImageUrls;
        FitMode fitMode;
        ColorScheme colorScheme;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        int i11 = 5;
        if (cVarB.o()) {
            ThemeVideoUrls themeVideoUrls2 = (ThemeVideoUrls) cVarB.C(descriptor2, 0, ThemeVideoUrls$$serializer.INSTANCE, null);
            ThemeImageUrls themeImageUrls2 = (ThemeImageUrls) cVarB.C(descriptor2, 1, ThemeImageUrls$$serializer.INSTANCE, null);
            boolean zI = cVarB.i(descriptor2, 2);
            boolean zI2 = cVarB.i(descriptor2, 3);
            FitMode fitMode2 = (FitMode) cVarB.C(descriptor2, 4, FitModeDeserializer.INSTANCE, null);
            themeVideoUrls = themeVideoUrls2;
            colorScheme = (ColorScheme) cVarB.j(descriptor2, 5, ColorScheme$$serializer.INSTANCE, null);
            z10 = zI2;
            fitMode = fitMode2;
            z11 = zI;
            themeImageUrls = themeImageUrls2;
            i10 = 63;
        } else {
            boolean z12 = true;
            boolean zI3 = false;
            int i12 = 0;
            ThemeVideoUrls themeVideoUrls3 = null;
            ThemeImageUrls themeImageUrls3 = null;
            FitMode fitMode3 = null;
            ColorScheme colorScheme2 = null;
            boolean zI4 = false;
            while (z12) {
                int iQ = cVarB.q(descriptor2);
                switch (iQ) {
                    case -1:
                        z12 = false;
                        i11 = 5;
                        break;
                    case 0:
                        themeVideoUrls3 = (ThemeVideoUrls) cVarB.C(descriptor2, 0, ThemeVideoUrls$$serializer.INSTANCE, themeVideoUrls3);
                        i12 |= 1;
                        i11 = 5;
                        break;
                    case 1:
                        themeImageUrls3 = (ThemeImageUrls) cVarB.C(descriptor2, 1, ThemeImageUrls$$serializer.INSTANCE, themeImageUrls3);
                        i12 |= 2;
                        break;
                    case 2:
                        zI4 = cVarB.i(descriptor2, 2);
                        i12 |= 4;
                        break;
                    case 3:
                        zI3 = cVarB.i(descriptor2, 3);
                        i12 |= 8;
                        break;
                    case 4:
                        fitMode3 = (FitMode) cVarB.C(descriptor2, 4, FitModeDeserializer.INSTANCE, fitMode3);
                        i12 |= 16;
                        break;
                    case 5:
                        colorScheme2 = (ColorScheme) cVarB.j(descriptor2, i11, ColorScheme$$serializer.INSTANCE, colorScheme2);
                        i12 |= 32;
                        break;
                    default:
                        throw new j(iQ);
                }
            }
            z10 = zI3;
            z11 = zI4;
            i10 = i12;
            themeVideoUrls = themeVideoUrls3;
            themeImageUrls = themeImageUrls3;
            fitMode = fitMode3;
            colorScheme = colorScheme2;
        }
        cVarB.c(descriptor2);
        return new Background.Video(i10, themeVideoUrls, themeImageUrls, z11, z10, fitMode, colorScheme, (k0) null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, Background.Video value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        Background.Video.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
