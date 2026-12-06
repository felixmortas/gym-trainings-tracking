package com.revenuecat.purchases.paywalls.components;

import com.facebook.react.uimanager.Spacing;
import com.facebook.react.uimanager.ViewProps;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;
import com.revenuecat.purchases.FontAlias;
import com.revenuecat.purchases.FontAlias$$serializer;
import com.revenuecat.purchases.paywalls.components.common.LocalizationKey;
import com.revenuecat.purchases.paywalls.components.common.LocalizationKey$$serializer;
import com.revenuecat.purchases.paywalls.components.properties.ColorScheme;
import com.revenuecat.purchases.paywalls.components.properties.ColorScheme$$serializer;
import com.revenuecat.purchases.paywalls.components.properties.FontWeight;
import com.revenuecat.purchases.paywalls.components.properties.FontWeightDeserializer;
import com.revenuecat.purchases.paywalls.components.properties.HorizontalAlignment;
import com.revenuecat.purchases.paywalls.components.properties.HorizontalAlignmentDeserializer;
import com.revenuecat.purchases.paywalls.components.properties.Padding;
import com.revenuecat.purchases.paywalls.components.properties.Padding$$serializer;
import com.revenuecat.purchases.paywalls.components.properties.Size;
import com.revenuecat.purchases.paywalls.components.properties.Size$$serializer;
import ic.C;
import ic.C2038b0;
import ic.C2046h;
import ic.H;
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
public final class PartialTextComponent$$serializer implements C {
    public static final PartialTextComponent$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        PartialTextComponent$$serializer partialTextComponent$$serializer = new PartialTextComponent$$serializer();
        INSTANCE = partialTextComponent$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.components.PartialTextComponent", partialTextComponent$$serializer, 12);
        c2038b0.l(ViewProps.VISIBLE, true);
        c2038b0.l("text_lid", true);
        c2038b0.l(ViewProps.COLOR, true);
        c2038b0.l("background_color", true);
        c2038b0.l("font_name", true);
        c2038b0.l("font_weight", true);
        c2038b0.l("font_weight_int", true);
        c2038b0.l("font_size", true);
        c2038b0.l("horizontal_alignment", true);
        c2038b0.l(RRWebVideoEvent.JsonKeys.SIZE, true);
        c2038b0.l(ViewProps.PADDING, true);
        c2038b0.l(ViewProps.MARGIN, true);
        descriptor = c2038b0;
    }

    private PartialTextComponent$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        b bVarP = a.p(C2046h.f29720a);
        b bVarP2 = a.p(LocalizationKey$$serializer.INSTANCE);
        ColorScheme$$serializer colorScheme$$serializer = ColorScheme$$serializer.INSTANCE;
        b bVarP3 = a.p(colorScheme$$serializer);
        b bVarP4 = a.p(colorScheme$$serializer);
        b bVarP5 = a.p(FontAlias$$serializer.INSTANCE);
        b bVarP6 = a.p(FontWeightDeserializer.INSTANCE);
        b bVarP7 = a.p(H.f29665a);
        b bVarP8 = a.p(FontSizeSerializer.INSTANCE);
        b bVarP9 = a.p(HorizontalAlignmentDeserializer.INSTANCE);
        b bVarP10 = a.p(Size$$serializer.INSTANCE);
        Padding$$serializer padding$$serializer = Padding$$serializer.INSTANCE;
        return new b[]{bVarP, bVarP2, bVarP3, bVarP4, bVarP5, bVarP6, bVarP7, bVarP8, bVarP9, bVarP10, a.p(padding$$serializer), a.p(padding$$serializer)};
    }

    @Override // p069ec.a
    public PartialTextComponent deserialize(e decoder) {
        Boolean bool;
        ColorScheme colorScheme;
        ColorScheme colorScheme2;
        int i10;
        HorizontalAlignment horizontalAlignment;
        Integer num;
        FontWeight fontWeight;
        Integer num2;
        Size size;
        Padding padding;
        Padding padding2;
        String str;
        String str2;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        int i11 = 11;
        int i12 = 10;
        int i13 = 9;
        int i14 = 8;
        Padding padding3 = null;
        if (cVarB.o()) {
            bool = (Boolean) cVarB.j(descriptor2, 0, C2046h.f29720a, null);
            LocalizationKey localizationKey = (LocalizationKey) cVarB.j(descriptor2, 1, LocalizationKey$$serializer.INSTANCE, null);
            String strM285unboximpl = localizationKey != null ? localizationKey.m285unboximpl() : null;
            ColorScheme$$serializer colorScheme$$serializer = ColorScheme$$serializer.INSTANCE;
            ColorScheme colorScheme3 = (ColorScheme) cVarB.j(descriptor2, 2, colorScheme$$serializer, null);
            ColorScheme colorScheme4 = (ColorScheme) cVarB.j(descriptor2, 3, colorScheme$$serializer, null);
            FontAlias fontAlias = (FontAlias) cVarB.j(descriptor2, 4, FontAlias$$serializer.INSTANCE, null);
            String strM75unboximpl = fontAlias != null ? fontAlias.m75unboximpl() : null;
            FontWeight fontWeight2 = (FontWeight) cVarB.j(descriptor2, 5, FontWeightDeserializer.INSTANCE, null);
            Integer num3 = (Integer) cVarB.j(descriptor2, 6, H.f29665a, null);
            Integer num4 = (Integer) cVarB.j(descriptor2, 7, FontSizeSerializer.INSTANCE, null);
            HorizontalAlignment horizontalAlignment2 = (HorizontalAlignment) cVarB.j(descriptor2, 8, HorizontalAlignmentDeserializer.INSTANCE, null);
            Size size2 = (Size) cVarB.j(descriptor2, 9, Size$$serializer.INSTANCE, null);
            Padding$$serializer padding$$serializer = Padding$$serializer.INSTANCE;
            Padding padding4 = (Padding) cVarB.j(descriptor2, 10, padding$$serializer, null);
            padding2 = (Padding) cVarB.j(descriptor2, 11, padding$$serializer, null);
            padding = padding4;
            size = size2;
            num2 = num4;
            num = num3;
            fontWeight = fontWeight2;
            colorScheme2 = colorScheme4;
            horizontalAlignment = horizontalAlignment2;
            str = strM75unboximpl;
            colorScheme = colorScheme3;
            str2 = strM285unboximpl;
            i10 = 4095;
        } else {
            boolean z10 = true;
            int i15 = 0;
            bool = null;
            HorizontalAlignment horizontalAlignment3 = null;
            Integer num5 = null;
            FontWeight fontWeight3 = null;
            Integer num6 = null;
            Size size3 = null;
            Padding padding5 = null;
            ColorScheme colorScheme5 = null;
            String strM75unboximpl2 = null;
            ColorScheme colorScheme6 = null;
            String strM285unboximpl2 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                switch (iQ) {
                    case -1:
                        z10 = false;
                        i12 = 10;
                        i13 = 9;
                        i14 = 8;
                        break;
                    case 0:
                        bool = (Boolean) cVarB.j(descriptor2, 0, C2046h.f29720a, bool);
                        i15 |= 1;
                        i11 = 11;
                        i12 = 10;
                        i13 = 9;
                        i14 = 8;
                        break;
                    case 1:
                        ColorScheme colorScheme7 = colorScheme5;
                        ColorScheme colorScheme8 = colorScheme6;
                        LocalizationKey localizationKey2 = (LocalizationKey) cVarB.j(descriptor2, 1, LocalizationKey$$serializer.INSTANCE, strM285unboximpl2 != null ? LocalizationKey.m279boximpl(strM285unboximpl2) : null);
                        strM285unboximpl2 = localizationKey2 != null ? localizationKey2.m285unboximpl() : null;
                        i15 |= 2;
                        colorScheme6 = colorScheme8;
                        colorScheme5 = colorScheme7;
                        i11 = 11;
                        i12 = 10;
                        i13 = 9;
                        i14 = 8;
                        break;
                    case 2:
                        colorScheme6 = (ColorScheme) cVarB.j(descriptor2, 2, ColorScheme$$serializer.INSTANCE, colorScheme6);
                        i15 |= 4;
                        i11 = 11;
                        i12 = 10;
                        i13 = 9;
                        break;
                    case 3:
                        colorScheme5 = (ColorScheme) cVarB.j(descriptor2, 3, ColorScheme$$serializer.INSTANCE, colorScheme5);
                        i15 |= 8;
                        i11 = 11;
                        i12 = 10;
                        break;
                    case 4:
                        FontAlias fontAlias2 = (FontAlias) cVarB.j(descriptor2, 4, FontAlias$$serializer.INSTANCE, strM75unboximpl2 != null ? FontAlias.m69boximpl(strM75unboximpl2) : null);
                        strM75unboximpl2 = fontAlias2 != null ? fontAlias2.m75unboximpl() : null;
                        i15 |= 16;
                        i11 = 11;
                        i12 = 10;
                        break;
                    case 5:
                        fontWeight3 = (FontWeight) cVarB.j(descriptor2, 5, FontWeightDeserializer.INSTANCE, fontWeight3);
                        i15 |= 32;
                        i11 = 11;
                        break;
                    case 6:
                        num5 = (Integer) cVarB.j(descriptor2, 6, H.f29665a, num5);
                        i15 |= 64;
                        i11 = 11;
                        break;
                    case 7:
                        num6 = (Integer) cVarB.j(descriptor2, 7, FontSizeSerializer.INSTANCE, num6);
                        i15 |= CipherStorageKeystoreAesGcm.IV.TAG_LENGTH;
                        i11 = 11;
                        break;
                    case 8:
                        horizontalAlignment3 = (HorizontalAlignment) cVarB.j(descriptor2, i14, HorizontalAlignmentDeserializer.INSTANCE, horizontalAlignment3);
                        i15 |= 256;
                        break;
                    case Spacing.BLOCK /* 9 */:
                        size3 = (Size) cVarB.j(descriptor2, i13, Size$$serializer.INSTANCE, size3);
                        i15 |= 512;
                        break;
                    case Spacing.BLOCK_END /* 10 */:
                        padding5 = (Padding) cVarB.j(descriptor2, i12, Padding$$serializer.INSTANCE, padding5);
                        i15 |= 1024;
                        break;
                    case Spacing.BLOCK_START /* 11 */:
                        padding3 = (Padding) cVarB.j(descriptor2, i11, Padding$$serializer.INSTANCE, padding3);
                        i15 |= CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE;
                        break;
                    default:
                        throw new j(iQ);
                }
            }
            colorScheme = colorScheme6;
            colorScheme2 = colorScheme5;
            i10 = i15;
            horizontalAlignment = horizontalAlignment3;
            num = num5;
            fontWeight = fontWeight3;
            num2 = num6;
            size = size3;
            padding = padding5;
            padding2 = padding3;
            str = strM75unboximpl2;
            str2 = strM285unboximpl2;
        }
        Boolean bool2 = bool;
        cVarB.c(descriptor2);
        return new PartialTextComponent(i10, bool2, str2, colorScheme, colorScheme2, str, fontWeight, num, num2, horizontalAlignment, size, padding, padding2, null, null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, PartialTextComponent value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        PartialTextComponent.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
