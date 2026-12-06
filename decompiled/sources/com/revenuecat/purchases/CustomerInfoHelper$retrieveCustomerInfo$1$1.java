package com.revenuecat.purchases;

import com.revenuecat.purchases.interfaces.ReceiveCustomerInfoCallback;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.r;
import p293vb.H;

/* JADX INFO: loaded from: classes2.dex */
final class CustomerInfoHelper$retrieveCustomerInfo$1$1 extends r implements Function0 {
    final /* synthetic */ ReceiveCustomerInfoCallback $cb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CustomerInfoHelper$retrieveCustomerInfo$1$1(ReceiveCustomerInfoCallback receiveCustomerInfoCallback) {
        super(0);
        this.$cb = receiveCustomerInfoCallback;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m67invoke();
        return H.f36859a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m67invoke() {
        this.$cb.onReceived(CustomerInfoHelper.Companion.createPreviewCustomerInfo$purchases_defaultsBc8Release());
    }
}
