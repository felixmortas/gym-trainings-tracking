package com.revenuecat.purchases.paywalls.components;

import com.facebook.react.devsupport.StackTraceHelper;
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
public final class StackComponent$$serializer implements C {
    public static final StackComponent$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        StackComponent$$serializer stackComponent$$serializer = new StackComponent$$serializer();
        INSTANCE = stackComponent$$serializer;
        C2038b0 c2038b0 = new C2038b0(StackTraceHelper.STACK_KEY, stackComponent$$serializer, 15);
        c2038b0.l("components", false);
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
        c2038b0.l("overrides", true);
        descriptor = c2038b0;
    }

    private StackComponent$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        b[] bVarArr = StackComponent.$childSerializers;
        b bVar = bVarArr[0];
        b bVarP = a.p(C2046h.f29720a);
        b bVar2 = bVarArr[2];
        b bVarP2 = a.p(B.f29653a);
        b bVarP3 = a.p(ColorScheme$$serializer.INSTANCE);
        b bVarP4 = a.p(BackgroundDeserializer.INSTANCE);
        b bVarP5 = a.p(ShapeDeserializer.INSTANCE);
        b bVarP6 = a.p(Border$$serializer.INSTANCE);
        b bVarP7 = a.p(Shadow$$serializer.INSTANCE);
        b bVarP8 = a.p(Badge$$serializer.INSTANCE);
        b bVarP9 = a.p(StackOverflowDeserializer.INSTANCE);
        b bVar3 = bVarArr[14];
        Padding$$serializer padding$$serializer = Padding$$serializer.INSTANCE;
        return new b[]{bVar, bVarP, bVar2, Size$$serializer.INSTANCE, bVarP2, bVarP3, bVarP4, padding$$serializer, padding$$serializer, bVarP5, bVarP6, bVarP7, bVarP8, bVarP9, bVar3};
    }

    @Override // p069ec.a
    public StackComponent deserialize(e decoder) {
        int i10;
        List list;
        Dimension dimension;
        Shadow shadow;
        Border border;
        Padding padding;
        Padding padding2;
        Background background;
        Float f10;
        Shape shape;
        ColorScheme colorScheme;
        Size size;
        List list2;
        StackComponent.Overflow overflow;
        Badge badge;
        Boolean bool;
        List list3;
        Boolean bool2;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        b[] bVarArr = StackComponent.$childSerializers;
        if (cVarB.o()) {
            list = (List) cVarB.C(descriptor2, 0, bVarArr[0], null);
            Boolean bool3 = (Boolean) cVarB.j(descriptor2, 1, C2046h.f29720a, null);
            Dimension dimension2 = (Dimension) cVarB.C(descriptor2, 2, bVarArr[2], null);
            Size size2 = (Size) cVarB.C(descriptor2, 3, Size$$serializer.INSTANCE, null);
            Float f11 = (Float) cVarB.j(descriptor2, 4, B.f29653a, null);
            ColorScheme colorScheme2 = (ColorScheme) cVarB.j(descriptor2, 5, ColorScheme$$serializer.INSTANCE, null);
            Background background2 = (Background) cVarB.j(descriptor2, 6, BackgroundDeserializer.INSTANCE, null);
            Padding$$serializer padding$$serializer = Padding$$serializer.INSTANCE;
            Padding padding3 = (Padding) cVarB.C(descriptor2, 7, padding$$serializer, null);
            Padding padding4 = (Padding) cVarB.C(descriptor2, 8, padding$$serializer, null);
            Shape shape2 = (Shape) cVarB.j(descriptor2, 9, ShapeDeserializer.INSTANCE, null);
            Border border2 = (Border) cVarB.j(descriptor2, 10, Border$$serializer.INSTANCE, null);
            Shadow shadow2 = (Shadow) cVarB.j(descriptor2, 11, Shadow$$serializer.INSTANCE, null);
            Badge badge2 = (Badge) cVarB.j(descriptor2, 12, Badge$$serializer.INSTANCE, null);
            i10 = 32767;
            overflow = (StackComponent.Overflow) cVarB.j(descriptor2, 13, StackOverflowDeserializer.INSTANCE, null);
            bool = bool3;
            list2 = (List) cVarB.C(descriptor2, 14, bVarArr[14], null);
            border = border2;
            shape = shape2;
            padding2 = padding3;
            background = background2;
            colorScheme = colorScheme2;
            size = size2;
            padding = padding4;
            f10 = f11;
            dimension = dimension2;
            badge = badge2;
            shadow = shadow2;
        } else {
            int i11 = 14;
            boolean z10 = true;
            List list4 = null;
            Dimension dimension3 = null;
            Shadow shadow3 = null;
            Border border3 = null;
            Padding padding5 = null;
            Padding padding6 = null;
            Background background3 = null;
            Float f12 = null;
            Shape shape3 = null;
            ColorScheme colorScheme3 = null;
            Badge badge3 = null;
            StackComponent.Overflow overflow2 = null;
            List list5 = null;
            int i12 = 2;
            i10 = 0;
            Boolean bool4 = null;
            Size size3 = null;
            while (z10) {
                int i13 = i11;
                int iQ = cVarB.q(descriptor2);
                switch (iQ) {
                    case -1:
                        list3 = list5;
                        bool2 = bool4;
                        z10 = false;
                        bool4 = bool2;
                        i11 = 14;
                        i12 = 2;
                        list5 = list3;
                        list4 = list4;
                        break;
                    case 0:
                        Boolean bool5 = bool4;
                        b bVar = bVarArr[0];
                        List list6 = list5;
                        bool2 = bool5;
                        list3 = (List) cVarB.C(descriptor2, 0, bVar, list6);
                        i10 |= 1;
                        bool4 = bool2;
                        i11 = 14;
                        i12 = 2;
                        list5 = list3;
                        list4 = list4;
                        break;
                    case 1:
                        i10 |= 2;
                        bool4 = (Boolean) cVarB.j(descriptor2, 1, C2046h.f29720a, bool4);
                        list4 = list4;
                        badge3 = badge3;
                        i11 = 14;
                        i12 = 2;
                        break;
                    case 2:
                        dimension3 = (Dimension) cVarB.C(descriptor2, i12, bVarArr[i12], dimension3);
                        i10 |= 4;
                        list4 = list4;
                        bool4 = bool4;
                        i11 = 14;
                        break;
                    case 3:
                        size3 = (Size) cVarB.C(descriptor2, 3, Size$$serializer.INSTANCE, size3);
                        i10 |= 8;
                        list4 = list4;
                        bool4 = bool4;
                        i11 = 14;
                        break;
                    case 4:
                        f12 = (Float) cVarB.j(descriptor2, 4, B.f29653a, f12);
                        i10 |= 16;
                        list4 = list4;
                        bool4 = bool4;
                        i11 = 14;
                        break;
                    case 5:
                        colorScheme3 = (ColorScheme) cVarB.j(descriptor2, 5, ColorScheme$$serializer.INSTANCE, colorScheme3);
                        i10 |= 32;
                        list4 = list4;
                        bool4 = bool4;
                        i11 = 14;
                        break;
                    case 6:
                        background3 = (Background) cVarB.j(descriptor2, 6, BackgroundDeserializer.INSTANCE, background3);
                        i10 |= 64;
                        list4 = list4;
                        bool4 = bool4;
                        i11 = 14;
                        break;
                    case 7:
                        padding6 = (Padding) cVarB.C(descriptor2, 7, Padding$$serializer.INSTANCE, padding6);
                        i10 |= CipherStorageKeystoreAesGcm.IV.TAG_LENGTH;
                        list4 = list4;
                        bool4 = bool4;
                        i11 = 14;
                        break;
                    case 8:
                        padding5 = (Padding) cVarB.C(descriptor2, 8, Padding$$serializer.INSTANCE, padding5);
                        i10 |= 256;
                        list4 = list4;
                        bool4 = bool4;
                        i11 = 14;
                        break;
                    case Spacing.BLOCK /* 9 */:
                        shape3 = (Shape) cVarB.j(descriptor2, 9, ShapeDeserializer.INSTANCE, shape3);
                        i10 |= 512;
                        list4 = list4;
                        bool4 = bool4;
                        i11 = 14;
                        break;
                    case Spacing.BLOCK_END /* 10 */:
                        border3 = (Border) cVarB.j(descriptor2, 10, Border$$serializer.INSTANCE, border3);
                        i10 |= 1024;
                        list4 = list4;
                        bool4 = bool4;
                        i11 = 14;
                        break;
                    case Spacing.BLOCK_START /* 11 */:
                        shadow3 = (Shadow) cVarB.j(descriptor2, 11, Shadow$$serializer.INSTANCE, shadow3);
                        i10 |= CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE;
                        list4 = list4;
                        bool4 = bool4;
                        i11 = 14;
                        break;
                    case 12:
                        bool4 = bool4;
                        badge3 = (Badge) cVarB.j(descriptor2, 12, Badge$$serializer.INSTANCE, badge3);
                        i10 |= 4096;
                        list4 = list4;
                        overflow2 = overflow2;
                        bool4 = bool4;
                        i11 = 14;
                        break;
                    case 13:
                        overflow2 = (StackComponent.Overflow) cVarB.j(descriptor2, 13, StackOverflowDeserializer.INSTANCE, overflow2);
                        i10 |= 8192;
                        list4 = list4;
                        bool4 = bool4;
                        i11 = 14;
                        break;
                    case 14:
                        list4 = (List) cVarB.C(descriptor2, i13, bVarArr[i13], list4);
                        i10 |= 16384;
                        i11 = i13;
                        bool4 = bool4;
                        break;
                    default:
                        throw new j(iQ);
                }
            }
            List list7 = list4;
            list = list5;
            dimension = dimension3;
            shadow = shadow3;
            border = border3;
            padding = padding5;
            padding2 = padding6;
            background = background3;
            f10 = f12;
            shape = shape3;
            colorScheme = colorScheme3;
            size = size3;
            list2 = list7;
            overflow = overflow2;
            badge = badge3;
            bool = bool4;
        }
        List list8 = list;
        int i14 = i10;
        cVarB.c(descriptor2);
        return new StackComponent(i14, list8, bool, dimension, size, f10, colorScheme, background, padding2, padding, shape, border, shadow, badge, overflow, list2, (k0) null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, StackComponent value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        StackComponent.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
