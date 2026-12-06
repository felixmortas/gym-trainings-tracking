package com.revenuecat.purchases.common;

import com.revenuecat.purchases.common.events.BackendEvent;
import jc.e;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.K;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import lc.f;
import p293vb.H;

/* JADX INFO: loaded from: classes2.dex */
final class JsonProvider$Companion$defaultJson$1 extends r implements Function1 {
    public static final JsonProvider$Companion$defaultJson$1 INSTANCE = new JsonProvider$Companion$defaultJson$1();

    JsonProvider$Companion$defaultJson$1() {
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
        lc.b bVar = new lc.b(K.b(BackendEvent.class), null);
        bVar.b(K.b(BackendEvent.CustomerCenter.class), BackendEvent.CustomerCenter.Companion.serializer());
        bVar.b(K.b(BackendEvent.Paywalls.class), BackendEvent.Paywalls.Companion.serializer());
        bVar.a(fVar);
        Json.j(fVar.f());
        Json.d("discriminator");
        Json.e(false);
        Json.g(true);
    }
}
