package Yb;

import Tb.AbstractC0925e0;
import Tb.C0942n;
import Tb.InterfaceC0940m;
import Tb.T0;
import Tb.W;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: Yb.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C1043j extends W implements kotlin.coroutines.jvm.internal.e, Ab.d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f9920h = AtomicReferenceFieldUpdater.newUpdater(C1043j.class, Object.class, "_reusableCancellableContinuation");
    private volatile Object _reusableCancellableContinuation;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Tb.G f9921d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Ab.d f9922e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f9923f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f9924g;

    public C1043j(Tb.G g10, Ab.d dVar) {
        super(-1);
        this.f9921d = g10;
        this.f9922e = dVar;
        this.f9923f = AbstractC1044k.f9925a;
        this.f9924g = J.b(getContext());
    }

    private final C0942n q() {
        Object obj = f9920h.get(this);
        if (obj instanceof C0942n) {
            return (C0942n) obj;
        }
        return null;
    }

    @Override // Tb.W
    public void a(Object obj, Throwable th) {
        if (obj instanceof Tb.B) {
            ((Tb.B) obj).f7659b.invoke(th);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.e
    public kotlin.coroutines.jvm.internal.e getCallerFrame() {
        Ab.d dVar = this.f9922e;
        if (dVar instanceof kotlin.coroutines.jvm.internal.e) {
            return (kotlin.coroutines.jvm.internal.e) dVar;
        }
        return null;
    }

    @Override // Ab.d
    public Ab.g getContext() {
        return this.f9922e.getContext();
    }

    @Override // Tb.W
    public Object k() {
        Object obj = this.f9923f;
        this.f9923f = AbstractC1044k.f9925a;
        return obj;
    }

    public final void m() {
        while (f9920h.get(this) == AbstractC1044k.f9926b) {
        }
    }

    public final C0942n n() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f9920h;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                f9920h.set(this, AbstractC1044k.f9926b);
                return null;
            }
            if (obj instanceof C0942n) {
                if (androidx.concurrent.futures.b.a(f9920h, this, obj, AbstractC1044k.f9926b)) {
                    return (C0942n) obj;
                }
            } else if (obj != AbstractC1044k.f9926b && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
    }

    public final void o(Ab.g gVar, Object obj) {
        this.f9923f = obj;
        this.f7710c = 1;
        this.f9921d.p1(gVar, this);
    }

    public final boolean r() {
        return f9920h.get(this) != null;
    }

    @Override // Ab.d
    public void resumeWith(Object obj) {
        Ab.g context = this.f9922e.getContext();
        Object objD = Tb.E.d(obj, null, 1, null);
        if (this.f9921d.q1(context)) {
            this.f9923f = objD;
            this.f7710c = 0;
            this.f9921d.o1(context, this);
            return;
        }
        AbstractC0925e0 abstractC0925e0B = T0.f7707a.b();
        if (abstractC0925e0B.z1()) {
            this.f9923f = objD;
            this.f7710c = 0;
            abstractC0925e0B.v1(this);
            return;
        }
        abstractC0925e0B.x1(true);
        try {
            Ab.g context2 = getContext();
            Object objC = J.c(context2, this.f9924g);
            try {
                this.f9922e.resumeWith(obj);
                p293vb.H h10 = p293vb.H.f36859a;
                J.a(context2, objC);
                while (abstractC0925e0B.C1()) {
                }
            } catch (Throwable th) {
                J.a(context2, objC);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                j(th2, null);
            } finally {
                abstractC0925e0B.s1(true);
            }
        }
    }

    public final boolean s(Throwable th) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f9920h;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            F f10 = AbstractC1044k.f9926b;
            if (kotlin.jvm.internal.q.b(obj, f10)) {
                if (androidx.concurrent.futures.b.a(f9920h, this, f10, th)) {
                    return true;
                }
            } else {
                if (obj instanceof Throwable) {
                    return true;
                }
                if (androidx.concurrent.futures.b.a(f9920h, this, obj, null)) {
                    return false;
                }
            }
        }
    }

    public final void t() {
        m();
        C0942n c0942nQ = q();
        if (c0942nQ != null) {
            c0942nQ.t();
        }
    }

    public String toString() {
        return "DispatchedContinuation[" + this.f9921d + ", " + Tb.N.c(this.f9922e) + ']';
    }

    public final Throwable u(InterfaceC0940m interfaceC0940m) {
        F f10;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f9920h;
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            f10 = AbstractC1044k.f9926b;
            if (obj != f10) {
                if (obj instanceof Throwable) {
                    if (androidx.concurrent.futures.b.a(f9920h, this, obj, null)) {
                        return (Throwable) obj;
                    }
                    throw new IllegalArgumentException("Failed requirement.");
                }
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        } while (!androidx.concurrent.futures.b.a(f9920h, this, f10, interfaceC0940m));
        return null;
    }

    @Override // Tb.W
    public Ab.d d() {
        return this;
    }
}
