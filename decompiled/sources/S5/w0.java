package S5;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.Looper;
import com.revenuecat.purchases.common.networking.HTTPTimeoutManager;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
final class w0 extends AbstractC0897i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashMap f7234f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Context f7235g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile Handler f7236h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final v0 f7237i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final W5.a f7238j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f7239k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f7240l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private volatile Executor f7241m;

    w0(Context context, Looper looper, Executor executor) {
        v0 v0Var = new v0(this, null);
        this.f7237i = v0Var;
        this.f7235g = context.getApplicationContext();
        this.f7236h = new p091g6.e(looper, v0Var);
        this.f7238j = W5.a.b();
        this.f7239k = HTTPTimeoutManager.SUPPORTED_FALLBACK_TIMEOUT_MS;
        this.f7240l = 300000L;
        this.f7241m = executor;
    }

    @Override // S5.AbstractC0897i
    protected final void e(r0 r0Var, ServiceConnection serviceConnection, String str) {
        AbstractC0905q.m(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f7234f) {
            try {
                t0 t0Var = (t0) this.f7234f.get(r0Var);
                if (t0Var == null) {
                    throw new IllegalStateException("Nonexistent connection status for service config: " + r0Var.toString());
                }
                if (!t0Var.h(serviceConnection)) {
                    throw new IllegalStateException("Trying to unbind a GmsServiceConnection  that was not bound before.  config=" + r0Var.toString());
                }
                t0Var.f(serviceConnection, str);
                if (t0Var.i()) {
                    this.f7236h.sendMessageDelayed(this.f7236h.obtainMessage(0, r0Var), this.f7239k);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // S5.AbstractC0897i
    protected final boolean g(r0 r0Var, ServiceConnection serviceConnection, String str, Executor executor) {
        boolean zJ;
        AbstractC0905q.m(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f7234f) {
            try {
                t0 t0Var = (t0) this.f7234f.get(r0Var);
                if (executor == null) {
                    executor = this.f7241m;
                }
                if (t0Var == null) {
                    t0Var = new t0(this, r0Var);
                    t0Var.d(serviceConnection, serviceConnection, str);
                    t0Var.e(str, executor);
                    this.f7234f.put(r0Var, t0Var);
                } else {
                    this.f7236h.removeMessages(0, r0Var);
                    if (t0Var.h(serviceConnection)) {
                        throw new IllegalStateException("Trying to bind a GmsServiceConnection that was already connected before.  config=" + r0Var.toString());
                    }
                    t0Var.d(serviceConnection, serviceConnection, str);
                    int iA = t0Var.a();
                    if (iA == 1) {
                        serviceConnection.onServiceConnected(t0Var.b(), t0Var.c());
                    } else if (iA == 2) {
                        t0Var.e(str, executor);
                    }
                }
                zJ = t0Var.j();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zJ;
    }
}
