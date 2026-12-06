package Fc;

import java.util.logging.Level;

/* JADX INFO: loaded from: classes3.dex */
final class b implements Runnable, l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f2931a = new k();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f2932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile boolean f2933c;

    b(c cVar) {
        this.f2932b = cVar;
    }

    @Override // Fc.l
    public void a(q qVar, Object obj) {
        j jVarA = j.a(qVar, obj);
        synchronized (this) {
            try {
                this.f2931a.a(jVarA);
                if (!this.f2933c) {
                    this.f2933c = true;
                    this.f2932b.d().execute(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        while (true) {
            try {
                try {
                    j jVarC = this.f2931a.c(1000);
                    if (jVarC == null) {
                        synchronized (this) {
                            jVarC = this.f2931a.b();
                            if (jVarC == null) {
                                this.f2933c = false;
                                this.f2933c = false;
                                return;
                            }
                        }
                    }
                    this.f2932b.g(jVarC);
                } catch (InterruptedException e10) {
                    this.f2932b.e().a(Level.WARNING, Thread.currentThread().getName() + " was interruppted", e10);
                    this.f2933c = false;
                    return;
                }
            } catch (Throwable th) {
                this.f2933c = false;
                throw th;
            }
        }
    }
}
