package androidx.work.impl.diagnostics;

import T1.k;
import T1.m;
import T1.v;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.workers.DiagnosticsWorker;

/* JADX INFO: loaded from: classes.dex */
public class DiagnosticsReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f16645a = k.i("DiagnosticsRcvr");

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        k.e().a(f16645a, "Requesting diagnostics");
        try {
            v.h(context).c(m.e(DiagnosticsWorker.class));
        } catch (IllegalStateException e10) {
            k.e().d(f16645a, "WorkManager is not initialized", e10);
        }
    }
}
