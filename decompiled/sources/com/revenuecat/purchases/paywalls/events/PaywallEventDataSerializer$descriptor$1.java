package com.revenuecat.purchases.paywalls.events;

import com.amazon.a.a.o.b;
import com.revenuecat.purchases.PresentedOfferingContextSerializer;
import com.revenuecat.purchases.utils.serializers.UUIDSerializer;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.C2181c;
import kotlin.jvm.internal.N;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p097gc.a;
import p293vb.H;

/* JADX INFO: loaded from: classes2.dex */
final class PaywallEventDataSerializer$descriptor$1 extends r implements Function1 {
    public static final PaywallEventDataSerializer$descriptor$1 INSTANCE = new PaywallEventDataSerializer$descriptor$1();

    PaywallEventDataSerializer$descriptor$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((a) obj);
        return H.f36859a;
    }

    public final void invoke(a buildClassSerialDescriptor) {
        q.g(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
        a.b(buildClassSerialDescriptor, "paywallIdentifier", PaywallEventDataSerializer.nullableStringSerializer.getDescriptor(), null, false, 12, null);
        a.b(buildClassSerialDescriptor, "presentedOfferingContext", PresentedOfferingContextSerializer.INSTANCE.getDescriptor(), null, false, 12, null);
        a.b(buildClassSerialDescriptor, "paywallRevision", p083fc.a.w(p.f31015a).getDescriptor(), null, false, 12, null);
        a.b(buildClassSerialDescriptor, "sessionIdentifier", UUIDSerializer.INSTANCE.getDescriptor(), null, false, 12, null);
        N n10 = N.f30998a;
        a.b(buildClassSerialDescriptor, "displayMode", p083fc.a.z(n10).getDescriptor(), null, false, 12, null);
        a.b(buildClassSerialDescriptor, "localeIdentifier", p083fc.a.z(n10).getDescriptor(), null, false, 12, null);
        a.b(buildClassSerialDescriptor, "darkMode", p083fc.a.r(C2181c.f31001a).getDescriptor(), null, false, 12, null);
        a.b(buildClassSerialDescriptor, "exitOfferType", PaywallEventDataSerializer.nullableExitOfferTypeSerializer.getDescriptor(), null, false, 12, null);
        a.b(buildClassSerialDescriptor, "exitOfferingIdentifier", PaywallEventDataSerializer.nullableStringSerializer.getDescriptor(), null, false, 12, null);
        a.b(buildClassSerialDescriptor, "packageIdentifier", PaywallEventDataSerializer.nullableStringSerializer.getDescriptor(), null, false, 12, null);
        a.b(buildClassSerialDescriptor, "productIdentifier", PaywallEventDataSerializer.nullableStringSerializer.getDescriptor(), null, false, 12, null);
        a.b(buildClassSerialDescriptor, "errorCode", PaywallEventDataSerializer.nullableIntSerializer.getDescriptor(), null, false, 12, null);
        a.b(buildClassSerialDescriptor, b.f17858f, PaywallEventDataSerializer.nullableStringSerializer.getDescriptor(), null, false, 12, null);
        a.b(buildClassSerialDescriptor, "offeringIdentifier", p083fc.a.z(n10).getDescriptor(), null, false, 12, null);
    }
}
