package com.bumptech.glide.request;

import A2.q;
import S2.l;
import android.graphics.drawable.Drawable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public class f implements c, g {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final a f19142k = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f19143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f19144b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f19145c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f19146d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Object f19147e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private d f19148f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f19149g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f19150h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f19151i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private q f19152j;

    static class a {
        a() {
        }

        void a(Object obj) {
            obj.notifyAll();
        }

        void b(Object obj, long j10) throws InterruptedException {
            obj.wait(j10);
        }
    }

    public f(int i10, int i11) {
        this(i10, i11, true, f19142k);
    }

    private synchronized Object j(Long l10) {
        try {
            if (this.f19145c && !isDone()) {
                l.a();
            }
            if (this.f19149g) {
                throw new CancellationException();
            }
            if (this.f19151i) {
                throw new ExecutionException(this.f19152j);
            }
            if (this.f19150h) {
                return this.f19147e;
            }
            if (l10 == null) {
                this.f19146d.b(this, 0L);
            } else if (l10.longValue() > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jLongValue = l10.longValue() + jCurrentTimeMillis;
                while (!isDone() && jCurrentTimeMillis < jLongValue) {
                    this.f19146d.b(this, jLongValue - jCurrentTimeMillis);
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            if (this.f19151i) {
                throw new ExecutionException(this.f19152j);
            }
            if (this.f19149g) {
                throw new CancellationException();
            }
            if (!this.f19150h) {
                throw new TimeoutException();
            }
            return this.f19147e;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // P2.j
    public void c(Drawable drawable) {
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        synchronized (this) {
            try {
                if (isDone()) {
                    return false;
                }
                this.f19149g = true;
                this.f19146d.a(this);
                d dVar = null;
                if (z10) {
                    d dVar2 = this.f19148f;
                    this.f19148f = null;
                    dVar = dVar2;
                }
                if (dVar != null) {
                    dVar.clear();
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // P2.j
    public void d(Drawable drawable) {
    }

    @Override // P2.j
    public void e(P2.i iVar) {
        iVar.d(this.f19143a, this.f19144b);
    }

    @Override // P2.j
    public synchronized void f(d dVar) {
        this.f19148f = dVar;
    }

    @Override // P2.j
    public synchronized void g(Drawable drawable) {
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        try {
            return j(null);
        } catch (TimeoutException e10) {
            throw new AssertionError(e10);
        }
    }

    @Override // P2.j
    public synchronized d getRequest() {
        return this.f19148f;
    }

    @Override // P2.j
    public synchronized void h(Object obj, Q2.d dVar) {
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isCancelled() {
        return this.f19149g;
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isDone() {
        return this.f19149g || this.f19150h || this.f19151i;
    }

    @Override // com.bumptech.glide.manager.k
    public void onDestroy() {
    }

    @Override // com.bumptech.glide.request.g
    public synchronized boolean onLoadFailed(q qVar, Object obj, P2.j jVar, boolean z10) {
        this.f19151i = true;
        this.f19152j = qVar;
        this.f19146d.a(this);
        return false;
    }

    @Override // com.bumptech.glide.request.g
    public synchronized boolean onResourceReady(Object obj, Object obj2, P2.j jVar, p323y2.a aVar, boolean z10) {
        this.f19150h = true;
        this.f19147e = obj;
        this.f19146d.a(this);
        return false;
    }

    @Override // com.bumptech.glide.manager.k
    public void onStart() {
    }

    @Override // com.bumptech.glide.manager.k
    public void onStop() {
    }

    public String toString() {
        d dVar;
        String str;
        String str2 = super.toString() + "[status=";
        synchronized (this) {
            try {
                dVar = null;
                if (this.f19149g) {
                    str = "CANCELLED";
                } else if (this.f19151i) {
                    str = "FAILURE";
                } else if (this.f19150h) {
                    str = "SUCCESS";
                } else {
                    str = "PENDING";
                    dVar = this.f19148f;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (dVar == null) {
            return str2 + str + "]";
        }
        return str2 + str + ", request=[" + dVar + "]]";
    }

    f(int i10, int i11, boolean z10, a aVar) {
        this.f19143a = i10;
        this.f19144b = i11;
        this.f19145c = z10;
        this.f19146d = aVar;
    }

    @Override // java.util.concurrent.Future
    public Object get(long j10, TimeUnit timeUnit) {
        return j(Long.valueOf(timeUnit.toMillis(j10)));
    }

    @Override // P2.j
    public void a(P2.i iVar) {
    }
}
