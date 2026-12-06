package p013ac;

import Ob.k;
import Tb.AbstractC0920c;
import Tb.N;
import Yb.A;
import Yb.F;
import com.facebook.react.uimanager.ViewDefaults;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.J;
import kotlin.jvm.internal.q;
import p293vb.H;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements Executor, Closeable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0215a f10415h = new C0215a(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final AtomicLongFieldUpdater f10416i = AtomicLongFieldUpdater.newUpdater(a.class, "parkedWorkersStack");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final AtomicLongFieldUpdater f10417j = AtomicLongFieldUpdater.newUpdater(a.class, "controlState");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final AtomicIntegerFieldUpdater f10418k = AtomicIntegerFieldUpdater.newUpdater(a.class, "_isTerminated");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final F f10419l = new F("NOT_IN_STACK");
    private volatile int _isTerminated;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f10422c;
    private volatile long controlState;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f10423d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p013ac.d f10424e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p013ac.d f10425f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final A f10426g;
    private volatile long parkedWorkersStack;

    /* JADX INFO: renamed from: ac.a$a, reason: collision with other inner class name */
    public static final class C0215a {
        public /* synthetic */ C0215a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0215a() {
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f10427a;

        static {
            int[] iArr = new int[d.values().length];
            try {
                iArr[d.PARKING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d.BLOCKING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d.CPU_ACQUIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[d.DORMANT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[d.TERMINATED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f10427a = iArr;
        }
    }

    public enum d {
        CPU_ACQUIRED,
        BLOCKING,
        PARKING,
        DORMANT,
        TERMINATED
    }

    public a(int i10, int i11, long j10, String str) {
        this.f10420a = i10;
        this.f10421b = i11;
        this.f10422c = j10;
        this.f10423d = str;
        if (i10 < 1) {
            throw new IllegalArgumentException(("Core pool size " + i10 + " should be at least 1").toString());
        }
        if (i11 < i10) {
            throw new IllegalArgumentException(("Max pool size " + i11 + " should be greater than or equals to core pool size " + i10).toString());
        }
        if (i11 > 2097150) {
            throw new IllegalArgumentException(("Max pool size " + i11 + " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j10 <= 0) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j10 + " must be positive").toString());
        }
        this.f10424e = new p013ac.d();
        this.f10425f = new p013ac.d();
        this.f10426g = new A((i10 + 1) * 2);
        this.controlState = ((long) i10) << 42;
        this._isTerminated = 0;
    }

    static /* synthetic */ boolean B0(a aVar, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = f10417j.get(aVar);
        }
        return aVar.q0(j10);
    }

    private final int M(c cVar) {
        Object objI = cVar.i();
        while (objI != f10419l) {
            if (objI == null) {
                return 0;
            }
            c cVar2 = (c) objI;
            int iH = cVar2.h();
            if (iH != 0) {
                return iH;
            }
            objI = cVar2.i();
        }
        return -1;
    }

    private final boolean N0() {
        c cVarV;
        do {
            cVarV = V();
            if (cVarV == null) {
                return false;
            }
        } while (!c.j().compareAndSet(cVarV, -1, 0));
        LockSupport.unpark(cVarV);
        return true;
    }

    private final c V() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f10416i;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            c cVar = (c) this.f10426g.b((int) (2097151 & j10));
            if (cVar == null) {
                return null;
            }
            long j11 = (2097152 + j10) & (-2097152);
            int iM = M(cVar);
            if (iM >= 0 && f10416i.compareAndSet(this, j10, ((long) iM) | j11)) {
                cVar.r(f10419l);
                return cVar;
            }
        }
    }

    private final boolean b(h hVar) {
        return hVar.f10453b.b() == 1 ? this.f10425f.a(hVar) : this.f10424e.a(hVar);
    }

    private final int d() {
        synchronized (this.f10426g) {
            try {
                if (isTerminated()) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = f10417j;
                long j10 = atomicLongFieldUpdater.get(this);
                int i10 = (int) (j10 & 2097151);
                int iD = k.d(i10 - ((int) ((j10 & 4398044413952L) >> 21)), 0);
                if (iD >= this.f10420a) {
                    return 0;
                }
                if (i10 >= this.f10421b) {
                    return 0;
                }
                int i11 = ((int) (f10417j.get(this) & 2097151)) + 1;
                if (i11 <= 0 || this.f10426g.b(i11) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                c cVar = new c(this, i11);
                this.f10426g.c(i11, cVar);
                if (i11 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i12 = iD + 1;
                cVar.start();
                return i12;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void f0(long j10, boolean z10) {
        if (z10 || N0() || q0(j10)) {
            return;
        }
        N0();
    }

    private final h j0(c cVar, h hVar, boolean z10) {
        if (cVar == null || cVar.f10431c == d.TERMINATED) {
            return hVar;
        }
        if (hVar.f10453b.b() == 0 && cVar.f10431c == d.BLOCKING) {
            return hVar;
        }
        cVar.f10435g = true;
        return cVar.f10429a.a(hVar, z10);
    }

    private final c k() {
        Thread threadCurrentThread = Thread.currentThread();
        c cVar = threadCurrentThread instanceof c ? (c) threadCurrentThread : null;
        if (cVar == null || !q.b(a.this, this)) {
            return null;
        }
        return cVar;
    }

    private final boolean q0(long j10) {
        if (k.d(((int) (2097151 & j10)) - ((int) ((j10 & 4398044413952L) >> 21)), 0) < this.f10420a) {
            int iD = d();
            if (iD == 1 && this.f10420a > 1) {
                d();
            }
            if (iD > 0) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ void v(a aVar, Runnable runnable, i iVar, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            iVar = l.f10462g;
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        aVar.o(runnable, iVar, z10);
    }

    public final boolean Y(c cVar) {
        long j10;
        int iH;
        if (cVar.i() != f10419l) {
            return false;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f10416i;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            iH = cVar.h();
            cVar.r(this.f10426g.b((int) (2097151 & j10)));
        } while (!f10416i.compareAndSet(this, j10, ((2097152 + j10) & (-2097152)) | ((long) iH)));
        return true;
    }

    public final void a0(c cVar, int i10, int i11) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f10416i;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            int iM = (int) (2097151 & j10);
            long j11 = (2097152 + j10) & (-2097152);
            if (iM == i10) {
                iM = i11 == 0 ? M(cVar) : i11;
            }
            if (iM >= 0) {
                if (f10416i.compareAndSet(this, j10, j11 | ((long) iM))) {
                    return;
                }
            }
        }
    }

    public final void b0(h hVar) {
        try {
            hVar.run();
            AbstractC0920c.a();
        } catch (Throwable th) {
            try {
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
            } finally {
                AbstractC0920c.a();
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws InterruptedException {
        d0(10000L);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005b  */
    public final void d0(long j10) throws InterruptedException {
        int i10;
        h hVarG;
        if (f10418k.compareAndSet(this, 0, 1)) {
            c cVarK = k();
            synchronized (this.f10426g) {
                i10 = (int) (f10417j.get(this) & 2097151);
            }
            if (1 <= i10) {
                int i11 = 1;
                while (true) {
                    Object objB = this.f10426g.b(i11);
                    q.d(objB);
                    c cVar = (c) objB;
                    if (cVar != cVarK) {
                        while (cVar.isAlive()) {
                            LockSupport.unpark(cVar);
                            cVar.join(j10);
                        }
                        cVar.f10429a.f(this.f10425f);
                    }
                    if (i11 == i10) {
                        break;
                    } else {
                        i11++;
                    }
                }
            }
            this.f10425f.b();
            this.f10424e.b();
            while (true) {
                if (cVarK == null) {
                    hVarG = (h) this.f10424e.d();
                    if (hVarG == null && (hVarG = (h) this.f10425f.d()) == null) {
                        break;
                    }
                } else {
                    hVarG = cVarK.g(true);
                    if (hVarG == null) {
                        hVarG = (h) this.f10424e.d();
                        if (hVarG == null) {
                            continue;
                        }
                    } else {
                        continue;
                    }
                }
                b0(hVarG);
            }
            if (cVarK != null) {
                cVarK.u(d.TERMINATED);
            }
            f10416i.set(this, 0L);
            f10417j.set(this, 0L);
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        v(this, runnable, null, false, 6, null);
    }

    public final void i0() {
        if (N0() || B0(this, 0L, 1, null)) {
            return;
        }
        N0();
    }

    public final boolean isTerminated() {
        return f10418k.get(this) != 0;
    }

    public final h j(Runnable runnable, i iVar) {
        long jA = l.f10461f.a();
        if (!(runnable instanceof h)) {
            return new k(runnable, jA, iVar);
        }
        h hVar = (h) runnable;
        hVar.f10452a = jA;
        hVar.f10453b = iVar;
        return hVar;
    }

    public final void o(Runnable runnable, i iVar, boolean z10) {
        AbstractC0920c.a();
        h hVarJ = j(runnable, iVar);
        boolean z11 = false;
        boolean z12 = hVarJ.f10453b.b() == 1;
        long jAddAndGet = z12 ? f10417j.addAndGet(this, 2097152L) : 0L;
        c cVarK = k();
        h hVarJ0 = j0(cVarK, hVarJ, z10);
        if (hVarJ0 != null && !b(hVarJ0)) {
            throw new RejectedExecutionException(this.f10423d + " was terminated");
        }
        if (z10 && cVarK != null) {
            z11 = true;
        }
        if (z12) {
            f0(jAddAndGet, z11);
        } else {
            if (z11) {
                return;
            }
            i0();
        }
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        int iA = this.f10426g.a();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 1; i15 < iA; i15++) {
            c cVar = (c) this.f10426g.b(i15);
            if (cVar != null) {
                int iE = cVar.f10429a.e();
                int i16 = b.f10427a[cVar.f10431c.ordinal()];
                if (i16 == 1) {
                    i12++;
                } else if (i16 == 2) {
                    i11++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(iE);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (i16 == 3) {
                    i10++;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(iE);
                    sb3.append('c');
                    arrayList.add(sb3.toString());
                } else if (i16 == 4) {
                    i13++;
                    if (iE > 0) {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(iE);
                        sb4.append('d');
                        arrayList.add(sb4.toString());
                    }
                } else if (i16 == 5) {
                    i14++;
                }
            }
        }
        long j10 = f10417j.get(this);
        return this.f10423d + '@' + N.b(this) + "[Pool Size {core = " + this.f10420a + ", max = " + this.f10421b + "}, Worker States {CPU = " + i10 + ", blocking = " + i11 + ", parked = " + i12 + ", dormant = " + i13 + ", terminated = " + i14 + "}, running workers queues = " + arrayList + ", global CPU queue size = " + this.f10424e.c() + ", global blocking queue size = " + this.f10425f.c() + ", Control State {created workers= " + ((int) (2097151 & j10)) + ", blocking tasks = " + ((int) ((4398044413952L & j10) >> 21)) + ", CPUs acquired = " + (this.f10420a - ((int) ((9223367638808264704L & j10) >> 42))) + "}]";
    }

    public final class c extends Thread {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final AtomicIntegerFieldUpdater f10428i = AtomicIntegerFieldUpdater.newUpdater(c.class, "workerCtl");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final n f10429a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final J f10430b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public d f10431c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f10432d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f10433e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f10434f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f10435g;
        private volatile int indexInArray;
        private volatile Object nextParkedWorker;
        private volatile int workerCtl;

        private c() {
            setDaemon(true);
            this.f10429a = new n();
            this.f10430b = new J();
            this.f10431c = d.DORMANT;
            this.nextParkedWorker = a.f10419l;
            this.f10434f = Mb.c.f4941a.d();
        }

        private final void b(int i10) {
            if (i10 == 0) {
                return;
            }
            a.f10417j.addAndGet(a.this, -2097152L);
            if (this.f10431c != d.TERMINATED) {
                this.f10431c = d.DORMANT;
            }
        }

        private final void c(int i10) {
            if (i10 != 0 && u(d.BLOCKING)) {
                a.this.i0();
            }
        }

        private final void d(h hVar) {
            int iB = hVar.f10453b.b();
            k(iB);
            c(iB);
            a.this.b0(hVar);
            b(iB);
        }

        private final h e(boolean z10) {
            h hVarO;
            h hVarO2;
            if (z10) {
                boolean z11 = m(a.this.f10420a * 2) == 0;
                if (z11 && (hVarO2 = o()) != null) {
                    return hVarO2;
                }
                h hVarG = this.f10429a.g();
                if (hVarG != null) {
                    return hVarG;
                }
                if (!z11 && (hVarO = o()) != null) {
                    return hVarO;
                }
            } else {
                h hVarO3 = o();
                if (hVarO3 != null) {
                    return hVarO3;
                }
            }
            return v(3);
        }

        private final h f() {
            h hVarH = this.f10429a.h();
            if (hVarH != null) {
                return hVarH;
            }
            h hVar = (h) a.this.f10425f.d();
            return hVar == null ? v(1) : hVar;
        }

        public static final AtomicIntegerFieldUpdater j() {
            return f10428i;
        }

        private final void k(int i10) {
            this.f10432d = 0L;
            if (this.f10431c == d.PARKING) {
                this.f10431c = d.BLOCKING;
            }
        }

        private final boolean l() {
            return this.nextParkedWorker != a.f10419l;
        }

        private final void n() {
            if (this.f10432d == 0) {
                this.f10432d = System.nanoTime() + a.this.f10422c;
            }
            LockSupport.parkNanos(a.this.f10422c);
            if (System.nanoTime() - this.f10432d >= 0) {
                this.f10432d = 0L;
                w();
            }
        }

        private final h o() {
            if (m(2) == 0) {
                h hVar = (h) a.this.f10424e.d();
                return hVar != null ? hVar : (h) a.this.f10425f.d();
            }
            h hVar2 = (h) a.this.f10425f.d();
            return hVar2 != null ? hVar2 : (h) a.this.f10424e.d();
        }

        private final void p() {
            loop0: while (true) {
                boolean z10 = false;
                while (true) {
                    if (a.this.isTerminated() || this.f10431c == d.TERMINATED) {
                        break loop0;
                    }
                    h hVarG = g(this.f10435g);
                    if (hVarG != null) {
                        this.f10433e = 0L;
                        d(hVarG);
                        break;
                    }
                    this.f10435g = false;
                    if (this.f10433e == 0) {
                        t();
                    } else {
                        if (z10) {
                            u(d.PARKING);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.f10433e);
                            this.f10433e = 0L;
                            break;
                        }
                        z10 = true;
                    }
                }
            }
            u(d.TERMINATED);
        }

        private final boolean s() {
            long j10;
            if (this.f10431c == d.CPU_ACQUIRED) {
                return true;
            }
            a aVar = a.this;
            AtomicLongFieldUpdater atomicLongFieldUpdater = a.f10417j;
            do {
                j10 = atomicLongFieldUpdater.get(aVar);
                if (((int) ((9223367638808264704L & j10) >> 42)) == 0) {
                    return false;
                }
            } while (!a.f10417j.compareAndSet(aVar, j10, j10 - 4398046511104L));
            this.f10431c = d.CPU_ACQUIRED;
            return true;
        }

        private final void t() {
            if (!l()) {
                a.this.Y(this);
                return;
            }
            f10428i.set(this, -1);
            while (l() && f10428i.get(this) == -1 && !a.this.isTerminated() && this.f10431c != d.TERMINATED) {
                u(d.PARKING);
                Thread.interrupted();
                n();
            }
        }

        private final h v(int i10) {
            int i11 = (int) (a.f10417j.get(a.this) & 2097151);
            if (i11 < 2) {
                return null;
            }
            int iM = m(i11);
            a aVar = a.this;
            long jMin = Long.MAX_VALUE;
            for (int i12 = 0; i12 < i11; i12++) {
                iM++;
                if (iM > i11) {
                    iM = 1;
                }
                c cVar = (c) aVar.f10426g.b(iM);
                if (cVar != null && cVar != this) {
                    long jN = cVar.f10429a.n(i10, this.f10430b);
                    if (jN == -1) {
                        J j10 = this.f10430b;
                        h hVar = (h) j10.f30994a;
                        j10.f30994a = null;
                        return hVar;
                    }
                    if (jN > 0) {
                        jMin = Math.min(jMin, jN);
                    }
                }
            }
            if (jMin == Long.MAX_VALUE) {
                jMin = 0;
            }
            this.f10433e = jMin;
            return null;
        }

        private final void w() {
            a aVar = a.this;
            synchronized (aVar.f10426g) {
                try {
                    if (aVar.isTerminated()) {
                        return;
                    }
                    if (((int) (a.f10417j.get(aVar) & 2097151)) <= aVar.f10420a) {
                        return;
                    }
                    if (f10428i.compareAndSet(this, -1, 1)) {
                        int i10 = this.indexInArray;
                        q(0);
                        aVar.a0(this, i10, 0);
                        int andDecrement = (int) (a.f10417j.getAndDecrement(aVar) & 2097151);
                        if (andDecrement != i10) {
                            Object objB = aVar.f10426g.b(andDecrement);
                            q.d(objB);
                            c cVar = (c) objB;
                            aVar.f10426g.c(i10, cVar);
                            cVar.q(i10);
                            aVar.a0(cVar, andDecrement, i10);
                        }
                        aVar.f10426g.c(andDecrement, null);
                        H h10 = H.f36859a;
                        this.f10431c = d.TERMINATED;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final h g(boolean z10) {
            return s() ? e(z10) : f();
        }

        public final int h() {
            return this.indexInArray;
        }

        public final Object i() {
            return this.nextParkedWorker;
        }

        public final int m(int i10) {
            int i11 = this.f10434f;
            int i12 = i11 ^ (i11 << 13);
            int i13 = i12 ^ (i12 >> 17);
            int i14 = i13 ^ (i13 << 5);
            this.f10434f = i14;
            int i15 = i10 - 1;
            return (i15 & i10) == 0 ? i14 & i15 : (i14 & ViewDefaults.NUMBER_OF_LINES) % i10;
        }

        public final void q(int i10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(a.this.f10423d);
            sb2.append("-worker-");
            sb2.append(i10 == 0 ? "TERMINATED" : String.valueOf(i10));
            setName(sb2.toString());
            this.indexInArray = i10;
        }

        public final void r(Object obj) {
            this.nextParkedWorker = obj;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            p();
        }

        public final boolean u(d dVar) {
            d dVar2 = this.f10431c;
            boolean z10 = dVar2 == d.CPU_ACQUIRED;
            if (z10) {
                a.f10417j.addAndGet(a.this, 4398046511104L);
            }
            if (dVar2 != dVar) {
                this.f10431c = dVar;
            }
            return z10;
        }

        public c(a aVar, int i10) {
            this();
            q(i10);
        }
    }
}
