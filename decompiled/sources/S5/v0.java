package S5;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
final class v0 implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ w0 f7233a;

    /* synthetic */ v0(w0 w0Var, u0 u0Var) {
        this.f7233a = w0Var;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i10 = message.what;
        if (i10 == 0) {
            synchronized (this.f7233a.f7234f) {
                try {
                    r0 r0Var = (r0) message.obj;
                    t0 t0Var = (t0) this.f7233a.f7234f.get(r0Var);
                    if (t0Var != null && t0Var.i()) {
                        if (t0Var.j()) {
                            t0Var.g("GmsClientSupervisor");
                        }
                        this.f7233a.f7234f.remove(r0Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return true;
        }
        if (i10 != 1) {
            return false;
        }
        synchronized (this.f7233a.f7234f) {
            try {
                r0 r0Var2 = (r0) message.obj;
                t0 t0Var2 = (t0) this.f7233a.f7234f.get(r0Var2);
                if (t0Var2 != null && t0Var2.a() == 3) {
                    Log.e("GmsClientSupervisor", "Timeout waiting for ServiceConnection callback " + String.valueOf(r0Var2), new Exception());
                    ComponentName componentNameB = t0Var2.b();
                    if (componentNameB == null) {
                        componentNameB = r0Var2.a();
                    }
                    if (componentNameB == null) {
                        String strC = r0Var2.c();
                        AbstractC0905q.l(strC);
                        componentNameB = new ComponentName(strC, "unknown");
                    }
                    t0Var2.onServiceDisconnected(componentNameB);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }
}
