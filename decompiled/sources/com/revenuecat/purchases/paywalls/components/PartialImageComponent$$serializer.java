package com.revenuecat.purchases.paywalls.components;

import com.facebook.react.uimanager.Spacing;
import com.facebook.react.uimanager.ViewProps;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.revenuecat.purchases.paywalls.components.common.LocalizationKey;
import com.revenuecat.purchases.paywalls.components.common.LocalizationKey$$serializer;
import com.revenuecat.purchases.paywalls.components.properties.Border;
import com.revenuecat.purchases.paywalls.components.properties.Border$$serializer;
import com.revenuecat.purchases.paywalls.components.properties.ColorScheme;
import com.revenuecat.purchases.paywalls.components.properties.ColorScheme$$serializer;
import com.revenuecat.purchases.paywalls.components.properties.FitMode;
import com.revenuecat.purchases.paywalls.components.properties.FitModeDeserializer;
import com.revenuecat.purchases.paywalls.components.properties.MaskShape;
import com.revenuecat.purchases.paywalls.components.properties.MaskShapeDeserializer;
import com.revenuecat.purchases.paywalls.components.properties.Padding;
import com.revenuecat.purchases.paywalls.components.properties.Padding$$serializer;
import com.revenuecat.purchases.paywalls.components.properties.Shadow;
import com.revenuecat.purchases.paywalls.components.properties.Shadow$$serializer;
import com.revenuecat.purchases.paywalls.components.properties.Size;
import com.revenuecat.purchases.paywalls.components.properties.Size$$serializer;
import com.revenuecat.purchases.paywalls.components.properties.ThemeImageUrls;
import com.revenuecat.purchases.paywalls.components.properties.ThemeImageUrls$$serializer;
import ic.C;
import ic.C2038b0;
import ic.C2046h;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.j;
import p083fc.a;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class PartialImageComponent$$serializer implements C {
    public static final PartialImageComponent$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        PartialImageComponent$$serializer partialImageComponent$$serializer = new PartialImageComponent$$serializer();
        INSTANCE = partialImageComponent$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.components.PartialImageComponent", partialImageComponent$$serializer, 11);
        c2038b0.l(ViewProps.VISIBLE, true);
        c2038b0.l("source", true);
        c2038b0.l(RRWebVideoEvent.JsonKeys.SIZE, true);
        c2038b0.l("override_source_lid", true);
        c2038b0.l("fit_mode", true);
        c2038b0.l("mask_shape", true);
        c2038b0.l("color_overlay", true);
        c2038b0.l(ViewProps.PADDING, true);
        c2038b0.l(ViewProps.MARGIN, true);
        c2038b0.l("border", true);
        c2038b0.l("shadow", true);
        descriptor = c2038b0;
    }

    private PartialImageComponent$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        b bVarP = a.p(C2046h.f29720a);
        b bVarP2 = a.p(ThemeImageUrls$$serializer.INSTANCE);
        b bVarP3 = a.p(Size$$serializer.INSTANCE);
        b bVarP4 = a.p(LocalizationKey$$serializer.INSTANCE);
        b bVarP5 = a.p(FitModeDeserializer.INSTANCE);
        b bVarP6 = a.p(MaskShapeDeserializer.INSTANCE);
        b bVarP7 = a.p(ColorScheme$$serializer.INSTANCE);
        Padding$$serializer padding$$serializer = Padding$$serializer.INSTANCE;
        return new b[]{bVarP, bVarP2, bVarP3, bVarP4, bVarP5, bVarP6, bVarP7, a.p(padding$$serializer), a.p(padding$$serializer), a.p(Border$$serializer.INSTANCE), a.p(Shadow$$serializer.INSTANCE)};
    }

    @Override // p069ec.a
    public PartialImageComponent deserialize(e decoder) {
        Boolean bool;
        FitMode fitMode;
        ThemeImageUrls themeImageUrls;
        Size size;
        Padding padding;
        int i10;
        MaskShape maskShape;
        ColorScheme colorScheme;
        Padding padding2;
        Border border;
        Shadow shadow;
        String str;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        int i11 = 10;
        int i12 = 9;
        int i13 = 7;
        int i14 = 6;
        Border border2 = null;
        if (cVarB.o()) {
            bool = (Boolean) cVarB.j(descriptor2, 0, C2046h.f29720a, null);
            ThemeImageUrls themeImageUrls2 = (ThemeImageUrls) cVarB.j(descriptor2, 1, ThemeImageUrls$$serializer.INSTANCE, null);
            Size size2 = (Size) cVarB.j(descriptor2, 2, Size$$serializer.INSTANCE, null);
            LocalizationKey localizationKey = (LocalizationKey) cVarB.j(descriptor2, 3, LocalizationKey$$serializer.INSTANCE, null);
            String strM285unboximpl = localizationKey != null ? localizationKey.m285unboximpl() : null;
            FitMode fitMode2 = (FitMode) cVarB.j(descriptor2, 4, FitModeDeserializer.INSTANCE, null);
            MaskShape maskShape2 = (MaskShape) cVarB.j(descriptor2, 5, MaskShapeDeserializer.INSTANCE, null);
            ColorScheme colorScheme2 = (ColorScheme) cVarB.j(descriptor2, 6, ColorScheme$$serializer.INSTANCE, null);
            Padding$$serializer padding$$serializer = Padding$$serializer.INSTANCE;
            Padding padding3 = (Padding) cVarB.j(descriptor2, 7, padding$$serializer, null);
            Padding padding4 = (Padding) cVarB.j(descriptor2, 8, padding$$serializer, null);
            Border border3 = (Border) cVarB.j(descriptor2, 9, Border$$serializer.INSTANCE, null);
            shadow = (Shadow) cVarB.j(descriptor2, 10, Shadow$$serializer.INSTANCE, null);
            border = border3;
            padding2 = padding3;
            colorScheme = colorScheme2;
            maskShape = maskShape2;
            str = strM285unboximpl;
            padding = padding4;
            fitMode = fitMode2;
            size = size2;
            themeImageUrls = themeImageUrls2;
            i10 = 2047;
        } else {
            boolean z10 = true;
            int i15 = 0;
            bool = null;
            Padding padding5 = null;
            MaskShape maskShape3 = null;
            ColorScheme colorScheme3 = null;
            Padding padding6 = null;
            Shadow shadow2 = null;
            String strM285unboximpl2 = null;
            FitMode fitMode3 = null;
            Size size3 = null;
            ThemeImageUrls themeImageUrls3 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                switch (iQ) {
                    case -1:
                        z10 = false;
                        i11 = 10;
                        i13 = 7;
                        i14 = 6;
                        break;
                    case 0:
                        bool = (Boolean) cVarB.j(descriptor2, 0, C2046h.f29720a, bool);
                        i15 |= 1;
                        i11 = 10;
                        i12 = 9;
                        i13 = 7;
                        i14 = 6;
                        break;
                    case 1:
                        themeImageUrls3 = (ThemeImageUrls) cVarB.j(descriptor2, 1, ThemeImageUrls$$serializer.INSTANCE, themeImageUrls3);
                        i15 |= 2;
                        i11 = 10;
                        i12 = 9;
                        i13 = 7;
                        i14 = 6;
                        break;
                    case 2:
                        size3 = (Size) cVarB.j(descriptor2, 2, Size$$serializer.INSTANCE, size3);
                        i15 |= 4;
                        i11 = 10;
                        i12 = 9;
                        i13 = 7;
                        break;
                    case 3:
                        FitMode fitMode4 = fitMode3;
                        LocalizationKey localizationKey2 = (LocalizationKey) cVarB.j(descriptor2, 3, LocalizationKey$$serializer.INSTANCE, strM285unboximpl2 != null ? LocalizationKey.m279boximpl(strM285unboximpl2) : null);
                        strM285unboximpl2 = localizationKey2 != null ? localizationKey2.m285unboximpl() : null;
                        i15 |= 8;
                        fitMode3 = fitMode4;
                        i11 = 10;
                        i12 = 9;
                        i13 = 7;
                        break;
                    case 4:
                        i15 |= 16;
                        fitMode3 = (FitMode) cVarB.j(descriptor2, 4, FitModeDeserializer.INSTANCE, fitMode3);
                        i11 = 10;
                        i12 = 9;
                        break;
                    case 5:
                        maskShape3 = (MaskShape) cVarB.j(descriptor2, 5, MaskShapeDeserializer.INSTANCE, maskShape3);
                        i15 |= 32;
                        i11 = 10;
                        break;
                    case 6:
                        colorScheme3 = (ColorScheme) cVarB.j(descriptor2, i14, ColorScheme$$serializer.INSTANCE, colorScheme3);
                        i15 |= 64;
                        break;
                    case 7:
                        padding6 = (Padding) cVarB.j(descriptor2, i13, Padding$$serializer.INSTANCE, padding6);
                        i15 |= CipherStorageKeystoreAesGcm.IV.TAG_LENGTH;
                        break;
                    case 8:
                        padding5 = (Padding) cVarB.j(descriptor2, 8, Padding$$serializer.INSTANCE, padding5);
                        i15 |= 256;
                        break;
                    case Spacing.BLOCK /* 9 */:
                        border2 = (Border) cVarB.j(descriptor2, i12, Border$$serializer.INSTANCE, border2);
                        i15 |= 512;
                        break;
                    case Spacing.BLOCK_END /* 10 */:
                        shadow2 = (Shadow) cVarB.j(descriptor2, i11, Shadow$$serializer.INSTANCE, shadow2);
                        i15 |= 1024;
                        break;
                    default:
                        throw new j(iQ);
                }
            }
            fitMode = fitMode3;
            themeImageUrls = themeImageUrls3;
            size = size3;
            padding = padding5;
            i10 = i15;
            maskShape = maskShape3;
            colorScheme = colorScheme3;
            padding2 = padding6;
            border = border2;
            shadow = shadow2;
            str = strM285unboximpl2;
        }
        Boolean bool2 = bool;
        cVarB.c(descriptor2);
        return new PartialImageComponent(i10, bool2, themeImageUrls, size, str, fitMode, maskShape, colorScheme, padding2, padding, border, shadow, null, null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, PartialImageComponent value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        PartialImageComponent.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
