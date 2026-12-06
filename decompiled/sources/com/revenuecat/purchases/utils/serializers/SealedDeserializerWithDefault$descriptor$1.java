package com.revenuecat.purchases.utils.serializers;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.N;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p097gc.a;
import p293vb.H;

/* JADX INFO: loaded from: classes2.dex */
final class SealedDeserializerWithDefault$descriptor$1 extends r implements Function1 {
    final /* synthetic */ SealedDeserializerWithDefault<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SealedDeserializerWithDefault$descriptor$1(SealedDeserializerWithDefault<T> sealedDeserializerWithDefault) {
        super(1);
        this.this$0 = sealedDeserializerWithDefault;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((a) obj);
        return H.f36859a;
    }

    public final void invoke(a buildClassSerialDescriptor) {
        q.g(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
        a.b(buildClassSerialDescriptor, ((SealedDeserializerWithDefault) this.this$0).typeDiscriminator, p083fc.a.z(N.f30998a).getDescriptor(), null, false, 12, null);
    }
}
