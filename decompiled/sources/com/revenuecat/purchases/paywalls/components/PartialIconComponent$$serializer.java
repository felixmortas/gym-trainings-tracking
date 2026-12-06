package com.revenuecat.purchases.paywalls.components;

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
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.j;
import p083fc.a;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class PartialIconComponent$$serializer implements C {
    public static final PartialIconComponent$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        PartialIconComponent$$serializer partialIconComponent$$serializer = new PartialIconComponent$$serializer();
        INSTANCE = partialIconComponent$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.components.PartialIconComponent", partialIconComponent$$serializer, 9);
        c2038b0.l(ViewProps.VISIBLE, true);
        c2038b0.l("base_url", true);
        c2038b0.l("icon_name", true);
        c2038b0.l("formats", true);
        c2038b0.l(RRWebVideoEvent.JsonKeys.SIZE, true);
        c2038b0.l(ViewProps.COLOR, true);
        c2038b0.l(ViewProps.PADDING, true);
        c2038b0.l(ViewProps.MARGIN, true);
        c2038b0.l("icon_background", true);
        descriptor = c2038b0;
    }

    private PartialIconComponent$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        b bVarP = a.p(C2046h.f29720a);
        o0 o0Var = o0.f29743a;
        b bVarP2 = a.p(o0Var);
        b bVarP3 = a.p(o0Var);
        b bVarP4 = a.p(IconComponent$Formats$$serializer.INSTANCE);
        b bVarP5 = a.p(Size$$serializer.INSTANCE);
        b bVarP6 = a.p(ColorScheme$$serializer.INSTANCE);
        Padding$$serializer padding$$serializer = Padding$$serializer.INSTANCE;
        return new b[]{bVarP, bVarP2, bVarP3, bVarP4, bVarP5, bVarP6, a.p(padding$$serializer), a.p(padding$$serializer), a.p(IconComponent$IconBackground$$serializer.INSTANCE)};
    }

    @Override // p069ec.a
    public PartialIconComponent deserialize(e decoder) {
        int i10;
        Padding padding;
        IconComponent.IconBackground iconBackground;
        Padding padding2;
        ColorScheme colorScheme;
        Size size;
        Boolean bool;
        String str;
        String str2;
        IconComponent.Formats formats;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        int i11 = 7;
        Boolean bool2 = null;
        if (cVarB.o()) {
            Boolean bool3 = (Boolean) cVarB.j(descriptor2, 0, C2046h.f29720a, null);
            o0 o0Var = o0.f29743a;
            String str3 = (String) cVarB.j(descriptor2, 1, o0Var, null);
            String str4 = (String) cVarB.j(descriptor2, 2, o0Var, null);
            IconComponent.Formats formats2 = (IconComponent.Formats) cVarB.j(descriptor2, 3, IconComponent$Formats$$serializer.INSTANCE, null);
            Size size2 = (Size) cVarB.j(descriptor2, 4, Size$$serializer.INSTANCE, null);
            ColorScheme colorScheme2 = (ColorScheme) cVarB.j(descriptor2, 5, ColorScheme$$serializer.INSTANCE, null);
            Padding$$serializer padding$$serializer = Padding$$serializer.INSTANCE;
            Padding padding3 = (Padding) cVarB.j(descriptor2, 6, padding$$serializer, null);
            bool = bool3;
            padding = (Padding) cVarB.j(descriptor2, 7, padding$$serializer, null);
            padding2 = padding3;
            colorScheme = colorScheme2;
            formats = formats2;
            iconBackground = (IconComponent.IconBackground) cVarB.j(descriptor2, 8, IconComponent$IconBackground$$serializer.INSTANCE, null);
            size = size2;
            str2 = str4;
            str = str3;
            i10 = 511;
        } else {
            boolean z10 = true;
            int i12 = 0;
            Padding padding4 = null;
            IconComponent.IconBackground iconBackground2 = null;
            Padding padding5 = null;
            ColorScheme colorScheme3 = null;
            Size size3 = null;
            String str5 = null;
            String str6 = null;
            IconComponent.Formats formats3 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                switch (iQ) {
                    case -1:
                        z10 = false;
                        i11 = 7;
                        break;
                    case 0:
                        bool2 = (Boolean) cVarB.j(descriptor2, 0, C2046h.f29720a, bool2);
                        i12 |= 1;
                        i11 = 7;
                        break;
                    case 1:
                        str5 = (String) cVarB.j(descriptor2, 1, o0.f29743a, str5);
                        i12 |= 2;
                        i11 = 7;
                        break;
                    case 2:
                        str6 = (String) cVarB.j(descriptor2, 2, o0.f29743a, str6);
                        i12 |= 4;
                        i11 = 7;
                        break;
                    case 3:
                        formats3 = (IconComponent.Formats) cVarB.j(descriptor2, 3, IconComponent$Formats$$serializer.INSTANCE, formats3);
                        i12 |= 8;
                        i11 = 7;
                        break;
                    case 4:
                        size3 = (Size) cVarB.j(descriptor2, 4, Size$$serializer.INSTANCE, size3);
                        i12 |= 16;
                        i11 = 7;
                        break;
                    case 5:
                        colorScheme3 = (ColorScheme) cVarB.j(descriptor2, 5, ColorScheme$$serializer.INSTANCE, colorScheme3);
                        i12 |= 32;
                        i11 = 7;
                        break;
                    case 6:
                        padding5 = (Padding) cVarB.j(descriptor2, 6, Padding$$serializer.INSTANCE, padding5);
                        i12 |= 64;
                        break;
                    case 7:
                        padding4 = (Padding) cVarB.j(descriptor2, i11, Padding$$serializer.INSTANCE, padding4);
                        i12 |= CipherStorageKeystoreAesGcm.IV.TAG_LENGTH;
                        break;
                    case 8:
                        iconBackground2 = (IconComponent.IconBackground) cVarB.j(descriptor2, 8, IconComponent$IconBackground$$serializer.INSTANCE, iconBackground2);
                        i12 |= 256;
                        break;
                    default:
                        throw new j(iQ);
                }
            }
            i10 = i12;
            padding = padding4;
            iconBackground = iconBackground2;
            padding2 = padding5;
            colorScheme = colorScheme3;
            size = size3;
            bool = bool2;
            str = str5;
            str2 = str6;
            formats = formats3;
        }
        cVarB.c(descriptor2);
        return new PartialIconComponent(i10, bool, str, str2, formats, size, colorScheme, padding2, padding, iconBackground, (k0) null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, PartialIconComponent value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        PartialIconComponent.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
