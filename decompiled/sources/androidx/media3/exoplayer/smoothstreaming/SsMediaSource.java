package androidx.media3.exoplayer.smoothstreaming;

import A0.C0680l;
import A0.u;
import A0.w;
import J0.AbstractC0784a;
import J0.B;
import J0.C0794k;
import J0.C0807y;
import J0.D;
import J0.InterfaceC0793j;
import J0.K;
import J0.L;
import J0.e0;
import O0.e;
import O0.j;
import O0.k;
import O0.l;
import O0.m;
import O0.n;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.revenuecat.purchases.common.networking.HTTPTimeoutManager;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p152l0.x;
import p152l0.y;
import p191o0.AbstractC2240a;
import p191o0.N;
import p205p1.s;
import p230r0.C;
import p230r0.g;

/* JADX INFO: loaded from: classes.dex */
public final class SsMediaSource extends AbstractC0784a implements l.b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private x f15025A;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f15026h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Uri f15027i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final g.a f15028j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final b.a f15029k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final InterfaceC0793j f15030l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final e f15031m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final u f15032n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final k f15033o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final long f15034p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final K.a f15035q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final n.a f15036r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final ArrayList f15037s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private g f15038t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private l f15039u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private m f15040v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private C f15041w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f15042x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private I0.a f15043y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Handler f15044z;

    public static final class Factory implements L {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final /* synthetic */ int f15045k = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final b.a f15046c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final g.a f15047d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private InterfaceC0793j f15048e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private e.a f15049f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private w f15050g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private k f15051h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f15052i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private n.a f15053j;

        public Factory(g.a aVar) {
            this(new androidx.media3.exoplayer.smoothstreaming.a.C0270a(aVar), aVar);
        }

        @Override // J0.D.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public SsMediaSource c(x xVar) {
            AbstractC2240a.e(xVar.f31494b);
            n.a bVar = this.f15053j;
            if (bVar == null) {
                bVar = new I0.b();
            }
            List list = xVar.f31494b.f31591e;
            n.a bVar2 = !list.isEmpty() ? new G0.b(bVar, list) : bVar;
            e.a aVar = this.f15049f;
            return new SsMediaSource(xVar, null, this.f15047d, bVar2, this.f15046c, this.f15048e, aVar == null ? null : aVar.a(xVar), this.f15050g.a(xVar), this.f15051h, this.f15052i);
        }

        @Override // J0.D.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Factory b(boolean z10) {
            this.f15046c.b(z10);
            return this;
        }

        @Override // J0.D.a
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Factory e(e.a aVar) {
            this.f15049f = (e.a) AbstractC2240a.e(aVar);
            return this;
        }

        @Override // J0.D.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Factory f(w wVar) {
            this.f15050g = (w) AbstractC2240a.f(wVar, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // J0.D.a
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Factory d(k kVar) {
            this.f15051h = (k) AbstractC2240a.f(kVar, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // J0.D.a
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public Factory a(s.a aVar) {
            this.f15046c.a((s.a) AbstractC2240a.e(aVar));
            return this;
        }

        public Factory(b.a aVar, g.a aVar2) {
            this.f15046c = (b.a) AbstractC2240a.e(aVar);
            this.f15047d = aVar2;
            this.f15050g = new C0680l();
            this.f15051h = new j();
            this.f15052i = 30000L;
            this.f15048e = new C0794k();
            b(true);
        }
    }

    static {
        y.a("media3.exoplayer.smoothstreaming");
    }

    private void J() {
        e0 e0Var;
        for (int i10 = 0; i10 < this.f15037s.size(); i10++) {
            ((d) this.f15037s.get(i10)).x(this.f15043y);
        }
        long jMax = Long.MIN_VALUE;
        long jMax2 = Long.MAX_VALUE;
        for (I0.a.b bVar : this.f15043y.f3528f) {
            if (bVar.f3544k > 0) {
                jMax2 = Math.min(jMax2, bVar.e(0));
                jMax = Math.max(jMax, bVar.e(bVar.f3544k - 1) + bVar.c(bVar.f3544k - 1));
            }
        }
        if (jMax2 == Long.MAX_VALUE) {
            long j10 = this.f15043y.f3526d ? -9223372036854775807L : 0L;
            I0.a aVar = this.f15043y;
            boolean z10 = aVar.f3526d;
            e0Var = new e0(j10, 0L, 0L, 0L, true, z10, z10, aVar, e());
        } else {
            I0.a aVar2 = this.f15043y;
            if (aVar2.f3526d) {
                long j11 = aVar2.f3530h;
                if (j11 != -9223372036854775807L && j11 > 0) {
                    jMax2 = Math.max(jMax2, jMax - j11);
                }
                long j12 = jMax2;
                long j13 = jMax - j12;
                long jU0 = j13 - N.U0(this.f15034p);
                if (jU0 < 5000000) {
                    jU0 = Math.min(5000000L, j13 / 2);
                }
                e0Var = new e0(-9223372036854775807L, j13, j12, jU0, true, true, true, this.f15043y, e());
            } else {
                long j14 = aVar2.f3529g;
                if (j14 == -9223372036854775807L) {
                    j14 = jMax - jMax2;
                }
                long j15 = j14;
                e0Var = new e0(jMax2 + j15, j15, jMax2, 0L, true, false, false, this.f15043y, e());
            }
        }
        D(e0Var);
    }

    private void K() {
        if (this.f15043y.f3526d) {
            this.f15044z.postDelayed(new Runnable() { // from class: H0.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f3321a.L();
                }
            }, Math.max(0L, (this.f15042x + HTTPTimeoutManager.SUPPORTED_FALLBACK_TIMEOUT_MS) - SystemClock.elapsedRealtime()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L() {
        if (this.f15039u.i()) {
            return;
        }
        n nVar = new n(this.f15038t, this.f15027i, 4, this.f15036r);
        this.f15035q.s(new C0807y(nVar.f5357a, nVar.f5358b, this.f15039u.n(nVar, this, this.f15033o.b(nVar.f5359c))), nVar.f5359c);
    }

    @Override // J0.AbstractC0784a
    protected void C(C c10) {
        this.f15041w = c10;
        this.f15032n.d(Looper.myLooper(), A());
        this.f15032n.a();
        if (this.f15026h) {
            this.f15040v = new m.a();
            J();
            return;
        }
        this.f15038t = this.f15028j.a();
        l lVar = new l("SsMediaSource");
        this.f15039u = lVar;
        this.f15040v = lVar;
        this.f15044z = N.A();
        L();
    }

    @Override // J0.AbstractC0784a
    protected void E() {
        this.f15043y = this.f15026h ? this.f15043y : null;
        this.f15038t = null;
        this.f15042x = 0L;
        l lVar = this.f15039u;
        if (lVar != null) {
            lVar.l();
            this.f15039u = null;
        }
        Handler handler = this.f15044z;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f15044z = null;
        }
        this.f15032n.release();
    }

    @Override // O0.l.b
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public void i(n nVar, long j10, long j11, boolean z10) {
        C0807y c0807y = new C0807y(nVar.f5357a, nVar.f5358b, nVar.e(), nVar.c(), j10, j11, nVar.a());
        this.f15033o.c(nVar.f5357a);
        this.f15035q.j(c0807y, nVar.f5359c);
    }

    @Override // O0.l.b
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public void m(n nVar, long j10, long j11) {
        C0807y c0807y = new C0807y(nVar.f5357a, nVar.f5358b, nVar.e(), nVar.c(), j10, j11, nVar.a());
        this.f15033o.c(nVar.f5357a);
        this.f15035q.m(c0807y, nVar.f5359c);
        this.f15043y = (I0.a) nVar.d();
        this.f15042x = j10 - j11;
        J();
        K();
    }

    @Override // O0.l.b
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public l.c o(n nVar, long j10, long j11, IOException iOException, int i10) {
        C0807y c0807y = new C0807y(nVar.f5357a, nVar.f5358b, nVar.e(), nVar.c(), j10, j11, nVar.a());
        long jD = this.f15033o.d(new k.c(c0807y, new B(nVar.f5359c), iOException, i10));
        l.c cVarH = jD == -9223372036854775807L ? l.f5340g : l.h(false, jD);
        boolean zC = cVarH.c();
        this.f15035q.q(c0807y, nVar.f5359c, iOException, !zC);
        if (!zC) {
            this.f15033o.c(nVar.f5357a);
        }
        return cVarH;
    }

    @Override // J0.D
    public void d(J0.C c10) {
        ((d) c10).w();
        this.f15037s.remove(c10);
    }

    @Override // J0.D
    public synchronized x e() {
        return this.f15025A;
    }

    @Override // J0.D
    public J0.C n(D.b bVar, O0.b bVar2, long j10) {
        K.a aVarX = x(bVar);
        d dVar = new d(this.f15043y, this.f15029k, this.f15041w, this.f15030l, this.f15031m, this.f15032n, v(bVar), this.f15033o, aVarX, this.f15040v, bVar2);
        this.f15037s.add(dVar);
        return dVar;
    }

    @Override // J0.D
    public synchronized void p(x xVar) {
        this.f15025A = xVar;
    }

    @Override // J0.D
    public void r() {
        this.f15040v.c();
    }

    private SsMediaSource(x xVar, I0.a aVar, g.a aVar2, n.a aVar3, b.a aVar4, InterfaceC0793j interfaceC0793j, e eVar, u uVar, k kVar, long j10) {
        AbstractC2240a.g(aVar == null || !aVar.f3526d);
        this.f15025A = xVar;
        x.h hVar = (x.h) AbstractC2240a.e(xVar.f31494b);
        this.f15043y = aVar;
        this.f15027i = hVar.f31587a.equals(Uri.EMPTY) ? null : N.G(hVar.f31587a);
        this.f15028j = aVar2;
        this.f15036r = aVar3;
        this.f15029k = aVar4;
        this.f15030l = interfaceC0793j;
        this.f15031m = eVar;
        this.f15032n = uVar;
        this.f15033o = kVar;
        this.f15034p = j10;
        this.f15035q = x(null);
        this.f15026h = aVar != null;
        this.f15037s = new ArrayList();
    }
}
