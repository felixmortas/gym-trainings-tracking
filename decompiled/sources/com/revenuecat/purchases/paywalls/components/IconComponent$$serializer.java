package com.revenuecat.purchases.paywalls.components;

import com.facebook.react.uimanager.Spacing;
import com.facebook.react.uimanager.ViewProps;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.revenuecat.purchases.paywalls.components.properties.ColorScheme;
import com.revenuecat.purchases.paywalls.components.properties.ColorScheme$$serializer;
import com.revenuecat.purchases.paywalls.components.properties.Padding;
import com.revenuecat.purchases.paywalls.components.properties.Padding$$serializer;
import com.revenuecat.purchases.paywalls.components.properties.Size;
import com.revenuecat.purchases.paywalls.components.properties.Size$$serializer;
import ic.C;
import ic.C2038b0;
import ic.C2046h;
import ic.k0;
import ic.o0;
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
public final class IconComponent$$serializer implements C {
    public static final IconComponent$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        IconComponent$$serializer iconComponent$$serializer = new IconComponent$$serializer();
        INSTANCE = iconComponent$$serializer;
        C2038b0 c2038b0 = new C2038b0("icon", iconComponent$$serializer, 10);
        c2038b0.l("base_url", false);
        c2038b0.l("icon_name", false);
        c2038b0.l("formats", false);
        c2038b0.l(ViewProps.VISIBLE, true);
        c2038b0.l(RRWebVideoEvent.JsonKeys.SIZE, true);
        c2038b0.l(ViewProps.COLOR, true);
        c2038b0.l(ViewProps.PADDING, true);
        c2038b0.l(ViewProps.MARGIN, true);
        c2038b0.l("icon_background", true);
        c2038b0.l("overrides", true);
        descriptor = c2038b0;
    }

    private IconComponent$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        b[] bVarArr = IconComponent.$childSerializers;
        b bVarP = a.p(C2046h.f29720a);
        b bVarP2 = a.p(ColorScheme$$serializer.INSTANCE);
        b bVarP3 = a.p(IconComponent$IconBackground$$serializer.INSTANCE);
        b bVar = bVarArr[9];
        o0 o0Var = o0.f29743a;
        Padding$$serializer padding$$serializer = Padding$$serializer.INSTANCE;
        return new b[]{o0Var, o0Var, IconComponent$Formats$$serializer.INSTANCE, bVarP, Size$$serializer.INSTANCE, bVarP2, padding$$serializer, padding$$serializer, bVarP3, bVar};
    }

    @Override // p069ec.a
    public IconComponent deserialize(e decoder) {
        int i10;
        List list;
        IconComponent.IconBackground iconBackground;
        Padding padding;
        ColorScheme colorScheme;
        Padding padding2;
        Size size;
        Boolean bool;
        IconComponent.Formats formats;
        String str;
        String str2;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        b[] bVarArr = IconComponent.$childSerializers;
        int i11 = 9;
        String strP = null;
        if (cVarB.o()) {
            String strP2 = cVarB.p(descriptor2, 0);
            String strP3 = cVarB.p(descriptor2, 1);
            IconComponent.Formats formats2 = (IconComponent.Formats) cVarB.C(descriptor2, 2, IconComponent$Formats$$serializer.INSTANCE, null);
            Boolean bool2 = (Boolean) cVarB.j(descriptor2, 3, C2046h.f29720a, null);
            Size size2 = (Size) cVarB.C(descriptor2, 4, Size$$serializer.INSTANCE, null);
            ColorScheme colorScheme2 = (ColorScheme) cVarB.j(descriptor2, 5, ColorScheme$$serializer.INSTANCE, null);
            Padding$$serializer padding$$serializer = Padding$$serializer.INSTANCE;
            Padding padding3 = (Padding) cVarB.C(descriptor2, 6, padding$$serializer, null);
            Padding padding4 = (Padding) cVarB.C(descriptor2, 7, padding$$serializer, null);
            IconComponent.IconBackground iconBackground2 = (IconComponent.IconBackground) cVarB.j(descriptor2, 8, IconComponent$IconBackground$$serializer.INSTANCE, null);
            list = (List) cVarB.C(descriptor2, 9, bVarArr[9], null);
            str = strP2;
            padding = padding4;
            padding2 = padding3;
            colorScheme = colorScheme2;
            bool = bool2;
            iconBackground = iconBackground2;
            size = size2;
            formats = formats2;
            i10 = 1023;
            str2 = strP3;
        } else {
            boolean z10 = true;
            int i12 = 0;
            List list2 = null;
            IconComponent.IconBackground iconBackground3 = null;
            Padding padding5 = null;
            ColorScheme colorScheme3 = null;
            Padding padding6 = null;
            Size size3 = null;
            Boolean bool3 = null;
            IconComponent.Formats formats3 = null;
            String strP4 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                switch (iQ) {
                    case -1:
                        z10 = false;
                        break;
                    case 0:
                        i12 |= 1;
                        strP = cVarB.p(descriptor2, 0);
                        i11 = 9;
                        break;
                    case 1:
                        strP4 = cVarB.p(descriptor2, 1);
                        i12 |= 2;
                        i11 = 9;
                        break;
                    case 2:
                        formats3 = (IconComponent.Formats) cVarB.C(descriptor2, 2, IconComponent$Formats$$serializer.INSTANCE, formats3);
                        i12 |= 4;
                        i11 = 9;
                        break;
                    case 3:
                        bool3 = (Boolean) cVarB.j(descriptor2, 3, C2046h.f29720a, bool3);
                        i12 |= 8;
                        i11 = 9;
                        break;
                    case 4:
                        size3 = (Size) cVarB.C(descriptor2, 4, Size$$serializer.INSTANCE, size3);
                        i12 |= 16;
                        i11 = 9;
                        break;
                    case 5:
                        colorScheme3 = (ColorScheme) cVarB.j(descriptor2, 5, ColorScheme$$serializer.INSTANCE, colorScheme3);
                        i12 |= 32;
                        i11 = 9;
                        break;
                    case 6:
                        padding6 = (Padding) cVarB.C(descriptor2, 6, Padding$$serializer.INSTANCE, padding6);
                        i12 |= 64;
                        i11 = 9;
                        break;
                    case 7:
                        padding5 = (Padding) cVarB.C(descriptor2, 7, Padding$$serializer.INSTANCE, padding5);
                        i12 |= CipherStorageKeystoreAesGcm.IV.TAG_LENGTH;
                        i11 = 9;
                        break;
                    case 8:
                        iconBackground3 = (IconComponent.IconBackground) cVarB.j(descriptor2, 8, IconComponent$IconBackground$$serializer.INSTANCE, iconBackground3);
                        i12 |= 256;
                        i11 = 9;
                        break;
                    case Spacing.BLOCK /* 9 */:
                        list2 = (List) cVarB.C(descriptor2, i11, bVarArr[i11], list2);
                        i12 |= 512;
                        break;
                    default:
                        throw new j(iQ);
                }
            }
            i10 = i12;
            list = list2;
            iconBackground = iconBackground3;
            padding = padding5;
            colorScheme = colorScheme3;
            padding2 = padding6;
            size = size3;
            bool = bool3;
            formats = formats3;
            str = strP;
            str2 = strP4;
        }
        cVarB.c(descriptor2);
        return new IconComponent(i10, str, str2, formats, bool, size, colorScheme, padding2, padding, iconBackground, list, (k0) null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, IconComponent value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        IconComponent.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
