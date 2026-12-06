package com.revenuecat.purchases.paywalls.components;

import com.facebook.react.modules.appstate.AppStateModule;
import com.facebook.react.uimanager.Spacing;
import com.facebook.react.uimanager.ViewProps;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;
import com.revenuecat.purchases.paywalls.components.common.Background;
import com.revenuecat.purchases.paywalls.components.common.BackgroundDeserializer;
import com.revenuecat.purchases.paywalls.components.properties.Badge;
import com.revenuecat.purchases.paywalls.components.properties.Badge$$serializer;
import com.revenuecat.purchases.paywalls.components.properties.Border;
import com.revenuecat.purchases.paywalls.components.properties.Border$$serializer;
import com.revenuecat.purchases.paywalls.components.properties.ColorScheme;
import com.revenuecat.purchases.paywalls.components.properties.ColorScheme$$serializer;
import com.revenuecat.purchases.paywalls.components.properties.Dimension;
import com.revenuecat.purchases.paywalls.components.properties.Padding;
import com.revenuecat.purchases.paywalls.components.properties.Padding$$serializer;
import com.revenuecat.purchases.paywalls.components.properties.Shadow;
import com.revenuecat.purchases.paywalls.components.properties.Shadow$$serializer;
import com.revenuecat.purchases.paywalls.components.properties.Shape;
import com.revenuecat.purchases.paywalls.components.properties.ShapeDeserializer;
import com.revenuecat.purchases.paywalls.components.properties.Size;
import com.revenuecat.purchases.paywalls.components.properties.Size$$serializer;
import ic.B;
import ic.C;
import ic.C2038b0;
import ic.C2046h;
import ic.k0;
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
public final class PartialStackComponent$$serializer implements C {
    public static final PartialStackComponent$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        PartialStackComponent$$serializer partialStackComponent$$serializer = new PartialStackComponent$$serializer();
        INSTANCE = partialStackComponent$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.components.PartialStackComponent", partialStackComponent$$serializer, 13);
        c2038b0.l(ViewProps.VISIBLE, true);
        c2038b0.l("dimension", true);
        c2038b0.l(RRWebVideoEvent.JsonKeys.SIZE, true);
        c2038b0.l("spacing", true);
        c2038b0.l("background_color", true);
        c2038b0.l(AppStateModule.APP_STATE_BACKGROUND, true);
        c2038b0.l(ViewProps.PADDING, true);
        c2038b0.l(ViewProps.MARGIN, true);
        c2038b0.l("shape", true);
        c2038b0.l("border", true);
        c2038b0.l("shadow", true);
        c2038b0.l("badge", true);
        c2038b0.l(ViewProps.OVERFLOW, true);
        descriptor = c2038b0;
    }

    private PartialStackComponent$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        b[] bVarArr = PartialStackComponent.$childSerializers;
        b bVarP = a.p(C2046h.f29720a);
        b bVarP2 = a.p(bVarArr[1]);
        b bVarP3 = a.p(Size$$serializer.INSTANCE);
        b bVarP4 = a.p(B.f29653a);
        b bVarP5 = a.p(ColorScheme$$serializer.INSTANCE);
        b bVarP6 = a.p(BackgroundDeserializer.INSTANCE);
        Padding$$serializer padding$$serializer = Padding$$serializer.INSTANCE;
        return new b[]{bVarP, bVarP2, bVarP3, bVarP4, bVarP5, bVarP6, a.p(padding$$serializer), a.p(padding$$serializer), a.p(ShapeDeserializer.INSTANCE), a.p(Border$$serializer.INSTANCE), a.p(Shadow$$serializer.INSTANCE), a.p(Badge$$serializer.INSTANCE), a.p(StackOverflowDeserializer.INSTANCE)};
    }

    @Override // p069ec.a
    public PartialStackComponent deserialize(e decoder) {
        int i10;
        Boolean bool;
        Badge badge;
        Shadow shadow;
        Shape shape;
        Padding padding;
        Padding padding2;
        ColorScheme colorScheme;
        Border border;
        Background background;
        Float f10;
        Size size;
        Dimension dimension;
        StackComponent.Overflow overflow;
        Dimension dimension2;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        b[] bVarArr = PartialStackComponent.$childSerializers;
        if (cVarB.o()) {
            Boolean bool2 = (Boolean) cVarB.j(descriptor2, 0, C2046h.f29720a, null);
            Dimension dimension3 = (Dimension) cVarB.j(descriptor2, 1, bVarArr[1], null);
            Size size2 = (Size) cVarB.j(descriptor2, 2, Size$$serializer.INSTANCE, null);
            Float f11 = (Float) cVarB.j(descriptor2, 3, B.f29653a, null);
            ColorScheme colorScheme2 = (ColorScheme) cVarB.j(descriptor2, 4, ColorScheme$$serializer.INSTANCE, null);
            Background background2 = (Background) cVarB.j(descriptor2, 5, BackgroundDeserializer.INSTANCE, null);
            Padding$$serializer padding$$serializer = Padding$$serializer.INSTANCE;
            Padding padding3 = (Padding) cVarB.j(descriptor2, 6, padding$$serializer, null);
            Padding padding4 = (Padding) cVarB.j(descriptor2, 7, padding$$serializer, null);
            Shape shape2 = (Shape) cVarB.j(descriptor2, 8, ShapeDeserializer.INSTANCE, null);
            Border border2 = (Border) cVarB.j(descriptor2, 9, Border$$serializer.INSTANCE, null);
            Shadow shadow2 = (Shadow) cVarB.j(descriptor2, 10, Shadow$$serializer.INSTANCE, null);
            Badge badge2 = (Badge) cVarB.j(descriptor2, 11, Badge$$serializer.INSTANCE, null);
            i10 = 8191;
            overflow = (StackComponent.Overflow) cVarB.j(descriptor2, 12, StackOverflowDeserializer.INSTANCE, null);
            bool = bool2;
            size = size2;
            shadow = shadow2;
            border = border2;
            padding = padding4;
            padding2 = padding3;
            background = background2;
            f10 = f11;
            shape = shape2;
            colorScheme = colorScheme2;
            badge = badge2;
            dimension = dimension3;
        } else {
            StackComponent.Overflow overflow2 = null;
            Boolean bool3 = null;
            Badge badge3 = null;
            Shadow shadow3 = null;
            Shape shape3 = null;
            Padding padding5 = null;
            Padding padding6 = null;
            ColorScheme colorScheme3 = null;
            Border border3 = null;
            Background background3 = null;
            Float f12 = null;
            int i11 = 1;
            boolean z10 = true;
            i10 = 0;
            Dimension dimension4 = null;
            Size size3 = null;
            while (z10) {
                Boolean bool4 = bool3;
                int iQ = cVarB.q(descriptor2);
                switch (iQ) {
                    case -1:
                        dimension2 = dimension4;
                        bool3 = bool4;
                        z10 = false;
                        dimension4 = dimension2;
                        overflow2 = overflow2;
                        i11 = 1;
                        break;
                    case 0:
                        dimension2 = dimension4;
                        bool3 = (Boolean) cVarB.j(descriptor2, 0, C2046h.f29720a, bool4);
                        i10 |= 1;
                        dimension4 = dimension2;
                        overflow2 = overflow2;
                        i11 = 1;
                        break;
                    case 1:
                        Dimension dimension5 = dimension4;
                        int i12 = i11;
                        i10 |= 2;
                        dimension4 = (Dimension) cVarB.j(descriptor2, i12, bVarArr[i11], dimension5);
                        overflow2 = overflow2;
                        i11 = i12;
                        bool3 = bool4;
                        break;
                    case 2:
                        size3 = (Size) cVarB.j(descriptor2, 2, Size$$serializer.INSTANCE, size3);
                        i10 |= 4;
                        bool3 = bool4;
                        dimension4 = dimension4;
                        break;
                    case 3:
                        f12 = (Float) cVarB.j(descriptor2, 3, B.f29653a, f12);
                        i10 |= 8;
                        bool3 = bool4;
                        dimension4 = dimension4;
                        break;
                    case 4:
                        colorScheme3 = (ColorScheme) cVarB.j(descriptor2, 4, ColorScheme$$serializer.INSTANCE, colorScheme3);
                        i10 |= 16;
                        bool3 = bool4;
                        dimension4 = dimension4;
                        break;
                    case 5:
                        background3 = (Background) cVarB.j(descriptor2, 5, BackgroundDeserializer.INSTANCE, background3);
                        i10 |= 32;
                        bool3 = bool4;
                        dimension4 = dimension4;
                        break;
                    case 6:
                        padding6 = (Padding) cVarB.j(descriptor2, 6, Padding$$serializer.INSTANCE, padding6);
                        i10 |= 64;
                        bool3 = bool4;
                        dimension4 = dimension4;
                        break;
                    case 7:
                        padding5 = (Padding) cVarB.j(descriptor2, 7, Padding$$serializer.INSTANCE, padding5);
                        i10 |= CipherStorageKeystoreAesGcm.IV.TAG_LENGTH;
                        bool3 = bool4;
                        dimension4 = dimension4;
                        break;
                    case 8:
                        shape3 = (Shape) cVarB.j(descriptor2, 8, ShapeDeserializer.INSTANCE, shape3);
                        i10 |= 256;
                        bool3 = bool4;
                        dimension4 = dimension4;
                        break;
                    case Spacing.BLOCK /* 9 */:
                        border3 = (Border) cVarB.j(descriptor2, 9, Border$$serializer.INSTANCE, border3);
                        i10 |= 512;
                        bool3 = bool4;
                        dimension4 = dimension4;
                        break;
                    case Spacing.BLOCK_END /* 10 */:
                        shadow3 = (Shadow) cVarB.j(descriptor2, 10, Shadow$$serializer.INSTANCE, shadow3);
                        i10 |= 1024;
                        bool3 = bool4;
                        dimension4 = dimension4;
                        break;
                    case Spacing.BLOCK_START /* 11 */:
                        badge3 = (Badge) cVarB.j(descriptor2, 11, Badge$$serializer.INSTANCE, badge3);
                        i10 |= CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE;
                        bool3 = bool4;
                        dimension4 = dimension4;
                        break;
                    case 12:
                        overflow2 = (StackComponent.Overflow) cVarB.j(descriptor2, 12, StackOverflowDeserializer.INSTANCE, overflow2);
                        i10 |= 4096;
                        bool3 = bool4;
                        dimension4 = dimension4;
                        break;
                    default:
                        throw new j(iQ);
                }
            }
            bool = bool3;
            badge = badge3;
            shadow = shadow3;
            shape = shape3;
            padding = padding5;
            padding2 = padding6;
            colorScheme = colorScheme3;
            border = border3;
            background = background3;
            f10 = f12;
            size = size3;
            dimension = dimension4;
            overflow = overflow2;
        }
        int i13 = i10;
        cVarB.c(descriptor2);
        return new PartialStackComponent(i13, bool, dimension, size, f10, colorScheme, background, padding2, padding, shape, border, shadow, badge, overflow, (k0) null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, PartialStackComponent value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        PartialStackComponent.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
