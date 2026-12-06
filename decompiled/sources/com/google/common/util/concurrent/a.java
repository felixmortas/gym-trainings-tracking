package com.google.common.util.concurrent;

import com.google.android.gms.internal.play_billing.AbstractC1699s0;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Locale;
import java.util.Objects;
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
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a extends N6.a implements p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final boolean f23245d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final o f23246e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final b f23247f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Object f23248g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Object f23249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile e f23250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile l f23251c;

    private static abstract class b {
        private b() {
        }

        abstract boolean a(a aVar, e eVar, e eVar2);

        abstract boolean b(a aVar, Object obj, Object obj2);

        abstract boolean c(a aVar, l lVar, l lVar2);

        abstract e d(a aVar, e eVar);

        abstract l e(a aVar, l lVar);

        abstract void f(l lVar, l lVar2);

        abstract void g(l lVar, Thread thread);
    }

    private static final class c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final c f23252c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final c f23253d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final boolean f23254a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Throwable f23255b;

        static {
            if (a.f23245d) {
                f23253d = null;
                f23252c = null;
            } else {
                f23253d = new c(false, null);
                f23252c = new c(true, null);
            }
        }

        c(boolean z10, Throwable th) {
            this.f23254a = z10;
            this.f23255b = th;
        }
    }

    private static final class d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final d f23256b = new d(new C0382a("Failure occurred while trying to finish a future."));

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Throwable f23257a;

        /* JADX INFO: renamed from: com.google.common.util.concurrent.a$d$a, reason: collision with other inner class name */
        class C0382a extends Throwable {
            C0382a(String str) {
                super(str);
            }

            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        }

        d(Throwable th) {
            this.f23257a = (Throwable) K6.m.j(th);
        }
    }

    private static final class f extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f23262a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f23263b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f23264c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f23265d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f23266e;

        f(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
            super();
            this.f23262a = atomicReferenceFieldUpdater;
            this.f23263b = atomicReferenceFieldUpdater2;
            this.f23264c = atomicReferenceFieldUpdater3;
            this.f23265d = atomicReferenceFieldUpdater4;
            this.f23266e = atomicReferenceFieldUpdater5;
        }

        @Override // com.google.common.util.concurrent.a.b
        boolean a(a aVar, e eVar, e eVar2) {
            return androidx.concurrent.futures.b.a(this.f23265d, aVar, eVar, eVar2);
        }

        @Override // com.google.common.util.concurrent.a.b
        boolean b(a aVar, Object obj, Object obj2) {
            return androidx.concurrent.futures.b.a(this.f23266e, aVar, obj, obj2);
        }

        @Override // com.google.common.util.concurrent.a.b
        boolean c(a aVar, l lVar, l lVar2) {
            return androidx.concurrent.futures.b.a(this.f23264c, aVar, lVar, lVar2);
        }

        @Override // com.google.common.util.concurrent.a.b
        e d(a aVar, e eVar) {
            return (e) this.f23265d.getAndSet(aVar, eVar);
        }

        @Override // com.google.common.util.concurrent.a.b
        l e(a aVar, l lVar) {
            return (l) this.f23264c.getAndSet(aVar, lVar);
        }

        @Override // com.google.common.util.concurrent.a.b
        void f(l lVar, l lVar2) {
            this.f23263b.lazySet(lVar, lVar2);
        }

        @Override // com.google.common.util.concurrent.a.b
        void g(l lVar, Thread thread) {
            this.f23262a.lazySet(lVar, thread);
        }
    }

    private static final class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final a f23267a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final p f23268b;

        g(a aVar, p pVar) {
            this.f23267a = aVar;
            this.f23268b = pVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f23267a.f23249a != this) {
                return;
            }
            if (a.f23247f.b(this.f23267a, this, a.w(this.f23268b))) {
                a.t(this.f23267a, false);
            }
        }
    }

    private static final class h extends b {
        private h() {
            super();
        }

        @Override // com.google.common.util.concurrent.a.b
        boolean a(a aVar, e eVar, e eVar2) {
            synchronized (aVar) {
                try {
                    if (aVar.f23250b != eVar) {
                        return false;
                    }
                    aVar.f23250b = eVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.common.util.concurrent.a.b
        boolean b(a aVar, Object obj, Object obj2) {
            synchronized (aVar) {
                try {
                    if (aVar.f23249a != obj) {
                        return false;
                    }
                    aVar.f23249a = obj2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.common.util.concurrent.a.b
        boolean c(a aVar, l lVar, l lVar2) {
            synchronized (aVar) {
                try {
                    if (aVar.f23251c != lVar) {
                        return false;
                    }
                    aVar.f23251c = lVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.common.util.concurrent.a.b
        e d(a aVar, e eVar) {
            e eVar2;
            synchronized (aVar) {
                try {
                    eVar2 = aVar.f23250b;
                    if (eVar2 != eVar) {
                        aVar.f23250b = eVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return eVar2;
        }

        @Override // com.google.common.util.concurrent.a.b
        l e(a aVar, l lVar) {
            l lVar2;
            synchronized (aVar) {
                try {
                    lVar2 = aVar.f23251c;
                    if (lVar2 != lVar) {
                        aVar.f23251c = lVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return lVar2;
        }

        @Override // com.google.common.util.concurrent.a.b
        void f(l lVar, l lVar2) {
            lVar.f23277b = lVar2;
        }

        @Override // com.google.common.util.concurrent.a.b
        void g(l lVar, Thread thread) {
            lVar.f23276a = thread;
        }
    }

    interface i extends p {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static abstract class j extends a implements i {
        j() {
        }

        @Override // com.google.common.util.concurrent.a, com.google.common.util.concurrent.p
        public final void b(Runnable runnable, Executor executor) {
            super.b(runnable, executor);
        }

        @Override // com.google.common.util.concurrent.a, java.util.concurrent.Future
        public final boolean cancel(boolean z10) {
            return super.cancel(z10);
        }

        @Override // com.google.common.util.concurrent.a, java.util.concurrent.Future
        public Object get() {
            return super.get();
        }

        @Override // com.google.common.util.concurrent.a, java.util.concurrent.Future
        public final boolean isCancelled() {
            return super.isCancelled();
        }

        @Override // com.google.common.util.concurrent.a, java.util.concurrent.Future
        public final boolean isDone() {
            return super.isDone();
        }

        @Override // com.google.common.util.concurrent.a, java.util.concurrent.Future
        public final Object get(long j10, TimeUnit timeUnit) {
            return super.get(j10, timeUnit);
        }
    }

    private static final class k extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Unsafe f23269a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final long f23270b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final long f23271c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final long f23272d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static final long f23273e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final long f23274f;

        /* JADX INFO: renamed from: com.google.common.util.concurrent.a$k$a, reason: collision with other inner class name */
        class C0383a implements PrivilegedExceptionAction {
            C0383a() {
            }

            @Override // java.security.PrivilegedExceptionAction
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Unsafe run() throws IllegalAccessException {
                for (Field field : Unsafe.class.getDeclaredFields()) {
                    field.setAccessible(true);
                    Object obj = field.get(null);
                    if (Unsafe.class.isInstance(obj)) {
                        return (Unsafe) Unsafe.class.cast(obj);
                    }
                }
                throw new NoSuchFieldError("the Unsafe");
            }
        }

        static {
            Unsafe unsafe;
            try {
                try {
                    unsafe = Unsafe.getUnsafe();
                } catch (PrivilegedActionException e10) {
                    throw new RuntimeException("Could not initialize intrinsics", e10.getCause());
                }
            } catch (SecurityException unused) {
                unsafe = (Unsafe) AccessController.doPrivileged(new C0383a());
            }
            try {
                f23271c = unsafe.objectFieldOffset(a.class.getDeclaredField("c"));
                f23270b = unsafe.objectFieldOffset(a.class.getDeclaredField("b"));
                f23272d = unsafe.objectFieldOffset(a.class.getDeclaredField("a"));
                f23273e = unsafe.objectFieldOffset(l.class.getDeclaredField("a"));
                f23274f = unsafe.objectFieldOffset(l.class.getDeclaredField("b"));
                f23269a = unsafe;
            } catch (NoSuchFieldException e11) {
                throw new RuntimeException(e11);
            }
        }

        private k() {
            super();
        }

        @Override // com.google.common.util.concurrent.a.b
        boolean a(a aVar, e eVar, e eVar2) {
            return AbstractC1699s0.a(f23269a, aVar, f23270b, eVar, eVar2);
        }

        @Override // com.google.common.util.concurrent.a.b
        boolean b(a aVar, Object obj, Object obj2) {
            return AbstractC1699s0.a(f23269a, aVar, f23272d, obj, obj2);
        }

        @Override // com.google.common.util.concurrent.a.b
        boolean c(a aVar, l lVar, l lVar2) {
            return AbstractC1699s0.a(f23269a, aVar, f23271c, lVar, lVar2);
        }

        @Override // com.google.common.util.concurrent.a.b
        e d(a aVar, e eVar) {
            e eVar2;
            do {
                eVar2 = aVar.f23250b;
                if (eVar == eVar2) {
                    break;
                }
            } while (!a(aVar, eVar2, eVar));
            return eVar2;
        }

        @Override // com.google.common.util.concurrent.a.b
        l e(a aVar, l lVar) {
            l lVar2;
            do {
                lVar2 = aVar.f23251c;
                if (lVar == lVar2) {
                    break;
                }
            } while (!c(aVar, lVar2, lVar));
            return lVar2;
        }

        @Override // com.google.common.util.concurrent.a.b
        void f(l lVar, l lVar2) {
            f23269a.putObject(lVar, f23274f, lVar2);
        }

        @Override // com.google.common.util.concurrent.a.b
        void g(l lVar, Thread thread) {
            f23269a.putObject(lVar, f23273e, thread);
        }
    }

    private static final class l {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final l f23275c = new l(false);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        volatile Thread f23276a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        volatile l f23277b;

        l(boolean z10) {
        }

        void a(l lVar) {
            a.f23247f.f(this, lVar);
        }

        void b() {
            Thread thread = this.f23276a;
            if (thread != null) {
                this.f23276a = null;
                LockSupport.unpark(thread);
            }
        }

        l() {
            a.f23247f.g(this, Thread.currentThread());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.util.logging.Logger] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Error] */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.google.common.util.concurrent.a$a] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r5v3 */
    static {
        boolean z10;
        Throwable th;
        b fVar;
        try {
            z10 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z10 = false;
        }
        f23245d = z10;
        f23246e = new o(a.class);
        ?? r10 = 0;
        r10 = 0;
        try {
            fVar = new k();
            th = null;
        } catch (Error | Exception e10) {
            th = e10;
            try {
                fVar = new f(AtomicReferenceFieldUpdater.newUpdater(l.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(l.class, l.class, "b"), AtomicReferenceFieldUpdater.newUpdater(a.class, l.class, "c"), AtomicReferenceFieldUpdater.newUpdater(a.class, e.class, "b"), AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "a"));
            } catch (Error | Exception e11) {
                h hVar = new h();
                r10 = e11;
                fVar = hVar;
            }
        }
        f23247f = fVar;
        if (r10 != 0) {
            o oVar = f23246e;
            Logger loggerA = oVar.a();
            Level level = Level.SEVERE;
            loggerA.log(level, "UnsafeAtomicHelper is broken!", th);
            oVar.a().log(level, "SafeAtomicHelper is broken!", r10);
        }
        f23248g = new Object();
    }

    protected a() {
    }

    private void B() {
        for (l lVarE = f23247f.e(this, l.f23275c); lVarE != null; lVarE = lVarE.f23277b) {
            lVarE.b();
        }
    }

    private void C(l lVar) {
        lVar.f23276a = null;
        while (true) {
            l lVar2 = this.f23251c;
            if (lVar2 == l.f23275c) {
                return;
            }
            l lVar3 = null;
            while (lVar2 != null) {
                l lVar4 = lVar2.f23277b;
                if (lVar2.f23276a != null) {
                    lVar3 = lVar2;
                } else if (lVar3 != null) {
                    lVar3.f23277b = lVar4;
                    if (lVar3.f23276a == null) {
                    }
                } else if (!f23247f.c(this, lVar2, lVar4)) {
                }
                lVar2 = lVar4;
            }
            return;
        }
    }

    private void m(StringBuilder sb2) {
        try {
            Object objX = x(this);
            sb2.append("SUCCESS, result=[");
            p(sb2, objX);
            sb2.append("]");
        } catch (CancellationException unused) {
            sb2.append("CANCELLED");
        } catch (ExecutionException e10) {
            sb2.append("FAILURE, cause=[");
            sb2.append(e10.getCause());
            sb2.append("]");
        } catch (Exception e11) {
            sb2.append("UNKNOWN, cause=[");
            sb2.append(e11.getClass());
            sb2.append(" thrown from get()]");
        }
    }

    private void n(StringBuilder sb2) {
        String strA;
        int length = sb2.length();
        sb2.append("PENDING");
        Object obj = this.f23249a;
        if (obj instanceof g) {
            sb2.append(", setFuture=[");
            q(sb2, ((g) obj).f23268b);
            sb2.append("]");
        } else {
            try {
                strA = K6.q.a(A());
            } catch (Exception | StackOverflowError e10) {
                strA = "Exception thrown from implementation: " + e10.getClass();
            }
            if (strA != null) {
                sb2.append(", info=[");
                sb2.append(strA);
                sb2.append("]");
            }
        }
        if (isDone()) {
            sb2.delete(length, sb2.length());
            m(sb2);
        }
    }

    private void p(StringBuilder sb2, Object obj) {
        if (obj == null) {
            sb2.append("null");
        } else {
            if (obj == this) {
                sb2.append("this future");
                return;
            }
            sb2.append(obj.getClass().getName());
            sb2.append("@");
            sb2.append(Integer.toHexString(System.identityHashCode(obj)));
        }
    }

    private void q(StringBuilder sb2, Object obj) {
        try {
            if (obj == this) {
                sb2.append("this future");
            } else {
                sb2.append(obj);
            }
        } catch (Exception e10) {
            e = e10;
            sb2.append("Exception thrown from implementation: ");
            sb2.append(e.getClass());
        } catch (StackOverflowError e11) {
            e = e11;
            sb2.append("Exception thrown from implementation: ");
            sb2.append(e.getClass());
        }
    }

    private static CancellationException r(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    private e s(e eVar) {
        e eVar2 = eVar;
        e eVarD = f23247f.d(this, e.f23258d);
        while (eVarD != null) {
            e eVar3 = eVarD.f23261c;
            eVarD.f23261c = eVar2;
            eVar2 = eVarD;
            eVarD = eVar3;
        }
        return eVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void t(a aVar, boolean z10) {
        e eVar = null;
        while (true) {
            aVar.B();
            if (z10) {
                aVar.y();
                z10 = false;
            }
            aVar.o();
            e eVarS = aVar.s(eVar);
            while (eVarS != null) {
                eVar = eVarS.f23261c;
                Runnable runnable = eVarS.f23259a;
                Objects.requireNonNull(runnable);
                Runnable runnable2 = runnable;
                if (runnable2 instanceof g) {
                    g gVar = (g) runnable2;
                    aVar = gVar.f23267a;
                    if (aVar.f23249a == gVar) {
                        if (f23247f.b(aVar, gVar, w(gVar.f23268b))) {
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = eVarS.f23260b;
                    Objects.requireNonNull(executor);
                    u(runnable2, executor);
                }
                eVarS = eVar;
            }
            return;
        }
    }

    private static void u(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e10) {
            f23246e.a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e10);
        }
    }

    private Object v(Object obj) throws ExecutionException {
        if (obj instanceof c) {
            throw r("Task was cancelled.", ((c) obj).f23255b);
        }
        if (obj instanceof d) {
            throw new ExecutionException(((d) obj).f23257a);
        }
        return obj == f23248g ? t.b() : obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static Object w(p pVar) {
        Throwable thA;
        if (pVar instanceof i) {
            Object cVar = ((a) pVar).f23249a;
            if (cVar instanceof c) {
                c cVar2 = (c) cVar;
                if (cVar2.f23254a) {
                    cVar = cVar2.f23255b != null ? new c(false, cVar2.f23255b) : c.f23253d;
                }
            }
            Objects.requireNonNull(cVar);
            return cVar;
        }
        if ((pVar instanceof N6.a) && (thA = N6.b.a((N6.a) pVar)) != null) {
            return new d(thA);
        }
        boolean zIsCancelled = pVar.isCancelled();
        if ((!f23245d) && zIsCancelled) {
            c cVar3 = c.f23253d;
            Objects.requireNonNull(cVar3);
            return cVar3;
        }
        try {
            Object objX = x(pVar);
            if (!zIsCancelled) {
                return objX == null ? f23248g : objX;
            }
            return new c(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + pVar));
        } catch (Error | Exception e10) {
            return new d(e10);
        } catch (CancellationException e11) {
            if (zIsCancelled) {
                return new c(false, e11);
            }
            return new d(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + pVar, e11));
        } catch (ExecutionException e12) {
            if (!zIsCancelled) {
                return new d(e12.getCause());
            }
            return new c(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + pVar, e12));
        }
    }

    private static Object x(Future future) {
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

    /* JADX WARN: Multi-variable type inference failed */
    protected String A() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    protected boolean D(Object obj) {
        if (obj == null) {
            obj = f23248g;
        }
        if (!f23247f.b(this, null, obj)) {
            return false;
        }
        t(this, false);
        return true;
    }

    protected boolean E(Throwable th) {
        if (!f23247f.b(this, null, new d((Throwable) K6.m.j(th)))) {
            return false;
        }
        t(this, false);
        return true;
    }

    protected boolean F(p pVar) {
        d dVar;
        K6.m.j(pVar);
        Object obj = this.f23249a;
        if (obj == null) {
            if (pVar.isDone()) {
                if (!f23247f.b(this, null, w(pVar))) {
                    return false;
                }
                t(this, false);
                return true;
            }
            g gVar = new g(this, pVar);
            if (f23247f.b(this, null, gVar)) {
                try {
                    pVar.b(gVar, com.google.common.util.concurrent.e.INSTANCE);
                } catch (Throwable th) {
                    try {
                        dVar = new d(th);
                    } catch (Error | Exception unused) {
                        dVar = d.f23256b;
                    }
                    f23247f.b(this, gVar, dVar);
                }
                return true;
            }
            obj = this.f23249a;
        }
        if (obj instanceof c) {
            pVar.cancel(((c) obj).f23254a);
        }
        return false;
    }

    protected final boolean G() {
        Object obj = this.f23249a;
        return (obj instanceof c) && ((c) obj).f23254a;
    }

    @Override // N6.a
    protected final Throwable a() {
        if (!(this instanceof i)) {
            return null;
        }
        Object obj = this.f23249a;
        if (obj instanceof d) {
            return ((d) obj).f23257a;
        }
        return null;
    }

    @Override // com.google.common.util.concurrent.p
    public void b(Runnable runnable, Executor executor) {
        e eVar;
        K6.m.k(runnable, "Runnable was null.");
        K6.m.k(executor, "Executor was null.");
        if (!isDone() && (eVar = this.f23250b) != e.f23258d) {
            e eVar2 = new e(runnable, executor);
            do {
                eVar2.f23261c = eVar;
                if (f23247f.a(this, eVar, eVar2)) {
                    return;
                } else {
                    eVar = this.f23250b;
                }
            } while (eVar != e.f23258d);
        }
        u(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        c cVar;
        Object obj = this.f23249a;
        if (!(obj == null) && !(obj instanceof g)) {
            return false;
        }
        if (f23245d) {
            cVar = new c(z10, new CancellationException("Future.cancel() was called."));
        } else {
            cVar = z10 ? c.f23252c : c.f23253d;
            Objects.requireNonNull(cVar);
        }
        a aVar = this;
        boolean z11 = false;
        while (true) {
            if (f23247f.b(aVar, obj, cVar)) {
                t(aVar, z10);
                if (obj instanceof g) {
                    p pVar = ((g) obj).f23268b;
                    if (pVar instanceof i) {
                        aVar = (a) pVar;
                        obj = aVar.f23249a;
                        if ((obj == null) | (obj instanceof g)) {
                            z11 = true;
                        }
                    } else {
                        pVar.cancel(z10);
                    }
                }
                return true;
            }
            obj = aVar.f23249a;
            if (!(obj instanceof g)) {
                return z11;
            }
        }
    }

    @Override // java.util.concurrent.Future
    public Object get(long j10, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j10);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f23249a;
        if ((obj != null) && (!(obj instanceof g))) {
            return v(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            l lVar = this.f23251c;
            if (lVar != l.f23275c) {
                l lVar2 = new l();
                while (true) {
                    lVar2.a(lVar);
                    if (f23247f.c(this, lVar, lVar2)) {
                        do {
                            u.a(this, nanos);
                            if (Thread.interrupted()) {
                                C(lVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f23249a;
                            if ((obj2 != null) && (!(obj2 instanceof g))) {
                                return v(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        C(lVar2);
                        break;
                    }
                    lVar = this.f23251c;
                    if (lVar == l.f23275c) {
                    }
                }
            }
            Object obj3 = this.f23249a;
            Objects.requireNonNull(obj3);
            return v(obj3);
        }
        while (nanos > 0) {
            Object obj4 = this.f23249a;
            if ((obj4 != null) && (!(obj4 instanceof g))) {
                return v(obj4);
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
    public boolean isCancelled() {
        return this.f23249a instanceof c;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        Object obj = this.f23249a;
        return (!(obj instanceof g)) & (obj != null);
    }

    protected void o() {
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb2.append(getClass().getSimpleName());
        } else {
            sb2.append(getClass().getName());
        }
        sb2.append('@');
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("[status=");
        if (isCancelled()) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            m(sb2);
        } else {
            n(sb2);
        }
        sb2.append("]");
        return sb2.toString();
    }

    protected void y() {
    }

    final void z(Future future) {
        if ((future != null) && isCancelled()) {
            future.cancel(G());
        }
    }

    private static final class e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final e f23258d = new e();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Runnable f23259a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Executor f23260b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        e f23261c;

        e(Runnable runnable, Executor executor) {
            this.f23259a = runnable;
            this.f23260b = executor;
        }

        e() {
            this.f23259a = null;
            this.f23260b = null;
        }
    }

    @Override // java.util.concurrent.Future
    public Object get() throws InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f23249a;
            if ((obj2 != null) & (!(obj2 instanceof g))) {
                return v(obj2);
            }
            l lVar = this.f23251c;
            if (lVar != l.f23275c) {
                l lVar2 = new l();
                do {
                    lVar2.a(lVar);
                    if (f23247f.c(this, lVar, lVar2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f23249a;
                            } else {
                                C(lVar2);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof g))));
                        return v(obj);
                    }
                    lVar = this.f23251c;
                } while (lVar != l.f23275c);
            }
            Object obj3 = this.f23249a;
            Objects.requireNonNull(obj3);
            return v(obj3);
        }
        throw new InterruptedException();
    }
}
