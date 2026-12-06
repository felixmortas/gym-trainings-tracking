package com.revenuecat.purchases.paywalls.components;

import com.facebook.react.modules.appstate.AppStateModule;
import com.facebook.react.uimanager.Spacing;
import com.facebook.react.uimanager.ViewProps;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;
import com.revenuecat.purchases.paywalls.components.common.Background;
import com.revenuecat.purchases.paywalls.components.common.BackgroundDeserializer;
import com.revenuecat.purchases.paywalls.components.properties.Border;
import com.revenuecat.purchases.paywalls.components.properties.Border$$serializer;
import com.revenuecat.purchases.paywalls.components.properties.ColorScheme;
import com.revenuecat.purchases.paywalls.components.properties.ColorScheme$$serializer;
import com.revenuecat.purchases.paywalls.components.properties.Padding;
import com.revenuecat.purchases.paywalls.components.properties.Padding$$serializer;
import com.revenuecat.purchases.paywalls.components.properties.Shadow;
import com.revenuecat.purchases.paywalls.components.properties.Shadow$$serializer;
import com.revenuecat.purchases.paywalls.components.properties.Shape;
import com.revenuecat.purchases.paywalls.components.properties.ShapeDeserializer;
import com.revenuecat.purchases.paywalls.components.properties.Size;
import com.revenuecat.purchases.paywalls.components.properties.Size$$serializer;
import com.revenuecat.purchases.paywalls.components.properties.VerticalAlignment;
import com.revenuecat.purchases.paywalls.components.properties.VerticalAlignmentDeserializer;
import ic.B;
import ic.C;
import ic.C2038b0;
import ic.C2046h;
import ic.H;
import ic.k0;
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
public final class PartialCarouselComponent$$serializer implements C {
    public static final PartialCarouselComponent$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        PartialCarouselComponent$$serializer partialCarouselComponent$$serializer = new PartialCarouselComponent$$serializer();
        INSTANCE = partialCarouselComponent$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.components.PartialCarouselComponent", partialCarouselComponent$$serializer, 16);
        c2038b0.l(ViewProps.VISIBLE, true);
        c2038b0.l("initial_page_index", true);
        c2038b0.l("page_alignment", true);
        c2038b0.l(RRWebVideoEvent.JsonKeys.SIZE, true);
        c2038b0.l("page_peek", true);
        c2038b0.l("page_spacing", true);
        c2038b0.l("background_color", true);
        c2038b0.l(AppStateModule.APP_STATE_BACKGROUND, true);
        c2038b0.l(ViewProps.PADDING, true);
        c2038b0.l(ViewProps.MARGIN, true);
        c2038b0.l("shape", true);
        c2038b0.l("border", true);
        c2038b0.l("shadow", true);
        c2038b0.l("page_control", true);
        c2038b0.l("loop", true);
        c2038b0.l("auto_advance", true);
        descriptor = c2038b0;
    }

    private PartialCarouselComponent$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        C2046h c2046h = C2046h.f29720a;
        b bVarP = a.p(c2046h);
        H h10 = H.f29665a;
        b bVarP2 = a.p(h10);
        b bVarP3 = a.p(VerticalAlignmentDeserializer.INSTANCE);
        b bVarP4 = a.p(Size$$serializer.INSTANCE);
        b bVarP5 = a.p(h10);
        b bVarP6 = a.p(B.f29653a);
        b bVarP7 = a.p(ColorScheme$$serializer.INSTANCE);
        b bVarP8 = a.p(BackgroundDeserializer.INSTANCE);
        Padding$$serializer padding$$serializer = Padding$$serializer.INSTANCE;
        return new b[]{bVarP, bVarP2, bVarP3, bVarP4, bVarP5, bVarP6, bVarP7, bVarP8, a.p(padding$$serializer), a.p(padding$$serializer), a.p(ShapeDeserializer.INSTANCE), a.p(Border$$serializer.INSTANCE), a.p(Shadow$$serializer.INSTANCE), a.p(CarouselComponent$PageControl$$serializer.INSTANCE), a.p(c2046h), a.p(CarouselComponent$AutoAdvancePages$$serializer.INSTANCE)};
    }

    @Override // p069ec.a
    public PartialCarouselComponent deserialize(e decoder) {
        int i10;
        Boolean bool;
        Float f10;
        Boolean bool2;
        CarouselComponent.AutoAdvancePages autoAdvancePages;
        Shadow shadow;
        Shape shape;
        Padding padding;
        Padding padding2;
        ColorScheme colorScheme;
        Border border;
        Background background;
        Integer num;
        VerticalAlignment verticalAlignment;
        Size size;
        Integer num2;
        CarouselComponent.PageControl pageControl;
        Size size2;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        if (cVarB.o()) {
            C2046h c2046h = C2046h.f29720a;
            Boolean bool3 = (Boolean) cVarB.j(descriptor2, 0, c2046h, null);
            H h10 = H.f29665a;
            Integer num3 = (Integer) cVarB.j(descriptor2, 1, h10, null);
            VerticalAlignment verticalAlignment2 = (VerticalAlignment) cVarB.j(descriptor2, 2, VerticalAlignmentDeserializer.INSTANCE, null);
            Size size3 = (Size) cVarB.j(descriptor2, 3, Size$$serializer.INSTANCE, null);
            Integer num4 = (Integer) cVarB.j(descriptor2, 4, h10, null);
            Float f11 = (Float) cVarB.j(descriptor2, 5, B.f29653a, null);
            ColorScheme colorScheme2 = (ColorScheme) cVarB.j(descriptor2, 6, ColorScheme$$serializer.INSTANCE, null);
            Background background2 = (Background) cVarB.j(descriptor2, 7, BackgroundDeserializer.INSTANCE, null);
            Padding$$serializer padding$$serializer = Padding$$serializer.INSTANCE;
            Padding padding3 = (Padding) cVarB.j(descriptor2, 8, padding$$serializer, null);
            Padding padding4 = (Padding) cVarB.j(descriptor2, 9, padding$$serializer, null);
            Shape shape2 = (Shape) cVarB.j(descriptor2, 10, ShapeDeserializer.INSTANCE, null);
            Border border2 = (Border) cVarB.j(descriptor2, 11, Border$$serializer.INSTANCE, null);
            Shadow shadow2 = (Shadow) cVarB.j(descriptor2, 12, Shadow$$serializer.INSTANCE, null);
            CarouselComponent.PageControl pageControl2 = (CarouselComponent.PageControl) cVarB.j(descriptor2, 13, CarouselComponent$PageControl$$serializer.INSTANCE, null);
            Boolean bool4 = (Boolean) cVarB.j(descriptor2, 14, c2046h, null);
            i10 = 65535;
            autoAdvancePages = (CarouselComponent.AutoAdvancePages) cVarB.j(descriptor2, 15, CarouselComponent$AutoAdvancePages$$serializer.INSTANCE, null);
            pageControl = pageControl2;
            num = num3;
            bool = bool3;
            num2 = num4;
            size = size3;
            padding = padding4;
            background = background2;
            colorScheme = colorScheme2;
            f10 = f11;
            shape = shape2;
            padding2 = padding3;
            bool2 = bool4;
            shadow = shadow2;
            border = border2;
            verticalAlignment = verticalAlignment2;
        } else {
            boolean z10 = true;
            CarouselComponent.PageControl pageControl3 = null;
            Float f12 = null;
            Integer num5 = null;
            Boolean bool5 = null;
            CarouselComponent.AutoAdvancePages autoAdvancePages2 = null;
            Shadow shadow3 = null;
            Shape shape3 = null;
            Padding padding5 = null;
            Padding padding6 = null;
            ColorScheme colorScheme3 = null;
            Border border3 = null;
            Background background3 = null;
            Boolean bool6 = null;
            Integer num6 = null;
            VerticalAlignment verticalAlignment3 = null;
            i10 = 0;
            Size size4 = null;
            while (z10) {
                Size size5 = size4;
                int iQ = cVarB.q(descriptor2);
                switch (iQ) {
                    case -1:
                        size2 = size5;
                        z10 = false;
                        size4 = size2;
                        num5 = num5;
                        pageControl3 = pageControl3;
                        break;
                    case 0:
                        size2 = size5;
                        bool6 = (Boolean) cVarB.j(descriptor2, 0, C2046h.f29720a, bool6);
                        i10 |= 1;
                        num6 = num6;
                        size4 = size2;
                        num5 = num5;
                        pageControl3 = pageControl3;
                        break;
                    case 1:
                        size2 = size5;
                        num6 = (Integer) cVarB.j(descriptor2, 1, H.f29665a, num6);
                        i10 |= 2;
                        verticalAlignment3 = verticalAlignment3;
                        size4 = size2;
                        num5 = num5;
                        pageControl3 = pageControl3;
                        break;
                    case 2:
                        size2 = size5;
                        verticalAlignment3 = (VerticalAlignment) cVarB.j(descriptor2, 2, VerticalAlignmentDeserializer.INSTANCE, verticalAlignment3);
                        i10 |= 4;
                        size4 = size2;
                        num5 = num5;
                        pageControl3 = pageControl3;
                        break;
                    case 3:
                        pageControl3 = pageControl3;
                        num5 = num5;
                        size4 = (Size) cVarB.j(descriptor2, 3, Size$$serializer.INSTANCE, size5);
                        i10 |= 8;
                        num5 = num5;
                        pageControl3 = pageControl3;
                        break;
                    case 4:
                        i10 |= 16;
                        num5 = (Integer) cVarB.j(descriptor2, 4, H.f29665a, num5);
                        pageControl3 = pageControl3;
                        size4 = size5;
                        break;
                    case 5:
                        f12 = (Float) cVarB.j(descriptor2, 5, B.f29653a, f12);
                        i10 |= 32;
                        size4 = size5;
                        num5 = num5;
                        break;
                    case 6:
                        colorScheme3 = (ColorScheme) cVarB.j(descriptor2, 6, ColorScheme$$serializer.INSTANCE, colorScheme3);
                        i10 |= 64;
                        size4 = size5;
                        num5 = num5;
                        break;
                    case 7:
                        background3 = (Background) cVarB.j(descriptor2, 7, BackgroundDeserializer.INSTANCE, background3);
                        i10 |= CipherStorageKeystoreAesGcm.IV.TAG_LENGTH;
                        size4 = size5;
                        num5 = num5;
                        break;
                    case 8:
                        padding6 = (Padding) cVarB.j(descriptor2, 8, Padding$$serializer.INSTANCE, padding6);
                        i10 |= 256;
                        size4 = size5;
                        num5 = num5;
                        break;
                    case Spacing.BLOCK /* 9 */:
                        padding5 = (Padding) cVarB.j(descriptor2, 9, Padding$$serializer.INSTANCE, padding5);
                        i10 |= 512;
                        size4 = size5;
                        num5 = num5;
                        break;
                    case Spacing.BLOCK_END /* 10 */:
                        shape3 = (Shape) cVarB.j(descriptor2, 10, ShapeDeserializer.INSTANCE, shape3);
                        i10 |= 1024;
                        size4 = size5;
                        num5 = num5;
                        break;
                    case Spacing.BLOCK_START /* 11 */:
                        border3 = (Border) cVarB.j(descriptor2, 11, Border$$serializer.INSTANCE, border3);
                        i10 |= CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE;
                        size4 = size5;
                        num5 = num5;
                        break;
                    case 12:
                        shadow3 = (Shadow) cVarB.j(descriptor2, 12, Shadow$$serializer.INSTANCE, shadow3);
                        i10 |= 4096;
                        size4 = size5;
                        num5 = num5;
                        break;
                    case 13:
                        pageControl3 = (CarouselComponent.PageControl) cVarB.j(descriptor2, 13, CarouselComponent$PageControl$$serializer.INSTANCE, pageControl3);
                        i10 |= 8192;
                        size4 = size5;
                        num5 = num5;
                        break;
                    case 14:
                        bool5 = (Boolean) cVarB.j(descriptor2, 14, C2046h.f29720a, bool5);
                        i10 |= 16384;
                        size4 = size5;
                        num5 = num5;
                        break;
                    case SentryLockReason.ANY /* 15 */:
                        autoAdvancePages2 = (CarouselComponent.AutoAdvancePages) cVarB.j(descriptor2, 15, CarouselComponent$AutoAdvancePages$$serializer.INSTANCE, autoAdvancePages2);
                        i10 |= 32768;
                        size4 = size5;
                        num5 = num5;
                        break;
                    default:
                        throw new j(iQ);
                }
            }
            bool = bool6;
            f10 = f12;
            bool2 = bool5;
            autoAdvancePages = autoAdvancePages2;
            shadow = shadow3;
            shape = shape3;
            padding = padding5;
            padding2 = padding6;
            colorScheme = colorScheme3;
            border = border3;
            background = background3;
            num = num6;
            verticalAlignment = verticalAlignment3;
            size = size4;
            num2 = num5;
            pageControl = pageControl3;
        }
        int i11 = i10;
        cVarB.c(descriptor2);
        return new PartialCarouselComponent(i11, bool, num, verticalAlignment, size, num2, f10, colorScheme, background, padding2, padding, shape, border, shadow, pageControl, bool2, autoAdvancePages, (k0) null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, PartialCarouselComponent value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        PartialCarouselComponent.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
