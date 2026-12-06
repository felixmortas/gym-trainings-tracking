package com.revenuecat.purchases.paywalls.components;

import com.facebook.react.uimanager.ViewProps;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.revenuecat.purchases.paywalls.components.properties.Padding;
import com.revenuecat.purchases.paywalls.components.properties.Padding$$serializer;
import com.revenuecat.purchases.paywalls.components.properties.Size;
import com.revenuecat.purchases.paywalls.components.properties.Size$$serializer;
import ic.C;
import ic.C2038b0;
import ic.C2046h;
import ic.H;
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
public final class PartialTimelineComponent$$serializer implements C {
    public static final PartialTimelineComponent$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        PartialTimelineComponent$$serializer partialTimelineComponent$$serializer = new PartialTimelineComponent$$serializer();
        INSTANCE = partialTimelineComponent$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.components.PartialTimelineComponent", partialTimelineComponent$$serializer, 8);
        c2038b0.l(ViewProps.VISIBLE, true);
        c2038b0.l("item_spacing", true);
        c2038b0.l("text_spacing", true);
        c2038b0.l("column_gutter", true);
        c2038b0.l("icon_alignment", true);
        c2038b0.l(RRWebVideoEvent.JsonKeys.SIZE, true);
        c2038b0.l(ViewProps.PADDING, true);
        c2038b0.l(ViewProps.MARGIN, true);
        descriptor = c2038b0;
    }

    private PartialTimelineComponent$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        b bVarP = a.p(C2046h.f29720a);
        H h10 = H.f29665a;
        b bVarP2 = a.p(h10);
        b bVarP3 = a.p(h10);
        b bVarP4 = a.p(h10);
        b bVarP5 = a.p(TimelineIconAlignmentDeserializer.INSTANCE);
        b bVarP6 = a.p(Size$$serializer.INSTANCE);
        Padding$$serializer padding$$serializer = Padding$$serializer.INSTANCE;
        return new b[]{bVarP, bVarP2, bVarP3, bVarP4, bVarP5, bVarP6, a.p(padding$$serializer), a.p(padding$$serializer)};
    }

    @Override // p069ec.a
    public PartialTimelineComponent deserialize(e decoder) {
        int i10;
        Padding padding;
        Padding padding2;
        Size size;
        Boolean bool;
        Integer num;
        Integer num2;
        Integer num3;
        TimelineComponent.IconAlignment iconAlignment;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        int i11 = 7;
        Boolean bool2 = null;
        if (cVarB.o()) {
            Boolean bool3 = (Boolean) cVarB.j(descriptor2, 0, C2046h.f29720a, null);
            H h10 = H.f29665a;
            Integer num4 = (Integer) cVarB.j(descriptor2, 1, h10, null);
            Integer num5 = (Integer) cVarB.j(descriptor2, 2, h10, null);
            Integer num6 = (Integer) cVarB.j(descriptor2, 3, h10, null);
            TimelineComponent.IconAlignment iconAlignment2 = (TimelineComponent.IconAlignment) cVarB.j(descriptor2, 4, TimelineIconAlignmentDeserializer.INSTANCE, null);
            Size size2 = (Size) cVarB.j(descriptor2, 5, Size$$serializer.INSTANCE, null);
            Padding$$serializer padding$$serializer = Padding$$serializer.INSTANCE;
            Padding padding3 = (Padding) cVarB.j(descriptor2, 6, padding$$serializer, null);
            bool = bool3;
            padding = (Padding) cVarB.j(descriptor2, 7, padding$$serializer, null);
            padding2 = padding3;
            size = size2;
            num3 = num6;
            iconAlignment = iconAlignment2;
            num2 = num5;
            num = num4;
            i10 = 255;
        } else {
            boolean z10 = true;
            int i12 = 0;
            Padding padding4 = null;
            Padding padding5 = null;
            Size size3 = null;
            Integer num7 = null;
            Integer num8 = null;
            Integer num9 = null;
            TimelineComponent.IconAlignment iconAlignment3 = null;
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
                        num7 = (Integer) cVarB.j(descriptor2, 1, H.f29665a, num7);
                        i12 |= 2;
                        i11 = 7;
                        break;
                    case 2:
                        num8 = (Integer) cVarB.j(descriptor2, 2, H.f29665a, num8);
                        i12 |= 4;
                        i11 = 7;
                        break;
                    case 3:
                        num9 = (Integer) cVarB.j(descriptor2, 3, H.f29665a, num9);
                        i12 |= 8;
                        i11 = 7;
                        break;
                    case 4:
                        iconAlignment3 = (TimelineComponent.IconAlignment) cVarB.j(descriptor2, 4, TimelineIconAlignmentDeserializer.INSTANCE, iconAlignment3);
                        i12 |= 16;
                        break;
                    case 5:
                        size3 = (Size) cVarB.j(descriptor2, 5, Size$$serializer.INSTANCE, size3);
                        i12 |= 32;
                        break;
                    case 6:
                        padding5 = (Padding) cVarB.j(descriptor2, 6, Padding$$serializer.INSTANCE, padding5);
                        i12 |= 64;
                        break;
                    case 7:
                        padding4 = (Padding) cVarB.j(descriptor2, i11, Padding$$serializer.INSTANCE, padding4);
                        i12 |= CipherStorageKeystoreAesGcm.IV.TAG_LENGTH;
                        break;
                    default:
                        throw new j(iQ);
                }
            }
            i10 = i12;
            padding = padding4;
            padding2 = padding5;
            size = size3;
            bool = bool2;
            num = num7;
            num2 = num8;
            num3 = num9;
            iconAlignment = iconAlignment3;
        }
        cVarB.c(descriptor2);
        return new PartialTimelineComponent(i10, bool, num, num2, num3, iconAlignment, size, padding2, padding, (k0) null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, PartialTimelineComponent value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        PartialTimelineComponent.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
