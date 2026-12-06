package J0;

import java.io.IOException;
import java.util.ArrayList;
import p191o0.AbstractC2240a;

/* JADX INFO: renamed from: J0.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0789f extends n0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final long f3966m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final long f3967n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f3968o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f3969p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f3970q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final ArrayList f3971r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final l0.K.c f3972s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private a f3973t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private b f3974u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f3975v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f3976w;

    /* JADX INFO: renamed from: J0.f$a */
    private static final class a extends AbstractC0805w {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f3977f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final long f3978g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final long f3979h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final boolean f3980i;

        public a(p152l0.K k10, long j10, long j11) throws b {
            super(k10);
            boolean z10 = false;
            if (k10.i() != 1) {
                throw new b(0);
            }
            l0.K.c cVarN = k10.n(0, new l0.K.c());
            long jMax = Math.max(0L, j10);
            if (!cVarN.f31114k && jMax != 0 && !cVarN.f31111h) {
                throw new b(1);
            }
            long jMax2 = j11 == Long.MIN_VALUE ? cVarN.f31116m : Math.max(0L, j11);
            long j12 = cVarN.f31116m;
            if (j12 != -9223372036854775807L) {
                jMax2 = jMax2 > j12 ? j12 : jMax2;
                if (jMax > jMax2) {
                    throw new b(2);
                }
            }
            this.f3977f = jMax;
            this.f3978g = jMax2;
            this.f3979h = jMax2 == -9223372036854775807L ? -9223372036854775807L : jMax2 - jMax;
            if (cVarN.f31112i && (jMax2 == -9223372036854775807L || (j12 != -9223372036854775807L && jMax2 == j12))) {
                z10 = true;
            }
            this.f3980i = z10;
        }

        @Override // J0.AbstractC0805w, p152l0.K
        public l0.K.b g(int i10, l0.K.b bVar, boolean z10) {
            this.f4097e.g(0, bVar, z10);
            long jO = bVar.o() - this.f3977f;
            long j10 = this.f3979h;
            return bVar.t(bVar.f31081a, bVar.f31082b, 0, j10 != -9223372036854775807L ? j10 - jO : -9223372036854775807L, jO);
        }

        @Override // J0.AbstractC0805w, p152l0.K
        public l0.K.c o(int i10, l0.K.c cVar, long j10) {
            this.f4097e.o(0, cVar, 0L);
            long j11 = cVar.f31119p;
            long j12 = this.f3977f;
            cVar.f31119p = j11 + j12;
            cVar.f31116m = this.f3979h;
            cVar.f31112i = this.f3980i;
            long j13 = cVar.f31115l;
            if (j13 != -9223372036854775807L) {
                long jMax = Math.max(j13, j12);
                cVar.f31115l = jMax;
                long j14 = this.f3978g;
                if (j14 != -9223372036854775807L) {
                    jMax = Math.min(jMax, j14);
                }
                cVar.f31115l = jMax - this.f3977f;
            }
            long jA1 = p191o0.N.A1(this.f3977f);
            long j15 = cVar.f31108e;
            if (j15 != -9223372036854775807L) {
                cVar.f31108e = j15 + jA1;
            }
            long j16 = cVar.f31109f;
            if (j16 != -9223372036854775807L) {
                cVar.f31109f = j16 + jA1;
            }
            return cVar;
        }
    }

    /* JADX INFO: renamed from: J0.f$b */
    public static final class b extends IOException {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f3981a;

        public b(int i10) {
            super("Illegal clipping: " + a(i10));
            this.f3981a = i10;
        }

        private static String a(int i10) {
            if (i10 == 0) {
                return "invalid period count";
            }
            if (i10 != 1) {
                return i10 != 2 ? "unknown" : "start exceeds end";
            }
            return "not seekable to start";
        }
    }

    public C0789f(D d10, long j10, long j11) {
        this(d10, j10, j11, true, false, false);
    }

    private void V(p152l0.K k10) {
        long j10;
        k10.n(0, this.f3972s);
        long jE = this.f3972s.e();
        long j11 = Long.MIN_VALUE;
        if (this.f3973t == null || this.f3971r.isEmpty() || this.f3969p) {
            j10 = this.f3966m;
            long j12 = this.f3967n;
            if (this.f3970q) {
                long jC = this.f3972s.c();
                j10 += jC;
                j12 += jC;
            }
            this.f3975v = jE + j10;
            this.f3976w = this.f3967n != Long.MIN_VALUE ? jE + j12 : Long.MIN_VALUE;
            int size = this.f3971r.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((C0788e) this.f3971r.get(i10)).w(this.f3975v, this.f3976w);
            }
            j11 = j12;
        } else {
            j10 = this.f3975v - jE;
            if (this.f3967n != Long.MIN_VALUE) {
                j11 = this.f3976w - jE;
            }
        }
        try {
            a aVar = new a(k10, j10, j11);
            this.f3973t = aVar;
            D(aVar);
        } catch (b e10) {
            this.f3974u = e10;
            for (int i11 = 0; i11 < this.f3971r.size(); i11++) {
                ((C0788e) this.f3971r.get(i11)).r(this.f3974u);
            }
        }
    }

    @Override // J0.AbstractC0791h, J0.AbstractC0784a
    protected void E() {
        super.E();
        this.f3974u = null;
        this.f3973t = null;
    }

    @Override // J0.n0
    protected void S(p152l0.K k10) {
        if (this.f3974u != null) {
            return;
        }
        V(k10);
    }

    @Override // J0.D
    public void d(C c10) {
        AbstractC2240a.g(this.f3971r.remove(c10));
        this.f4056k.d(((C0788e) c10).f3941a);
        if (!this.f3971r.isEmpty() || this.f3969p) {
            return;
        }
        V(((a) AbstractC2240a.e(this.f3973t)).f4097e);
    }

    @Override // J0.D
    public C n(D.b bVar, O0.b bVar2, long j10) {
        C0788e c0788e = new C0788e(this.f4056k.n(bVar, bVar2, j10), this.f3968o, this.f3975v, this.f3976w);
        this.f3971r.add(c0788e);
        return c0788e;
    }

    @Override // J0.AbstractC0791h, J0.D
    public void r() throws b {
        b bVar = this.f3974u;
        if (bVar != null) {
            throw bVar;
        }
        super.r();
    }

    public C0789f(D d10, long j10, long j11, boolean z10, boolean z11, boolean z12) {
        super((D) AbstractC2240a.e(d10));
        AbstractC2240a.a(j10 >= 0);
        this.f3966m = j10;
        this.f3967n = j11;
        this.f3968o = z10;
        this.f3969p = z11;
        this.f3970q = z12;
        this.f3971r = new ArrayList();
        this.f3972s = new l0.K.c();
    }
}
