package Yb;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: Yb.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1038e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f9915a = AtomicReferenceFieldUpdater.newUpdater(AbstractC1038e.class, Object.class, "_next");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f9916b = AtomicReferenceFieldUpdater.newUpdater(AbstractC1038e.class, Object.class, "_prev");
    private volatile Object _next;
    private volatile Object _prev;

    public AbstractC1038e(AbstractC1038e abstractC1038e) {
        this._prev = abstractC1038e;
    }

    private final AbstractC1038e c() {
        AbstractC1038e abstractC1038eG = g();
        while (abstractC1038eG != null && abstractC1038eG.h()) {
            abstractC1038eG = (AbstractC1038e) f9916b.get(abstractC1038eG);
        }
        return abstractC1038eG;
    }

    private final AbstractC1038e d() {
        AbstractC1038e abstractC1038eE;
        AbstractC1038e abstractC1038eE2 = e();
        kotlin.jvm.internal.q.d(abstractC1038eE2);
        while (abstractC1038eE2.h() && (abstractC1038eE = abstractC1038eE2.e()) != null) {
            abstractC1038eE2 = abstractC1038eE;
        }
        return abstractC1038eE2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object f() {
        return f9915a.get(this);
    }

    public final void b() {
        f9916b.lazySet(this, null);
    }

    public final AbstractC1038e e() {
        Object objF = f();
        if (objF == AbstractC1037d.f9914a) {
            return null;
        }
        return (AbstractC1038e) objF;
    }

    public final AbstractC1038e g() {
        return (AbstractC1038e) f9916b.get(this);
    }

    public abstract boolean h();

    public final boolean i() {
        return e() == null;
    }

    public final boolean j() {
        return androidx.concurrent.futures.b.a(f9915a, this, null, AbstractC1037d.f9914a);
    }

    public final void k() {
        Object obj;
        if (i()) {
            return;
        }
        while (true) {
            AbstractC1038e abstractC1038eC = c();
            AbstractC1038e abstractC1038eD = d();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f9916b;
            do {
                obj = atomicReferenceFieldUpdater.get(abstractC1038eD);
            } while (!androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, abstractC1038eD, obj, ((AbstractC1038e) obj) == null ? null : abstractC1038eC));
            if (abstractC1038eC != null) {
                f9915a.set(abstractC1038eC, abstractC1038eD);
            }
            if (!abstractC1038eD.h() || abstractC1038eD.i()) {
                if (abstractC1038eC == null || !abstractC1038eC.h()) {
                    return;
                }
            }
        }
    }

    public final boolean l(AbstractC1038e abstractC1038e) {
        return androidx.concurrent.futures.b.a(f9915a, this, null, abstractC1038e);
    }
}
