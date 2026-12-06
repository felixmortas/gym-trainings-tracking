package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
final class F extends p063e6.l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ G f20897b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    F(G g10, Looper looper) {
        super(looper);
        this.f20897b = g10;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i10 = message.what;
        if (i10 == 1) {
            ((E) message.obj).b(this.f20897b);
        } else {
            if (i10 == 2) {
                throw ((RuntimeException) message.obj);
            }
            Log.w("GACStateManager", "Unknown message id: " + i10);
        }
    }
}
