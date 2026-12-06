package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
final class B extends p063e6.l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ D f20857b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    B(D d10, Looper looper) {
        super(looper);
        this.f20857b = d10;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i10 = message.what;
        if (i10 == 1) {
            D.u(this.f20857b);
            return;
        }
        if (i10 == 2) {
            D.t(this.f20857b);
            return;
        }
        Log.w("GoogleApiClientImpl", "Unknown message id: " + i10);
    }
}
