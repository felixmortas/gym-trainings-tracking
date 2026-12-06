package com.android.billingclient.api;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import java.util.Objects;
import p167m2.InterfaceC2221i;

/* JADX INFO: renamed from: com.android.billingclient.api.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class ResultReceiverC1351y extends ResultReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ InterfaceC2221i f18760a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ResultReceiverC1351y(C1329b c1329b, Handler handler, InterfaceC2221i interfaceC2221i) {
        super(handler);
        this.f18760a = interfaceC2221i;
        Objects.requireNonNull(c1329b);
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i10, Bundle bundle) {
        this.f18760a.a(com.google.android.gms.internal.play_billing.V.h(bundle, "BillingClient"));
    }
}
