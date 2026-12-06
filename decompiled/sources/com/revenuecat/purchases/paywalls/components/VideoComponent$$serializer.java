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
import java.util.List;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.j;
import p083fc.a;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class VideoComponent$$serializer implements C {
    public static final VideoComponent$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        VideoComponent$$serializer videoComponent$$serializer = new VideoComponent$$serializer();
        INSTANCE = videoComponent$$serializer;
        C2038b0 c2038b0 = new C2038b0(RRWebVideoEvent.EVENT_TAG, videoComponent$$serializer, 17);
        c2038b0.l("source", false);
        c2038b0.l("fallback_source", false);
        c2038b0.l(ViewProps.VISIBLE, false);
        c2038b0.l("show_controls", false);
        c2038b0.l("auto_play", false);
        c2038b0.l("loop", false);
        c2038b0.l("mute_audio", false);
        c2038b0.l(RRWebVideoEvent.JsonKeys.SIZE, false);
        c2038b0.l("fit_mode", false);
        c2038b0.l("mask_shape", false);
        c2038b0.l("color_overlay", false);
        c2038b0.l(ViewProps.PADDING, false);
        c2038b0.l(ViewProps.MARGIN, false);
        c2038b0.l("border", false);
        c2038b0.l("shadow", false);
        c2038b0.l("overrides", false);
        c2038b0.l("override_source_lid", true);
        descriptor = c2038b0;
    }

    private VideoComponent$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        b[] bVarArr = VideoComponent.$childSerializers;
        b bVarP = a.p(ThemeImageUrls$$serializer.INSTANCE);
        C2046h c2046h = C2046h.f29720a;
        b bVarP2 = a.p(c2046h);
        b bVarP3 = a.p(MaskShapeDeserializer.INSTANCE);
        b bVarP4 = a.p(ColorScheme$$serializer.INSTANCE);
        Padding$$serializer padding$$serializer = Padding$$serializer.INSTANCE;
        return new b[]{ThemeVideoUrls$$serializer.INSTANCE, bVarP, bVarP2, c2046h, c2046h, c2046h, c2046h, Size$$serializer.INSTANCE, FitModeDeserializer.INSTANCE, bVarP3, bVarP4, a.p(padding$$serializer), a.p(padding$$serializer), a.p(Border$$serializer.INSTANCE), a.p(Shadow$$serializer.INSTANCE), a.p(bVarArr[15]), a.p(LocalizationKey$$serializer.INSTANCE)};
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p069ec.a
    public VideoComponent deserialize(e decoder) {
        Padding padding;
        List list;
        Shadow shadow;
        Border border;
        Padding padding2;
        Boolean bool;
        ThemeImageUrls themeImageUrls;
        FitMode fitMode;
        Size size;
        ColorScheme colorScheme;
        MaskShape maskShape;
        ThemeVideoUrls themeVideoUrls;
        int i10;
        boolean z10;
        String strM285unboximpl;
        boolean z11;
        boolean z12;
        boolean z13;
        char c10;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        b[] bVarArr = VideoComponent.$childSerializers;
        int i11 = 10;
        char c11 = '\t';
        char c12 = '\b';
        Object obj = null;
        if (cVarB.o()) {
            ThemeVideoUrls themeVideoUrls2 = (ThemeVideoUrls) cVarB.C(descriptor2, 0, ThemeVideoUrls$$serializer.INSTANCE, null);
            ThemeImageUrls themeImageUrls2 = (ThemeImageUrls) cVarB.j(descriptor2, 1, ThemeImageUrls$$serializer.INSTANCE, null);
            Boolean bool2 = (Boolean) cVarB.j(descriptor2, 2, C2046h.f29720a, null);
            boolean zI = cVarB.i(descriptor2, 3);
            boolean zI2 = cVarB.i(descriptor2, 4);
            boolean zI3 = cVarB.i(descriptor2, 5);
            boolean zI4 = cVarB.i(descriptor2, 6);
            Size size2 = (Size) cVarB.C(descriptor2, 7, Size$$serializer.INSTANCE, null);
            FitMode fitMode2 = (FitMode) cVarB.C(descriptor2, 8, FitModeDeserializer.INSTANCE, null);
            MaskShape maskShape2 = (MaskShape) cVarB.j(descriptor2, 9, MaskShapeDeserializer.INSTANCE, null);
            ColorScheme colorScheme2 = (ColorScheme) cVarB.j(descriptor2, 10, ColorScheme$$serializer.INSTANCE, null);
            Padding$$serializer padding$$serializer = Padding$$serializer.INSTANCE;
            Padding padding3 = (Padding) cVarB.j(descriptor2, 11, padding$$serializer, null);
            Padding padding4 = (Padding) cVarB.j(descriptor2, 12, padding$$serializer, null);
            Border border2 = (Border) cVarB.j(descriptor2, 13, Border$$serializer.INSTANCE, null);
            Shadow shadow2 = (Shadow) cVarB.j(descriptor2, 14, Shadow$$serializer.INSTANCE, null);
            List list2 = (List) cVarB.j(descriptor2, 15, bVarArr[15], null);
            LocalizationKey localizationKey = (LocalizationKey) cVarB.j(descriptor2, 16, LocalizationKey$$serializer.INSTANCE, null);
            i10 = 131071;
            themeVideoUrls = themeVideoUrls2;
            bool = bool2;
            themeImageUrls = themeImageUrls2;
            z10 = zI;
            strM285unboximpl = localizationKey != null ? localizationKey.m285unboximpl() : null;
            colorScheme = colorScheme2;
            maskShape = maskShape2;
            size = size2;
            z11 = zI4;
            z12 = zI3;
            z13 = zI2;
            fitMode = fitMode2;
            shadow = shadow2;
            border = border2;
            list = list2;
            padding2 = padding4;
            padding = padding3;
        } else {
            boolean z14 = true;
            int i12 = 0;
            boolean zI5 = false;
            boolean zI6 = false;
            boolean zI7 = false;
            boolean zI8 = false;
            Padding padding5 = null;
            List list3 = null;
            Shadow shadow3 = null;
            Border border3 = null;
            FitMode fitMode3 = null;
            Size size3 = null;
            ColorScheme colorScheme3 = null;
            MaskShape maskShape3 = null;
            ThemeVideoUrls themeVideoUrls3 = null;
            Boolean bool3 = null;
            ThemeImageUrls themeImageUrls3 = null;
            String strM285unboximpl2 = null;
            while (z14) {
                int iQ = cVarB.q(descriptor2);
                switch (iQ) {
                    case -1:
                        z14 = false;
                        i12 = i12;
                        c11 = '\t';
                        c12 = '\b';
                        break;
                    case 0:
                        themeVideoUrls3 = (ThemeVideoUrls) cVarB.C(descriptor2, 0, ThemeVideoUrls$$serializer.INSTANCE, themeVideoUrls3);
                        i12 |= 1;
                        i11 = 10;
                        c11 = '\t';
                        c12 = '\b';
                        break;
                    case 1:
                        themeImageUrls3 = (ThemeImageUrls) cVarB.j(descriptor2, 1, ThemeImageUrls$$serializer.INSTANCE, themeImageUrls3);
                        i12 |= 2;
                        i11 = 10;
                        c11 = '\t';
                        c12 = '\b';
                        break;
                    case 2:
                        bool3 = (Boolean) cVarB.j(descriptor2, 2, C2046h.f29720a, bool3);
                        i12 |= 4;
                        i11 = 10;
                        c11 = '\t';
                        c12 = '\b';
                        break;
                    case 3:
                        zI5 = cVarB.i(descriptor2, 3);
                        i12 |= 8;
                        i11 = 10;
                        c11 = '\t';
                        c12 = '\b';
                        break;
                    case 4:
                        zI8 = cVarB.i(descriptor2, 4);
                        i12 |= 16;
                        i11 = 10;
                        c11 = '\t';
                        c12 = '\b';
                        break;
                    case 5:
                        zI7 = cVarB.i(descriptor2, 5);
                        i12 |= 32;
                        i11 = 10;
                        c11 = '\t';
                        c12 = '\b';
                        break;
                    case 6:
                        c10 = 7;
                        zI6 = cVarB.i(descriptor2, 6);
                        i12 |= 64;
                        i11 = 10;
                        c11 = '\t';
                        c12 = '\b';
                        break;
                    case 7:
                        c10 = 7;
                        size3 = (Size) cVarB.C(descriptor2, 7, Size$$serializer.INSTANCE, size3);
                        i12 |= CipherStorageKeystoreAesGcm.IV.TAG_LENGTH;
                        i11 = 10;
                        c11 = '\t';
                        c12 = '\b';
                        break;
                    case 8:
                        fitMode3 = (FitMode) cVarB.C(descriptor2, 8, FitModeDeserializer.INSTANCE, fitMode3);
                        i12 |= 256;
                        c12 = '\b';
                        i11 = 10;
                        c11 = '\t';
                        break;
                    case Spacing.BLOCK /* 9 */:
                        maskShape3 = (MaskShape) cVarB.j(descriptor2, 9, MaskShapeDeserializer.INSTANCE, maskShape3);
                        i12 |= 512;
                        c11 = '\t';
                        i11 = 10;
                        c12 = '\b';
                        break;
                    case Spacing.BLOCK_END /* 10 */:
                        colorScheme3 = (ColorScheme) cVarB.j(descriptor2, i11, ColorScheme$$serializer.INSTANCE, colorScheme3);
                        i12 |= 1024;
                        c11 = '\t';
                        c12 = '\b';
                        break;
                    case Spacing.BLOCK_START /* 11 */:
                        padding5 = (Padding) cVarB.j(descriptor2, 11, Padding$$serializer.INSTANCE, padding5);
                        i12 |= CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE;
                        c11 = '\t';
                        c12 = '\b';
                        break;
                    case 12:
                        obj = (Padding) cVarB.j(descriptor2, 12, Padding$$serializer.INSTANCE, obj);
                        i12 |= 4096;
                        c11 = '\t';
                        c12 = '\b';
                        break;
                    case 13:
                        border3 = (Border) cVarB.j(descriptor2, 13, Border$$serializer.INSTANCE, border3);
                        i12 |= 8192;
                        c11 = '\t';
                        c12 = '\b';
                        break;
                    case 14:
                        shadow3 = (Shadow) cVarB.j(descriptor2, 14, Shadow$$serializer.INSTANCE, shadow3);
                        i12 |= 16384;
                        c11 = '\t';
                        c12 = '\b';
                        break;
                    case SentryLockReason.ANY /* 15 */:
                        list3 = (List) cVarB.j(descriptor2, 15, bVarArr[15], list3);
                        i12 |= 32768;
                        c11 = '\t';
                        c12 = '\b';
                        break;
                    case 16:
                        LocalizationKey localizationKey2 = (LocalizationKey) cVarB.j(descriptor2, 16, LocalizationKey$$serializer.INSTANCE, strM285unboximpl2 != null ? LocalizationKey.m279boximpl(strM285unboximpl2) : null);
                        strM285unboximpl2 = localizationKey2 != null ? localizationKey2.m285unboximpl() : null;
                        i12 |= 65536;
                        c11 = '\t';
                        c12 = '\b';
                        break;
                    default:
                        throw new j(iQ);
                }
            }
            padding = padding5;
            list = list3;
            shadow = shadow3;
            border = border3;
            padding2 = obj;
            bool = bool3;
            themeImageUrls = themeImageUrls3;
            fitMode = fitMode3;
            size = size3;
            colorScheme = colorScheme3;
            maskShape = maskShape3;
            themeVideoUrls = themeVideoUrls3;
            i10 = i12;
            z10 = zI5;
            strM285unboximpl = strM285unboximpl2;
            z11 = zI6;
            z12 = zI7;
            z13 = zI8;
        }
        cVarB.c(descriptor2);
        return new VideoComponent(i10, themeVideoUrls, themeImageUrls, bool, z10, z13, z12, z11, size, fitMode, maskShape, colorScheme, padding, padding2, border, shadow, list, strM285unboximpl, null, null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, VideoComponent value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        VideoComponent.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
