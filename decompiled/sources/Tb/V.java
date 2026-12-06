package Tb;

import Yb.AbstractC1044k;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes3.dex */
public final class V extends Yb.B {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final AtomicIntegerFieldUpdater f7709e = AtomicIntegerFieldUpdater.newUpdater(V.class, "_decision");
    private volatile int _decision;

    public V(Ab.g gVar, Ab.d dVar) {
        super(gVar, dVar);
    }

    private final boolean M0() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f7709e;
        do {
            int i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 != 0) {
                if (i10 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!f7709e.compareAndSet(this, 0, 2));
        return true;
    }

    private final boolean O0() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f7709e;
        do {
            int i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 != 0) {
                if (i10 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended");
            }
        } while (!f7709e.compareAndSet(this, 0, 1));
        return true;
    }

    @Override // Yb.B, Tb.AbstractC0916a
    protected void H0(Object obj) {
        if (M0()) {
            return;
        }
        AbstractC1044k.c(Bb.b.c(this.f9890d), E.a(obj, this.f9890d), null, 2, null);
    }

    public final Object L0() {
        if (O0()) {
            return Bb.b.e();
        }
        Object objH = D0.h(Q());
        if (objH instanceof A) {
            throw ((A) objH).f7657a;
        }
        return objH;
    }

    @Override // Yb.B, Tb.C0
    protected void t(Object obj) {
        H0(obj);
    }
}
