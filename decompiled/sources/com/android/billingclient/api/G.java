package com.android.billingclient.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.os.ResultReceiver;
import com.google.android.gms.internal.play_billing.AbstractBinderC1639g;
import java.lang.ref.WeakReference;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
final class G extends AbstractBinderC1639g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final WeakReference f18475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ResultReceiver f18476b;

    /* synthetic */ G(WeakReference weakReference, ResultReceiver resultReceiver, p167m2.t tVar) {
        this.f18475a = weakReference;
        this.f18476b = resultReceiver;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1644h
    public final void e(Bundle bundle) {
        ResultReceiver resultReceiver = this.f18476b;
        if (resultReceiver == null) {
            com.google.android.gms.internal.play_billing.V.m("BillingClient", "Unable to send result for in-app messaging");
            return;
        }
        if (bundle == null) {
            resultReceiver.send(0, null);
            return;
        }
        Activity activity = (Activity) this.f18475a.get();
        PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("KEY_LAUNCH_INTENT");
        if (activity == null || pendingIntent == null) {
            resultReceiver.send(0, null);
            com.google.android.gms.internal.play_billing.V.m("BillingClient", "Unable to launch intent for in-app messaging");
            return;
        }
        try {
            Intent intent = new Intent(activity, (Class<?>) ProxyBillingActivity.class);
            intent.putExtra("in_app_message_result_receiver", resultReceiver);
            intent.putExtra("IN_APP_MESSAGE_INTENT", pendingIntent);
            activity.startActivity(intent);
        } catch (CancellationException e10) {
            this.f18476b.send(0, null);
            com.google.android.gms.internal.play_billing.V.n("BillingClient", "Exception caught while launching intent for in-app messaging.", e10);
        }
    }
}
