package S5;

import P5.C0838b;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class K implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final J f7063a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Handler f7070h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList f7064b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ArrayList f7065c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayList f7066d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile boolean f7067e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicInteger f7068f = new AtomicInteger(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f7069g = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Object f7071i = new Object();

    public K(Looper looper, J j10) {
        this.f7063a = j10;
        this.f7070h = new p063e6.l(looper, this);
    }

    public final void a() {
        this.f7067e = false;
        this.f7068f.incrementAndGet();
    }

    public final void b() {
        this.f7067e = true;
    }

    public final void c(C0838b c0838b) {
        AbstractC0905q.e(this.f7070h, "onConnectionFailure must only be called on the Handler thread");
        this.f7070h.removeMessages(1);
        synchronized (this.f7071i) {
            try {
                ArrayList<Q5.f.c> arrayList = new ArrayList(this.f7066d);
                int i10 = this.f7068f.get();
                for (Q5.f.c cVar : arrayList) {
                    if (this.f7067e && this.f7068f.get() == i10) {
                        if (this.f7066d.contains(cVar)) {
                            cVar.a(c0838b);
                        }
                    }
                    return;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(Bundle bundle) {
        AbstractC0905q.e(this.f7070h, "onConnectionSuccess must only be called on the Handler thread");
        synchronized (this.f7071i) {
            try {
                AbstractC0905q.n(!this.f7069g);
                this.f7070h.removeMessages(1);
                this.f7069g = true;
                AbstractC0905q.n(this.f7065c.isEmpty());
                ArrayList<Q5.f.b> arrayList = new ArrayList(this.f7064b);
                int i10 = this.f7068f.get();
                for (Q5.f.b bVar : arrayList) {
                    if (!this.f7067e || !this.f7063a.isConnected() || this.f7068f.get() != i10) {
                        break;
                        break;
                        break;
                    } else if (!this.f7065c.contains(bVar)) {
                        bVar.b(bundle);
                    }
                }
                this.f7065c.clear();
                this.f7069g = false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(int i10) {
        AbstractC0905q.e(this.f7070h, "onUnintentionalDisconnection must only be called on the Handler thread");
        this.f7070h.removeMessages(1);
        synchronized (this.f7071i) {
            try {
                this.f7069g = true;
                ArrayList<Q5.f.b> arrayList = new ArrayList(this.f7064b);
                int i11 = this.f7068f.get();
                for (Q5.f.b bVar : arrayList) {
                    if (!this.f7067e || this.f7068f.get() != i11) {
                        break;
                        break;
                    } else if (this.f7064b.contains(bVar)) {
                        bVar.c(i10);
                    }
                }
                this.f7065c.clear();
                this.f7069g = false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f(Q5.f.b bVar) {
        AbstractC0905q.l(bVar);
        synchronized (this.f7071i) {
            try {
                if (this.f7064b.contains(bVar)) {
                    Log.w("GmsClientEvents", "registerConnectionCallbacks(): listener " + String.valueOf(bVar) + " is already registered");
                } else {
                    this.f7064b.add(bVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.f7063a.isConnected()) {
            Handler handler = this.f7070h;
            handler.sendMessage(handler.obtainMessage(1, bVar));
        }
    }

    public final void g(Q5.f.c cVar) {
        AbstractC0905q.l(cVar);
        synchronized (this.f7071i) {
            try {
                if (this.f7066d.contains(cVar)) {
                    Log.w("GmsClientEvents", "registerConnectionFailedListener(): listener " + String.valueOf(cVar) + " is already registered");
                } else {
                    this.f7066d.add(cVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h(Q5.f.c cVar) {
        AbstractC0905q.l(cVar);
        synchronized (this.f7071i) {
            try {
                if (!this.f7066d.remove(cVar)) {
                    Log.w("GmsClientEvents", "unregisterConnectionFailedListener(): listener " + String.valueOf(cVar) + " not found");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i10 = message.what;
        if (i10 != 1) {
            Log.wtf("GmsClientEvents", "Don't know how to handle message: " + i10, new Exception());
            return false;
        }
        Q5.f.b bVar = (Q5.f.b) message.obj;
        synchronized (this.f7071i) {
            try {
                if (this.f7067e && this.f7063a.isConnected() && this.f7064b.contains(bVar)) {
                    bVar.b(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }
}
