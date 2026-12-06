package com.revenuecat.purchases.paywalls.components;

import com.facebook.hermes.intl.Constants;
import com.facebook.react.modules.appstate.AppStateModule;
import com.facebook.react.uimanager.Spacing;
import com.facebook.react.uimanager.ViewProps;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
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
import ic.C;
import ic.C2038b0;
import ic.H;
import ic.k0;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.j;
import p083fc.a;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class CarouselComponent$PageControl$$serializer implements C {
    public static final CarouselComponent$PageControl$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        CarouselComponent$PageControl$$serializer carouselComponent$PageControl$$serializer = new CarouselComponent$PageControl$$serializer();
        INSTANCE = carouselComponent$PageControl$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.components.CarouselComponent.PageControl", carouselComponent$PageControl$$serializer, 10);
        c2038b0.l(ViewProps.POSITION, false);
        c2038b0.l("spacing", true);
        c2038b0.l(ViewProps.PADDING, true);
        c2038b0.l(ViewProps.MARGIN, true);
        c2038b0.l("background_color", true);
        c2038b0.l("shape", true);
        c2038b0.l("border", true);
        c2038b0.l("shadow", true);
        c2038b0.l(AppStateModule.APP_STATE_ACTIVE, false);
        c2038b0.l(Constants.COLLATION_DEFAULT, false);
        descriptor = c2038b0;
    }

    private CarouselComponent$PageControl$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        b bVarP = a.p(H.f29665a);
        b bVarP2 = a.p(ColorScheme$$serializer.INSTANCE);
        b bVarP3 = a.p(ShapeDeserializer.INSTANCE);
        b bVarP4 = a.p(Border$$serializer.INSTANCE);
        b bVarP5 = a.p(Shadow$$serializer.INSTANCE);
        Padding$$serializer padding$$serializer = Padding$$serializer.INSTANCE;
        CarouselComponent$PageControl$Indicator$$serializer carouselComponent$PageControl$Indicator$$serializer = CarouselComponent$PageControl$Indicator$$serializer.INSTANCE;
        return new b[]{CarouselPageControlPositionDeserializer.INSTANCE, bVarP, padding$$serializer, padding$$serializer, bVarP2, bVarP3, bVarP4, bVarP5, carouselComponent$PageControl$Indicator$$serializer, carouselComponent$PageControl$Indicator$$serializer};
    }

    @Override // p069ec.a
    public CarouselComponent.PageControl deserialize(e decoder) {
        int i10;
        CarouselComponent.PageControl.Indicator indicator;
        CarouselComponent.PageControl.Indicator indicator2;
        Border border;
        Shadow shadow;
        Shape shape;
        ColorScheme colorScheme;
        Padding padding;
        CarouselComponent.PageControl.Position position;
        Integer num;
        Padding padding2;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        int i11 = 9;
        CarouselComponent.PageControl.Position position2 = null;
        if (cVarB.o()) {
            CarouselComponent.PageControl.Position position3 = (CarouselComponent.PageControl.Position) cVarB.C(descriptor2, 0, CarouselPageControlPositionDeserializer.INSTANCE, null);
            Integer num2 = (Integer) cVarB.j(descriptor2, 1, H.f29665a, null);
            Padding$$serializer padding$$serializer = Padding$$serializer.INSTANCE;
            Padding padding3 = (Padding) cVarB.C(descriptor2, 2, padding$$serializer, null);
            Padding padding4 = (Padding) cVarB.C(descriptor2, 3, padding$$serializer, null);
            ColorScheme colorScheme2 = (ColorScheme) cVarB.j(descriptor2, 4, ColorScheme$$serializer.INSTANCE, null);
            Shape shape2 = (Shape) cVarB.j(descriptor2, 5, ShapeDeserializer.INSTANCE, null);
            Border border2 = (Border) cVarB.j(descriptor2, 6, Border$$serializer.INSTANCE, null);
            Shadow shadow2 = (Shadow) cVarB.j(descriptor2, 7, Shadow$$serializer.INSTANCE, null);
            CarouselComponent$PageControl$Indicator$$serializer carouselComponent$PageControl$Indicator$$serializer = CarouselComponent$PageControl$Indicator$$serializer.INSTANCE;
            CarouselComponent.PageControl.Indicator indicator3 = (CarouselComponent.PageControl.Indicator) cVarB.C(descriptor2, 8, carouselComponent$PageControl$Indicator$$serializer, null);
            position = position3;
            indicator = (CarouselComponent.PageControl.Indicator) cVarB.C(descriptor2, 9, carouselComponent$PageControl$Indicator$$serializer, null);
            shadow = shadow2;
            border = border2;
            shape = shape2;
            padding = padding4;
            indicator2 = indicator3;
            colorScheme = colorScheme2;
            padding2 = padding3;
            num = num2;
            i10 = 1023;
        } else {
            boolean z10 = true;
            int i12 = 0;
            CarouselComponent.PageControl.Indicator indicator4 = null;
            CarouselComponent.PageControl.Indicator indicator5 = null;
            Border border3 = null;
            Shadow shadow3 = null;
            Shape shape3 = null;
            ColorScheme colorScheme3 = null;
            Padding padding5 = null;
            Integer num3 = null;
            Padding padding6 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                switch (iQ) {
                    case -1:
                        z10 = false;
                        i11 = 9;
                        break;
                    case 0:
                        position2 = (CarouselComponent.PageControl.Position) cVarB.C(descriptor2, 0, CarouselPageControlPositionDeserializer.INSTANCE, position2);
                        i12 |= 1;
                        i11 = 9;
                        break;
                    case 1:
                        num3 = (Integer) cVarB.j(descriptor2, 1, H.f29665a, num3);
                        i12 |= 2;
                        i11 = 9;
                        break;
                    case 2:
                        padding6 = (Padding) cVarB.C(descriptor2, 2, Padding$$serializer.INSTANCE, padding6);
                        i12 |= 4;
                        i11 = 9;
                        break;
                    case 3:
                        padding5 = (Padding) cVarB.C(descriptor2, 3, Padding$$serializer.INSTANCE, padding5);
                        i12 |= 8;
                        i11 = 9;
                        break;
                    case 4:
                        colorScheme3 = (ColorScheme) cVarB.j(descriptor2, 4, ColorScheme$$serializer.INSTANCE, colorScheme3);
                        i12 |= 16;
                        i11 = 9;
                        break;
                    case 5:
                        shape3 = (Shape) cVarB.j(descriptor2, 5, ShapeDeserializer.INSTANCE, shape3);
                        i12 |= 32;
                        i11 = 9;
                        break;
                    case 6:
                        border3 = (Border) cVarB.j(descriptor2, 6, Border$$serializer.INSTANCE, border3);
                        i12 |= 64;
                        i11 = 9;
                        break;
                    case 7:
                        shadow3 = (Shadow) cVarB.j(descriptor2, 7, Shadow$$serializer.INSTANCE, shadow3);
                        i12 |= CipherStorageKeystoreAesGcm.IV.TAG_LENGTH;
                        i11 = 9;
                        break;
                    case 8:
                        indicator5 = (CarouselComponent.PageControl.Indicator) cVarB.C(descriptor2, 8, CarouselComponent$PageControl$Indicator$$serializer.INSTANCE, indicator5);
                        i12 |= 256;
                        break;
                    case Spacing.BLOCK /* 9 */:
                        indicator4 = (CarouselComponent.PageControl.Indicator) cVarB.C(descriptor2, i11, CarouselComponent$PageControl$Indicator$$serializer.INSTANCE, indicator4);
                        i12 |= 512;
                        break;
                    default:
                        throw new j(iQ);
                }
            }
            i10 = i12;
            indicator = indicator4;
            indicator2 = indicator5;
            border = border3;
            shadow = shadow3;
            shape = shape3;
            colorScheme = colorScheme3;
            padding = padding5;
            position = position2;
            num = num3;
            padding2 = padding6;
        }
        cVarB.c(descriptor2);
        return new CarouselComponent.PageControl(i10, position, num, padding2, padding, colorScheme, shape, border, shadow, indicator2, indicator, (k0) null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, CarouselComponent.PageControl value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        CarouselComponent.PageControl.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
