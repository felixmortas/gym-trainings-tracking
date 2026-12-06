package androidx.media3.exoplayer;

import p152l0.C2212t;
import p191o0.InterfaceC2243d;
import p295w0.x1;

/* JADX INFO: loaded from: classes.dex */
public interface t0 extends r0.b {

    public interface a {
        void a();

        void b();
    }

    void A(p282v0.D d10, C2212t[] c2212tArr, J0.b0 b0Var, long j10, boolean z10, boolean z11, long j11, long j12, J0.D.b bVar);

    default long D(long j10, long j11) {
        return 10000L;
    }

    u0 F();

    default void I(float f10, float f11) {
    }

    void K(C2212t[] c2212tArr, J0.b0 b0Var, long j10, long j11, J0.D.b bVar);

    J0.b0 M();

    long N();

    void O(long j10);

    p282v0.C P();

    boolean b();

    boolean c();

    void disable();

    default void f() {
    }

    int g();

    String getName();

    int getState();

    void h(long j10, long j11);

    boolean j();

    void m();

    void q(int i10, x1 x1Var, InterfaceC2243d interfaceC2243d);

    void release();

    void reset();

    void start();

    void stop();

    void u(p152l0.K k10);

    void w();

    boolean z();
}
