package androidx.media3.exoplayer.hls;

import A0.C0680l;
import A0.u;
import A0.w;
import J0.AbstractC0784a;
import J0.C0794k;
import J0.D;
import J0.InterfaceC0793j;
import J0.K;
import J0.L;
import J0.e0;
import android.os.Looper;
import java.util.List;
import p152l0.x;
import p152l0.y;
import p191o0.AbstractC2240a;
import p191o0.N;
import p205p1.s;
import p230r0.C;

/* JADX INFO: loaded from: classes.dex */
public final class HlsMediaSource extends AbstractC0784a implements C0.k.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final B0.e f14723h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final B0.d f14724i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final InterfaceC0793j f14725j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final O0.e f14726k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final u f14727l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final O0.k f14728m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f14729n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f14730o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f14731p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final C0.k f14732q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final long f14733r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final long f14734s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private x.g f14735t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private C f14736u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private x f14737v;

    public static final class Factory implements L {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final /* synthetic */ int f14738p = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final B0.d f14739c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private B0.e f14740d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private C0.j f14741e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private C0.k.a f14742f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private InterfaceC0793j f14743g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private O0.e.a f14744h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private w f14745i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private O0.k f14746j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f14747k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f14748l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f14749m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private long f14750n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private long f14751o;

        public Factory(r0.g.a aVar) {
            this(new B0.b(aVar));
        }

        @Override // J0.D.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public HlsMediaSource c(x xVar) {
            AbstractC2240a.e(xVar.f31494b);
            C0.j eVar = this.f14741e;
            List list = xVar.f31494b.f31591e;
            if (!list.isEmpty()) {
                eVar = new C0.e(eVar, list);
            }
            O0.e.a aVar = this.f14744h;
            O0.e eVarA = aVar == null ? null : aVar.a(xVar);
            B0.d dVar = this.f14739c;
            B0.e eVar2 = this.f14740d;
            InterfaceC0793j interfaceC0793j = this.f14743g;
            u uVarA = this.f14745i.a(xVar);
            O0.k kVar = this.f14746j;
            return new HlsMediaSource(xVar, dVar, eVar2, interfaceC0793j, eVarA, uVarA, kVar, this.f14742f.a(this.f14739c, kVar, eVar), this.f14750n, this.f14747k, this.f14748l, this.f14749m, this.f14751o);
        }

        @Override // J0.D.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Factory b(boolean z10) {
            this.f14740d.b(z10);
            return this;
        }

        public Factory i(boolean z10) {
            this.f14747k = z10;
            return this;
        }

        @Override // J0.D.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Factory e(O0.e.a aVar) {
            this.f14744h = (O0.e.a) AbstractC2240a.e(aVar);
            return this;
        }

        @Override // J0.D.a
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Factory f(w wVar) {
            this.f14745i = (w) AbstractC2240a.f(wVar, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // J0.D.a
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public Factory d(O0.k kVar) {
            this.f14746j = (O0.k) AbstractC2240a.f(kVar, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // J0.D.a
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public Factory a(s.a aVar) {
            this.f14740d.a((s.a) AbstractC2240a.e(aVar));
            return this;
        }

        public Factory(B0.d dVar) {
            this.f14739c = (B0.d) AbstractC2240a.e(dVar);
            this.f14745i = new C0680l();
            this.f14741e = new C0.a();
            this.f14742f = C0.c.f930p;
            this.f14740d = B0.e.f658a;
            this.f14746j = new O0.j();
            this.f14743g = new C0794k();
            this.f14748l = 1;
            this.f14750n = -9223372036854775807L;
            this.f14747k = true;
            b(true);
        }
    }

    static {
        y.a("media3.exoplayer.hls");
    }

    private e0 F(C0.f fVar, long j10, long j11, d dVar) {
        long jD = fVar.f967h - this.f14732q.d();
        long j12 = fVar.f974o ? jD + fVar.f980u : -9223372036854775807L;
        long J10 = J(fVar);
        long j13 = this.f14735t.f31569a;
        M(fVar, N.q(j13 != -9223372036854775807L ? N.U0(j13) : L(fVar, J10), J10, fVar.f980u + J10));
        return new e0(j10, j11, -9223372036854775807L, j12, fVar.f980u, jD, K(fVar, J10), true, !fVar.f974o, fVar.f963d == 2 && fVar.f965f, dVar, e(), this.f14735t);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002e  */
    private e0 G(C0.f fVar, long j10, long j11, d dVar) {
        long j12;
        if (fVar.f964e == -9223372036854775807L || fVar.f977r.isEmpty()) {
            j12 = 0;
        } else if (fVar.f966g) {
            j12 = fVar.f964e;
        } else {
            long j13 = fVar.f964e;
            if (j13 == fVar.f980u) {
                j12 = fVar.f964e;
            } else {
                j12 = I(fVar.f977r, j13).f993e;
            }
        }
        long j14 = j12;
        long j15 = fVar.f980u;
        return new e0(j10, j11, -9223372036854775807L, j15, j15, 0L, j14, true, false, true, dVar, e(), null);
    }

    private static C0.f.b H(List list, long j10) {
        C0.f.b bVar = null;
        for (int i10 = 0; i10 < list.size(); i10++) {
            C0.f.b bVar2 = (C0.f.b) list.get(i10);
            long j11 = bVar2.f993e;
            if (j11 > j10 || !bVar2.f982l) {
                if (j11 > j10) {
                    break;
                }
            } else {
                bVar = bVar2;
            }
        }
        return bVar;
    }

    private static C0.f.d I(List list, long j10) {
        return (C0.f.d) list.get(N.e(list, Long.valueOf(j10), true, true));
    }

    private long J(C0.f fVar) {
        if (fVar.f975p) {
            return N.U0(N.k0(this.f14733r)) - fVar.e();
        }
        return 0L;
    }

    private long K(C0.f fVar, long j10) {
        long jU0 = fVar.f964e;
        if (jU0 == -9223372036854775807L) {
            jU0 = (fVar.f980u + j10) - N.U0(this.f14735t.f31569a);
        }
        if (fVar.f966g) {
            return jU0;
        }
        C0.f.b bVarH = H(fVar.f978s, jU0);
        if (bVarH != null) {
            return bVarH.f993e;
        }
        if (fVar.f977r.isEmpty()) {
            return 0L;
        }
        C0.f.d dVarI = I(fVar.f977r, jU0);
        C0.f.b bVarH2 = H(dVarI.f988m, jU0);
        return bVarH2 != null ? bVarH2.f993e : dVarI.f993e;
    }

    private static long L(C0.f fVar, long j10) {
        long j11;
        C0.f.C0021f c0021f = fVar.f981v;
        long j12 = fVar.f964e;
        if (j12 != -9223372036854775807L) {
            j11 = fVar.f980u - j12;
        } else {
            long j13 = c0021f.f1003d;
            if (j13 == -9223372036854775807L || fVar.f973n == -9223372036854775807L) {
                long j14 = c0021f.f1002c;
                j11 = j14 != -9223372036854775807L ? j14 : fVar.f972m * 3;
            } else {
                j11 = j13;
            }
        }
        return j11 + j10;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002a  */
    private void M(C0.f fVar, long j10) {
        boolean z10;
        x.g gVar = e().f31496d;
        if (gVar.f31572d == -3.4028235E38f && gVar.f31573e == -3.4028235E38f) {
            C0.f.C0021f c0021f = fVar.f981v;
            if (c0021f.f1002c == -9223372036854775807L && c0021f.f1003d == -9223372036854775807L) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        this.f14735t = new x.g.a().k(N.A1(j10)).j(z10 ? 1.0f : this.f14735t.f31572d).h(z10 ? 1.0f : this.f14735t.f31573e).f();
    }

    @Override // J0.AbstractC0784a
    protected void C(C c10) {
        this.f14736u = c10;
        this.f14727l.d((Looper) AbstractC2240a.e(Looper.myLooper()), A());
        this.f14727l.a();
        this.f14732q.n(((x.h) AbstractC2240a.e(e().f31494b)).f31587a, x(null), this);
    }

    @Override // J0.AbstractC0784a
    protected void E() {
        this.f14732q.stop();
        this.f14727l.release();
    }

    @Override // C0.k.e
    public void a(C0.f fVar) {
        long jA1 = fVar.f975p ? N.A1(fVar.f967h) : -9223372036854775807L;
        int i10 = fVar.f963d;
        long j10 = (i10 == 2 || i10 == 1) ? jA1 : -9223372036854775807L;
        d dVar = new d((C0.g) AbstractC2240a.e(this.f14732q.e()), fVar);
        D(this.f14732q.j() ? F(fVar, j10, jA1, dVar) : G(fVar, j10, jA1, dVar));
    }

    @Override // J0.D
    public void d(J0.C c10) {
        ((g) c10).C();
    }

    @Override // J0.D
    public synchronized x e() {
        return this.f14737v;
    }

    @Override // J0.D
    public J0.C n(D.b bVar, O0.b bVar2, long j10) {
        K.a aVarX = x(bVar);
        return new g(this.f14723h, this.f14732q, this.f14724i, this.f14736u, this.f14726k, this.f14727l, v(bVar), this.f14728m, aVarX, bVar2, this.f14725j, this.f14729n, this.f14730o, this.f14731p, A(), this.f14734s);
    }

    @Override // J0.D
    public synchronized void p(x xVar) {
        this.f14737v = xVar;
    }

    @Override // J0.D
    public void r() {
        this.f14732q.l();
    }

    private HlsMediaSource(x xVar, B0.d dVar, B0.e eVar, InterfaceC0793j interfaceC0793j, O0.e eVar2, u uVar, O0.k kVar, C0.k kVar2, long j10, boolean z10, int i10, boolean z11, long j11) {
        this.f14737v = xVar;
        this.f14735t = xVar.f31496d;
        this.f14724i = dVar;
        this.f14723h = eVar;
        this.f14725j = interfaceC0793j;
        this.f14726k = eVar2;
        this.f14727l = uVar;
        this.f14728m = kVar;
        this.f14732q = kVar2;
        this.f14733r = j10;
        this.f14729n = z10;
        this.f14730o = i10;
        this.f14731p = z11;
        this.f14734s = j11;
    }
}
