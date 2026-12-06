package com.revenuecat.purchases;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.N;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.H;

/* JADX INFO: loaded from: classes2.dex */
final class PresentedOfferingContextSerializer$descriptor$1 extends r implements Function1 {
    public static final PresentedOfferingContextSerializer$descriptor$1 INSTANCE = new PresentedOfferingContextSerializer$descriptor$1();

    PresentedOfferingContextSerializer$descriptor$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((p097gc.a) obj);
        return H.f36859a;
    }

    public final void invoke(p097gc.a buildClassSerialDescriptor) {
        q.g(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
        p097gc.a.b(buildClassSerialDescriptor, "offeringIdentifier", p083fc.a.z(N.f30998a).getDescriptor(), null, false, 12, null);
        p097gc.a.b(buildClassSerialDescriptor, "placementIdentifier", PresentedOfferingContextSerializer.nullableStringSerializer.getDescriptor(), null, false, 12, null);
        p097gc.a.b(buildClassSerialDescriptor, "targetingContext", PresentedOfferingContextSerializer.nullableTargetingContextSerializer.getDescriptor(), null, false, 12, null);
    }
}
