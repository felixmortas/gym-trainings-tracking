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
public final class TextComponent$$serializer implements C {
    public static final TextComponent$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        TextComponent$$serializer textComponent$$serializer = new TextComponent$$serializer();
        INSTANCE = textComponent$$serializer;
        C2038b0 c2038b0 = new C2038b0("text", textComponent$$serializer, 13);
        c2038b0.l("text_lid", false);
        c2038b0.l(ViewProps.COLOR, false);
        c2038b0.l(ViewProps.VISIBLE, true);
        c2038b0.l("background_color", true);
        c2038b0.l("font_name", true);
        c2038b0.l("font_weight", true);
        c2038b0.l("font_weight_int", true);
        c2038b0.l("font_size", true);
        c2038b0.l("horizontal_alignment", true);
        c2038b0.l(RRWebVideoEvent.JsonKeys.SIZE, true);
        c2038b0.l(ViewProps.PADDING, true);
        c2038b0.l(ViewProps.MARGIN, true);
        c2038b0.l("overrides", true);
        descriptor = c2038b0;
    }

    private TextComponent$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        b[] bVarArr = TextComponent.$childSerializers;
        ColorScheme$$serializer colorScheme$$serializer = ColorScheme$$serializer.INSTANCE;
        b bVarP = a.p(C2046h.f29720a);
        b bVarP2 = a.p(colorScheme$$serializer);
        b bVarP3 = a.p(FontAlias$$serializer.INSTANCE);
        b bVarP4 = a.p(H.f29665a);
        b bVar = bVarArr[12];
        Padding$$serializer padding$$serializer = Padding$$serializer.INSTANCE;
        return new b[]{LocalizationKey$$serializer.INSTANCE, colorScheme$$serializer, bVarP, bVarP2, bVarP3, FontWeightDeserializer.INSTANCE, bVarP4, FontSizeSerializer.INSTANCE, HorizontalAlignmentDeserializer.INSTANCE, Size$$serializer.INSTANCE, padding$$serializer, padding$$serializer, bVar};
    }

    @Override // p069ec.a
    public TextComponent deserialize(e decoder) {
        Size size;
        Padding padding;
        Boolean bool;
        String str;
        ColorScheme colorScheme;
        Padding padding2;
        int i10;
        FontWeight fontWeight;
        ColorScheme colorScheme2;
        HorizontalAlignment horizontalAlignment;
        Integer num;
        List list;
        int i11;
        String str2;
        char c10;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        b[] bVarArr = TextComponent.$childSerializers;
        int i12 = 9;
        int i13 = 8;
        Boolean bool2 = null;
        if (cVarB.o()) {
            LocalizationKey localizationKey = (LocalizationKey) cVarB.C(descriptor2, 0, LocalizationKey$$serializer.INSTANCE, null);
            String strM285unboximpl = localizationKey != null ? localizationKey.m285unboximpl() : null;
            ColorScheme$$serializer colorScheme$$serializer = ColorScheme$$serializer.INSTANCE;
            ColorScheme colorScheme3 = (ColorScheme) cVarB.C(descriptor2, 1, colorScheme$$serializer, null);
            Boolean bool3 = (Boolean) cVarB.j(descriptor2, 2, C2046h.f29720a, null);
            ColorScheme colorScheme4 = (ColorScheme) cVarB.j(descriptor2, 3, colorScheme$$serializer, null);
            FontAlias fontAlias = (FontAlias) cVarB.j(descriptor2, 4, FontAlias$$serializer.INSTANCE, null);
            String strM75unboximpl = fontAlias != null ? fontAlias.m75unboximpl() : null;
            FontWeight fontWeight2 = (FontWeight) cVarB.C(descriptor2, 5, FontWeightDeserializer.INSTANCE, null);
            Integer num2 = (Integer) cVarB.j(descriptor2, 6, H.f29665a, null);
            int iIntValue = ((Number) cVarB.C(descriptor2, 7, FontSizeSerializer.INSTANCE, 0)).intValue();
            HorizontalAlignment horizontalAlignment2 = (HorizontalAlignment) cVarB.C(descriptor2, 8, HorizontalAlignmentDeserializer.INSTANCE, null);
            Size size2 = (Size) cVarB.C(descriptor2, 9, Size$$serializer.INSTANCE, null);
            Padding$$serializer padding$$serializer = Padding$$serializer.INSTANCE;
            Padding padding3 = (Padding) cVarB.C(descriptor2, 10, padding$$serializer, null);
            padding = (Padding) cVarB.C(descriptor2, 11, padding$$serializer, null);
            str = strM285unboximpl;
            list = (List) cVarB.C(descriptor2, 12, bVarArr[12], null);
            bool = bool3;
            size = size2;
            i11 = iIntValue;
            num = num2;
            fontWeight = fontWeight2;
            colorScheme = colorScheme4;
            horizontalAlignment = horizontalAlignment2;
            str2 = strM75unboximpl;
            i10 = 8191;
            padding2 = padding3;
            colorScheme2 = colorScheme3;
        } else {
            int i14 = 0;
            int i15 = 12;
            int i16 = 1;
            Size size3 = null;
            Padding padding4 = null;
            String strM285unboximpl2 = null;
            Padding padding5 = null;
            FontWeight fontWeight3 = null;
            HorizontalAlignment horizontalAlignment3 = null;
            Integer num3 = null;
            List list2 = null;
            ColorScheme colorScheme5 = null;
            String strM75unboximpl2 = null;
            ColorScheme colorScheme6 = null;
            int i17 = 0;
            int iIntValue2 = 0;
            while (i16 != 0) {
                int iQ = cVarB.q(descriptor2);
                switch (iQ) {
                    case -1:
                        i16 = i14;
                        i13 = 8;
                        i15 = 12;
                        break;
                    case 0:
                        ColorScheme colorScheme7 = colorScheme5;
                        ColorScheme colorScheme8 = colorScheme6;
                        int i18 = i14;
                        LocalizationKey localizationKey2 = (LocalizationKey) cVarB.C(descriptor2, i18, LocalizationKey$$serializer.INSTANCE, strM285unboximpl2 != null ? LocalizationKey.m279boximpl(strM285unboximpl2) : null);
                        strM285unboximpl2 = localizationKey2 != null ? localizationKey2.m285unboximpl() : null;
                        i17 |= 1;
                        colorScheme5 = colorScheme7;
                        colorScheme6 = colorScheme8;
                        i14 = i18;
                        i12 = 9;
                        i13 = 8;
                        i15 = 12;
                        break;
                    case 1:
                        colorScheme6 = (ColorScheme) cVarB.C(descriptor2, 1, ColorScheme$$serializer.INSTANCE, colorScheme6);
                        i17 |= 2;
                        i12 = 9;
                        i13 = 8;
                        i15 = 12;
                        break;
                    case 2:
                        bool2 = (Boolean) cVarB.j(descriptor2, 2, C2046h.f29720a, bool2);
                        i17 |= 4;
                        i12 = 9;
                        i13 = 8;
                        i15 = 12;
                        break;
                    case 3:
                        colorScheme5 = (ColorScheme) cVarB.j(descriptor2, 3, ColorScheme$$serializer.INSTANCE, colorScheme5);
                        i17 |= 8;
                        i12 = 9;
                        i13 = 8;
                        i15 = 12;
                        break;
                    case 4:
                        FontAlias fontAlias2 = (FontAlias) cVarB.j(descriptor2, 4, FontAlias$$serializer.INSTANCE, strM75unboximpl2 != null ? FontAlias.m69boximpl(strM75unboximpl2) : null);
                        strM75unboximpl2 = fontAlias2 != null ? fontAlias2.m75unboximpl() : null;
                        i17 |= 16;
                        i12 = 9;
                        i13 = 8;
                        i15 = 12;
                        break;
                    case 5:
                        c10 = 7;
                        fontWeight3 = (FontWeight) cVarB.C(descriptor2, 5, FontWeightDeserializer.INSTANCE, fontWeight3);
                        i17 |= 32;
                        i12 = 9;
                        i13 = 8;
                        i15 = 12;
                        break;
                    case 6:
                        c10 = 7;
                        num3 = (Integer) cVarB.j(descriptor2, 6, H.f29665a, num3);
                        i17 |= 64;
                        i12 = 9;
                        i13 = 8;
                        i15 = 12;
                        break;
                    case 7:
                        c10 = 7;
                        iIntValue2 = ((Number) cVarB.C(descriptor2, 7, FontSizeSerializer.INSTANCE, Integer.valueOf(iIntValue2))).intValue();
                        i17 |= CipherStorageKeystoreAesGcm.IV.TAG_LENGTH;
                        i12 = 9;
                        i13 = 8;
                        i15 = 12;
                        break;
                    case 8:
                        horizontalAlignment3 = (HorizontalAlignment) cVarB.C(descriptor2, i13, HorizontalAlignmentDeserializer.INSTANCE, horizontalAlignment3);
                        i17 |= 256;
                        i15 = 12;
                        break;
                    case Spacing.BLOCK /* 9 */:
                        size3 = (Size) cVarB.C(descriptor2, i12, Size$$serializer.INSTANCE, size3);
                        i17 |= 512;
                        i15 = 12;
                        break;
                    case Spacing.BLOCK_END /* 10 */:
                        padding5 = (Padding) cVarB.C(descriptor2, 10, Padding$$serializer.INSTANCE, padding5);
                        i17 |= 1024;
                        i15 = 12;
                        break;
                    case Spacing.BLOCK_START /* 11 */:
                        padding4 = (Padding) cVarB.C(descriptor2, 11, Padding$$serializer.INSTANCE, padding4);
                        i17 |= CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE;
                        i15 = 12;
                        break;
                    case 12:
                        list2 = (List) cVarB.C(descriptor2, i15, bVarArr[i15], list2);
                        i17 |= 4096;
                        break;
                    default:
                        throw new j(iQ);
                }
            }
            size = size3;
            padding = padding4;
            bool = bool2;
            str = strM285unboximpl2;
            colorScheme = colorScheme5;
            padding2 = padding5;
            i10 = i17;
            fontWeight = fontWeight3;
            colorScheme2 = colorScheme6;
            horizontalAlignment = horizontalAlignment3;
            num = num3;
            list = list2;
            i11 = iIntValue2;
            str2 = strM75unboximpl2;
        }
        cVarB.c(descriptor2);
        return new TextComponent(i10, str, colorScheme2, bool, colorScheme, str2, fontWeight, num, i11, horizontalAlignment, size, padding2, padding, list, null, null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, TextComponent value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        TextComponent.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
