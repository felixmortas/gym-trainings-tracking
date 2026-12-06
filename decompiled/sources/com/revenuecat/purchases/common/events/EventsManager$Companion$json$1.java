package com.revenuecat.purchases.common.events;

import jc.e;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.K;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import lc.b;
import lc.f;
import p293vb.H;

/* JADX INFO: loaded from: classes2.dex */
final class EventsManager$Companion$json$1 extends r implements Function1 {
    public static final EventsManager$Companion$json$1 INSTANCE = new EventsManager$Companion$json$1();

    EventsManager$Companion$json$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((e) obj);
        return H.f36859a;
    }

    public final void invoke(e Json) {
        q.g(Json, "$this$Json");
        f fVar = new f();
        b bVar = new b(K.b(BackendStoredEvent.class), null);
        bVar.b(K.b(BackendStoredEvent.CustomerCenter.class), BackendStoredEvent.CustomerCenter.Companion.serializer());
        bVar.b(K.b(BackendStoredEvent.Paywalls.class), BackendStoredEvent.Paywalls.Companion.serializer());
        bVar.b(K.b(BackendStoredEvent.Ad.class), BackendStoredEvent.Ad.Companion.serializer());
        bVar.b(K.b(BackendStoredEvent.CustomPaywall.class), BackendStoredEvent.CustomPaywall.Companion.serializer());
        bVar.a(fVar);
        Json.j(fVar.f());
        Json.f(false);
    }
}
