package com.revenuecat.purchases.paywalls.components;

import com.facebook.react.uimanager.Spacing;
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
public final class TimelineComponent$$serializer implements C {
    public static final TimelineComponent$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        TimelineComponent$$serializer timelineComponent$$serializer = new TimelineComponent$$serializer();
        INSTANCE = timelineComponent$$serializer;
        C2038b0 c2038b0 = new C2038b0("timeline", timelineComponent$$serializer, 10);
        c2038b0.l("item_spacing", false);
        c2038b0.l("text_spacing", false);
        c2038b0.l("column_gutter", false);
        c2038b0.l("icon_alignment", false);
        c2038b0.l(ViewProps.VISIBLE, true);
        c2038b0.l(RRWebVideoEvent.JsonKeys.SIZE, true);
        c2038b0.l(ViewProps.PADDING, true);
        c2038b0.l(ViewProps.MARGIN, true);
        c2038b0.l("items", true);
        c2038b0.l("overrides", true);
        descriptor = c2038b0;
    }

    private TimelineComponent$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        b[] bVarArr = TimelineComponent.$childSerializers;
        b bVarP = a.p(C2046h.f29720a);
        b bVar = bVarArr[8];
        b bVar2 = bVarArr[9];
        H h10 = H.f29665a;
        Padding$$serializer padding$$serializer = Padding$$serializer.INSTANCE;
        return new b[]{h10, h10, h10, TimelineIconAlignmentDeserializer.INSTANCE, bVarP, Size$$serializer.INSTANCE, padding$$serializer, padding$$serializer, bVar, bVar2};
    }

    @Override // p069ec.a
    public TimelineComponent deserialize(e decoder) {
        int iF;
        List list;
        List list2;
        Padding padding;
        Padding padding2;
        Size size;
        Boolean bool;
        TimelineComponent.IconAlignment iconAlignment;
        int i10;
        int i11;
        int i12;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        b[] bVarArr = TimelineComponent.$childSerializers;
        int i13 = 9;
        if (cVarB.o()) {
            iF = cVarB.F(descriptor2, 0);
            int iF2 = cVarB.F(descriptor2, 1);
            int iF3 = cVarB.F(descriptor2, 2);
            TimelineComponent.IconAlignment iconAlignment2 = (TimelineComponent.IconAlignment) cVarB.C(descriptor2, 3, TimelineIconAlignmentDeserializer.INSTANCE, null);
            Boolean bool2 = (Boolean) cVarB.j(descriptor2, 4, C2046h.f29720a, null);
            Size size2 = (Size) cVarB.C(descriptor2, 5, Size$$serializer.INSTANCE, null);
            Padding$$serializer padding$$serializer = Padding$$serializer.INSTANCE;
            Padding padding3 = (Padding) cVarB.C(descriptor2, 6, padding$$serializer, null);
            Padding padding4 = (Padding) cVarB.C(descriptor2, 7, padding$$serializer, null);
            List list3 = (List) cVarB.C(descriptor2, 8, bVarArr[8], null);
            list = (List) cVarB.C(descriptor2, 9, bVarArr[9], null);
            padding2 = padding4;
            padding = padding3;
            size = size2;
            iconAlignment = iconAlignment2;
            bool = bool2;
            i10 = iF3;
            i11 = 1023;
            list2 = list3;
            i12 = iF2;
        } else {
            boolean z10 = true;
            iF = 0;
            int i14 = 0;
            int iF4 = 0;
            List list4 = null;
            List list5 = null;
            Padding padding5 = null;
            Padding padding6 = null;
            Size size3 = null;
            Boolean bool3 = null;
            int iF5 = 0;
            TimelineComponent.IconAlignment iconAlignment3 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                switch (iQ) {
                    case -1:
                        z10 = false;
                        break;
                    case 0:
                        i14 |= 1;
                        iF = cVarB.F(descriptor2, 0);
                        i13 = 9;
                        break;
                    case 1:
                        iF4 = cVarB.F(descriptor2, 1);
                        i14 |= 2;
                        i13 = 9;
                        break;
                    case 2:
                        iF5 = cVarB.F(descriptor2, 2);
                        i14 |= 4;
                        i13 = 9;
                        break;
                    case 3:
                        iconAlignment3 = (TimelineComponent.IconAlignment) cVarB.C(descriptor2, 3, TimelineIconAlignmentDeserializer.INSTANCE, iconAlignment3);
                        i14 |= 8;
                        i13 = 9;
                        break;
                    case 4:
                        bool3 = (Boolean) cVarB.j(descriptor2, 4, C2046h.f29720a, bool3);
                        i14 |= 16;
                        i13 = 9;
                        break;
                    case 5:
                        size3 = (Size) cVarB.C(descriptor2, 5, Size$$serializer.INSTANCE, size3);
                        i14 |= 32;
                        i13 = 9;
                        break;
                    case 6:
                        padding5 = (Padding) cVarB.C(descriptor2, 6, Padding$$serializer.INSTANCE, padding5);
                        i14 |= 64;
                        i13 = 9;
                        break;
                    case 7:
                        padding6 = (Padding) cVarB.C(descriptor2, 7, Padding$$serializer.INSTANCE, padding6);
                        i14 |= CipherStorageKeystoreAesGcm.IV.TAG_LENGTH;
                        i13 = 9;
                        break;
                    case 8:
                        list5 = (List) cVarB.C(descriptor2, 8, bVarArr[8], list5);
                        i14 |= 256;
                        break;
                    case Spacing.BLOCK /* 9 */:
                        list4 = (List) cVarB.C(descriptor2, i13, bVarArr[i13], list4);
                        i14 |= 512;
                        break;
                    default:
                        throw new j(iQ);
                }
            }
            list = list4;
            list2 = list5;
            padding = padding5;
            padding2 = padding6;
            size = size3;
            bool = bool3;
            iconAlignment = iconAlignment3;
            i10 = iF5;
            i11 = i14;
            i12 = iF4;
        }
        int i15 = iF;
        cVarB.c(descriptor2);
        return new TimelineComponent(i11, i15, i12, i10, iconAlignment, bool, size, padding, padding2, list2, list, (k0) null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, TimelineComponent value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        TimelineComponent.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
