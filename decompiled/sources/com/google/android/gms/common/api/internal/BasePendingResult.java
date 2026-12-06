package com.google.android.gms.common.api.internal;

import Q5.k;
import S5.AbstractC0905q;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.api.Status;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
@KeepName
public abstract class BasePendingResult<R extends Q5.k> extends Q5.h {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final ThreadLocal f20858m = new i0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final a f20860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final WeakReference f20861c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Q5.k f20865g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Status f20866h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile boolean f20867i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f20868j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f20869k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f20859a = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CountDownLatch f20862d = new CountDownLatch(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ArrayList f20863e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicReference f20864f = new AtomicReference();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f20870l = false;

    public static class a extends p063e6.l {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 1) {
                Pair pair = (Pair) message.obj;
                android.support.v4.media.session.b.a(pair.first);
                Q5.k kVar = (Q5.k) pair.second;
                try {
                    throw null;
                } catch (RuntimeException e10) {
                    BasePendingResult.m(kVar);
                    throw e10;
                }
            }
            if (i10 == 2) {
                ((BasePendingResult) message.obj).f(Status.f20848i);
                return;
            }
            Log.wtf("BasePendingResult", "Don't know how to handle message: " + i10, new Exception());
        }
    }

    protected BasePendingResult(Q5.f fVar) {
        this.f20860b = new a(fVar != null ? fVar.j() : Looper.getMainLooper());
        this.f20861c = new WeakReference(fVar);
    }

    private final Q5.k j() {
        Q5.k kVar;
        synchronized (this.f20859a) {
            AbstractC0905q.o(!this.f20867i, "Result has already been consumed.");
            AbstractC0905q.o(h(), "Result is not ready.");
            kVar = this.f20865g;
            this.f20865g = null;
            this.f20867i = true;
        }
        W w10 = (W) this.f20864f.getAndSet(null);
        if (w10 != null) {
            w10.f20956a.f20958a.remove(this);
        }
        return (Q5.k) AbstractC0905q.l(kVar);
    }

    private final void k(Q5.k kVar) {
        this.f20865g = kVar;
        this.f20866h = kVar.getStatus();
        this.f20862d.countDown();
        ArrayList arrayList = this.f20863e;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((Q5.h.a) arrayList.get(i10)).a(this.f20866h);
        }
        this.f20863e.clear();
    }

    @Override // Q5.h
    public final void b(Q5.h.a aVar) {
        AbstractC0905q.b(aVar != null, "Callback cannot be null.");
        synchronized (this.f20859a) {
            try {
                if (h()) {
                    aVar.a(this.f20866h);
                } else {
                    this.f20863e.add(aVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // Q5.h
    public final Q5.k c(long j10, TimeUnit timeUnit) {
        if (j10 > 0) {
            AbstractC0905q.k("await must not be called on the UI thread when time is greater than zero.");
        }
        AbstractC0905q.o(!this.f20867i, "Result has already been consumed.");
        AbstractC0905q.o(true, "Cannot await if then() has been called.");
        try {
            if (!this.f20862d.await(j10, timeUnit)) {
                f(Status.f20848i);
            }
        } catch (InterruptedException unused) {
            f(Status.f20846g);
        }
        AbstractC0905q.o(h(), "Result is not ready.");
        return j();
    }

    public void d() {
        synchronized (this.f20859a) {
            try {
                if (!this.f20868j && !this.f20867i) {
                    m(this.f20865g);
                    this.f20868j = true;
                    k(e(Status.f20849j));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected abstract Q5.k e(Status status);

    public final void f(Status status) {
        synchronized (this.f20859a) {
            try {
                if (!h()) {
                    i(e(status));
                    this.f20869k = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean g() {
        boolean z10;
        synchronized (this.f20859a) {
            z10 = this.f20868j;
        }
        return z10;
    }

    public final boolean h() {
        return this.f20862d.getCount() == 0;
    }

    public final void i(Q5.k kVar) {
        synchronized (this.f20859a) {
            try {
                if (this.f20869k || this.f20868j) {
                    m(kVar);
                    return;
                }
                h();
                AbstractC0905q.o(!h(), "Results have already been set");
                AbstractC0905q.o(!this.f20867i, "Result has already been consumed");
                k(kVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void l() {
        boolean z10 = true;
        if (!this.f20870l && !((Boolean) f20858m.get()).booleanValue()) {
            z10 = false;
        }
        this.f20870l = z10;
    }

    public final boolean n() {
        boolean zG;
        synchronized (this.f20859a) {
            try {
                if (((Q5.f) this.f20861c.get()) == null || !this.f20870l) {
                    d();
                }
                zG = g();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zG;
    }

    public final void o(W w10) {
        this.f20864f.set(w10);
    }

    public static void m(Q5.k kVar) {
    }
}
