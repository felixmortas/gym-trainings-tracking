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
public final class CarouselComponent$$serializer implements C {
    public static final CarouselComponent$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        CarouselComponent$$serializer carouselComponent$$serializer = new CarouselComponent$$serializer();
        INSTANCE = carouselComponent$$serializer;
        C2038b0 c2038b0 = new C2038b0("carousel", carouselComponent$$serializer, 18);
        c2038b0.l("pages", false);
        c2038b0.l(ViewProps.VISIBLE, true);
        c2038b0.l("initial_page_index", true);
        c2038b0.l("page_alignment", false);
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
        c2038b0.l("overrides", true);
        descriptor = c2038b0;
    }

    private CarouselComponent$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        b[] bVarArr = CarouselComponent.$childSerializers;
        b bVar = bVarArr[0];
        C2046h c2046h = C2046h.f29720a;
        b bVarP = a.p(c2046h);
        H h10 = H.f29665a;
        b bVarP2 = a.p(h10);
        b bVarP3 = a.p(h10);
        b bVarP4 = a.p(B.f29653a);
        b bVarP5 = a.p(ColorScheme$$serializer.INSTANCE);
        b bVarP6 = a.p(BackgroundDeserializer.INSTANCE);
        b bVarP7 = a.p(ShapeDeserializer.INSTANCE);
        b bVarP8 = a.p(Border$$serializer.INSTANCE);
        b bVarP9 = a.p(Shadow$$serializer.INSTANCE);
        b bVarP10 = a.p(CarouselComponent$PageControl$$serializer.INSTANCE);
        b bVarP11 = a.p(c2046h);
        b bVarP12 = a.p(CarouselComponent$AutoAdvancePages$$serializer.INSTANCE);
        b bVar2 = bVarArr[17];
        Padding$$serializer padding$$serializer = Padding$$serializer.INSTANCE;
        return new b[]{bVar, bVarP, bVarP2, VerticalAlignmentDeserializer.INSTANCE, Size$$serializer.INSTANCE, bVarP3, bVarP4, bVarP5, bVarP6, padding$$serializer, padding$$serializer, bVarP7, bVarP8, bVarP9, bVarP10, bVarP11, bVarP12, bVar2};
    }

    @Override // p069ec.a
    public CarouselComponent deserialize(e decoder) {
        Background background;
        int i10;
        List list;
        ColorScheme colorScheme;
        Integer num;
        Size size;
        Border border;
        Integer num2;
        Padding padding;
        Padding padding2;
        Float f10;
        Shape shape;
        CarouselComponent.AutoAdvancePages autoAdvancePages;
        Boolean bool;
        CarouselComponent.PageControl pageControl;
        Boolean bool2;
        Shadow shadow;
        VerticalAlignment verticalAlignment;
        List list2;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        b[] bVarArr = CarouselComponent.$childSerializers;
        if (cVarB.o()) {
            List list3 = (List) cVarB.C(descriptor2, 0, bVarArr[0], null);
            C2046h c2046h = C2046h.f29720a;
            Boolean bool3 = (Boolean) cVarB.j(descriptor2, 1, c2046h, null);
            H h10 = H.f29665a;
            Integer num3 = (Integer) cVarB.j(descriptor2, 2, h10, null);
            VerticalAlignment verticalAlignment2 = (VerticalAlignment) cVarB.C(descriptor2, 3, VerticalAlignmentDeserializer.INSTANCE, null);
            Size size2 = (Size) cVarB.C(descriptor2, 4, Size$$serializer.INSTANCE, null);
            Integer num4 = (Integer) cVarB.j(descriptor2, 5, h10, null);
            Float f11 = (Float) cVarB.j(descriptor2, 6, B.f29653a, null);
            ColorScheme colorScheme2 = (ColorScheme) cVarB.j(descriptor2, 7, ColorScheme$$serializer.INSTANCE, null);
            background = (Background) cVarB.j(descriptor2, 8, BackgroundDeserializer.INSTANCE, null);
            Padding$$serializer padding$$serializer = Padding$$serializer.INSTANCE;
            Padding padding3 = (Padding) cVarB.C(descriptor2, 9, padding$$serializer, null);
            Padding padding4 = (Padding) cVarB.C(descriptor2, 10, padding$$serializer, null);
            Shape shape2 = (Shape) cVarB.j(descriptor2, 11, ShapeDeserializer.INSTANCE, null);
            Border border2 = (Border) cVarB.j(descriptor2, 12, Border$$serializer.INSTANCE, null);
            Shadow shadow2 = (Shadow) cVarB.j(descriptor2, 13, Shadow$$serializer.INSTANCE, null);
            CarouselComponent.PageControl pageControl2 = (CarouselComponent.PageControl) cVarB.j(descriptor2, 14, CarouselComponent$PageControl$$serializer.INSTANCE, null);
            i10 = 262143;
            bool = (Boolean) cVarB.j(descriptor2, 15, c2046h, null);
            autoAdvancePages = (CarouselComponent.AutoAdvancePages) cVarB.j(descriptor2, 16, CarouselComponent$AutoAdvancePages$$serializer.INSTANCE, null);
            list = list3;
            size = size2;
            num2 = num3;
            bool2 = bool3;
            list2 = (List) cVarB.C(descriptor2, 17, bVarArr[17], null);
            num = num4;
            verticalAlignment = verticalAlignment2;
            colorScheme = colorScheme2;
            f10 = f11;
            padding2 = padding3;
            pageControl = pageControl2;
            shadow = shadow2;
            border = border2;
            shape = shape2;
            padding = padding4;
        } else {
            int i11 = 17;
            int i12 = 0;
            int i13 = 1;
            List list4 = null;
            ColorScheme colorScheme3 = null;
            Integer num5 = null;
            Size size3 = null;
            Boolean bool4 = null;
            Integer num6 = null;
            Padding padding5 = null;
            Padding padding6 = null;
            background = null;
            Float f12 = null;
            Shape shape3 = null;
            Border border3 = null;
            Shadow shadow3 = null;
            CarouselComponent.PageControl pageControl3 = null;
            Boolean bool5 = null;
            CarouselComponent.AutoAdvancePages autoAdvancePages2 = null;
            List list5 = null;
            i10 = 0;
            VerticalAlignment verticalAlignment3 = null;
            while (i13 != 0) {
                int i14 = i11;
                int iQ = cVarB.q(descriptor2);
                switch (iQ) {
                    case -1:
                        i13 = i12;
                        bool4 = bool4;
                        verticalAlignment3 = verticalAlignment3;
                        i11 = 17;
                        i12 = i13;
                        autoAdvancePages2 = autoAdvancePages2;
                        break;
                    case 0:
                        int i15 = i12;
                        list5 = (List) cVarB.C(descriptor2, i15, bVarArr[i12], list5);
                        i10 |= 1;
                        bool4 = bool4;
                        verticalAlignment3 = verticalAlignment3;
                        i11 = 17;
                        i12 = i15;
                        autoAdvancePages2 = autoAdvancePages2;
                        break;
                    case 1:
                        VerticalAlignment verticalAlignment4 = verticalAlignment3;
                        i10 |= 2;
                        list4 = list4;
                        i11 = 17;
                        bool4 = (Boolean) cVarB.j(descriptor2, 1, C2046h.f29720a, bool4);
                        autoAdvancePages2 = autoAdvancePages2;
                        verticalAlignment3 = verticalAlignment4;
                        break;
                    case 2:
                        autoAdvancePages2 = autoAdvancePages2;
                        num6 = (Integer) cVarB.j(descriptor2, 2, H.f29665a, num6);
                        i10 |= 4;
                        bool4 = bool4;
                        i11 = 17;
                        autoAdvancePages2 = autoAdvancePages2;
                        break;
                    case 3:
                        autoAdvancePages2 = autoAdvancePages2;
                        verticalAlignment3 = (VerticalAlignment) cVarB.C(descriptor2, 3, VerticalAlignmentDeserializer.INSTANCE, verticalAlignment3);
                        i10 |= 8;
                        bool4 = bool4;
                        i11 = 17;
                        autoAdvancePages2 = autoAdvancePages2;
                        break;
                    case 4:
                        autoAdvancePages2 = autoAdvancePages2;
                        size3 = (Size) cVarB.C(descriptor2, 4, Size$$serializer.INSTANCE, size3);
                        i10 |= 16;
                        bool4 = bool4;
                        i11 = 17;
                        autoAdvancePages2 = autoAdvancePages2;
                        break;
                    case 5:
                        autoAdvancePages2 = autoAdvancePages2;
                        num5 = (Integer) cVarB.j(descriptor2, 5, H.f29665a, num5);
                        i10 |= 32;
                        bool4 = bool4;
                        i11 = 17;
                        autoAdvancePages2 = autoAdvancePages2;
                        break;
                    case 6:
                        autoAdvancePages2 = autoAdvancePages2;
                        f12 = (Float) cVarB.j(descriptor2, 6, B.f29653a, f12);
                        i10 |= 64;
                        bool4 = bool4;
                        i11 = 17;
                        autoAdvancePages2 = autoAdvancePages2;
                        break;
                    case 7:
                        autoAdvancePages2 = autoAdvancePages2;
                        colorScheme3 = (ColorScheme) cVarB.j(descriptor2, 7, ColorScheme$$serializer.INSTANCE, colorScheme3);
                        i10 |= CipherStorageKeystoreAesGcm.IV.TAG_LENGTH;
                        bool4 = bool4;
                        i11 = 17;
                        autoAdvancePages2 = autoAdvancePages2;
                        break;
                    case 8:
                        autoAdvancePages2 = autoAdvancePages2;
                        background = (Background) cVarB.j(descriptor2, 8, BackgroundDeserializer.INSTANCE, background);
                        i10 |= 256;
                        bool4 = bool4;
                        i11 = 17;
                        autoAdvancePages2 = autoAdvancePages2;
                        break;
                    case Spacing.BLOCK /* 9 */:
                        autoAdvancePages2 = autoAdvancePages2;
                        padding6 = (Padding) cVarB.C(descriptor2, 9, Padding$$serializer.INSTANCE, padding6);
                        i10 |= 512;
                        bool4 = bool4;
                        i11 = 17;
                        autoAdvancePages2 = autoAdvancePages2;
                        break;
                    case Spacing.BLOCK_END /* 10 */:
                        autoAdvancePages2 = autoAdvancePages2;
                        padding5 = (Padding) cVarB.C(descriptor2, 10, Padding$$serializer.INSTANCE, padding5);
                        i10 |= 1024;
                        bool4 = bool4;
                        i11 = 17;
                        autoAdvancePages2 = autoAdvancePages2;
                        break;
                    case Spacing.BLOCK_START /* 11 */:
                        autoAdvancePages2 = autoAdvancePages2;
                        shape3 = (Shape) cVarB.j(descriptor2, 11, ShapeDeserializer.INSTANCE, shape3);
                        i10 |= CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE;
                        bool4 = bool4;
                        i11 = 17;
                        autoAdvancePages2 = autoAdvancePages2;
                        break;
                    case 12:
                        autoAdvancePages2 = autoAdvancePages2;
                        border3 = (Border) cVarB.j(descriptor2, 12, Border$$serializer.INSTANCE, border3);
                        i10 |= 4096;
                        shadow3 = shadow3;
                        bool4 = bool4;
                        i11 = 17;
                        autoAdvancePages2 = autoAdvancePages2;
                        break;
                    case 13:
                        autoAdvancePages2 = autoAdvancePages2;
                        shadow3 = (Shadow) cVarB.j(descriptor2, 13, Shadow$$serializer.INSTANCE, shadow3);
                        i10 |= 8192;
                        pageControl3 = pageControl3;
                        bool4 = bool4;
                        i11 = 17;
                        autoAdvancePages2 = autoAdvancePages2;
                        break;
                    case 14:
                        autoAdvancePages2 = autoAdvancePages2;
                        pageControl3 = (CarouselComponent.PageControl) cVarB.j(descriptor2, 14, CarouselComponent$PageControl$$serializer.INSTANCE, pageControl3);
                        i10 |= 16384;
                        bool5 = bool5;
                        bool4 = bool4;
                        i11 = 17;
                        autoAdvancePages2 = autoAdvancePages2;
                        break;
                    case SentryLockReason.ANY /* 15 */:
                        autoAdvancePages2 = autoAdvancePages2;
                        bool5 = (Boolean) cVarB.j(descriptor2, 15, C2046h.f29720a, bool5);
                        i10 |= 32768;
                        bool4 = bool4;
                        i11 = 17;
                        autoAdvancePages2 = autoAdvancePages2;
                        break;
                    case 16:
                        i10 |= 65536;
                        list4 = list4;
                        bool4 = bool4;
                        autoAdvancePages2 = (CarouselComponent.AutoAdvancePages) cVarB.j(descriptor2, 16, CarouselComponent$AutoAdvancePages$$serializer.INSTANCE, autoAdvancePages2);
                        i11 = 17;
                        break;
                    case 17:
                        list4 = (List) cVarB.C(descriptor2, i14, bVarArr[i14], list4);
                        i10 |= 131072;
                        i11 = i14;
                        bool4 = bool4;
                        break;
                    default:
                        throw new j(iQ);
                }
            }
            list = list5;
            colorScheme = colorScheme3;
            num = num5;
            size = size3;
            border = border3;
            num2 = num6;
            padding = padding5;
            padding2 = padding6;
            f10 = f12;
            shape = shape3;
            autoAdvancePages = autoAdvancePages2;
            bool = bool5;
            pageControl = pageControl3;
            bool2 = bool4;
            shadow = shadow3;
            verticalAlignment = verticalAlignment3;
            list2 = list4;
        }
        int i16 = i10;
        Background background2 = background;
        cVarB.c(descriptor2);
        return new CarouselComponent(i16, list, bool2, num2, verticalAlignment, size, num, f10, colorScheme, background2, padding2, padding, shape, border, shadow, pageControl, bool, autoAdvancePages, list2, (k0) null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, CarouselComponent value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        CarouselComponent.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
