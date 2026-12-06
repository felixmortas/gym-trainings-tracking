package Tb;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: Tb.f0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0927f0 extends AbstractC0929g0 implements T {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f7740f = AtomicReferenceFieldUpdater.newUpdater(AbstractC0927f0.class, Object.class, "_queue");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f7741g = AtomicReferenceFieldUpdater.newUpdater(AbstractC0927f0.class, Object.class, "_delayed");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final AtomicIntegerFieldUpdater f7742h = AtomicIntegerFieldUpdater.newUpdater(AbstractC0927f0.class, "_isCompleted");
    private volatile Object _delayed;
    private volatile int _isCompleted = 0;
    private volatile Object _queue;

    /* JADX INFO: renamed from: Tb.f0$a */
    private final class a extends c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final InterfaceC0940m f7743c;

        public a(long j10, InterfaceC0940m interfaceC0940m) {
            super(j10);
            this.f7743c = interfaceC0940m;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f7743c.h(AbstractC0927f0.this, p293vb.H.f36859a);
        }

        @Override // Tb.AbstractC0927f0.c
        public String toString() {
            return super.toString() + this.f7743c;
        }
    }

    /* JADX INFO: renamed from: Tb.f0$b */
    private static final class b extends c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Runnable f7745c;

        public b(long j10, Runnable runnable) {
            super(j10);
            this.f7745c = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f7745c.run();
        }

        @Override // Tb.AbstractC0927f0.c
        public String toString() {
            return super.toString() + this.f7745c;
        }
    }

    /* JADX INFO: renamed from: Tb.f0$c */
    public static abstract class c implements Runnable, Comparable, InterfaceC0917a0, Yb.M {
        private volatile Object _heap;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f7746a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f7747b = -1;

        public c(long j10) {
            this.f7746a = j10;
        }

        @Override // Yb.M
        public Yb.L b() {
            Object obj = this._heap;
            if (obj instanceof Yb.L) {
                return (Yb.L) obj;
            }
            return null;
        }

        @Override // Yb.M
        public void c(int i10) {
            this.f7747b = i10;
        }

        @Override // Tb.InterfaceC0917a0
        public final void dispose() {
            synchronized (this) {
                try {
                    Object obj = this._heap;
                    if (obj == AbstractC0933i0.f7751a) {
                        return;
                    }
                    d dVar = obj instanceof d ? (d) obj : null;
                    if (dVar != null) {
                        dVar.g(this);
                    }
                    this._heap = AbstractC0933i0.f7751a;
                    p293vb.H h10 = p293vb.H.f36859a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // Yb.M
        public void e(Yb.L l10) {
            if (this._heap == AbstractC0933i0.f7751a) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            this._heap = l10;
        }

        @Override // Yb.M
        public int f() {
            return this.f7747b;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            long j10 = this.f7746a - cVar.f7746a;
            if (j10 > 0) {
                return 1;
            }
            return j10 < 0 ? -1 : 0;
        }

        public final int h(long j10, d dVar, AbstractC0927f0 abstractC0927f0) {
            synchronized (this) {
                if (this._heap == AbstractC0933i0.f7751a) {
                    return 2;
                }
                synchronized (dVar) {
                    try {
                        c cVar = (c) dVar.b();
                        if (abstractC0927f0.isCompleted()) {
                            return 1;
                        }
                        if (cVar == null) {
                            dVar.f7748c = j10;
                        } else {
                            long j11 = cVar.f7746a;
                            if (j11 - j10 < 0) {
                                j10 = j11;
                            }
                            if (j10 - dVar.f7748c > 0) {
                                dVar.f7748c = j10;
                            }
                        }
                        long j12 = this.f7746a;
                        long j13 = dVar.f7748c;
                        if (j12 - j13 < 0) {
                            this.f7746a = j13;
                        }
                        dVar.a(this);
                        return 0;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        public final boolean i(long j10) {
            return j10 - this.f7746a >= 0;
        }

        public String toString() {
            return "Delayed[nanos=" + this.f7746a + ']';
        }
    }

    /* JADX INFO: renamed from: Tb.f0$d */
    public static final class d extends Yb.L {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f7748c;

        public d(long j10) {
            this.f7748c = j10;
        }
    }

    private final void I1() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7740f;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                if (androidx.concurrent.futures.b.a(f7740f, this, null, AbstractC0933i0.f7752b)) {
                    return;
                }
            } else if (obj instanceof Yb.s) {
                ((Yb.s) obj).d();
                return;
            } else {
                if (obj == AbstractC0933i0.f7752b) {
                    return;
                }
                Yb.s sVar = new Yb.s(8, true);
                kotlin.jvm.internal.q.e(obj, "null cannot be cast to non-null type java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }");
                sVar.a((Runnable) obj);
                if (androidx.concurrent.futures.b.a(f7740f, this, obj, sVar)) {
                    return;
                }
            }
        }
    }

    private final Runnable J1() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7740f;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                return null;
            }
            if (obj instanceof Yb.s) {
                kotlin.jvm.internal.q.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }>{ kotlinx.coroutines.EventLoop_commonKt.Queue<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }> }");
                Yb.s sVar = (Yb.s) obj;
                Object objJ = sVar.j();
                if (objJ != Yb.s.f9945h) {
                    return (Runnable) objJ;
                }
                androidx.concurrent.futures.b.a(f7740f, this, obj, sVar.i());
            } else {
                if (obj == AbstractC0933i0.f7752b) {
                    return null;
                }
                if (androidx.concurrent.futures.b.a(f7740f, this, obj, null)) {
                    kotlin.jvm.internal.q.e(obj, "null cannot be cast to non-null type java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }");
                    return (Runnable) obj;
                }
            }
        }
    }

    private final boolean L1(Runnable runnable) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7740f;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (isCompleted()) {
                return false;
            }
            if (obj == null) {
                if (androidx.concurrent.futures.b.a(f7740f, this, null, runnable)) {
                    return true;
                }
            } else if (obj instanceof Yb.s) {
                kotlin.jvm.internal.q.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }>{ kotlinx.coroutines.EventLoop_commonKt.Queue<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }> }");
                Yb.s sVar = (Yb.s) obj;
                int iA = sVar.a(runnable);
                if (iA == 0) {
                    return true;
                }
                if (iA == 1) {
                    androidx.concurrent.futures.b.a(f7740f, this, obj, sVar.i());
                } else if (iA == 2) {
                    return false;
                }
            } else {
                if (obj == AbstractC0933i0.f7752b) {
                    return false;
                }
                Yb.s sVar2 = new Yb.s(8, true);
                kotlin.jvm.internal.q.e(obj, "null cannot be cast to non-null type java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }");
                sVar2.a((Runnable) obj);
                sVar2.a(runnable);
                if (androidx.concurrent.futures.b.a(f7740f, this, obj, sVar2)) {
                    return true;
                }
            }
        }
    }

    private final void N1() {
        c cVar;
        AbstractC0920c.a();
        long jNanoTime = System.nanoTime();
        while (true) {
            d dVar = (d) f7741g.get(this);
            if (dVar == null || (cVar = (c) dVar.i()) == null) {
                return;
            } else {
                F1(jNanoTime, cVar);
            }
        }
    }

    private final int Q1(long j10, c cVar) {
        if (isCompleted()) {
            return 1;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7741g;
        d dVar = (d) atomicReferenceFieldUpdater.get(this);
        if (dVar == null) {
            androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, null, new d(j10));
            Object obj = atomicReferenceFieldUpdater.get(this);
            kotlin.jvm.internal.q.d(obj);
            dVar = (d) obj;
        }
        return cVar.h(j10, dVar, this);
    }

    private final void S1(boolean z10) {
        f7742h.set(this, z10 ? 1 : 0);
    }

    private final boolean T1(c cVar) {
        d dVar = (d) f7741g.get(this);
        return (dVar != null ? (c) dVar.e() : null) == cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isCompleted() {
        return f7742h.get(this) != 0;
    }

    @Override // Tb.AbstractC0925e0
    public long B1() {
        Yb.M mH;
        if (C1()) {
            return 0L;
        }
        d dVar = (d) f7741g.get(this);
        if (dVar != null && !dVar.d()) {
            AbstractC0920c.a();
            long jNanoTime = System.nanoTime();
            do {
                synchronized (dVar) {
                    try {
                        Yb.M mB = dVar.b();
                        mH = null;
                        if (mB != null) {
                            c cVar = (c) mB;
                            mH = cVar.i(jNanoTime) ? L1(cVar) : false ? dVar.h(0) : null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } while (((c) mH) != null);
        }
        Runnable runnableJ1 = J1();
        if (runnableJ1 == null) {
            return w1();
        }
        runnableJ1.run();
        return 0L;
    }

    public void K1(Runnable runnable) {
        if (L1(runnable)) {
            G1();
        } else {
            O.f7701i.K1(runnable);
        }
    }

    protected boolean M1() {
        if (!A1()) {
            return false;
        }
        d dVar = (d) f7741g.get(this);
        if (dVar != null && !dVar.d()) {
            return false;
        }
        Object obj = f7740f.get(this);
        if (obj == null) {
            return true;
        }
        if (obj instanceof Yb.s) {
            return ((Yb.s) obj).g();
        }
        return obj == AbstractC0933i0.f7752b;
    }

    protected final void O1() {
        f7740f.set(this, null);
        f7741g.set(this, null);
    }

    public final void P1(long j10, c cVar) {
        int iQ1 = Q1(j10, cVar);
        if (iQ1 == 0) {
            if (T1(cVar)) {
                G1();
            }
        } else if (iQ1 == 1) {
            F1(j10, cVar);
        } else if (iQ1 != 2) {
            throw new IllegalStateException("unexpected result");
        }
    }

    protected final InterfaceC0917a0 R1(long j10, Runnable runnable) {
        long jC = AbstractC0933i0.c(j10);
        if (jC >= 4611686018427387903L) {
            return J0.f7692a;
        }
        AbstractC0920c.a();
        long jNanoTime = System.nanoTime();
        b bVar = new b(jC + jNanoTime, runnable);
        P1(jNanoTime, bVar);
        return bVar;
    }

    public InterfaceC0917a0 j(long j10, Runnable runnable, Ab.g gVar) {
        return T.a.a(this, j10, runnable, gVar);
    }

    @Override // Tb.G
    public final void o1(Ab.g gVar, Runnable runnable) {
        K1(runnable);
    }

    @Override // Tb.T
    public void q0(long j10, InterfaceC0940m interfaceC0940m) {
        long jC = AbstractC0933i0.c(j10);
        if (jC < 4611686018427387903L) {
            AbstractC0920c.a();
            long jNanoTime = System.nanoTime();
            a aVar = new a(jC + jNanoTime, interfaceC0940m);
            P1(jNanoTime, aVar);
            AbstractC0946p.a(interfaceC0940m, aVar);
        }
    }

    @Override // Tb.AbstractC0925e0
    public void shutdown() {
        T0.f7707a.c();
        S1(true);
        I1();
        while (B1() <= 0) {
        }
        N1();
    }

    @Override // Tb.AbstractC0925e0
    protected long w1() {
        c cVar;
        if (super.w1() == 0) {
            return 0L;
        }
        Object obj = f7740f.get(this);
        if (obj != null) {
            if (!(obj instanceof Yb.s)) {
                return obj == AbstractC0933i0.f7752b ? Long.MAX_VALUE : 0L;
            }
            if (!((Yb.s) obj).g()) {
                return 0L;
            }
        }
        d dVar = (d) f7741g.get(this);
        if (dVar == null || (cVar = (c) dVar.e()) == null) {
            return Long.MAX_VALUE;
        }
        long j10 = cVar.f7746a;
        AbstractC0920c.a();
        return Ob.k.e(j10 - System.nanoTime(), 0L);
    }
}
