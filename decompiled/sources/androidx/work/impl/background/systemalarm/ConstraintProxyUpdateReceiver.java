package androidx.work.impl.background.systemalarm;

import T1.k;
import Z1.p;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.E;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintProxyUpdateReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final String f16580a = k.i("ConstrntProxyUpdtRecvr");

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Intent f16581a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f16582b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ BroadcastReceiver.PendingResult f16583c;

        a(Intent intent, Context context, BroadcastReceiver.PendingResult pendingResult) {
            this.f16581a = intent;
            this.f16582b = context;
            this.f16583c = pendingResult;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                boolean booleanExtra = this.f16581a.getBooleanExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", false);
                boolean booleanExtra2 = this.f16581a.getBooleanExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", false);
                boolean booleanExtra3 = this.f16581a.getBooleanExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", false);
                boolean booleanExtra4 = this.f16581a.getBooleanExtra("KEY_NETWORK_STATE_PROXY_ENABLED", false);
                k.e().a(ConstraintProxyUpdateReceiver.f16580a, "Updating proxies: (BatteryNotLowProxy (" + booleanExtra + "), BatteryChargingProxy (" + booleanExtra2 + "), StorageNotLowProxy (" + booleanExtra3 + "), NetworkStateProxy (" + booleanExtra4 + "), ");
                p.a(this.f16582b, ConstraintProxy.BatteryNotLowProxy.class, booleanExtra);
                p.a(this.f16582b, ConstraintProxy.BatteryChargingProxy.class, booleanExtra2);
                p.a(this.f16582b, ConstraintProxy.StorageNotLowProxy.class, booleanExtra3);
                p.a(this.f16582b, ConstraintProxy.NetworkStateProxy.class, booleanExtra4);
            } finally {
                this.f16583c.finish();
            }
        }
    }

    public static Intent a(Context context, boolean z10, boolean z11, boolean z12, boolean z13) {
        Intent intent = new Intent("androidx.work.impl.background.systemalarm.UpdateProxies");
        intent.setComponent(new ComponentName(context, (Class<?>) ConstraintProxyUpdateReceiver.class));
        intent.putExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", z10).putExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", z11).putExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", z12).putExtra("KEY_NETWORK_STATE_PROXY_ENABLED", z13);
        return intent;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent != null ? intent.getAction() : null;
        if ("androidx.work.impl.background.systemalarm.UpdateProxies".equals(action)) {
            E.q(context).w().c(new a(intent, context, goAsync()));
            return;
        }
        k.e().a(f16580a, "Ignoring unknown action " + action);
    }
}
