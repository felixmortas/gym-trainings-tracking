package p152l0;

import com.facebook.react.uimanager.ViewDefaults;
import p191o0.N;

/* JADX INFO: renamed from: l0.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2201h implements F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final K.c f31308a = new K.c();

    protected AbstractC2201h() {
    }

    private void A0(int i10) {
        int iS0 = s0();
        if (iS0 == -1) {
            v0(i10);
        } else if (iS0 == e0()) {
            w0(i10);
        } else {
            z0(iS0, i10);
        }
    }

    private void B0(long j10, int i10) {
        long jP0 = p0() + j10;
        long jB = B();
        if (jB != -9223372036854775807L) {
            jP0 = Math.min(jP0, jB);
        }
        y0(Math.max(jP0, 0L), i10);
    }

    private void C0(int i10) {
        int iT0 = t0();
        if (iT0 == -1) {
            v0(i10);
        } else if (iT0 == e0()) {
            w0(i10);
        } else {
            z0(iT0, i10);
        }
    }

    private int u0() {
        int iH0 = h0();
        if (iH0 == 1) {
            return 0;
        }
        return iH0;
    }

    private void v0(int i10) {
        x0(-1, -9223372036854775807L, i10, false);
    }

    private void w0(int i10) {
        x0(e0(), -9223372036854775807L, i10, true);
    }

    private void y0(long j10, int i10) {
        x0(e0(), j10, i10, false);
    }

    private void z0(int i10, int i11) {
        x0(i10, -9223372036854775807L, i11, false);
    }

    @Override // p152l0.F
    public final void F() {
        if (C().q() || h()) {
            v0(9);
            return;
        }
        if (v()) {
            A0(9);
        } else if (r0() && z()) {
            z0(e0(), 9);
        } else {
            v0(9);
        }
    }

    @Override // p152l0.F
    public final void I(int i10, long j10) {
        x0(i10, j10, 10, false);
    }

    @Override // p152l0.F
    public final long P() {
        K kC = C();
        if (kC.q()) {
            return -9223372036854775807L;
        }
        return kC.n(e0(), this.f31308a).d();
    }

    @Override // p152l0.F
    public final boolean U() {
        return t0() != -1;
    }

    @Override // p152l0.F
    public final void W(long j10) {
        y0(j10, 5);
    }

    @Override // p152l0.F
    public final boolean b0() {
        K kC = C();
        return !kC.q() && kC.n(e0(), this.f31308a).f31111h;
    }

    @Override // p152l0.F
    public final boolean d0() {
        return c0() == 3 && L() && A() == 0;
    }

    @Override // p152l0.F
    public final void g() {
        s(true);
    }

    @Override // p152l0.F
    public final void j() {
        p(0, ViewDefaults.NUMBER_OF_LINES);
    }

    @Override // p152l0.F
    public final int k() {
        long jA0 = a0();
        long jB = B();
        if (jA0 == -9223372036854775807L || jB == -9223372036854775807L) {
            return 0;
        }
        if (jB == 0) {
            return 100;
        }
        return N.p((int) ((jA0 * 100) / jB), 0, 100);
    }

    @Override // p152l0.F
    public final void m0() {
        B0(Y(), 12);
    }

    @Override // p152l0.F
    public final void n() {
        z0(e0(), 4);
    }

    @Override // p152l0.F
    public final void n0() {
        B0(-q0(), 11);
    }

    @Override // p152l0.F
    public final void pause() {
        s(false);
    }

    @Override // p152l0.F
    public final void q() {
        if (C().q() || h()) {
            v0(7);
            return;
        }
        boolean zU = U();
        if (r0() && !b0()) {
            if (zU) {
                C0(7);
                return;
            } else {
                v0(7);
                return;
            }
        }
        if (!zU || p0() > O()) {
            y0(0L, 7);
        } else {
            C0(7);
        }
    }

    @Override // p152l0.F
    public final boolean r0() {
        K kC = C();
        return !kC.q() && kC.n(e0(), this.f31308a).f();
    }

    public final int s0() {
        K kC = C();
        if (kC.q()) {
            return -1;
        }
        return kC.e(e0(), u0(), j0());
    }

    public final int t0() {
        K kC = C();
        if (kC.q()) {
            return -1;
        }
        return kC.l(e0(), u0(), j0());
    }

    @Override // p152l0.F
    public final boolean v() {
        return s0() != -1;
    }

    public abstract void x0(int i10, long j10, int i11, boolean z10);

    @Override // p152l0.F
    public final boolean y(int i10) {
        return K().b(i10);
    }

    @Override // p152l0.F
    public final boolean z() {
        K kC = C();
        return !kC.q() && kC.n(e0(), this.f31308a).f31112i;
    }
}
