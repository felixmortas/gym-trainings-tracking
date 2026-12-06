package com.google.firebase.iid;

import O5.AbstractC0825b;
import O5.C0824a;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.google.firebase.messaging.C1784n;
import com.google.firebase.messaging.H;
import java.util.concurrent.ExecutionException;
import p197o6.l;

/* JADX INFO: loaded from: classes2.dex */
public final class FirebaseInstanceIdReceiver extends AbstractC0825b {
    private static Intent f(Context context, String str, Bundle bundle) {
        return new Intent(str).putExtras(bundle);
    }

    @Override // O5.AbstractC0825b
    protected int b(Context context, C0824a c0824a) {
        try {
            return ((Integer) l.a(new C1784n(context).g(c0824a.d()))).intValue();
        } catch (InterruptedException | ExecutionException e10) {
            Log.e("FirebaseMessaging", "Failed to send message to service.", e10);
            return 500;
        }
    }

    @Override // O5.AbstractC0825b
    protected void c(Context context, Bundle bundle) {
        Intent intentF = f(context, "com.google.firebase.messaging.NOTIFICATION_DISMISS", bundle);
        if (H.A(intentF)) {
            H.s(intentF);
        }
    }
}
