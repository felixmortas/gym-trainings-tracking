package p041cc;

import Tb.InterfaceC0940m;
import Tb.e1;
import Vb.i;
import Yb.AbstractC1037d;
import Yb.C;
import Yb.D;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC2192n;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.H;

/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f17205c = AtomicReferenceFieldUpdater.newUpdater(d.class, Object.class, "head");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final AtomicLongFieldUpdater f17206d = AtomicLongFieldUpdater.newUpdater(d.class, "deqIdx");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f17207e = AtomicReferenceFieldUpdater.newUpdater(d.class, Object.class, "tail");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final AtomicLongFieldUpdater f17208f = AtomicLongFieldUpdater.newUpdater(d.class, "enqIdx");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final AtomicIntegerFieldUpdater f17209g = AtomicIntegerFieldUpdater.newUpdater(d.class, "_availablePermits");
    private volatile int _availablePermits;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f17210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function1 f17211b;
    private volatile long deqIdx;
    private volatile long enqIdx;
    private volatile Object head;
    private volatile Object tail;

    /* synthetic */ class a extends AbstractC2192n implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f17212a = new a();

        a() {
            super(2, e.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
        }

        public final f b(long j10, f fVar) {
            return e.h(j10, fVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return b(((Number) obj).longValue(), (f) obj2);
        }
    }

    static final class b extends r implements Function1 {
        b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return H.f36859a;
        }

        public final void invoke(Throwable th) {
            d.this.i();
        }
    }

    /* synthetic */ class c extends AbstractC2192n implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f17214a = new c();

        c() {
            super(2, e.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
        }

        public final f b(long j10, f fVar) {
            return e.h(j10, fVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return b(((Number) obj).longValue(), (f) obj2);
        }
    }

    public d(int i10, int i11) {
        this.f17210a = i10;
        if (i10 <= 0) {
            throw new IllegalArgumentException(("Semaphore should have at least 1 permit, but had " + i10).toString());
        }
        if (i11 < 0 || i11 > i10) {
            throw new IllegalArgumentException(("The number of acquired permits should be in 0.." + i10).toString());
        }
        f fVar = new f(0L, null, 2);
        this.head = fVar;
        this.tail = fVar;
        this._availablePermits = i10 - i11;
        this.f17211b = new b();
    }

    private final boolean e(e1 e1Var) {
        Object objC;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f17207e;
        f fVar = (f) atomicReferenceFieldUpdater.get(this);
        long andIncrement = f17208f.getAndIncrement(this);
        a aVar = a.f17212a;
        long j10 = andIncrement / ((long) e.f17220f);
        loop0: while (true) {
            objC = AbstractC1037d.c(fVar, j10, aVar);
            if (!D.c(objC)) {
                C cB = D.b(objC);
                while (true) {
                    C c10 = (C) atomicReferenceFieldUpdater.get(this);
                    if (c10.f9892c >= cB.f9892c) {
                        break loop0;
                    }
                    if (!cB.q()) {
                        break;
                    }
                    if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, c10, cB)) {
                        if (!c10.m()) {
                            break loop0;
                        }
                        c10.k();
                        break loop0;
                    }
                    if (cB.m()) {
                        cB.k();
                    }
                }
            } else {
                break;
            }
        }
        f fVar2 = (f) D.b(objC);
        int i10 = (int) (andIncrement % ((long) e.f17220f));
        if (i.a(fVar2.r(), i10, null, e1Var)) {
            e1Var.c(fVar2, i10);
            return true;
        }
        if (!i.a(fVar2.r(), i10, e.f17216b, e.f17217c)) {
            return false;
        }
        if (e1Var instanceof InterfaceC0940m) {
            q.e(e1Var, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            ((InterfaceC0940m) e1Var).i(H.f36859a, this.f17211b);
            return true;
        }
        throw new IllegalStateException(("unexpected: " + e1Var).toString());
    }

    private final void f() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i10;
        int i11;
        do {
            atomicIntegerFieldUpdater = f17209g;
            i10 = atomicIntegerFieldUpdater.get(this);
            i11 = this.f17210a;
            if (i10 <= i11) {
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, i11));
    }

    private final int g() {
        int andDecrement;
        do {
            andDecrement = f17209g.getAndDecrement(this);
        } while (andDecrement > this.f17210a);
        return andDecrement;
    }

    private final boolean k(Object obj) {
        if (!(obj instanceof InterfaceC0940m)) {
            throw new IllegalStateException(("unexpected: " + obj).toString());
        }
        q.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
        InterfaceC0940m interfaceC0940m = (InterfaceC0940m) obj;
        Object objL = interfaceC0940m.l(H.f36859a, null, this.f17211b);
        if (objL == null) {
            return false;
        }
        interfaceC0940m.p(objL);
        return true;
    }

    private final boolean l() {
        Object objC;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f17205c;
        f fVar = (f) atomicReferenceFieldUpdater.get(this);
        long andIncrement = f17206d.getAndIncrement(this);
        long j10 = andIncrement / ((long) e.f17220f);
        c cVar = c.f17214a;
        loop0: while (true) {
            objC = AbstractC1037d.c(fVar, j10, cVar);
            if (D.c(objC)) {
                break;
            }
            C cB = D.b(objC);
            while (true) {
                C c10 = (C) atomicReferenceFieldUpdater.get(this);
                if (c10.f9892c >= cB.f9892c) {
                    break loop0;
                }
                if (!cB.q()) {
                    break;
                }
                if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, c10, cB)) {
                    if (!c10.m()) {
                        break loop0;
                    }
                    c10.k();
                    break loop0;
                }
                if (cB.m()) {
                    cB.k();
                }
            }
        }
        f fVar2 = (f) D.b(objC);
        fVar2.b();
        if (fVar2.f9892c > j10) {
            return false;
        }
        int i10 = (int) (andIncrement % ((long) e.f17220f));
        Object andSet = fVar2.r().getAndSet(i10, e.f17216b);
        if (andSet != null) {
            if (andSet == e.f17219e) {
                return false;
            }
            return k(andSet);
        }
        int i11 = e.f17215a;
        for (int i12 = 0; i12 < i11; i12++) {
            if (fVar2.r().get(i10) == e.f17217c) {
                return true;
            }
        }
        return !i.a(fVar2.r(), i10, e.f17216b, e.f17218d);
    }

    protected final void d(InterfaceC0940m interfaceC0940m) {
        while (g() <= 0) {
            q.e(interfaceC0940m, "null cannot be cast to non-null type kotlinx.coroutines.Waiter");
            if (e((e1) interfaceC0940m)) {
                return;
            }
        }
        interfaceC0940m.i(H.f36859a, this.f17211b);
    }

    public int h() {
        return Math.max(f17209g.get(this), 0);
    }

    public void i() {
        do {
            int andIncrement = f17209g.getAndIncrement(this);
            if (andIncrement >= this.f17210a) {
                f();
                throw new IllegalStateException(("The number of released permits cannot be greater than " + this.f17210a).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
        } while (!l());
    }

    public boolean j() {
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f17209g;
            int i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 > this.f17210a) {
                f();
            } else {
                if (i10 <= 0) {
                    return false;
                }
                if (atomicIntegerFieldUpdater.compareAndSet(this, i10, i10 - 1)) {
                    return true;
                }
            }
        }
    }
}
