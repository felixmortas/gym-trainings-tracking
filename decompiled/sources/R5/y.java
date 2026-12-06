package R5;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* JADX INFO: loaded from: classes2.dex */
public final class y extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Context f6459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x f6460b;

    public y(x xVar) {
        this.f6460b = xVar;
    }

    public final void a(Context context) {
        this.f6459a = context;
    }

    public final synchronized void b() {
        try {
            Context context = this.f6459a;
            if (context != null) {
                context.unregisterReceiver(this);
            }
            this.f6459a = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Uri data = intent.getData();
        if ("com.google.android.gms".equals(data != null ? data.getSchemeSpecificPart() : null)) {
            this.f6460b.a();
            b();
        }
    }
}
