package com.revenuecat.purchases.paywalls.components;

import com.facebook.react.modules.appstate.AppStateModule;
import com.facebook.react.uimanager.ViewProps;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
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
public final class PartialTabsComponent$$serializer implements C {
    public static final PartialTabsComponent$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        PartialTabsComponent$$serializer partialTabsComponent$$serializer = new PartialTabsComponent$$serializer();
        INSTANCE = partialTabsComponent$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.components.PartialTabsComponent", partialTabsComponent$$serializer, 9);
        c2038b0.l(ViewProps.VISIBLE, true);
        c2038b0.l(RRWebVideoEvent.JsonKeys.SIZE, true);
        c2038b0.l(ViewProps.PADDING, true);
        c2038b0.l(ViewProps.MARGIN, true);
        c2038b0.l("background_color", true);
        c2038b0.l(AppStateModule.APP_STATE_BACKGROUND, true);
        c2038b0.l("shape", true);
        c2038b0.l("border", true);
        c2038b0.l("shadow", true);
        descriptor = c2038b0;
    }

    private PartialTabsComponent$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        b bVarP = a.p(C2046h.f29720a);
        b bVarP2 = a.p(Size$$serializer.INSTANCE);
        Padding$$serializer padding$$serializer = Padding$$serializer.INSTANCE;
        return new b[]{bVarP, bVarP2, a.p(padding$$serializer), a.p(padding$$serializer), a.p(ColorScheme$$serializer.INSTANCE), a.p(BackgroundDeserializer.INSTANCE), a.p(ShapeDeserializer.INSTANCE), a.p(Border$$serializer.INSTANCE), a.p(Shadow$$serializer.INSTANCE)};
    }

    @Override // p069ec.a
    public PartialTabsComponent deserialize(e decoder) {
        int i10;
        Border border;
        Shadow shadow;
        Shape shape;
        Background background;
        ColorScheme colorScheme;
        Boolean bool;
        Size size;
        Padding padding;
        Padding padding2;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        int i11 = 7;
        Boolean bool2 = null;
        if (cVarB.o()) {
            Boolean bool3 = (Boolean) cVarB.j(descriptor2, 0, C2046h.f29720a, null);
            Size size2 = (Size) cVarB.j(descriptor2, 1, Size$$serializer.INSTANCE, null);
            Padding$$serializer padding$$serializer = Padding$$serializer.INSTANCE;
            Padding padding3 = (Padding) cVarB.j(descriptor2, 2, padding$$serializer, null);
            Padding padding4 = (Padding) cVarB.j(descriptor2, 3, padding$$serializer, null);
            ColorScheme colorScheme2 = (ColorScheme) cVarB.j(descriptor2, 4, ColorScheme$$serializer.INSTANCE, null);
            Background background2 = (Background) cVarB.j(descriptor2, 5, BackgroundDeserializer.INSTANCE, null);
            Shape shape2 = (Shape) cVarB.j(descriptor2, 6, ShapeDeserializer.INSTANCE, null);
            bool = bool3;
            border = (Border) cVarB.j(descriptor2, 7, Border$$serializer.INSTANCE, null);
            shape = shape2;
            background = background2;
            padding2 = padding4;
            shadow = (Shadow) cVarB.j(descriptor2, 8, Shadow$$serializer.INSTANCE, null);
            colorScheme = colorScheme2;
            padding = padding3;
            size = size2;
            i10 = 511;
        } else {
            boolean z10 = true;
            int i12 = 0;
            Border border2 = null;
            Shadow shadow2 = null;
            Shape shape3 = null;
            Background background3 = null;
            ColorScheme colorScheme3 = null;
            Size size3 = null;
            Padding padding5 = null;
            Padding padding6 = null;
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
                        size3 = (Size) cVarB.j(descriptor2, 1, Size$$serializer.INSTANCE, size3);
                        i12 |= 2;
                        i11 = 7;
                        break;
                    case 2:
                        padding5 = (Padding) cVarB.j(descriptor2, 2, Padding$$serializer.INSTANCE, padding5);
                        i12 |= 4;
                        i11 = 7;
                        break;
                    case 3:
                        padding6 = (Padding) cVarB.j(descriptor2, 3, Padding$$serializer.INSTANCE, padding6);
                        i12 |= 8;
                        i11 = 7;
                        break;
                    case 4:
                        colorScheme3 = (ColorScheme) cVarB.j(descriptor2, 4, ColorScheme$$serializer.INSTANCE, colorScheme3);
                        i12 |= 16;
                        i11 = 7;
                        break;
                    case 5:
                        background3 = (Background) cVarB.j(descriptor2, 5, BackgroundDeserializer.INSTANCE, background3);
                        i12 |= 32;
                        i11 = 7;
                        break;
                    case 6:
                        shape3 = (Shape) cVarB.j(descriptor2, 6, ShapeDeserializer.INSTANCE, shape3);
                        i12 |= 64;
                        break;
                    case 7:
                        border2 = (Border) cVarB.j(descriptor2, i11, Border$$serializer.INSTANCE, border2);
                        i12 |= CipherStorageKeystoreAesGcm.IV.TAG_LENGTH;
                        break;
                    case 8:
                        shadow2 = (Shadow) cVarB.j(descriptor2, 8, Shadow$$serializer.INSTANCE, shadow2);
                        i12 |= 256;
                        break;
                    default:
                        throw new j(iQ);
                }
            }
            i10 = i12;
            border = border2;
            shadow = shadow2;
            shape = shape3;
            background = background3;
            colorScheme = colorScheme3;
            bool = bool2;
            size = size3;
            padding = padding5;
            padding2 = padding6;
        }
        cVarB.c(descriptor2);
        return new PartialTabsComponent(i10, bool, size, padding, padding2, colorScheme, background, shape, border, shadow, (k0) null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, PartialTabsComponent value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        PartialTabsComponent.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
