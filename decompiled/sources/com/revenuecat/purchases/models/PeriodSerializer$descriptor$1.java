package com.revenuecat.purchases.models;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.N;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p097gc.a;
import p293vb.H;

/* JADX INFO: loaded from: classes2.dex */
final class PeriodSerializer$descriptor$1 extends r implements Function1 {
    public static final PeriodSerializer$descriptor$1 INSTANCE = new PeriodSerializer$descriptor$1();

    PeriodSerializer$descriptor$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((a) obj);
        return H.f36859a;
    }

    public final void invoke(a buildClassSerialDescriptor) {
        q.g(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
        a.b(buildClassSerialDescriptor, "value", p083fc.a.w(p.f31015a).getDescriptor(), null, false, 12, null);
        N n10 = N.f30998a;
        a.b(buildClassSerialDescriptor, "unit", p083fc.a.z(n10).getDescriptor(), null, false, 12, null);
        a.b(buildClassSerialDescriptor, "iso8601", p083fc.a.z(n10).getDescriptor(), null, false, 12, null);
    }
}
