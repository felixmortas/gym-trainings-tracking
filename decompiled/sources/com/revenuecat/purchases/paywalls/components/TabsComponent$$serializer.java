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
public final class TabsComponent$$serializer implements C {
    public static final TabsComponent$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        TabsComponent$$serializer tabsComponent$$serializer = new TabsComponent$$serializer();
        INSTANCE = tabsComponent$$serializer;
        C2038b0 c2038b0 = new C2038b0("tabs", tabsComponent$$serializer, 13);
        c2038b0.l(ViewProps.VISIBLE, true);
        c2038b0.l(RRWebVideoEvent.JsonKeys.SIZE, true);
        c2038b0.l(ViewProps.PADDING, true);
        c2038b0.l(ViewProps.MARGIN, true);
        c2038b0.l("background_color", true);
        c2038b0.l(AppStateModule.APP_STATE_BACKGROUND, true);
        c2038b0.l("shape", true);
        c2038b0.l("border", true);
        c2038b0.l("shadow", true);
        c2038b0.l("control", false);
        c2038b0.l("tabs", false);
        c2038b0.l("default_tab_id", true);
        c2038b0.l("overrides", true);
        descriptor = c2038b0;
    }

    private TabsComponent$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        b[] bVarArr = TabsComponent.$childSerializers;
        b bVarP = a.p(C2046h.f29720a);
        b bVarP2 = a.p(ColorScheme$$serializer.INSTANCE);
        b bVarP3 = a.p(BackgroundDeserializer.INSTANCE);
        b bVarP4 = a.p(ShapeDeserializer.INSTANCE);
        b bVarP5 = a.p(Border$$serializer.INSTANCE);
        b bVarP6 = a.p(Shadow$$serializer.INSTANCE);
        b bVar = bVarArr[9];
        b bVar2 = bVarArr[10];
        b bVarP7 = a.p(o0.f29743a);
        b bVar3 = bVarArr[12];
        Padding$$serializer padding$$serializer = Padding$$serializer.INSTANCE;
        return new b[]{bVarP, Size$$serializer.INSTANCE, padding$$serializer, padding$$serializer, bVarP2, bVarP3, bVarP4, bVarP5, bVarP6, bVar, bVar2, bVarP7, bVar3};
    }

    @Override // p069ec.a
    public TabsComponent deserialize(e decoder) {
        int i10;
        Boolean bool;
        Size size;
        TabsComponent.TabControl tabControl;
        Shadow shadow;
        Border border;
        Background background;
        List list;
        Shape shape;
        ColorScheme colorScheme;
        String str;
        Padding padding;
        List list2;
        Padding padding2;
        int i11;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        b[] bVarArr = TabsComponent.$childSerializers;
        Boolean bool2 = null;
        if (cVarB.o()) {
            Boolean bool3 = (Boolean) cVarB.j(descriptor2, 0, C2046h.f29720a, null);
            Size size2 = (Size) cVarB.C(descriptor2, 1, Size$$serializer.INSTANCE, null);
            Padding$$serializer padding$$serializer = Padding$$serializer.INSTANCE;
            Padding padding3 = (Padding) cVarB.C(descriptor2, 2, padding$$serializer, null);
            Padding padding4 = (Padding) cVarB.C(descriptor2, 3, padding$$serializer, null);
            ColorScheme colorScheme2 = (ColorScheme) cVarB.j(descriptor2, 4, ColorScheme$$serializer.INSTANCE, null);
            Background background2 = (Background) cVarB.j(descriptor2, 5, BackgroundDeserializer.INSTANCE, null);
            Shape shape2 = (Shape) cVarB.j(descriptor2, 6, ShapeDeserializer.INSTANCE, null);
            Border border2 = (Border) cVarB.j(descriptor2, 7, Border$$serializer.INSTANCE, null);
            Shadow shadow2 = (Shadow) cVarB.j(descriptor2, 8, Shadow$$serializer.INSTANCE, null);
            TabsComponent.TabControl tabControl2 = (TabsComponent.TabControl) cVarB.C(descriptor2, 9, bVarArr[9], null);
            List list3 = (List) cVarB.C(descriptor2, 10, bVarArr[10], null);
            i10 = 8191;
            str = (String) cVarB.j(descriptor2, 11, o0.f29743a, null);
            bool = bool3;
            list2 = (List) cVarB.C(descriptor2, 12, bVarArr[12], null);
            border = border2;
            shape = shape2;
            background = background2;
            padding = padding4;
            shadow = shadow2;
            colorScheme = colorScheme2;
            padding2 = padding3;
            list = list3;
            tabControl = tabControl2;
            size = size2;
        } else {
            int i12 = 12;
            int i13 = 0;
            Padding padding5 = null;
            Size size3 = null;
            TabsComponent.TabControl tabControl3 = null;
            Shadow shadow3 = null;
            Border border3 = null;
            Background background3 = null;
            List list4 = null;
            Shape shape3 = null;
            ColorScheme colorScheme3 = null;
            int i14 = 10;
            int i15 = 9;
            boolean z10 = true;
            List list5 = null;
            String str2 = null;
            Padding padding6 = null;
            while (z10) {
                int i16 = i12;
                int iQ = cVarB.q(descriptor2);
                switch (iQ) {
                    case -1:
                        z10 = false;
                        list5 = list5;
                        padding5 = padding5;
                        i15 = 9;
                        i14 = 10;
                        i13 = i13;
                        i12 = 12;
                        break;
                    case 0:
                        Padding padding7 = padding5;
                        bool2 = (Boolean) cVarB.j(descriptor2, 0, C2046h.f29720a, bool2);
                        list5 = list5;
                        i12 = 12;
                        i15 = 9;
                        i14 = 10;
                        i13 |= 1;
                        padding5 = padding7;
                        break;
                    case 1:
                        size3 = (Size) cVarB.C(descriptor2, 1, Size$$serializer.INSTANCE, size3);
                        i11 = i13 | 2;
                        list5 = list5;
                        i12 = 12;
                        i15 = 9;
                        i14 = 10;
                        i13 = i11;
                        bool2 = bool2;
                        break;
                    case 2:
                        padding5 = (Padding) cVarB.C(descriptor2, 2, Padding$$serializer.INSTANCE, padding5);
                        i11 = i13 | 4;
                        list5 = list5;
                        i12 = 12;
                        i15 = 9;
                        i14 = 10;
                        i13 = i11;
                        bool2 = bool2;
                        break;
                    case 3:
                        padding6 = (Padding) cVarB.C(descriptor2, 3, Padding$$serializer.INSTANCE, padding6);
                        i11 = i13 | 8;
                        list5 = list5;
                        i12 = 12;
                        i15 = 9;
                        i14 = 10;
                        i13 = i11;
                        bool2 = bool2;
                        break;
                    case 4:
                        colorScheme3 = (ColorScheme) cVarB.j(descriptor2, 4, ColorScheme$$serializer.INSTANCE, colorScheme3);
                        i11 = i13 | 16;
                        list5 = list5;
                        i12 = 12;
                        i15 = 9;
                        i14 = 10;
                        i13 = i11;
                        bool2 = bool2;
                        break;
                    case 5:
                        background3 = (Background) cVarB.j(descriptor2, 5, BackgroundDeserializer.INSTANCE, background3);
                        i11 = i13 | 32;
                        list5 = list5;
                        i12 = 12;
                        i15 = 9;
                        i14 = 10;
                        i13 = i11;
                        bool2 = bool2;
                        break;
                    case 6:
                        shape3 = (Shape) cVarB.j(descriptor2, 6, ShapeDeserializer.INSTANCE, shape3);
                        i11 = i13 | 64;
                        list5 = list5;
                        i12 = 12;
                        i15 = 9;
                        i14 = 10;
                        i13 = i11;
                        bool2 = bool2;
                        break;
                    case 7:
                        border3 = (Border) cVarB.j(descriptor2, 7, Border$$serializer.INSTANCE, border3);
                        i11 = i13 | CipherStorageKeystoreAesGcm.IV.TAG_LENGTH;
                        list5 = list5;
                        i12 = 12;
                        i15 = 9;
                        i14 = 10;
                        i13 = i11;
                        bool2 = bool2;
                        break;
                    case 8:
                        shadow3 = (Shadow) cVarB.j(descriptor2, 8, Shadow$$serializer.INSTANCE, shadow3);
                        i11 = i13 | 256;
                        list5 = list5;
                        i12 = 12;
                        i15 = 9;
                        i14 = 10;
                        i13 = i11;
                        bool2 = bool2;
                        break;
                    case Spacing.BLOCK /* 9 */:
                        bool2 = bool2;
                        int i17 = i13;
                        tabControl3 = (TabsComponent.TabControl) cVarB.C(descriptor2, i15, bVarArr[i15], tabControl3);
                        i11 = i17 | 512;
                        list5 = list5;
                        i12 = 12;
                        i14 = 10;
                        i13 = i11;
                        bool2 = bool2;
                        break;
                    case Spacing.BLOCK_END /* 10 */:
                        list4 = (List) cVarB.C(descriptor2, i14, bVarArr[i14], list4);
                        i11 = i13 | 1024;
                        list5 = list5;
                        i12 = 12;
                        i13 = i11;
                        bool2 = bool2;
                        break;
                    case Spacing.BLOCK_START /* 11 */:
                        str2 = (String) cVarB.j(descriptor2, 11, o0.f29743a, str2);
                        i11 = i13 | CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE;
                        list5 = list5;
                        i12 = 12;
                        i13 = i11;
                        bool2 = bool2;
                        break;
                    case 12:
                        bool2 = bool2;
                        list5 = (List) cVarB.C(descriptor2, i16, bVarArr[i16], list5);
                        i13 |= 4096;
                        i12 = i16;
                        bool2 = bool2;
                        break;
                    default:
                        throw new j(iQ);
                }
            }
            i10 = i13;
            bool = bool2;
            size = size3;
            tabControl = tabControl3;
            shadow = shadow3;
            border = border3;
            background = background3;
            list = list4;
            shape = shape3;
            colorScheme = colorScheme3;
            str = str2;
            padding = padding6;
            list2 = list5;
            padding2 = padding5;
        }
        int i18 = i10;
        cVarB.c(descriptor2);
        return new TabsComponent(i18, bool, size, padding2, padding, colorScheme, background, shape, border, shadow, tabControl, list, str, list2, (k0) null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, TabsComponent value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        TabsComponent.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
