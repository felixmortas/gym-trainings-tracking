package I;

import android.os.CancellationSignal;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f3510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f3511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f3512c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f3513d;

    public interface a {
        void a();
    }

    private void d() {
        while (this.f3513d) {
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    public void a() {
        synchronized (this) {
            try {
                if (this.f3510a) {
                    return;
                }
                this.f3510a = true;
                this.f3513d = true;
                a aVar = this.f3511b;
                Object obj = this.f3512c;
                if (aVar != null) {
                    try {
                        aVar.a();
                    } catch (Throwable th) {
                        synchronized (this) {
                            this.f3513d = false;
                            notifyAll();
                            throw th;
                        }
                    }
                }
                if (obj != null) {
                    ((CancellationSignal) obj).cancel();
                }
                synchronized (this) {
                    this.f3513d = false;
                    notifyAll();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public Object b() {
        Object obj;
        synchronized (this) {
            try {
                if (this.f3512c == null) {
                    CancellationSignal cancellationSignal = new CancellationSignal();
                    this.f3512c = cancellationSignal;
                    if (this.f3510a) {
                        cancellationSignal.cancel();
                    }
                }
                obj = this.f3512c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    public void c(a aVar) {
        synchronized (this) {
            try {
                d();
                if (this.f3511b == aVar) {
                    return;
                }
                this.f3511b = aVar;
                if (this.f3510a && aVar != null) {
                    aVar.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
