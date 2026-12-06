package Yb;

import Tb.K0;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes3.dex */
public abstract class C extends AbstractC1038e implements K0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final AtomicIntegerFieldUpdater f9891d = AtomicIntegerFieldUpdater.newUpdater(C.class, "cleanedAndPointers");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f9892c;
    private volatile int cleanedAndPointers;

    public C(long j10, C c10, int i10) {
        super(c10);
        this.f9892c = j10;
        this.cleanedAndPointers = i10 << 16;
    }

    @Override // Yb.AbstractC1038e
    public boolean h() {
        return f9891d.get(this) == n() && !i();
    }

    public final boolean m() {
        return f9891d.addAndGet(this, -65536) == n() && !i();
    }

    public abstract int n();

    public abstract void o(int i10, Throwable th, Ab.g gVar);

    public final void p() {
        if (f9891d.incrementAndGet(this) == n()) {
            k();
        }
    }

    public final boolean q() {
        int i10;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f9891d;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 == n() && !i()) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, 65536 + i10));
        return true;
    }
}
