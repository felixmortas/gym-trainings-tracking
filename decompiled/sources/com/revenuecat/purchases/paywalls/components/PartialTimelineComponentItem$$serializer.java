package com.revenuecat.purchases.paywalls.components;

import com.facebook.react.uimanager.ViewProps;
import ic.C;
import ic.C2038b0;
import ic.C2046h;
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
public final class PartialTimelineComponentItem$$serializer implements C {
    public static final PartialTimelineComponentItem$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        PartialTimelineComponentItem$$serializer partialTimelineComponentItem$$serializer = new PartialTimelineComponentItem$$serializer();
        INSTANCE = partialTimelineComponentItem$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.components.PartialTimelineComponentItem", partialTimelineComponentItem$$serializer, 2);
        c2038b0.l(ViewProps.VISIBLE, true);
        c2038b0.l("connector", true);
        descriptor = c2038b0;
    }

    private PartialTimelineComponentItem$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        return new b[]{a.p(C2046h.f29720a), a.p(TimelineComponent$Connector$$serializer.INSTANCE)};
    }

    @Override // p069ec.a
    public PartialTimelineComponentItem deserialize(e decoder) {
        Boolean bool;
        TimelineComponent.Connector connector;
        int i10;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        k0 k0Var = null;
        if (cVarB.o()) {
            bool = (Boolean) cVarB.j(descriptor2, 0, C2046h.f29720a, null);
            connector = (TimelineComponent.Connector) cVarB.j(descriptor2, 1, TimelineComponent$Connector$$serializer.INSTANCE, null);
            i10 = 3;
        } else {
            boolean z10 = true;
            int i11 = 0;
            bool = null;
            TimelineComponent.Connector connector2 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else if (iQ == 0) {
                    bool = (Boolean) cVarB.j(descriptor2, 0, C2046h.f29720a, bool);
                    i11 |= 1;
                } else {
                    if (iQ != 1) {
                        throw new j(iQ);
                    }
                    connector2 = (TimelineComponent.Connector) cVarB.j(descriptor2, 1, TimelineComponent$Connector$$serializer.INSTANCE, connector2);
                    i11 |= 2;
                }
            }
            connector = connector2;
            i10 = i11;
        }
        cVarB.c(descriptor2);
        return new PartialTimelineComponentItem(i10, bool, connector, k0Var);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, PartialTimelineComponentItem value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        PartialTimelineComponentItem.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
