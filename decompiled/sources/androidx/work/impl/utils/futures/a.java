package androidx.work.impl.utils.futures;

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
    static final boolean f16716d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Logger f16717e = Logger.getLogger(a.class.getName());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final b f16718f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Object f16719g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    volatile Object f16720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile e f16721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    volatile i f16722c;

    private static abstract class b {
        private b() {
        }

        abstract boolean a(a aVar, e eVar, e eVar2);

        abstract boolean b(a aVar, Object obj, Object obj2);

        abstract boolean c(a aVar, i iVar, i iVar2);

        abstract void d(i iVar, i iVar2);

        abstract void e(i iVar, Thread thread);
    }

    private static final class c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final c f16723c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final c f16724d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final boolean f16725a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Throwable f16726b;

        static {
            if (a.f16716d) {
                f16724d = null;
                f16723c = null;
            } else {
                f16724d = new c(false, null);
                f16723c = new c(true, null);
            }
        }

        c(boolean z10, Throwable th) {
            this.f16725a = z10;
            this.f16726b = th;
        }
    }

    private static final class d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final d f16727b = new d(new C0295a("Failure occurred while trying to finish a future."));

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Throwable f16728a;

        /* JADX INFO: renamed from: androidx.work.impl.utils.futures.a$d$a, reason: collision with other inner class name */
        class C0295a extends Throwable {
            C0295a(String str) {
                super(str);
            }

            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        }

        d(Throwable th) {
            this.f16728a = (Throwable) a.e(th);
        }
    }

    private static final class e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final e f16729d = new e(null, null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Runnable f16730a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Executor f16731b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        e f16732c;

        e(Runnable runnable, Executor executor) {
            this.f16730a = runnable;
            this.f16731b = executor;
        }
    }

    private static final class f extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f16733a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f16734b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f16735c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f16736d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f16737e;

        f(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
            super();
            this.f16733a = atomicReferenceFieldUpdater;
            this.f16734b = atomicReferenceFieldUpdater2;
            this.f16735c = atomicReferenceFieldUpdater3;
            this.f16736d = atomicReferenceFieldUpdater4;
            this.f16737e = atomicReferenceFieldUpdater5;
        }

        @Override // androidx.work.impl.utils.futures.a.b
        boolean a(a aVar, e eVar, e eVar2) {
            return androidx.concurrent.futures.b.a(this.f16736d, aVar, eVar, eVar2);
        }

        @Override // androidx.work.impl.utils.futures.a.b
        boolean b(a aVar, Object obj, Object obj2) {
            return androidx.concurrent.futures.b.a(this.f16737e, aVar, obj, obj2);
        }

        @Override // androidx.work.impl.utils.futures.a.b
        boolean c(a aVar, i iVar, i iVar2) {
            return androidx.concurrent.futures.b.a(this.f16735c, aVar, iVar, iVar2);
        }

        @Override // androidx.work.impl.utils.futures.a.b
        void d(i iVar, i iVar2) {
            this.f16734b.lazySet(iVar, iVar2);
        }

        @Override // androidx.work.impl.utils.futures.a.b
        void e(i iVar, Thread thread) {
            this.f16733a.lazySet(iVar, thread);
        }
    }

    private static final class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final a f16738a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final p f16739b;

        g(a aVar, p pVar) {
            this.f16738a = aVar;
            this.f16739b = pVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f16738a.f16720a != this) {
                return;
            }
            if (a.f16718f.b(this.f16738a, this, a.k(this.f16739b))) {
                a.g(this.f16738a);
            }
        }
    }

    private static final class h extends b {
        h() {
            super();
        }

        @Override // androidx.work.impl.utils.futures.a.b
        boolean a(a aVar, e eVar, e eVar2) {
            synchronized (aVar) {
                try {
                    if (aVar.f16721b != eVar) {
                        return false;
                    }
                    aVar.f16721b = eVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.work.impl.utils.futures.a.b
        boolean b(a aVar, Object obj, Object obj2) {
            synchronized (aVar) {
                try {
                    if (aVar.f16720a != obj) {
                        return false;
                    }
                    aVar.f16720a = obj2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.work.impl.utils.futures.a.b
        boolean c(a aVar, i iVar, i iVar2) {
            synchronized (aVar) {
                try {
                    if (aVar.f16722c != iVar) {
                        return false;
                    }
                    aVar.f16722c = iVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.work.impl.utils.futures.a.b
        void d(i iVar, i iVar2) {
            iVar.f16742b = iVar2;
        }

        @Override // androidx.work.impl.utils.futures.a.b
        void e(i iVar, Thread thread) {
            iVar.f16741a = thread;
        }
    }

    private static final class i {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final i f16740c = new i(false);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        volatile Thread f16741a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        volatile i f16742b;

        i(boolean z10) {
        }

        void a(i iVar) {
            a.f16718f.d(this, iVar);
        }

        void b() {
            Thread thread = this.f16741a;
            if (thread != null) {
                this.f16741a = null;
                LockSupport.unpark(thread);
            }
        }

        i() {
            a.f16718f.e(this, Thread.currentThread());
        }
    }

    static {
        b hVar;
        try {
            hVar = new f(AtomicReferenceFieldUpdater.newUpdater(i.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(i.class, i.class, "b"), AtomicReferenceFieldUpdater.newUpdater(a.class, i.class, "c"), AtomicReferenceFieldUpdater.newUpdater(a.class, e.class, "b"), AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "a"));
            th = null;
        } catch (Throwable th) {
            th = th;
            hVar = new h();
        }
        f16718f = hVar;
        if (th != null) {
            f16717e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f16719g = new Object();
    }

    protected a() {
    }

    private void a(StringBuilder sb2) {
        try {
            Object objL = l(this);
            sb2.append("SUCCESS, result=[");
            sb2.append(t(objL));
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

    private static CancellationException d(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    static Object e(Object obj) {
        obj.getClass();
        return obj;
    }

    private e f(e eVar) {
        e eVar2;
        do {
            eVar2 = this.f16721b;
        } while (!f16718f.a(this, eVar2, e.f16729d));
        e eVar3 = eVar;
        e eVar4 = eVar2;
        while (eVar4 != null) {
            e eVar5 = eVar4.f16732c;
            eVar4.f16732c = eVar3;
            eVar3 = eVar4;
            eVar4 = eVar5;
        }
        return eVar3;
    }

    static void g(a aVar) {
        e eVar = null;
        while (true) {
            aVar.o();
            aVar.c();
            e eVarF = aVar.f(eVar);
            while (eVarF != null) {
                eVar = eVarF.f16732c;
                Runnable runnable = eVarF.f16730a;
                if (runnable instanceof g) {
                    g gVar = (g) runnable;
                    aVar = gVar.f16738a;
                    if (aVar.f16720a == gVar) {
                        if (f16718f.b(aVar, gVar, k(gVar.f16739b))) {
                        }
                    } else {
                        continue;
                    }
                } else {
                    h(runnable, eVarF.f16731b);
                }
                eVarF = eVar;
            }
            return;
        }
    }

    private static void h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            f16717e.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e10);
        }
    }

    private Object j(Object obj) throws ExecutionException {
        if (obj instanceof c) {
            throw d("Task was cancelled.", ((c) obj).f16726b);
        }
        if (obj instanceof d) {
            throw new ExecutionException(((d) obj).f16728a);
        }
        if (obj == f16719g) {
            return null;
        }
        return obj;
    }

    static Object k(p pVar) {
        if (pVar instanceof a) {
            Object obj = ((a) pVar).f16720a;
            if (!(obj instanceof c)) {
                return obj;
            }
            c cVar = (c) obj;
            if (cVar.f16725a) {
                return cVar.f16726b != null ? new c(false, cVar.f16726b) : c.f16724d;
            }
            return obj;
        }
        boolean zIsCancelled = pVar.isCancelled();
        if ((!f16716d) && zIsCancelled) {
            return c.f16724d;
        }
        try {
            Object objL = l(pVar);
            return objL == null ? f16719g : objL;
        } catch (CancellationException e10) {
            if (zIsCancelled) {
                return new c(false, e10);
            }
            return new d(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + pVar, e10));
        } catch (ExecutionException e11) {
            return new d(e11.getCause());
        } catch (Throwable th) {
            return new d(th);
        }
    }

    private static Object l(Future future) {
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

    private void o() {
        i iVar;
        do {
            iVar = this.f16722c;
        } while (!f16718f.c(this, iVar, i.f16740c));
        while (iVar != null) {
            iVar.b();
            iVar = iVar.f16742b;
        }
    }

    private void p(i iVar) {
        iVar.f16741a = null;
        while (true) {
            i iVar2 = this.f16722c;
            if (iVar2 == i.f16740c) {
                return;
            }
            i iVar3 = null;
            while (iVar2 != null) {
                i iVar4 = iVar2.f16742b;
                if (iVar2.f16741a != null) {
                    iVar3 = iVar2;
                } else if (iVar3 != null) {
                    iVar3.f16742b = iVar4;
                    if (iVar3.f16741a == null) {
                    }
                } else if (!f16718f.c(this, iVar2, iVar4)) {
                }
                iVar2 = iVar4;
            }
            return;
        }
    }

    private String t(Object obj) {
        return obj == this ? "this future" : String.valueOf(obj);
    }

    @Override // com.google.common.util.concurrent.p
    public final void b(Runnable runnable, Executor executor) {
        e(runnable);
        e(executor);
        e eVar = this.f16721b;
        if (eVar != e.f16729d) {
            e eVar2 = new e(runnable, executor);
            do {
                eVar2.f16732c = eVar;
                if (f16718f.a(this, eVar, eVar2)) {
                    return;
                } else {
                    eVar = this.f16721b;
                }
            } while (eVar != e.f16729d);
        }
        h(runnable, executor);
    }

    protected void c() {
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        c cVar;
        Object obj = this.f16720a;
        if (!(obj == null) && !(obj instanceof g)) {
            return false;
        }
        if (f16716d) {
            cVar = new c(z10, new CancellationException("Future.cancel() was called."));
        } else {
            cVar = z10 ? c.f16723c : c.f16724d;
        }
        a aVar = this;
        boolean z11 = false;
        while (true) {
            if (f16718f.b(aVar, obj, cVar)) {
                if (z10) {
                    aVar.m();
                }
                g(aVar);
                if (obj instanceof g) {
                    p pVar = ((g) obj).f16739b;
                    if (pVar instanceof a) {
                        aVar = (a) pVar;
                        obj = aVar.f16720a;
                        if ((obj == null) | (obj instanceof g)) {
                            z11 = true;
                        }
                    } else {
                        pVar.cancel(z10);
                    }
                }
                return true;
            }
            obj = aVar.f16720a;
            if (!(obj instanceof g)) {
                return z11;
            }
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j10, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j10);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f16720a;
        if ((obj != null) && (!(obj instanceof g))) {
            return j(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            i iVar = this.f16722c;
            if (iVar != i.f16740c) {
                i iVar2 = new i();
                while (true) {
                    iVar2.a(iVar);
                    if (f16718f.c(this, iVar, iVar2)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                p(iVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f16720a;
                            if ((obj2 != null) && (!(obj2 instanceof g))) {
                                return j(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        p(iVar2);
                        break;
                    }
                    iVar = this.f16722c;
                    if (iVar == i.f16740c) {
                    }
                }
            }
            return j(this.f16720a);
        }
        while (nanos > 0) {
            Object obj3 = this.f16720a;
            if ((obj3 != null) && (!(obj3 instanceof g))) {
                return j(obj3);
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
        return this.f16720a instanceof c;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.f16720a;
        return (!(obj instanceof g)) & (obj != null);
    }

    protected void m() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected String n() {
        Object obj = this.f16720a;
        if (obj instanceof g) {
            return "setFuture=[" + t(((g) obj).f16739b) + "]";
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    protected boolean q(Object obj) {
        if (obj == null) {
            obj = f16719g;
        }
        if (!f16718f.b(this, null, obj)) {
            return false;
        }
        g(this);
        return true;
    }

    protected boolean r(Throwable th) {
        if (!f16718f.b(this, null, new d((Throwable) e(th)))) {
            return false;
        }
        g(this);
        return true;
    }

    protected boolean s(p pVar) {
        d dVar;
        e(pVar);
        Object obj = this.f16720a;
        if (obj == null) {
            if (pVar.isDone()) {
                if (!f16718f.b(this, null, k(pVar))) {
                    return false;
                }
                g(this);
                return true;
            }
            g gVar = new g(this, pVar);
            if (f16718f.b(this, null, gVar)) {
                try {
                    pVar.b(gVar, androidx.work.impl.utils.futures.b.INSTANCE);
                } catch (Throwable th) {
                    try {
                        dVar = new d(th);
                    } catch (Throwable unused) {
                        dVar = d.f16727b;
                    }
                    f16718f.b(this, gVar, dVar);
                }
                return true;
            }
            obj = this.f16720a;
        }
        if (obj instanceof c) {
            pVar.cancel(((c) obj).f16725a);
        }
        return false;
    }

    public String toString() {
        String strN;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("[status=");
        if (isCancelled()) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            a(sb2);
        } else {
            try {
                strN = n();
            } catch (RuntimeException e10) {
                strN = "Exception thrown from implementation: " + e10.getClass();
            }
            if (strN != null && !strN.isEmpty()) {
                sb2.append("PENDING, info=[");
                sb2.append(strN);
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

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f16720a;
            if ((obj2 != null) & (!(obj2 instanceof g))) {
                return j(obj2);
            }
            i iVar = this.f16722c;
            if (iVar != i.f16740c) {
                i iVar2 = new i();
                do {
                    iVar2.a(iVar);
                    if (f16718f.c(this, iVar, iVar2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f16720a;
                            } else {
                                p(iVar2);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof g))));
                        return j(obj);
                    }
                    iVar = this.f16722c;
                } while (iVar != i.f16740c);
            }
            return j(this.f16720a);
        }
        throw new InterruptedException();
    }
}
