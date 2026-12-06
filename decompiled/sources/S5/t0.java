package S5;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
final class t0 implements ServiceConnection, x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f7224a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f7225b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f7226c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private IBinder f7227d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final r0 f7228e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ComponentName f7229f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ w0 f7230g;

    public t0(w0 w0Var, r0 r0Var) {
        this.f7230g = w0Var;
        this.f7228e = r0Var;
    }

    public final int a() {
        return this.f7225b;
    }

    public final ComponentName b() {
        return this.f7229f;
    }

    public final IBinder c() {
        return this.f7227d;
    }

    public final void d(ServiceConnection serviceConnection, ServiceConnection serviceConnection2, String str) {
        this.f7224a.put(serviceConnection, serviceConnection2);
    }

    public final void e(String str, Executor executor) throws Throwable {
        this.f7225b = 3;
        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
        if (X5.j.l()) {
            StrictMode.setVmPolicy(new StrictMode.VmPolicy.Builder(vmPolicy).permitUnsafeIntentLaunch().build());
        }
        try {
            w0 w0Var = this.f7230g;
            try {
                boolean zD = w0Var.f7238j.d(w0Var.f7235g, str, this.f7228e.b(w0Var.f7235g), this, 4225, executor);
                this.f7226c = zD;
                if (zD) {
                    this.f7230g.f7236h.sendMessageDelayed(this.f7230g.f7236h.obtainMessage(1, this.f7228e), this.f7230g.f7240l);
                } else {
                    this.f7225b = 2;
                    try {
                        w0 w0Var2 = this.f7230g;
                        w0Var2.f7238j.c(w0Var2.f7235g, this);
                    } catch (IllegalArgumentException unused) {
                    }
                }
                StrictMode.setVmPolicy(vmPolicy);
            } catch (Throwable th) {
                th = th;
                Throwable th2 = th;
                StrictMode.setVmPolicy(vmPolicy);
                throw th2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final void f(ServiceConnection serviceConnection, String str) {
        this.f7224a.remove(serviceConnection);
    }

    public final void g(String str) {
        this.f7230g.f7236h.removeMessages(1, this.f7228e);
        w0 w0Var = this.f7230g;
        w0Var.f7238j.c(w0Var.f7235g, this);
        this.f7226c = false;
        this.f7225b = 2;
    }

    public final boolean h(ServiceConnection serviceConnection) {
        return this.f7224a.containsKey(serviceConnection);
    }

    public final boolean i() {
        return this.f7224a.isEmpty();
    }

    public final boolean j() {
        return this.f7226c;
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.f7230g.f7234f) {
            try {
                this.f7230g.f7236h.removeMessages(1, this.f7228e);
                this.f7227d = iBinder;
                this.f7229f = componentName;
                Iterator it = this.f7224a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                }
                this.f7225b = 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.f7230g.f7234f) {
            try {
                this.f7230g.f7236h.removeMessages(1, this.f7228e);
                this.f7227d = null;
                this.f7229f = componentName;
                Iterator it = this.f7224a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                }
                this.f7225b = 2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
