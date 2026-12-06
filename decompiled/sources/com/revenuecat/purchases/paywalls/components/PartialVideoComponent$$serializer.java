package com.revenuecat.purchases.paywalls.components;

import com.facebook.react.uimanager.Spacing;
import com.facebook.react.uimanager.ViewProps;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;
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
import com.revenuecat.purchases.paywalls.components.properties.ThemeVideoUrls;
import com.revenuecat.purchases.paywalls.components.properties.ThemeVideoUrls$$serializer;
import ic.C;
import ic.C2038b0;
import ic.C2046h;
import io.sentry.SentryLockReason;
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
public final class PartialVideoComponent$$serializer implements C {
    public static final PartialVideoComponent$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        PartialVideoComponent$$serializer partialVideoComponent$$serializer = new PartialVideoComponent$$serializer();
        INSTANCE = partialVideoComponent$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.components.PartialVideoComponent", partialVideoComponent$$serializer, 16);
        c2038b0.l("source", true);
        c2038b0.l("fallback_source", true);
        c2038b0.l(ViewProps.VISIBLE, true);
        c2038b0.l("show_controls", true);
        c2038b0.l("auto_play", true);
        c2038b0.l("loop", true);
        c2038b0.l("mute_audio", true);
        c2038b0.l(RRWebVideoEvent.JsonKeys.SIZE, true);
        c2038b0.l("fit_mode", true);
        c2038b0.l("mask_shape", true);
        c2038b0.l("color_overlay", true);
        c2038b0.l(ViewProps.PADDING, true);
        c2038b0.l(ViewProps.MARGIN, true);
        c2038b0.l("border", true);
        c2038b0.l("shadow", true);
        c2038b0.l("override_source_lid", true);
        descriptor = c2038b0;
    }

    private PartialVideoComponent$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        b bVarP = a.p(ThemeVideoUrls$$serializer.INSTANCE);
        b bVarP2 = a.p(ThemeImageUrls$$serializer.INSTANCE);
        C2046h c2046h = C2046h.f29720a;
        b bVarP3 = a.p(c2046h);
        b bVarP4 = a.p(c2046h);
        b bVarP5 = a.p(c2046h);
        b bVarP6 = a.p(c2046h);
        b bVarP7 = a.p(c2046h);
        b bVarP8 = a.p(Size$$serializer.INSTANCE);
        b bVarP9 = a.p(FitModeDeserializer.INSTANCE);
        b bVarP10 = a.p(MaskShapeDeserializer.INSTANCE);
        b bVarP11 = a.p(ColorScheme$$serializer.INSTANCE);
        Padding$$serializer padding$$serializer = Padding$$serializer.INSTANCE;
        return new b[]{bVarP, bVarP2, bVarP3, bVarP4, bVarP5, bVarP6, bVarP7, bVarP8, bVarP9, bVarP10, bVarP11, a.p(padding$$serializer), a.p(padding$$serializer), a.p(Border$$serializer.INSTANCE), a.p(Shadow$$serializer.INSTANCE), a.p(LocalizationKey$$serializer.INSTANCE)};
    }

    @Override // p069ec.a
    public PartialVideoComponent deserialize(e decoder) {
        ThemeVideoUrls themeVideoUrls;
        ThemeImageUrls themeImageUrls;
        Padding padding;
        int i10;
        Size size;
        Boolean bool;
        FitMode fitMode;
        MaskShape maskShape;
        ColorScheme colorScheme;
        Boolean bool2;
        Boolean bool3;
        Padding padding2;
        Boolean bool4;
        Boolean bool5;
        Border border;
        String strM285unboximpl;
        Shadow shadow;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        int i11 = 11;
        char c10 = '\n';
        char c11 = '\t';
        if (cVarB.o()) {
            ThemeVideoUrls themeVideoUrls2 = (ThemeVideoUrls) cVarB.j(descriptor2, 0, ThemeVideoUrls$$serializer.INSTANCE, null);
            ThemeImageUrls themeImageUrls2 = (ThemeImageUrls) cVarB.j(descriptor2, 1, ThemeImageUrls$$serializer.INSTANCE, null);
            C2046h c2046h = C2046h.f29720a;
            Boolean bool6 = (Boolean) cVarB.j(descriptor2, 2, c2046h, null);
            Boolean bool7 = (Boolean) cVarB.j(descriptor2, 3, c2046h, null);
            Boolean bool8 = (Boolean) cVarB.j(descriptor2, 4, c2046h, null);
            Boolean bool9 = (Boolean) cVarB.j(descriptor2, 5, c2046h, null);
            Boolean bool10 = (Boolean) cVarB.j(descriptor2, 6, c2046h, null);
            Size size2 = (Size) cVarB.j(descriptor2, 7, Size$$serializer.INSTANCE, null);
            FitMode fitMode2 = (FitMode) cVarB.j(descriptor2, 8, FitModeDeserializer.INSTANCE, null);
            MaskShape maskShape2 = (MaskShape) cVarB.j(descriptor2, 9, MaskShapeDeserializer.INSTANCE, null);
            ColorScheme colorScheme2 = (ColorScheme) cVarB.j(descriptor2, 10, ColorScheme$$serializer.INSTANCE, null);
            Padding$$serializer padding$$serializer = Padding$$serializer.INSTANCE;
            Padding padding3 = (Padding) cVarB.j(descriptor2, 11, padding$$serializer, null);
            Padding padding4 = (Padding) cVarB.j(descriptor2, 12, padding$$serializer, null);
            Border border2 = (Border) cVarB.j(descriptor2, 13, Border$$serializer.INSTANCE, null);
            Shadow shadow2 = (Shadow) cVarB.j(descriptor2, 14, Shadow$$serializer.INSTANCE, null);
            LocalizationKey localizationKey = (LocalizationKey) cVarB.j(descriptor2, 15, LocalizationKey$$serializer.INSTANCE, null);
            i10 = 65535;
            bool4 = bool6;
            themeImageUrls = themeImageUrls2;
            bool2 = bool10;
            strM285unboximpl = localizationKey != null ? localizationKey.m285unboximpl() : null;
            padding2 = padding3;
            colorScheme = colorScheme2;
            maskShape = maskShape2;
            size = size2;
            fitMode = fitMode2;
            bool = bool9;
            bool5 = bool7;
            bool3 = bool8;
            shadow = shadow2;
            border = border2;
            padding = padding4;
            themeVideoUrls = themeVideoUrls2;
        } else {
            boolean z10 = true;
            ThemeVideoUrls themeVideoUrls3 = null;
            Shadow shadow3 = null;
            Border border3 = null;
            FitMode fitMode3 = null;
            MaskShape maskShape3 = null;
            ColorScheme colorScheme3 = null;
            Boolean bool11 = null;
            Padding padding5 = null;
            Boolean bool12 = null;
            ThemeImageUrls themeImageUrls3 = null;
            String strM285unboximpl2 = null;
            Size size3 = null;
            Boolean bool13 = null;
            Boolean bool14 = null;
            Boolean bool15 = null;
            int i12 = 0;
            Padding padding6 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                switch (iQ) {
                    case -1:
                        z10 = false;
                        border3 = border3;
                        shadow3 = shadow3;
                        i11 = 11;
                        c10 = '\n';
                        break;
                    case 0:
                        themeVideoUrls3 = (ThemeVideoUrls) cVarB.j(descriptor2, 0, ThemeVideoUrls$$serializer.INSTANCE, themeVideoUrls3);
                        i12 |= 1;
                        border3 = border3;
                        shadow3 = shadow3;
                        i11 = 11;
                        c10 = '\n';
                        c11 = '\t';
                        break;
                    case 1:
                        themeImageUrls3 = (ThemeImageUrls) cVarB.j(descriptor2, 1, ThemeImageUrls$$serializer.INSTANCE, themeImageUrls3);
                        i12 |= 2;
                        bool12 = bool12;
                        border3 = border3;
                        shadow3 = shadow3;
                        i11 = 11;
                        c10 = '\n';
                        c11 = '\t';
                        break;
                    case 2:
                        bool12 = (Boolean) cVarB.j(descriptor2, 2, C2046h.f29720a, bool12);
                        i12 |= 4;
                        bool14 = bool14;
                        border3 = border3;
                        shadow3 = shadow3;
                        i11 = 11;
                        c10 = '\n';
                        c11 = '\t';
                        break;
                    case 3:
                        bool14 = (Boolean) cVarB.j(descriptor2, 3, C2046h.f29720a, bool14);
                        i12 |= 8;
                        border3 = border3;
                        shadow3 = shadow3;
                        i11 = 11;
                        c10 = '\n';
                        c11 = '\t';
                        break;
                    case 4:
                        shadow3 = shadow3;
                        bool15 = (Boolean) cVarB.j(descriptor2, 4, C2046h.f29720a, bool15);
                        i12 |= 16;
                        shadow3 = shadow3;
                        i11 = 11;
                        c10 = '\n';
                        c11 = '\t';
                        break;
                    case 5:
                        bool13 = (Boolean) cVarB.j(descriptor2, 5, C2046h.f29720a, bool13);
                        i12 |= 32;
                        i11 = 11;
                        c10 = '\n';
                        c11 = '\t';
                        break;
                    case 6:
                        bool11 = (Boolean) cVarB.j(descriptor2, 6, C2046h.f29720a, bool11);
                        i12 |= 64;
                        i11 = 11;
                        c10 = '\n';
                        c11 = '\t';
                        break;
                    case 7:
                        Size size4 = (Size) cVarB.j(descriptor2, 7, Size$$serializer.INSTANCE, size3);
                        i12 |= CipherStorageKeystoreAesGcm.IV.TAG_LENGTH;
                        size3 = size4;
                        i11 = 11;
                        c10 = '\n';
                        c11 = '\t';
                        break;
                    case 8:
                        fitMode3 = (FitMode) cVarB.j(descriptor2, 8, FitModeDeserializer.INSTANCE, fitMode3);
                        i12 |= 256;
                        i11 = 11;
                        c10 = '\n';
                        c11 = '\t';
                        break;
                    case Spacing.BLOCK /* 9 */:
                        maskShape3 = (MaskShape) cVarB.j(descriptor2, 9, MaskShapeDeserializer.INSTANCE, maskShape3);
                        i12 |= 512;
                        c11 = '\t';
                        i11 = 11;
                        c10 = '\n';
                        break;
                    case Spacing.BLOCK_END /* 10 */:
                        colorScheme3 = (ColorScheme) cVarB.j(descriptor2, 10, ColorScheme$$serializer.INSTANCE, colorScheme3);
                        i12 |= 1024;
                        c10 = '\n';
                        i11 = 11;
                        c11 = '\t';
                        break;
                    case Spacing.BLOCK_START /* 11 */:
                        padding5 = (Padding) cVarB.j(descriptor2, i11, Padding$$serializer.INSTANCE, padding5);
                        i12 |= CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE;
                        c10 = '\n';
                        c11 = '\t';
                        break;
                    case 12:
                        padding6 = (Padding) cVarB.j(descriptor2, 12, Padding$$serializer.INSTANCE, padding6);
                        i12 |= 4096;
                        c10 = '\n';
                        c11 = '\t';
                        break;
                    case 13:
                        border3 = (Border) cVarB.j(descriptor2, 13, Border$$serializer.INSTANCE, border3);
                        i12 |= 8192;
                        c10 = '\n';
                        c11 = '\t';
                        break;
                    case 14:
                        shadow3 = (Shadow) cVarB.j(descriptor2, 14, Shadow$$serializer.INSTANCE, shadow3);
                        i12 |= 16384;
                        c10 = '\n';
                        c11 = '\t';
                        break;
                    case SentryLockReason.ANY /* 15 */:
                        LocalizationKey localizationKey2 = (LocalizationKey) cVarB.j(descriptor2, 15, LocalizationKey$$serializer.INSTANCE, strM285unboximpl2 != null ? LocalizationKey.m279boximpl(strM285unboximpl2) : null);
                        strM285unboximpl2 = localizationKey2 != null ? localizationKey2.m285unboximpl() : null;
                        i12 |= 32768;
                        c10 = '\n';
                        c11 = '\t';
                        break;
                    default:
                        throw new j(iQ);
                }
            }
            themeVideoUrls = themeVideoUrls3;
            themeImageUrls = themeImageUrls3;
            padding = padding6;
            i10 = i12;
            size = size3;
            bool = bool13;
            fitMode = fitMode3;
            maskShape = maskShape3;
            colorScheme = colorScheme3;
            bool2 = bool11;
            bool3 = bool15;
            padding2 = padding5;
            bool4 = bool12;
            bool5 = bool14;
            border = border3;
            strM285unboximpl = strM285unboximpl2;
            shadow = shadow3;
        }
        cVarB.c(descriptor2);
        return new PartialVideoComponent(i10, themeVideoUrls, themeImageUrls, bool4, bool5, bool3, bool, bool2, size, fitMode, maskShape, colorScheme, padding2, padding, border, shadow, strM285unboximpl, null, null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, PartialVideoComponent value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        PartialVideoComponent.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
