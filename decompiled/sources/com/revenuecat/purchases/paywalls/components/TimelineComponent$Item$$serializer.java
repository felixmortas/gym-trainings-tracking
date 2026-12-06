package com.revenuecat.purchases.paywalls.components;

import com.facebook.react.uimanager.ViewProps;
import ic.C;
import ic.C2038b0;
import ic.C2046h;
import ic.k0;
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
public final class TimelineComponent$Item$$serializer implements C {
    public static final TimelineComponent$Item$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        TimelineComponent$Item$$serializer timelineComponent$Item$$serializer = new TimelineComponent$Item$$serializer();
        INSTANCE = timelineComponent$Item$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.components.TimelineComponent.Item", timelineComponent$Item$$serializer, 6);
        c2038b0.l("title", false);
        c2038b0.l(ViewProps.VISIBLE, true);
        c2038b0.l("description", true);
        c2038b0.l("icon", false);
        c2038b0.l("connector", true);
        c2038b0.l("overrides", true);
        descriptor = c2038b0;
    }

    private TimelineComponent$Item$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        b[] bVarArr = TimelineComponent.Item.$childSerializers;
        TextComponent$$serializer textComponent$$serializer = TextComponent$$serializer.INSTANCE;
        return new b[]{textComponent$$serializer, a.p(C2046h.f29720a), a.p(textComponent$$serializer), IconComponent$$serializer.INSTANCE, a.p(TimelineComponent$Connector$$serializer.INSTANCE), bVarArr[5]};
    }

    @Override // p069ec.a
    public TimelineComponent.Item deserialize(e decoder) {
        int i10;
        TextComponent textComponent;
        Boolean bool;
        TextComponent textComponent2;
        IconComponent iconComponent;
        TimelineComponent.Connector connector;
        List list;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        b[] bVarArr = TimelineComponent.Item.$childSerializers;
        int i11 = 3;
        TextComponent textComponent3 = null;
        if (cVarB.o()) {
            TextComponent$$serializer textComponent$$serializer = TextComponent$$serializer.INSTANCE;
            TextComponent textComponent4 = (TextComponent) cVarB.C(descriptor2, 0, textComponent$$serializer, null);
            Boolean bool2 = (Boolean) cVarB.j(descriptor2, 1, C2046h.f29720a, null);
            TextComponent textComponent5 = (TextComponent) cVarB.j(descriptor2, 2, textComponent$$serializer, null);
            IconComponent iconComponent2 = (IconComponent) cVarB.C(descriptor2, 3, IconComponent$$serializer.INSTANCE, null);
            TimelineComponent.Connector connector2 = (TimelineComponent.Connector) cVarB.j(descriptor2, 4, TimelineComponent$Connector$$serializer.INSTANCE, null);
            list = (List) cVarB.C(descriptor2, 5, bVarArr[5], null);
            textComponent2 = textComponent5;
            iconComponent = iconComponent2;
            connector = connector2;
            i10 = 63;
            bool = bool2;
            textComponent = textComponent4;
        } else {
            boolean z10 = true;
            int i12 = 0;
            Boolean bool3 = null;
            TextComponent textComponent6 = null;
            IconComponent iconComponent3 = null;
            TimelineComponent.Connector connector3 = null;
            List list2 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                switch (iQ) {
                    case -1:
                        z10 = false;
                        i11 = 3;
                        break;
                    case 0:
                        textComponent3 = (TextComponent) cVarB.C(descriptor2, 0, TextComponent$$serializer.INSTANCE, textComponent3);
                        i12 |= 1;
                        i11 = 3;
                        break;
                    case 1:
                        bool3 = (Boolean) cVarB.j(descriptor2, 1, C2046h.f29720a, bool3);
                        i12 |= 2;
                        break;
                    case 2:
                        textComponent6 = (TextComponent) cVarB.j(descriptor2, 2, TextComponent$$serializer.INSTANCE, textComponent6);
                        i12 |= 4;
                        break;
                    case 3:
                        iconComponent3 = (IconComponent) cVarB.C(descriptor2, i11, IconComponent$$serializer.INSTANCE, iconComponent3);
                        i12 |= 8;
                        break;
                    case 4:
                        connector3 = (TimelineComponent.Connector) cVarB.j(descriptor2, 4, TimelineComponent$Connector$$serializer.INSTANCE, connector3);
                        i12 |= 16;
                        break;
                    case 5:
                        list2 = (List) cVarB.C(descriptor2, 5, bVarArr[5], list2);
                        i12 |= 32;
                        break;
                    default:
                        throw new j(iQ);
                }
            }
            i10 = i12;
            textComponent = textComponent3;
            bool = bool3;
            textComponent2 = textComponent6;
            iconComponent = iconComponent3;
            connector = connector3;
            list = list2;
        }
        cVarB.c(descriptor2);
        return new TimelineComponent.Item(i10, textComponent, bool, textComponent2, iconComponent, connector, list, (k0) null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, TimelineComponent.Item value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        TimelineComponent.Item.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
