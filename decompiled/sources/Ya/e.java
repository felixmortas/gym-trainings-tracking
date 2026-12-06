package Ya;

import androidx.lifecycle.AbstractC1208l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final e f9875e = new e().m();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final e f9876f = new e().b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Boolean f9877a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Throwable f9878b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f9879c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f9880d = new Object();

    public static /* synthetic */ void a(e eVar, AtomicBoolean atomicBoolean, AtomicReference atomicReference, AtomicInteger atomicInteger, e eVar2) {
        if (!eVar.g()) {
            atomicBoolean.set(true);
            Throwable thE = eVar.e();
            if (thE != null) {
                AbstractC1208l.a(atomicReference, null, thE);
            }
        }
        if (atomicInteger.decrementAndGet() == 0) {
            if (atomicBoolean.get()) {
                eVar2.d((Throwable) atomicReference.get());
            } else {
                eVar2.m();
            }
        }
    }

    private e d(Throwable th) {
        synchronized (this.f9880d) {
            try {
                if (this.f9877a == null) {
                    this.f9877a = Boolean.FALSE;
                    this.f9878b = th;
                    Iterator it = this.f9879c.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return this;
    }

    public static e i(Collection collection) {
        if (collection.isEmpty()) {
            return l();
        }
        final e eVar = new e();
        final AtomicInteger atomicInteger = new AtomicInteger(collection.size());
        final AtomicBoolean atomicBoolean = new AtomicBoolean();
        final AtomicReference atomicReference = new AtomicReference();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            final e eVar2 = (e) it.next();
            eVar2.n(new Runnable() { // from class: Ya.c
                @Override // java.lang.Runnable
                public final void run() {
                    e.a(this.f9869a, atomicBoolean, atomicReference, atomicInteger, eVar);
                }
            });
        }
        return eVar;
    }

    public static e j(Throwable th) {
        return new e().c(th);
    }

    public static e k() {
        return f9876f;
    }

    public static e l() {
        return f9875e;
    }

    public e b() {
        return d(null);
    }

    public e c(Throwable th) {
        return d(th);
    }

    public Throwable e() {
        Throwable th;
        synchronized (this.f9880d) {
            th = this.f9878b;
        }
        return th;
    }

    public boolean f() {
        boolean z10;
        synchronized (this.f9880d) {
            z10 = this.f9877a != null;
        }
        return z10;
    }

    public boolean g() {
        boolean z10;
        synchronized (this.f9880d) {
            try {
                Boolean bool = this.f9877a;
                z10 = bool != null && bool.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    public e h(long j10, TimeUnit timeUnit) {
        if (!f()) {
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            n(new Runnable() { // from class: Ya.d
                @Override // java.lang.Runnable
                public final void run() {
                    countDownLatch.countDown();
                }
            });
            try {
                countDownLatch.await(j10, timeUnit);
                return this;
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
        return this;
    }

    public e m() {
        synchronized (this.f9880d) {
            try {
                if (this.f9877a == null) {
                    this.f9877a = Boolean.TRUE;
                    Iterator it = this.f9879c.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this;
    }

    public e n(Runnable runnable) {
        boolean z10;
        synchronized (this.f9880d) {
            if (this.f9877a != null) {
                z10 = true;
            } else {
                this.f9879c.add(runnable);
                z10 = false;
            }
        }
        if (z10) {
            runnable.run();
        }
        return this;
    }
}
