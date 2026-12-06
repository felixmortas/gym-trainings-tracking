package androidx.media3.exoplayer;

import p152l0.C2212t;
import p191o0.AbstractC2240a;
import p191o0.InterfaceC2243d;
import p295w0.x1;

/* JADX INFO: renamed from: androidx.media3.exoplayer.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1217d implements t0, u0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f14486b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private p282v0.D f14488d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f14489e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private x1 f14490f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private InterfaceC2243d f14491g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f14492h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private J0.b0 f14493i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private C2212t[] f14494j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f14495k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f14496l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f14498n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f14499o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private u0.a f14501q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f14485a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p282v0.A f14487c = new p282v0.A();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f14497m = Long.MIN_VALUE;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private p152l0.K f14500p = p152l0.K.f31072a;

    public AbstractC1217d(int i10) {
        this.f14486b = i10;
    }

    private void n0(long j10, boolean z10) {
        this.f14498n = false;
        this.f14496l = j10;
        this.f14497m = j10;
        e0(j10, z10);
    }

    @Override // androidx.media3.exoplayer.t0
    public final void A(p282v0.D d10, C2212t[] c2212tArr, J0.b0 b0Var, long j10, boolean z10, boolean z11, long j11, long j12, J0.D.b bVar) {
        AbstractC2240a.g(this.f14492h == 0);
        this.f14488d = d10;
        this.f14492h = 1;
        c0(z10, z11);
        K(c2212tArr, b0Var, j11, j12, bVar);
        n0(j11, z10);
    }

    @Override // androidx.media3.exoplayer.t0
    public final u0 F() {
        return this;
    }

    @Override // androidx.media3.exoplayer.u0
    public final void G(u0.a aVar) {
        synchronized (this.f14485a) {
            this.f14501q = aVar;
        }
    }

    @Override // androidx.media3.exoplayer.t0
    public final void K(C2212t[] c2212tArr, J0.b0 b0Var, long j10, long j11, J0.D.b bVar) {
        AbstractC2240a.g(!this.f14498n);
        this.f14493i = b0Var;
        if (this.f14497m == Long.MIN_VALUE) {
            this.f14497m = j10;
        }
        this.f14494j = c2212tArr;
        this.f14495k = j11;
        k0(c2212tArr, j10, j11, bVar);
    }

    public int L() {
        return 0;
    }

    @Override // androidx.media3.exoplayer.t0
    public final J0.b0 M() {
        return this.f14493i;
    }

    @Override // androidx.media3.exoplayer.t0
    public final long N() {
        return this.f14497m;
    }

    @Override // androidx.media3.exoplayer.t0
    public final void O(long j10) {
        n0(j10, false);
    }

    @Override // androidx.media3.exoplayer.t0
    public p282v0.C P() {
        return null;
    }

    protected final C1221h R(Throwable th, C2212t c2212t, int i10) {
        return S(th, c2212t, false, i10);
    }

    protected final C1221h S(Throwable th, C2212t c2212t, boolean z10, int i10) {
        int iQ;
        if (c2212t == null || this.f14499o) {
            iQ = 4;
        } else {
            this.f14499o = true;
            try {
                iQ = u0.Q(a(c2212t));
                this.f14499o = false;
            } catch (C1221h unused) {
                this.f14499o = false;
                iQ = 4;
            } catch (Throwable th2) {
                this.f14499o = false;
                throw th2;
            }
        }
        return C1221h.d(th, getName(), W(), c2212t, iQ, z10, i10);
    }

    protected final InterfaceC2243d T() {
        return (InterfaceC2243d) AbstractC2240a.e(this.f14491g);
    }

    protected final p282v0.D U() {
        return (p282v0.D) AbstractC2240a.e(this.f14488d);
    }

    protected final p282v0.A V() {
        this.f14487c.a();
        return this.f14487c;
    }

    protected final int W() {
        return this.f14489e;
    }

    protected final long X() {
        return this.f14496l;
    }

    protected final x1 Y() {
        return (x1) AbstractC2240a.e(this.f14490f);
    }

    protected final C2212t[] Z() {
        return (C2212t[]) AbstractC2240a.e(this.f14494j);
    }

    protected final boolean a0() {
        return j() ? this.f14498n : ((J0.b0) AbstractC2240a.e(this.f14493i)).b();
    }

    protected abstract void b0();

    protected void c0(boolean z10, boolean z11) {
    }

    protected void d0() {
    }

    @Override // androidx.media3.exoplayer.t0
    public final void disable() {
        AbstractC2240a.g(this.f14492h == 1);
        this.f14487c.a();
        this.f14492h = 0;
        this.f14493i = null;
        this.f14494j = null;
        this.f14498n = false;
        b0();
    }

    protected abstract void e0(long j10, boolean z10);

    protected void f0() {
    }

    @Override // androidx.media3.exoplayer.t0, androidx.media3.exoplayer.u0
    public final int g() {
        return this.f14486b;
    }

    protected final void g0() {
        u0.a aVar;
        synchronized (this.f14485a) {
            aVar = this.f14501q;
        }
        if (aVar != null) {
            aVar.a(this);
        }
    }

    @Override // androidx.media3.exoplayer.t0
    public final int getState() {
        return this.f14492h;
    }

    protected void h0() {
    }

    @Override // androidx.media3.exoplayer.u0
    public final void i() {
        synchronized (this.f14485a) {
            this.f14501q = null;
        }
    }

    protected void i0() {
    }

    @Override // androidx.media3.exoplayer.t0
    public final boolean j() {
        return this.f14497m == Long.MIN_VALUE;
    }

    protected void j0() {
    }

    @Override // androidx.media3.exoplayer.t0
    public final void m() {
        this.f14498n = true;
    }

    protected final int m0(p282v0.A a10, p269u0.f fVar, int i10) {
        int iJ = ((J0.b0) AbstractC2240a.e(this.f14493i)).j(a10, fVar, i10);
        if (iJ != -4) {
            if (iJ == -5) {
                C2212t c2212t = (C2212t) AbstractC2240a.e(a10.f36293b);
                if (c2212t.f31425s != Long.MAX_VALUE) {
                    a10.f36293b = c2212t.a().s0(c2212t.f31425s + this.f14495k).K();
                }
            }
            return iJ;
        }
        if (fVar.k()) {
            this.f14497m = Long.MIN_VALUE;
            return this.f14498n ? -4 : -3;
        }
        long j10 = fVar.f36091f + this.f14495k;
        fVar.f36091f = j10;
        this.f14497m = Math.max(this.f14497m, j10);
        return iJ;
    }

    protected int o0(long j10) {
        return ((J0.b0) AbstractC2240a.e(this.f14493i)).r(j10 - this.f14495k);
    }

    @Override // androidx.media3.exoplayer.t0
    public final void q(int i10, x1 x1Var, InterfaceC2243d interfaceC2243d) {
        this.f14489e = i10;
        this.f14490f = x1Var;
        this.f14491g = interfaceC2243d;
        d0();
    }

    @Override // androidx.media3.exoplayer.t0
    public final void release() {
        AbstractC2240a.g(this.f14492h == 0);
        f0();
    }

    @Override // androidx.media3.exoplayer.t0
    public final void reset() {
        AbstractC2240a.g(this.f14492h == 0);
        this.f14487c.a();
        h0();
    }

    @Override // androidx.media3.exoplayer.t0
    public final void start() {
        AbstractC2240a.g(this.f14492h == 1);
        this.f14492h = 2;
        i0();
    }

    @Override // androidx.media3.exoplayer.t0
    public final void stop() {
        AbstractC2240a.g(this.f14492h == 2);
        this.f14492h = 1;
        j0();
    }

    @Override // androidx.media3.exoplayer.t0
    public final void u(p152l0.K k10) {
        if (p191o0.N.c(this.f14500p, k10)) {
            return;
        }
        this.f14500p = k10;
        l0(k10);
    }

    @Override // androidx.media3.exoplayer.r0.b
    public void v(int i10, Object obj) {
    }

    @Override // androidx.media3.exoplayer.t0
    public final void w() {
        ((J0.b0) AbstractC2240a.e(this.f14493i)).c();
    }

    @Override // androidx.media3.exoplayer.t0
    public final boolean z() {
        return this.f14498n;
    }

    protected void l0(p152l0.K k10) {
    }

    protected void k0(C2212t[] c2212tArr, long j10, long j11, J0.D.b bVar) {
    }
}
