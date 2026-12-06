package com.revenuecat.purchases.models;

import io.sentry.protocol.Message;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.N;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.s;
import p097gc.a;
import p293vb.H;

/* JADX INFO: loaded from: classes2.dex */
final class PriceSerializer$descriptor$1 extends r implements Function1 {
    public static final PriceSerializer$descriptor$1 INSTANCE = new PriceSerializer$descriptor$1();

    PriceSerializer$descriptor$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((a) obj);
        return H.f36859a;
    }

    public final void invoke(a buildClassSerialDescriptor) {
        q.g(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
        N n10 = N.f30998a;
        a.b(buildClassSerialDescriptor, Message.JsonKeys.FORMATTED, p083fc.a.z(n10).getDescriptor(), null, false, 12, null);
        a.b(buildClassSerialDescriptor, "amount_micros", p083fc.a.x(s.f31016a).getDescriptor(), null, false, 12, null);
        a.b(buildClassSerialDescriptor, "currency_code", p083fc.a.z(n10).getDescriptor(), null, false, 12, null);
    }
}
