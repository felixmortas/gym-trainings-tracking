package com.revenuecat.purchases.common.events;

import com.revenuecat.purchases.DebugEvent;
import com.revenuecat.purchases.DebugEventListener;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.H;

/* JADX INFO: loaded from: classes2.dex */
final class EventsManager$debugEventListener$callback$1$1 extends r implements Function1 {
    final /* synthetic */ DebugEventListener $listener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EventsManager$debugEventListener$callback$1$1(DebugEventListener debugEventListener) {
        super(1);
        this.$listener = debugEventListener;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((DebugEvent) obj);
        return H.f36859a;
    }

    public final void invoke(DebugEvent event) {
        q.g(event, "event");
        this.$listener.onDebugEventReceived(event);
    }
}
