package androidx.concurrent.futures;

import com.google.common.util.concurrent.p;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final boolean f12019d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Logger f12020e = Logger.getLogger(a.class.getName());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final b f12021f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Object f12022g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    volatile Object f12023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile e f12024b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    volatile h f12025c;

    private static abstract class b {
        private b() {
        }

        abstract boolean a(a aVar, e eVar, e eVar2);

        abstract boolean b(a aVar, Object obj, Object obj2);

        abstract boolean c(a aVar, h hVar, h hVar2);

        abstract void d(h hVar, h hVar2);

        abstract void e(h hVar, Thread thread);
    }

    private static final class c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final c f12026c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final c f12027d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final boolean f12028a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Throwable f12029b;

        static {
            if (a.f12019d) {
                f12027d = null;
                f12026c = null;
            } else {
                f12027d = new c(false, null);
                f12026c = new c(true, null);
            }
        }

        c(boolean z10, Throwable th) {
            this.f12028a = z10;
            this.f12029b = th;
        }
    }

    private static final class d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final d f12030b = new d(new C0227a("Failure occurred while trying to finish a future."));

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Throwable f12031a;

        /* JADX INFO: renamed from: androidx.concurrent.futures.a$d$a, reason: collision with other inner class name */
        class C0227a extends Throwable {
            C0227a(String str) {
                super(str);
            }

            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        }

        d(Throwable th) {
            this.f12031a = (Throwable) a.f(th);
        }
    }

    private static final class e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final e f12032d = new e(null, null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Runnable f12033a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Executor f12034b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        e f12035c;

        e(Runnable runnable, Executor executor) {
            this.f12033a = runnable;
            this.f12034b = executor;
        }
    }

    private static final class f extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f12036a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f12037b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f12038c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f12039d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f12040e;

        f(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
            super();
            this.f12036a = atomicReferenceFieldUpdater;
            this.f12037b = atomicReferenceFieldUpdater2;
            this.f12038c = atomicReferenceFieldUpdater3;
            this.f12039d = atomicReferenceFieldUpdater4;
            this.f12040e = atomicReferenceFieldUpdater5;
        }

        @Override // androidx.concurrent.futures.a.b
        boolean a(a aVar, e eVar, e eVar2) {
            return androidx.concurrent.futures.b.a(this.f12039d, aVar, eVar, eVar2);
        }

        @Override // androidx.concurrent.futures.a.b
        boolean b(a aVar, Object obj, Object obj2) {
            return androidx.concurrent.futures.b.a(this.f12040e, aVar, obj, obj2);
        }

        @Override // androidx.concurrent.futures.a.b
        boolean c(a aVar, h hVar, h hVar2) {
            return androidx.concurrent.futures.b.a(this.f12038c, aVar, hVar, hVar2);
        }

        @Override // androidx.concurrent.futures.a.b
        void d(h hVar, h hVar2) {
            this.f12037b.lazySet(hVar, hVar2);
        }

        @Override // androidx.concurrent.futures.a.b
        void e(h hVar, Thread thread) {
            this.f12036a.lazySet(hVar, thread);
        }
    }

    private static final class g extends b {
        g() {
            super();
        }

        @Override // androidx.concurrent.futures.a.b
        boolean a(a aVar, e eVar, e eVar2) {
            synchronized (aVar) {
                try {
                    if (aVar.f12024b != eVar) {
                        return false;
                    }
                    aVar.f12024b = eVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.concurrent.futures.a.b
        boolean b(a aVar, Object obj, Object obj2) {
            synchronized (aVar) {
                try {
                    if (aVar.f12023a != obj) {
                        return false;
                    }
                    aVar.f12023a = obj2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.concurrent.futures.a.b
        boolean c(a aVar, h hVar, h hVar2) {
            synchronized (aVar) {
                try {
                    if (aVar.f12025c != hVar) {
                        return false;
                    }
                    aVar.f12025c = hVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.concurrent.futures.a.b
        void d(h hVar, h hVar2) {
            hVar.f12043b = hVar2;
        }

        @Override // androidx.concurrent.futures.a.b
        void e(h hVar, Thread thread) {
            hVar.f12042a = thread;
        }
    }

    private static final class h {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final h f12041c = new h(false);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        volatile Thread f12042a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        volatile h f12043b;

        h(boolean z10) {
        }

        void a(h hVar) {
            a.f12021f.d(this, hVar);
        }

        void b() {
            Thread thread = this.f12042a;
            if (thread != null) {
                this.f12042a = null;
                LockSupport.unpark(thread);
            }
        }

        h() {
            a.f12021f.e(this, Thread.currentThread());
        }
    }

    static {
        b gVar;
        try {
            gVar = new f(AtomicReferenceFieldUpdater.newUpdater(h.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(h.class, h.class, "b"), AtomicReferenceFieldUpdater.newUpdater(a.class, h.class, "c"), AtomicReferenceFieldUpdater.newUpdater(a.class, e.class, "b"), AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "a"));
            th = null;
        } catch (Throwable th) {
            th = th;
            gVar = new g();
        }
        f12021f = gVar;
        if (th != null) {
            f12020e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f12022g = new Object();
    }

    protected a() {
    }

    private void a(StringBuilder sb2) {
        try {
            Object objM = m(this);
            sb2.append("SUCCESS, result=[");
            sb2.append(u(objM));
            sb2.append("]");
        } catch (CancellationException unused) {
            sb2.append("CANCELLED");
        } catch (RuntimeException e10) {
            sb2.append("UNKNOWN, cause=[");
            sb2.append(e10.getClass());
            sb2.append(" thrown from get()]");
        } catch (ExecutionException e11) {
            sb2.append("FAILURE, cause=[");
            sb2.append(e11.getCause());
            sb2.append("]");
        }
    }

    private static CancellationException e(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    static Object f(Object obj) {
        obj.getClass();
        return obj;
    }

    private e g(e eVar) {
        e eVar2;
        do {
            eVar2 = this.f12024b;
        } while (!f12021f.a(this, eVar2, e.f12032d));
        e eVar3 = eVar;
        e eVar4 = eVar2;
        while (eVar4 != null) {
            e eVar5 = eVar4.f12035c;
            eVar4.f12035c = eVar3;
            eVar3 = eVar4;
            eVar4 = eVar5;
        }
        return eVar3;
    }

    static void h(a aVar) {
        aVar.q();
        aVar.c();
        e eVarG = aVar.g(null);
        while (eVarG != null) {
            e eVar = eVarG.f12035c;
            k(eVarG.f12033a, eVarG.f12034b);
            eVarG = eVar;
        }
    }

    private static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            f12020e.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e10);
        }
    }

    private Object l(Object obj) throws ExecutionException {
        if (obj instanceof c) {
            throw e("Task was cancelled.", ((c) obj).f12029b);
        }
        if (obj instanceof d) {
            throw new ExecutionException(((d) obj).f12031a);
        }
        if (obj == f12022g) {
            return null;
        }
        return obj;
    }

    static Object m(Future future) {
        Object obj;
        boolean z10 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z10 = true;
            } catch (Throwable th) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    private void q() {
        h hVar;
        do {
            hVar = this.f12025c;
        } while (!f12021f.c(this, hVar, h.f12041c));
        while (hVar != null) {
            hVar.b();
            hVar = hVar.f12043b;
        }
    }

    private void r(h hVar) {
        hVar.f12042a = null;
        while (true) {
            h hVar2 = this.f12025c;
            if (hVar2 == h.f12041c) {
                return;
            }
            h hVar3 = null;
            while (hVar2 != null) {
                h hVar4 = hVar2.f12043b;
                if (hVar2.f12042a != null) {
                    hVar3 = hVar2;
                } else if (hVar3 != null) {
                    hVar3.f12043b = hVar4;
                    if (hVar3.f12042a == null) {
                    }
                } else if (!f12021f.c(this, hVar2, hVar4)) {
                }
                hVar2 = hVar4;
            }
            return;
        }
    }

    private String u(Object obj) {
        return obj == this ? "this future" : String.valueOf(obj);
    }

    @Override // com.google.common.util.concurrent.p
    public final void b(Runnable runnable, Executor executor) {
        f(runnable);
        f(executor);
        e eVar = this.f12024b;
        if (eVar != e.f12032d) {
            e eVar2 = new e(runnable, executor);
            do {
                eVar2.f12035c = eVar;
                if (f12021f.a(this, eVar, eVar2)) {
                    return;
                } else {
                    eVar = this.f12024b;
                }
            } while (eVar != e.f12032d);
        }
        k(runnable, executor);
    }

    protected void c() {
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        c cVar;
        Object obj = this.f12023a;
        if (obj == null) {
            if (f12019d) {
                cVar = new c(z10, new CancellationException("Future.cancel() was called."));
            } else {
                cVar = z10 ? c.f12026c : c.f12027d;
            }
            if (f12021f.b(this, obj, cVar)) {
                if (z10) {
                    n();
                }
                h(this);
                return true;
            }
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j10, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j10);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f12023a;
        if (obj != null) {
            return l(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            h hVar = this.f12025c;
            if (hVar != h.f12041c) {
                h hVar2 = new h();
                while (true) {
                    hVar2.a(hVar);
                    if (f12021f.c(this, hVar, hVar2)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                r(hVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f12023a;
                            if (obj2 != null) {
                                return l(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        r(hVar2);
                        break;
                    }
                    hVar = this.f12025c;
                    if (hVar == h.f12041c) {
                    }
                }
            }
            return l(this.f12023a);
        }
        while (nanos > 0) {
            Object obj3 = this.f12023a;
            if (obj3 != null) {
                return l(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String str = "Waited " + j10 + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String str2 = str + " (plus ";
            long j11 = -nanos;
            long jConvert = timeUnit.convert(j11, TimeUnit.NANOSECONDS);
            long nanos2 = j11 - timeUnit.toNanos(jConvert);
            boolean z10 = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String str3 = str2 + jConvert + " " + lowerCase;
                if (z10) {
                    str3 = str3 + com.amazon.a.a.o.b.f.f17904a;
                }
                str2 = str3 + " ";
            }
            if (z10) {
                str2 = str2 + nanos2 + " nanoseconds ";
            }
            str = str2 + "delay)";
        }
        if (isDone()) {
            throw new TimeoutException(str + " but future completed as timeout expired");
        }
        throw new TimeoutException(str + " for " + string);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f12023a instanceof c;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f12023a != null;
    }

    protected void n() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected String p() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    protected boolean s(Object obj) {
        if (obj == null) {
            obj = f12022g;
        }
        if (!f12021f.b(this, null, obj)) {
            return false;
        }
        h(this);
        return true;
    }

    protected boolean t(Throwable th) {
        if (!f12021f.b(this, null, new d((Throwable) f(th)))) {
            return false;
        }
        h(this);
        return true;
    }

    public String toString() {
        String strP;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("[status=");
        if (isCancelled()) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            a(sb2);
        } else {
            try {
                strP = p();
            } catch (RuntimeException e10) {
                strP = "Exception thrown from implementation: " + e10.getClass();
            }
            if (strP != null && !strP.isEmpty()) {
                sb2.append("PENDING, info=[");
                sb2.append(strP);
                sb2.append("]");
            } else if (isDone()) {
                a(sb2);
            } else {
                sb2.append("PENDING");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    protected final boolean w() {
        Object obj = this.f12023a;
        return (obj instanceof c) && ((c) obj).f12028a;
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f12023a;
            if (obj2 != null) {
                return l(obj2);
            }
            h hVar = this.f12025c;
            if (hVar != h.f12041c) {
                h hVar2 = new h();
                do {
                    hVar2.a(hVar);
                    if (f12021f.c(this, hVar, hVar2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f12023a;
                            } else {
                                r(hVar2);
                                throw new InterruptedException();
                            }
                        } while (!(obj != null));
                        return l(obj);
                    }
                    hVar = this.f12025c;
                } while (hVar != h.f12041c);
            }
            return l(this.f12023a);
        }
        throw new InterruptedException();
    }
}
