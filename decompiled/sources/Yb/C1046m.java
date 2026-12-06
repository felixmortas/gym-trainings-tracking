package Yb;

import Tb.InterfaceC0917a0;
import Tb.InterfaceC0940m;
import Tb.P;
import Tb.T;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: Yb.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C1046m extends Tb.G implements T {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final AtomicIntegerFieldUpdater f9927h = AtomicIntegerFieldUpdater.newUpdater(C1046m.class, "runningWorkers");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Tb.G f9928c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f9929d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final /* synthetic */ T f9930e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final r f9931f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Object f9932g;
    private volatile int runningWorkers;

    /* JADX INFO: renamed from: Yb.m$a */
    private final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Runnable f9933a;

        public a(Runnable runnable) {
            this.f9933a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i10 = 0;
            while (true) {
                try {
                    this.f9933a.run();
                } catch (Throwable th) {
                    Tb.I.a(Ab.h.f580a, th);
                }
                Runnable runnableU1 = C1046m.this.u1();
                if (runnableU1 == null) {
                    return;
                }
                this.f9933a = runnableU1;
                i10++;
                if (i10 >= 16 && C1046m.this.f9928c.q1(C1046m.this)) {
                    C1046m.this.f9928c.o1(C1046m.this, this);
                    return;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1046m(Tb.G g10, int i10) {
        this.f9928c = g10;
        this.f9929d = i10;
        T t10 = g10 instanceof T ? (T) g10 : null;
        this.f9930e = t10 == null ? P.a() : t10;
        this.f9931f = new r(false);
        this.f9932g = new Object();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Runnable u1() {
        while (true) {
            Runnable runnable = (Runnable) this.f9931f.d();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.f9932g) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f9927h;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.f9931f.c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    private final boolean v1() {
        synchronized (this.f9932g) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f9927h;
            if (atomicIntegerFieldUpdater.get(this) >= this.f9929d) {
                return false;
            }
            atomicIntegerFieldUpdater.incrementAndGet(this);
            return true;
        }
    }

    @Override // Tb.T
    public InterfaceC0917a0 j(long j10, Runnable runnable, Ab.g gVar) {
        return this.f9930e.j(j10, runnable, gVar);
    }

    @Override // Tb.G
    public void o1(Ab.g gVar, Runnable runnable) {
        Runnable runnableU1;
        this.f9931f.a(runnable);
        if (f9927h.get(this) >= this.f9929d || !v1() || (runnableU1 = u1()) == null) {
            return;
        }
        this.f9928c.o1(this, new a(runnableU1));
    }

    @Override // Tb.G
    public void p1(Ab.g gVar, Runnable runnable) {
        Runnable runnableU1;
        this.f9931f.a(runnable);
        if (f9927h.get(this) >= this.f9929d || !v1() || (runnableU1 = u1()) == null) {
            return;
        }
        this.f9928c.p1(this, new a(runnableU1));
    }

    @Override // Tb.T
    public void q0(long j10, InterfaceC0940m interfaceC0940m) {
        this.f9930e.q0(j10, interfaceC0940m);
    }

    @Override // Tb.G
    public Tb.G r1(int i10) {
        AbstractC1047n.a(i10);
        return i10 >= this.f9929d ? this : super.r1(i10);
    }
}
