package Tb;

import Yb.AbstractC1047n;
import p306wb.C2391h;

/* JADX INFO: renamed from: Tb.e0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0925e0 extends G {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f7736c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f7737d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private C2391h f7738e;

    public static /* synthetic */ void t1(AbstractC0925e0 abstractC0925e0, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decrementUseCount");
        }
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        abstractC0925e0.s1(z10);
    }

    private final long u1(boolean z10) {
        return z10 ? 4294967296L : 1L;
    }

    public static /* synthetic */ void y1(AbstractC0925e0 abstractC0925e0, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementUseCount");
        }
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        abstractC0925e0.x1(z10);
    }

    public final boolean A1() {
        C2391h c2391h = this.f7738e;
        if (c2391h != null) {
            return c2391h.isEmpty();
        }
        return true;
    }

    public abstract long B1();

    public final boolean C1() {
        W w10;
        C2391h c2391h = this.f7738e;
        if (c2391h == null || (w10 = (W) c2391h.q()) == null) {
            return false;
        }
        w10.run();
        return true;
    }

    public boolean D1() {
        return false;
    }

    @Override // Tb.G
    public final G r1(int i10) {
        AbstractC1047n.a(i10);
        return this;
    }

    public final void s1(boolean z10) {
        long jU1 = this.f7736c - u1(z10);
        this.f7736c = jU1;
        if (jU1 <= 0 && this.f7737d) {
            shutdown();
        }
    }

    public abstract void shutdown();

    public final void v1(W w10) {
        C2391h c2391h = this.f7738e;
        if (c2391h == null) {
            c2391h = new C2391h();
            this.f7738e = c2391h;
        }
        c2391h.addLast(w10);
    }

    protected long w1() {
        C2391h c2391h = this.f7738e;
        return (c2391h == null || c2391h.isEmpty()) ? Long.MAX_VALUE : 0L;
    }

    public final void x1(boolean z10) {
        this.f7736c += u1(z10);
        if (z10) {
            return;
        }
        this.f7737d = true;
    }

    public final boolean z1() {
        return this.f7736c >= u1(true);
    }
}
