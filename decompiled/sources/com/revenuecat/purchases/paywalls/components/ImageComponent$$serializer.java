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
import ic.C;
import ic.C2038b0;
import ic.C2046h;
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
public final class ImageComponent$$serializer implements C {
    public static final ImageComponent$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        ImageComponent$$serializer imageComponent$$serializer = new ImageComponent$$serializer();
        INSTANCE = imageComponent$$serializer;
        C2038b0 c2038b0 = new C2038b0("image", imageComponent$$serializer, 12);
        c2038b0.l("source", false);
        c2038b0.l(ViewProps.VISIBLE, true);
        c2038b0.l(RRWebVideoEvent.JsonKeys.SIZE, true);
        c2038b0.l("override_source_lid", true);
        c2038b0.l("mask_shape", true);
        c2038b0.l("color_overlay", true);
        c2038b0.l("fit_mode", true);
        c2038b0.l(ViewProps.PADDING, true);
        c2038b0.l(ViewProps.MARGIN, true);
        c2038b0.l("border", true);
        c2038b0.l("shadow", true);
        c2038b0.l("overrides", true);
        descriptor = c2038b0;
    }

    private ImageComponent$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        b[] bVarArr = ImageComponent.$childSerializers;
        b bVarP = a.p(C2046h.f29720a);
        b bVarP2 = a.p(LocalizationKey$$serializer.INSTANCE);
        b bVarP3 = a.p(MaskShapeDeserializer.INSTANCE);
        b bVarP4 = a.p(ColorScheme$$serializer.INSTANCE);
        b bVarP5 = a.p(Border$$serializer.INSTANCE);
        b bVarP6 = a.p(Shadow$$serializer.INSTANCE);
        b bVar = bVarArr[11];
        Padding$$serializer padding$$serializer = Padding$$serializer.INSTANCE;
        return new b[]{ThemeImageUrls$$serializer.INSTANCE, bVarP, Size$$serializer.INSTANCE, bVarP2, bVarP3, bVarP4, FitModeDeserializer.INSTANCE, padding$$serializer, padding$$serializer, bVarP5, bVarP6, bVar};
    }

    @Override // p069ec.a
    public ImageComponent deserialize(e decoder) {
        MaskShape maskShape;
        Boolean bool;
        Size size;
        int i10;
        Padding padding;
        FitMode fitMode;
        ThemeImageUrls themeImageUrls;
        ColorScheme colorScheme;
        Padding padding2;
        List list;
        Border border;
        Shadow shadow;
        String str;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        b[] bVarArr = ImageComponent.$childSerializers;
        int i11 = 10;
        int i12 = 9;
        int i13 = 8;
        List list2 = null;
        if (cVarB.o()) {
            ThemeImageUrls themeImageUrls2 = (ThemeImageUrls) cVarB.C(descriptor2, 0, ThemeImageUrls$$serializer.INSTANCE, null);
            Boolean bool2 = (Boolean) cVarB.j(descriptor2, 1, C2046h.f29720a, null);
            Size size2 = (Size) cVarB.C(descriptor2, 2, Size$$serializer.INSTANCE, null);
            LocalizationKey localizationKey = (LocalizationKey) cVarB.j(descriptor2, 3, LocalizationKey$$serializer.INSTANCE, null);
            String strM285unboximpl = localizationKey != null ? localizationKey.m285unboximpl() : null;
            MaskShape maskShape2 = (MaskShape) cVarB.j(descriptor2, 4, MaskShapeDeserializer.INSTANCE, null);
            ColorScheme colorScheme2 = (ColorScheme) cVarB.j(descriptor2, 5, ColorScheme$$serializer.INSTANCE, null);
            FitMode fitMode2 = (FitMode) cVarB.C(descriptor2, 6, FitModeDeserializer.INSTANCE, null);
            Padding$$serializer padding$$serializer = Padding$$serializer.INSTANCE;
            Padding padding3 = (Padding) cVarB.C(descriptor2, 7, padding$$serializer, null);
            Padding padding4 = (Padding) cVarB.C(descriptor2, 8, padding$$serializer, null);
            Border border2 = (Border) cVarB.j(descriptor2, 9, Border$$serializer.INSTANCE, null);
            Shadow shadow2 = (Shadow) cVarB.j(descriptor2, 10, Shadow$$serializer.INSTANCE, null);
            list = (List) cVarB.C(descriptor2, 11, bVarArr[11], null);
            themeImageUrls = themeImageUrls2;
            shadow = shadow2;
            border = border2;
            padding2 = padding3;
            fitMode = fitMode2;
            colorScheme = colorScheme2;
            str = strM285unboximpl;
            padding = padding4;
            maskShape = maskShape2;
            size = size2;
            i10 = 4095;
            bool = bool2;
        } else {
            int i14 = 11;
            Padding padding5 = null;
            FitMode fitMode3 = null;
            ColorScheme colorScheme3 = null;
            Padding padding6 = null;
            ThemeImageUrls themeImageUrls3 = null;
            String strM285unboximpl2 = null;
            MaskShape maskShape3 = null;
            Size size3 = null;
            Boolean bool3 = null;
            boolean z10 = true;
            int i15 = 0;
            Border border3 = null;
            Shadow shadow3 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                switch (iQ) {
                    case -1:
                        z10 = false;
                        bVarArr = bVarArr;
                        i14 = 11;
                        i12 = 9;
                        themeImageUrls3 = themeImageUrls3;
                        i13 = 8;
                        break;
                    case 0:
                        i15 |= 1;
                        bVarArr = bVarArr;
                        i14 = 11;
                        i12 = 9;
                        i13 = 8;
                        themeImageUrls3 = (ThemeImageUrls) cVarB.C(descriptor2, 0, ThemeImageUrls$$serializer.INSTANCE, themeImageUrls3);
                        i11 = 10;
                        break;
                    case 1:
                        bool3 = (Boolean) cVarB.j(descriptor2, 1, C2046h.f29720a, bool3);
                        i15 |= 2;
                        i14 = 11;
                        i11 = 10;
                        i12 = 9;
                        i13 = 8;
                        break;
                    case 2:
                        size3 = (Size) cVarB.C(descriptor2, 2, Size$$serializer.INSTANCE, size3);
                        i15 |= 4;
                        i14 = 11;
                        i11 = 10;
                        i12 = 9;
                        break;
                    case 3:
                        MaskShape maskShape4 = maskShape3;
                        LocalizationKey localizationKey2 = (LocalizationKey) cVarB.j(descriptor2, 3, LocalizationKey$$serializer.INSTANCE, strM285unboximpl2 != null ? LocalizationKey.m279boximpl(strM285unboximpl2) : null);
                        strM285unboximpl2 = localizationKey2 != null ? localizationKey2.m285unboximpl() : null;
                        i15 |= 8;
                        maskShape3 = maskShape4;
                        i14 = 11;
                        i11 = 10;
                        i12 = 9;
                        break;
                    case 4:
                        maskShape3 = (MaskShape) cVarB.j(descriptor2, 4, MaskShapeDeserializer.INSTANCE, maskShape3);
                        i15 |= 16;
                        i14 = 11;
                        i11 = 10;
                        break;
                    case 5:
                        colorScheme3 = (ColorScheme) cVarB.j(descriptor2, 5, ColorScheme$$serializer.INSTANCE, colorScheme3);
                        i15 |= 32;
                        i14 = 11;
                        break;
                    case 6:
                        fitMode3 = (FitMode) cVarB.C(descriptor2, 6, FitModeDeserializer.INSTANCE, fitMode3);
                        i15 |= 64;
                        i14 = 11;
                        break;
                    case 7:
                        padding6 = (Padding) cVarB.C(descriptor2, 7, Padding$$serializer.INSTANCE, padding6);
                        i15 |= CipherStorageKeystoreAesGcm.IV.TAG_LENGTH;
                        i14 = 11;
                        break;
                    case 8:
                        padding5 = (Padding) cVarB.C(descriptor2, i13, Padding$$serializer.INSTANCE, padding5);
                        i15 |= 256;
                        break;
                    case Spacing.BLOCK /* 9 */:
                        border3 = (Border) cVarB.j(descriptor2, i12, Border$$serializer.INSTANCE, border3);
                        i15 |= 512;
                        break;
                    case Spacing.BLOCK_END /* 10 */:
                        shadow3 = (Shadow) cVarB.j(descriptor2, i11, Shadow$$serializer.INSTANCE, shadow3);
                        i15 |= 1024;
                        break;
                    case Spacing.BLOCK_START /* 11 */:
                        list2 = (List) cVarB.C(descriptor2, i14, bVarArr[i14], list2);
                        i15 |= CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE;
                        break;
                    default:
                        throw new j(iQ);
                }
            }
            maskShape = maskShape3;
            bool = bool3;
            size = size3;
            i10 = i15;
            padding = padding5;
            fitMode = fitMode3;
            themeImageUrls = themeImageUrls3;
            colorScheme = colorScheme3;
            padding2 = padding6;
            list = list2;
            border = border3;
            shadow = shadow3;
            str = strM285unboximpl2;
        }
        cVarB.c(descriptor2);
        return new ImageComponent(i10, themeImageUrls, bool, size, str, maskShape, colorScheme, fitMode, padding2, padding, border, shadow, list, null, null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, ImageComponent value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        ImageComponent.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
