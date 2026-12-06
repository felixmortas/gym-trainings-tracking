package J0;

import A0.C0680l;
import S0.C0880l;
import android.os.Looper;
import p191o0.AbstractC2240a;
import p295w0.x1;

/* JADX INFO: loaded from: classes.dex */
public final class W extends AbstractC0784a implements V.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final r0.g.a f3861h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final P.a f3862i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final A0.u f3863j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final O0.k f3864k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f3865l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f3866m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f3867n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f3868o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f3869p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private p230r0.C f3870q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private p152l0.x f3871r;

    class a extends AbstractC0805w {
        a(p152l0.K k10) {
            super(k10);
        }

        @Override // J0.AbstractC0805w, p152l0.K
        public l0.K.b g(int i10, l0.K.b bVar, boolean z10) {
            super.g(i10, bVar, z10);
            bVar.f31086f = true;
            return bVar;
        }

        @Override // J0.AbstractC0805w, p152l0.K
        public l0.K.c o(int i10, l0.K.c cVar, long j10) {
            super.o(i10, cVar, j10);
            cVar.f31114k = true;
            return cVar;
        }
    }

    public static final class b implements L {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final r0.g.a f3873c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private P.a f3874d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private A0.w f3875e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private O0.k f3876f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f3877g;

        public b(r0.g.a aVar) {
            this(aVar, new C0880l());
        }

        public static /* synthetic */ P g(S0.u uVar, x1 x1Var) {
            return new C0787d(uVar);
        }

        @Override // J0.D.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public W c(p152l0.x xVar) {
            AbstractC2240a.e(xVar.f31494b);
            return new W(xVar, this.f3873c, this.f3874d, this.f3875e.a(xVar), this.f3876f, this.f3877g, null);
        }

        @Override // J0.D.a
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public b f(A0.w wVar) {
            this.f3875e = (A0.w) AbstractC2240a.f(wVar, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // J0.D.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public b d(O0.k kVar) {
            this.f3876f = (O0.k) AbstractC2240a.f(kVar, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        public b(r0.g.a aVar, final S0.u uVar) {
            this(aVar, new P.a() { // from class: J0.X
                @Override // J0.P.a
                public final P a(x1 x1Var) {
                    return W.b.g(uVar, x1Var);
                }
            });
        }

        public b(r0.g.a aVar, P.a aVar2) {
            this(aVar, aVar2, new C0680l(), new O0.j(), 1048576);
        }

        public b(r0.g.a aVar, P.a aVar2, A0.w wVar, O0.k kVar, int i10) {
            this.f3873c = aVar;
            this.f3874d = aVar2;
            this.f3875e = wVar;
            this.f3876f = kVar;
            this.f3877g = i10;
        }
    }

    /* synthetic */ W(p152l0.x xVar, r0.g.a aVar, P.a aVar2, A0.u uVar, O0.k kVar, int i10, a aVar3) {
        this(xVar, aVar, aVar2, uVar, kVar, i10);
    }

    private l0.x.h F() {
        return (l0.x.h) AbstractC2240a.e(e().f31494b);
    }

    private void G() {
        p152l0.K e0Var = new e0(this.f3867n, this.f3868o, false, this.f3869p, null, e());
        if (this.f3866m) {
            e0Var = new a(e0Var);
        }
        D(e0Var);
    }

    @Override // J0.AbstractC0784a
    protected void C(p230r0.C c10) {
        this.f3870q = c10;
        this.f3863j.d((Looper) AbstractC2240a.e(Looper.myLooper()), A());
        this.f3863j.a();
        G();
    }

    @Override // J0.AbstractC0784a
    protected void E() {
        this.f3863j.release();
    }

    @Override // J0.D
    public void d(C c10) {
        ((V) c10).d0();
    }

    @Override // J0.D
    public synchronized p152l0.x e() {
        return this.f3871r;
    }

    @Override // J0.D
    public C n(D.b bVar, O0.b bVar2, long j10) {
        p230r0.g gVarA = this.f3861h.a();
        p230r0.C c10 = this.f3870q;
        if (c10 != null) {
            gVarA.m(c10);
        }
        l0.x.h hVarF = F();
        return new V(hVarF.f31587a, gVarA, this.f3862i.a(A()), this.f3863j, v(bVar), this.f3864k, x(bVar), this, bVar2, hVarF.f31592f, this.f3865l, p191o0.N.U0(hVarF.f31596j));
    }

    @Override // J0.D
    public synchronized void p(p152l0.x xVar) {
        this.f3871r = xVar;
    }

    @Override // J0.V.c
    public void q(long j10, boolean z10, boolean z11) {
        if (j10 == -9223372036854775807L) {
            j10 = this.f3867n;
        }
        if (!this.f3866m && this.f3867n == j10 && this.f3868o == z10 && this.f3869p == z11) {
            return;
        }
        this.f3867n = j10;
        this.f3868o = z10;
        this.f3869p = z11;
        this.f3866m = false;
        G();
    }

    private W(p152l0.x xVar, r0.g.a aVar, P.a aVar2, A0.u uVar, O0.k kVar, int i10) {
        this.f3871r = xVar;
        this.f3861h = aVar;
        this.f3862i = aVar2;
        this.f3863j = uVar;
        this.f3864k = kVar;
        this.f3865l = i10;
        this.f3866m = true;
        this.f3867n = -9223372036854775807L;
    }

    @Override // J0.D
    public void r() {
    }
}
