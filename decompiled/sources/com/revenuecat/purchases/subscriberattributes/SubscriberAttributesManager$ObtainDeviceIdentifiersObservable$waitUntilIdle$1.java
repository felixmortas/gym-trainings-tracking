package com.revenuecat.purchases.subscriberattributes;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.r;
import p293vb.H;

/* JADX INFO: loaded from: classes2.dex */
final class SubscriberAttributesManager$ObtainDeviceIdentifiersObservable$waitUntilIdle$1 extends r implements Function0 {
    final /* synthetic */ Function0 $completion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SubscriberAttributesManager$ObtainDeviceIdentifiersObservable$waitUntilIdle$1(Function0 function0) {
        super(0);
        this.$completion = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m299invoke();
        return H.f36859a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m299invoke() {
        this.$completion.invoke();
    }
}
