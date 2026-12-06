package com.google.android.gms.internal.play_billing;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class N3 implements G0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final boolean f21472d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Logger f21473e = Logger.getLogger(N3.class.getName());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final H0 f21474f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Object f21475g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    volatile Object f21476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile C1701s2 f21477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    volatile L3 f21478c;

    static {
        H0 k10;
        try {
            k10 = new C1678n3(AtomicReferenceFieldUpdater.newUpdater(L3.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(L3.class, L3.class, "b"), AtomicReferenceFieldUpdater.newUpdater(N3.class, L3.class, "c"), AtomicReferenceFieldUpdater.newUpdater(N3.class, C1701s2.class, "b"), AtomicReferenceFieldUpdater.newUpdater(N3.class, Object.class, "a"));
            th = null;
        } catch (Throwable th) {
            th = th;
            k10 = new K3();
        }
        Throwable th2 = th;
        f21474f = k10;
        if (th2 != null) {
            f21473e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "<clinit>", "SafeAtomicHelper is broken!", th2);
        }
        f21475g = new Object();
    }

    protected N3() {
    }

    static void c(N3 n10) {
        L3 l10;
        H0 h10;
        C1701s2 c1701s2;
        C1701s2 c1701s3;
        C1701s2 c1701s4;
        do {
            l10 = n10.f21478c;
            h10 = f21474f;
        } while (!h10.e(n10, l10, L3.f21462c));
        while (true) {
            c1701s2 = null;
            if (l10 == null) {
                break;
            }
            Thread thread = l10.f21463a;
            if (thread != null) {
                l10.f21463a = null;
                LockSupport.unpark(thread);
            }
            l10 = l10.f21464b;
        }
        do {
            c1701s3 = n10.f21477b;
        } while (!h10.c(n10, c1701s3, C1701s2.f21790d));
        while (true) {
            c1701s4 = c1701s2;
            c1701s2 = c1701s3;
            if (c1701s2 == null) {
                break;
            }
            c1701s3 = c1701s2.f21793c;
            c1701s2.f21793c = c1701s4;
        }
        while (c1701s4 != null) {
            Runnable runnable = c1701s4.f21791a;
            C1701s2 c1701s5 = c1701s4.f21793c;
            f(runnable, c1701s4.f21792b);
            c1701s4 = c1701s5;
        }
    }

    private final void e(StringBuilder sb2) {
        Object obj;
        boolean z10 = false;
        while (true) {
            try {
                try {
                    obj = get();
                    break;
                } catch (InterruptedException unused) {
                    z10 = true;
                } catch (Throwable th) {
                    if (z10) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException unused2) {
                sb2.append("CANCELLED");
                return;
            } catch (RuntimeException e10) {
                sb2.append("UNKNOWN, cause=[");
                sb2.append(e10.getClass());
                sb2.append(" thrown from get()]");
                return;
            } catch (ExecutionException e11) {
                sb2.append("FAILURE, cause=[");
                sb2.append(e11.getCause());
                sb2.append("]");
                return;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        sb2.append("SUCCESS, result=[");
        sb2.append(obj == this ? "this future" : String.valueOf(obj));
        sb2.append("]");
    }

    private static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            f21473e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "executeListener", "RuntimeException while executing runnable " + String.valueOf(runnable) + " with executor " + String.valueOf(executor), (Throwable) e10);
        }
    }

    private final void g(L3 l10) {
        l10.f21463a = null;
        while (true) {
            L3 l11 = this.f21478c;
            if (l11 != L3.f21462c) {
                L3 l12 = null;
                while (l11 != null) {
                    L3 l13 = l11.f21464b;
                    if (l11.f21463a != null) {
                        l12 = l11;
                    } else if (l12 != null) {
                        l12.f21464b = l13;
                        if (l12.f21463a == null) {
                        }
                    } else if (!f21474f.e(this, l11, l13)) {
                    }
                    l11 = l13;
                }
                return;
            }
            return;
        }
    }

    private static final Object h(Object obj) throws ExecutionException {
        if (obj instanceof C1641g1) {
            Throwable th = ((C1641g1) obj).f21703a;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof V1) {
            throw new ExecutionException(((V1) obj).f21653a);
        }
        if (obj == f21475g) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected String a() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        C1641g1 c1641g1;
        Object obj = this.f21476a;
        if (obj == null) {
            if (f21472d) {
                c1641g1 = new C1641g1(z10, new CancellationException("Future.cancel() was called."));
            } else {
                c1641g1 = z10 ? C1641g1.f21701b : C1641g1.f21702c;
            }
            if (f21474f.d(this, obj, c1641g1)) {
                c(this);
                return true;
            }
        }
        return false;
    }

    protected boolean d(Object obj) {
        if (obj == null) {
            obj = f21475g;
        }
        if (!f21474f.d(this, null, obj)) {
            return false;
        }
        c(this);
        return true;
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.f21476a;
        if (obj2 != null) {
            return h(obj2);
        }
        L3 l10 = this.f21478c;
        L3 l11 = L3.f21462c;
        if (l10 != l11) {
            L3 l12 = new L3();
            do {
                H0 h10 = f21474f;
                h10.a(l12, l10);
                if (h10.e(this, l10, l12)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            g(l12);
                            throw new InterruptedException();
                        }
                        obj = this.f21476a;
                    } while (!(obj != null));
                    return h(obj);
                }
                l10 = this.f21478c;
            } while (l10 != l11);
        }
        return h(this.f21476a);
    }

    @Override // com.google.android.gms.internal.play_billing.G0
    public final void i(Runnable runnable, Executor executor) {
        executor.getClass();
        C1701s2 c1701s2 = this.f21477b;
        C1701s2 c1701s3 = C1701s2.f21790d;
        if (c1701s2 != c1701s3) {
            C1701s2 c1701s4 = new C1701s2(runnable, executor);
            do {
                c1701s4.f21793c = c1701s2;
                if (f21474f.c(this, c1701s2, c1701s4)) {
                    return;
                } else {
                    c1701s2 = this.f21477b;
                }
            } while (c1701s2 != c1701s3);
        }
        f(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f21476a instanceof C1641g1;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f21476a != null;
    }

    public final String toString() {
        String strConcat;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("[status=");
        if (this.f21476a instanceof C1641g1) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            e(sb2);
        } else {
            try {
                strConcat = a();
            } catch (RuntimeException e10) {
                strConcat = "Exception thrown from implementation: ".concat(String.valueOf(e10.getClass()));
            }
            if (strConcat != null && !strConcat.isEmpty()) {
                sb2.append("PENDING, info=[");
                sb2.append(strConcat);
                sb2.append("]");
            } else if (isDone()) {
                e(sb2);
            } else {
                sb2.append("PENDING");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j10, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j10);
        if (!Thread.interrupted()) {
            Object obj = this.f21476a;
            if (obj != null) {
                return h(obj);
            }
            long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
            if (nanos >= 1000) {
                L3 l10 = this.f21478c;
                L3 l11 = L3.f21462c;
                if (l10 != l11) {
                    L3 l12 = new L3();
                    while (true) {
                        H0 h10 = f21474f;
                        h10.a(l12, l10);
                        if (h10.e(this, l10, l12)) {
                            do {
                                LockSupport.parkNanos(this, nanos);
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.f21476a;
                                    if (obj2 != null) {
                                        return h(obj2);
                                    }
                                    nanos = jNanoTime - System.nanoTime();
                                } else {
                                    g(l12);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            g(l12);
                            break;
                        }
                        l10 = this.f21478c;
                        if (l10 == l11) {
                        }
                    }
                }
                return h(this.f21476a);
            }
            while (nanos > 0) {
                Object obj3 = this.f21476a;
                if (obj3 != null) {
                    return h(obj3);
                }
                if (!Thread.interrupted()) {
                    nanos = jNanoTime - System.nanoTime();
                } else {
                    throw new InterruptedException();
                }
            }
            String string = toString();
            String string2 = timeUnit.toString();
            Locale locale = Locale.ROOT;
            String lowerCase = string2.toLowerCase(locale);
            String strConcat = "Waited " + j10 + " " + timeUnit.toString().toLowerCase(locale);
            if (nanos + 1000 < 0) {
                String strConcat2 = strConcat.concat(" (plus ");
                long j11 = -nanos;
                long jConvert = timeUnit.convert(j11, TimeUnit.NANOSECONDS);
                long nanos2 = j11 - timeUnit.toNanos(jConvert);
                boolean z10 = jConvert == 0 || nanos2 > 1000;
                if (jConvert > 0) {
                    String strConcat3 = strConcat2 + jConvert + " " + lowerCase;
                    if (z10) {
                        strConcat3 = strConcat3.concat(com.amazon.a.a.o.b.f.f17904a);
                    }
                    strConcat2 = strConcat3.concat(" ");
                }
                if (z10) {
                    strConcat2 = strConcat2 + nanos2 + " nanoseconds ";
                }
                strConcat = strConcat2.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(strConcat.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(strConcat + " for " + string);
        }
        throw new InterruptedException();
    }
}
