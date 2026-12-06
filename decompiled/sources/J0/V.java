package J0;

import S0.C0881m;
import android.net.Uri;
import android.os.Handler;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p152l0.C2212t;
import p191o0.AbstractC2240a;
import p191o0.C2246g;

/* JADX INFO: loaded from: classes.dex */
final class V implements C, S0.r, O0.l.b, O0.l.f, a0.d {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private static final Map f3796V = M();

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private static final C2212t f3797W = new C2212t.b().a0("icy").o0("application/x-icy").K();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private S0.J f3798A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f3799B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f3800C;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f3802E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f3803F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f3804G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f3805H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private long f3806I;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private boolean f3808R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private int f3809S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private boolean f3810T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private boolean f3811U;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Uri f3812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p230r0.g f3813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final A0.u f3814c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final O0.k f3815d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final K.a f3816e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final A0.t.a f3817f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final c f3818g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final O0.b f3819h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f3820i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f3821j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f3822k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final P f3824m;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private C.a f3829r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private p072f1.b f3830s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f3833v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f3834w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f3835x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f3836y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private f f3837z;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final O0.l f3823l = new O0.l("ProgressiveMediaPeriod");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final C2246g f3825n = new C2246g();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Runnable f3826o = new Runnable() { // from class: J0.S
        @Override // java.lang.Runnable
        public final void run() {
            this.f3792a.S();
        }
    };

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Runnable f3827p = new Runnable() { // from class: J0.T
        @Override // java.lang.Runnable
        public final void run() {
            V.x(this.f3793a);
        }
    };

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Handler f3828q = p191o0.N.A();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private e[] f3832u = new e[0];

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private a0[] f3831t = new a0[0];

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private long f3807Q = -9223372036854775807L;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f3801D = 1;

    class a extends S0.A {
        a(S0.J j10) {
            super(j10);
        }

        @Override // S0.A, S0.J
        public long l() {
            return V.this.f3799B;
        }
    }

    final class b implements O0.l.e, C0806x.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Uri f3840b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final p230r0.A f3841c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final P f3842d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final S0.r f3843e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final C2246g f3844f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private volatile boolean f3846h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f3848j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private S0.O f3850l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f3851m;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final S0.I f3845g = new S0.I();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f3847i = true;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f3839a = C0807y.a();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private p230r0.k f3849k = h(0);

        public b(Uri uri, p230r0.g gVar, P p10, S0.r rVar, C2246g c2246g) {
            this.f3840b = uri;
            this.f3841c = new p230r0.A(gVar);
            this.f3842d = p10;
            this.f3843e = rVar;
            this.f3844f = c2246g;
        }

        private p230r0.k h(long j10) {
            return new r0.k.b().i(this.f3840b).h(j10).f(V.this.f3820i).b(6).e(V.f3796V).a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void i(long j10, long j11) {
            this.f3845g.f6601a = j10;
            this.f3848j = j11;
            this.f3847i = true;
            this.f3851m = false;
        }

        @Override // J0.C0806x.a
        public void a(p191o0.B b10) {
            long jMax = !this.f3851m ? this.f3848j : Math.max(V.this.O(true), this.f3848j);
            int iA = b10.a();
            S0.O o10 = (S0.O) AbstractC2240a.e(this.f3850l);
            o10.c(b10, iA);
            o10.a(jMax, 1, iA, 0, null);
            this.f3851m = true;
        }

        @Override // O0.l.e
        public void b() {
            this.f3846h = true;
        }

        /* JADX WARN: Bottom block not found for handler: all -> 0x0048 */
        @Override // O0.l.e
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void load() {
            /*
                Method dump skipped, instruction units count: 307
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: J0.V.b.load():void");
        }
    }

    interface c {
        void q(long j10, boolean z10, boolean z11);
    }

    private final class d implements b0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f3853a;

        public d(int i10) {
            this.f3853a = i10;
        }

        @Override // J0.b0
        public boolean b() {
            return V.this.R(this.f3853a);
        }

        @Override // J0.b0
        public void c() throws IOException {
            V.this.W(this.f3853a);
        }

        @Override // J0.b0
        public int j(p282v0.A a10, p269u0.f fVar, int i10) {
            return V.this.c0(this.f3853a, a10, fVar, i10);
        }

        @Override // J0.b0
        public int r(long j10) {
            return V.this.g0(this.f3853a, j10);
        }
    }

    private static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f3855a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f3856b;

        public e(int i10, boolean z10) {
            this.f3855a = i10;
            this.f3856b = z10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && e.class == obj.getClass()) {
                e eVar = (e) obj;
                if (this.f3855a == eVar.f3855a && this.f3856b == eVar.f3856b) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (this.f3855a * 31) + (this.f3856b ? 1 : 0);
        }
    }

    private static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final l0 f3857a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean[] f3858b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean[] f3859c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean[] f3860d;

        public f(l0 l0Var, boolean[] zArr) {
            this.f3857a = l0Var;
            this.f3858b = zArr;
            int i10 = l0Var.f4046a;
            this.f3859c = new boolean[i10];
            this.f3860d = new boolean[i10];
        }
    }

    public V(Uri uri, p230r0.g gVar, P p10, A0.u uVar, A0.t.a aVar, O0.k kVar, K.a aVar2, c cVar, O0.b bVar, String str, int i10, long j10) {
        this.f3812a = uri;
        this.f3813b = gVar;
        this.f3814c = uVar;
        this.f3817f = aVar;
        this.f3815d = kVar;
        this.f3816e = aVar2;
        this.f3818g = cVar;
        this.f3819h = bVar;
        this.f3820i = str;
        this.f3821j = i10;
        this.f3824m = p10;
        this.f3822k = j10;
    }

    private void K() {
        AbstractC2240a.g(this.f3834w);
        AbstractC2240a.e(this.f3837z);
        AbstractC2240a.e(this.f3798A);
    }

    private boolean L(b bVar, int i10) {
        S0.J j10;
        if (this.f3805H || !((j10 = this.f3798A) == null || j10.l() == -9223372036854775807L)) {
            this.f3809S = i10;
            return true;
        }
        if (this.f3834w && !i0()) {
            this.f3808R = true;
            return false;
        }
        this.f3803F = this.f3834w;
        this.f3806I = 0L;
        this.f3809S = 0;
        for (a0 a0Var : this.f3831t) {
            a0Var.V();
        }
        bVar.i(0L, 0L);
        return true;
    }

    private static Map M() {
        HashMap map = new HashMap();
        map.put("Icy-MetaData", "1");
        return Collections.unmodifiableMap(map);
    }

    private int N() {
        int iH = 0;
        for (a0 a0Var : this.f3831t) {
            iH += a0Var.H();
        }
        return iH;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long O(boolean z10) {
        long jMax = Long.MIN_VALUE;
        for (int i10 = 0; i10 < this.f3831t.length; i10++) {
            if (z10 || ((f) AbstractC2240a.e(this.f3837z)).f3859c[i10]) {
                jMax = Math.max(jMax, this.f3831t[i10].A());
            }
        }
        return jMax;
    }

    private boolean Q() {
        return this.f3807Q != -9223372036854775807L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S() {
        if (this.f3811U || this.f3834w || !this.f3833v || this.f3798A == null) {
            return;
        }
        for (a0 a0Var : this.f3831t) {
            if (a0Var.G() == null) {
                return;
            }
        }
        this.f3825n.c();
        int length = this.f3831t.length;
        p152l0.L[] lArr = new p152l0.L[length];
        boolean[] zArr = new boolean[length];
        for (int i10 = 0; i10 < length; i10++) {
            C2212t c2212tK = (C2212t) AbstractC2240a.e(this.f3831t[i10].G());
            String str = c2212tK.f31420n;
            boolean zO = p152l0.B.o(str);
            boolean z10 = zO || p152l0.B.s(str);
            zArr[i10] = z10;
            this.f3835x = z10 | this.f3835x;
            this.f3836y = this.f3822k != -9223372036854775807L && length == 1 && p152l0.B.p(str);
            p072f1.b bVar = this.f3830s;
            if (bVar != null) {
                if (zO || this.f3832u[i10].f3856b) {
                    p152l0.A a10 = c2212tK.f31417k;
                    c2212tK = c2212tK.a().h0(a10 == null ? new p152l0.A(bVar) : a10.d(bVar)).K();
                }
                if (zO && c2212tK.f31413g == -1 && c2212tK.f31414h == -1 && bVar.f27830a != -1) {
                    c2212tK = c2212tK.a().M(bVar.f27830a).K();
                }
            }
            lArr[i10] = new p152l0.L(Integer.toString(i10), c2212tK.b(this.f3814c.e(c2212tK)));
        }
        this.f3837z = new f(new l0(lArr), zArr);
        if (this.f3836y && this.f3799B == -9223372036854775807L) {
            this.f3799B = this.f3822k;
            this.f3798A = new a(this.f3798A);
        }
        this.f3818g.q(this.f3799B, this.f3798A.h(), this.f3800C);
        this.f3834w = true;
        ((C.a) AbstractC2240a.e(this.f3829r)).m(this);
    }

    private void T(int i10) {
        K();
        f fVar = this.f3837z;
        boolean[] zArr = fVar.f3860d;
        if (zArr[i10]) {
            return;
        }
        C2212t c2212tA = fVar.f3857a.b(i10).a(0);
        this.f3816e.h(p152l0.B.k(c2212tA.f31420n), c2212tA, 0, null, this.f3806I);
        zArr[i10] = true;
    }

    private void U(int i10) {
        K();
        boolean[] zArr = this.f3837z.f3858b;
        if (this.f3808R && zArr[i10]) {
            if (this.f3831t[i10].L(false)) {
                return;
            }
            this.f3807Q = 0L;
            this.f3808R = false;
            this.f3803F = true;
            this.f3806I = 0L;
            this.f3809S = 0;
            for (a0 a0Var : this.f3831t) {
                a0Var.V();
            }
            ((C.a) AbstractC2240a.e(this.f3829r)).b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X() {
        this.f3828q.post(new Runnable() { // from class: J0.Q
            @Override // java.lang.Runnable
            public final void run() {
                this.f3791a.f3805H = true;
            }
        });
    }

    private S0.O b0(e eVar) {
        int length = this.f3831t.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (eVar.equals(this.f3832u[i10])) {
                return this.f3831t[i10];
            }
        }
        if (this.f3833v) {
            p191o0.q.h("ProgressiveMediaPeriod", "Extractor added new track (id=" + eVar.f3855a + ") after finishing tracks.");
            return new C0881m();
        }
        a0 a0VarK = a0.k(this.f3819h, this.f3814c, this.f3817f);
        a0VarK.d0(this);
        int i11 = length + 1;
        e[] eVarArr = (e[]) Arrays.copyOf(this.f3832u, i11);
        eVarArr[length] = eVar;
        this.f3832u = (e[]) p191o0.N.j(eVarArr);
        a0[] a0VarArr = (a0[]) Arrays.copyOf(this.f3831t, i11);
        a0VarArr[length] = a0VarK;
        this.f3831t = (a0[]) p191o0.N.j(a0VarArr);
        return a0VarK;
    }

    private boolean e0(boolean[] zArr, long j10) {
        int length = this.f3831t.length;
        for (int i10 = 0; i10 < length; i10++) {
            a0 a0Var = this.f3831t[i10];
            if (!(this.f3836y ? a0Var.Y(a0Var.y()) : a0Var.Z(j10, false)) && (zArr[i10] || !this.f3835x)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f0(S0.J j10) {
        this.f3798A = this.f3830s == null ? j10 : new S0.J.b(-9223372036854775807L);
        this.f3799B = j10.l();
        boolean z10 = !this.f3805H && j10.l() == -9223372036854775807L;
        this.f3800C = z10;
        this.f3801D = z10 ? 7 : 1;
        if (this.f3834w) {
            this.f3818g.q(this.f3799B, j10.h(), this.f3800C);
        } else {
            S();
        }
    }

    private void h0() {
        b bVar = new b(this.f3812a, this.f3813b, this.f3824m, this, this.f3825n);
        if (this.f3834w) {
            AbstractC2240a.g(Q());
            long j10 = this.f3799B;
            if (j10 != -9223372036854775807L && this.f3807Q > j10) {
                this.f3810T = true;
                this.f3807Q = -9223372036854775807L;
                return;
            }
            bVar.i(((S0.J) AbstractC2240a.e(this.f3798A)).e(this.f3807Q).f6602a.f6608b, this.f3807Q);
            for (a0 a0Var : this.f3831t) {
                a0Var.b0(this.f3807Q);
            }
            this.f3807Q = -9223372036854775807L;
        }
        this.f3809S = N();
        this.f3816e.t(new C0807y(bVar.f3839a, bVar.f3849k, this.f3823l.n(bVar, this, this.f3815d.b(this.f3801D))), 1, -1, null, 0, null, bVar.f3848j, this.f3799B);
    }

    private boolean i0() {
        return this.f3803F || Q();
    }

    public static /* synthetic */ void x(V v10) {
        if (v10.f3811U) {
            return;
        }
        ((C.a) AbstractC2240a.e(v10.f3829r)).b(v10);
    }

    S0.O P() {
        return b0(new e(0, true));
    }

    boolean R(int i10) {
        return !i0() && this.f3831t[i10].L(this.f3810T);
    }

    void V() throws IOException {
        this.f3823l.k(this.f3815d.b(this.f3801D));
    }

    void W(int i10) throws IOException {
        this.f3831t[i10].N();
        V();
    }

    @Override // O0.l.b
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public void i(b bVar, long j10, long j11, boolean z10) {
        p230r0.A a10 = bVar.f3841c;
        C0807y c0807y = new C0807y(bVar.f3839a, bVar.f3849k, a10.p(), a10.q(), j10, j11, a10.o());
        this.f3815d.c(bVar.f3839a);
        this.f3816e.k(c0807y, 1, -1, null, 0, null, bVar.f3848j, this.f3799B);
        if (z10) {
            return;
        }
        for (a0 a0Var : this.f3831t) {
            a0Var.V();
        }
        if (this.f3804G > 0) {
            ((C.a) AbstractC2240a.e(this.f3829r)).b(this);
        }
    }

    @Override // O0.l.b
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    public void m(b bVar, long j10, long j11) {
        S0.J j12;
        if (this.f3799B == -9223372036854775807L && (j12 = this.f3798A) != null) {
            boolean zH = j12.h();
            long jO = O(true);
            long j13 = jO == Long.MIN_VALUE ? 0L : jO + 10000;
            this.f3799B = j13;
            this.f3818g.q(j13, zH, this.f3800C);
        }
        p230r0.A a10 = bVar.f3841c;
        C0807y c0807y = new C0807y(bVar.f3839a, bVar.f3849k, a10.p(), a10.q(), j10, j11, a10.o());
        this.f3815d.c(bVar.f3839a);
        this.f3816e.n(c0807y, 1, -1, null, 0, null, bVar.f3848j, this.f3799B);
        this.f3810T = true;
        ((C.a) AbstractC2240a.e(this.f3829r)).b(this);
    }

    @Override // J0.C, J0.c0
    public boolean a(androidx.media3.exoplayer.W w10) {
        if (this.f3810T || this.f3823l.i() || this.f3808R) {
            return false;
        }
        if (this.f3834w && this.f3804G == 0) {
            return false;
        }
        boolean zE = this.f3825n.e();
        if (this.f3823l.j()) {
            return zE;
        }
        h0();
        return true;
    }

    @Override // O0.l.b
    /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
    public O0.l.c o(b bVar, long j10, long j11, IOException iOException, int i10) {
        b bVar2;
        O0.l.c cVarH;
        p230r0.A a10 = bVar.f3841c;
        C0807y c0807y = new C0807y(bVar.f3839a, bVar.f3849k, a10.p(), a10.q(), j10, j11, a10.o());
        long jD = this.f3815d.d(new O0.k.c(c0807y, new B(1, -1, null, 0, null, p191o0.N.A1(bVar.f3848j), p191o0.N.A1(this.f3799B)), iOException, i10));
        if (jD == -9223372036854775807L) {
            cVarH = O0.l.f5340g;
            bVar2 = bVar;
        } else {
            int iN = N();
            bVar2 = bVar;
            cVarH = L(bVar2, iN) ? O0.l.h(iN > this.f3809S, jD) : O0.l.f5339f;
        }
        boolean zC = cVarH.c();
        this.f3816e.p(c0807y, 1, -1, null, 0, null, bVar2.f3848j, this.f3799B, iOException, !zC);
        if (!zC) {
            this.f3815d.c(bVar2.f3839a);
        }
        return cVarH;
    }

    @Override // S0.r
    public S0.O b(int i10, int i11) {
        return b0(new e(i10, false));
    }

    @Override // J0.a0.d
    public void c(C2212t c2212t) {
        this.f3828q.post(this.f3826o);
    }

    int c0(int i10, p282v0.A a10, p269u0.f fVar, int i11) {
        if (i0()) {
            return -3;
        }
        T(i10);
        int iS = this.f3831t[i10].S(a10, fVar, i11, this.f3810T);
        if (iS == -3) {
            U(i10);
        }
        return iS;
    }

    @Override // J0.C, J0.c0
    public long d() {
        return f();
    }

    public void d0() {
        if (this.f3834w) {
            for (a0 a0Var : this.f3831t) {
                a0Var.R();
            }
        }
        this.f3823l.m(this);
        this.f3828q.removeCallbacksAndMessages(null);
        this.f3829r = null;
        this.f3811U = true;
    }

    @Override // J0.C, J0.c0
    public boolean e() {
        return this.f3823l.j() && this.f3825n.d();
    }

    @Override // J0.C, J0.c0
    public long f() {
        long jO;
        K();
        if (this.f3810T || this.f3804G == 0) {
            return Long.MIN_VALUE;
        }
        if (Q()) {
            return this.f3807Q;
        }
        if (this.f3835x) {
            int length = this.f3831t.length;
            jO = Long.MAX_VALUE;
            for (int i10 = 0; i10 < length; i10++) {
                f fVar = this.f3837z;
                if (fVar.f3858b[i10] && fVar.f3859c[i10] && !this.f3831t[i10].K()) {
                    jO = Math.min(jO, this.f3831t[i10].A());
                }
            }
        } else {
            jO = Long.MAX_VALUE;
        }
        if (jO == Long.MAX_VALUE) {
            jO = O(false);
        }
        return jO == Long.MIN_VALUE ? this.f3806I : jO;
    }

    @Override // J0.C
    public long g(long j10, p282v0.F f10) {
        K();
        if (!this.f3798A.h()) {
            return 0L;
        }
        S0.J.a aVarE = this.f3798A.e(j10);
        return f10.a(j10, aVarE.f6602a.f6607a, aVarE.f6603b.f6607a);
    }

    int g0(int i10, long j10) throws Throwable {
        if (i0()) {
            return 0;
        }
        T(i10);
        a0 a0Var = this.f3831t[i10];
        int iF = a0Var.F(j10, this.f3810T);
        a0Var.e0(iF);
        if (iF == 0) {
            U(i10);
        }
        return iF;
    }

    @Override // S0.r
    public void j(final S0.J j10) {
        this.f3828q.post(new Runnable() { // from class: J0.U
            @Override // java.lang.Runnable
            public final void run() {
                this.f3794a.f0(j10);
            }
        });
    }

    @Override // J0.C
    public long k(long j10) {
        K();
        boolean[] zArr = this.f3837z.f3858b;
        if (!this.f3798A.h()) {
            j10 = 0;
        }
        int i10 = 0;
        this.f3803F = false;
        this.f3806I = j10;
        if (Q()) {
            this.f3807Q = j10;
            return j10;
        }
        if (this.f3801D == 7 || ((!this.f3810T && !this.f3823l.j()) || !e0(zArr, j10))) {
            this.f3808R = false;
            this.f3807Q = j10;
            this.f3810T = false;
            if (this.f3823l.j()) {
                a0[] a0VarArr = this.f3831t;
                int length = a0VarArr.length;
                while (i10 < length) {
                    a0VarArr[i10].r();
                    i10++;
                }
                this.f3823l.f();
                return j10;
            }
            this.f3823l.g();
            a0[] a0VarArr2 = this.f3831t;
            int length2 = a0VarArr2.length;
            while (i10 < length2) {
                a0VarArr2[i10].V();
                i10++;
            }
        }
        return j10;
    }

    @Override // J0.C
    public long l() {
        if (!this.f3803F) {
            return -9223372036854775807L;
        }
        if (!this.f3810T && N() <= this.f3809S) {
            return -9223372036854775807L;
        }
        this.f3803F = false;
        return this.f3806I;
    }

    @Override // J0.C
    public long n(N0.x[] xVarArr, boolean[] zArr, b0[] b0VarArr, boolean[] zArr2, long j10) {
        N0.x xVar;
        K();
        f fVar = this.f3837z;
        l0 l0Var = fVar.f3857a;
        boolean[] zArr3 = fVar.f3859c;
        int i10 = this.f3804G;
        int i11 = 0;
        for (int i12 = 0; i12 < xVarArr.length; i12++) {
            b0 b0Var = b0VarArr[i12];
            if (b0Var != null && (xVarArr[i12] == null || !zArr[i12])) {
                int i13 = ((d) b0Var).f3853a;
                AbstractC2240a.g(zArr3[i13]);
                this.f3804G--;
                zArr3[i13] = false;
                b0VarArr[i12] = null;
            }
        }
        boolean z10 = !this.f3802E ? j10 == 0 || this.f3836y : i10 != 0;
        for (int i14 = 0; i14 < xVarArr.length; i14++) {
            if (b0VarArr[i14] == null && (xVar = xVarArr[i14]) != null) {
                AbstractC2240a.g(xVar.length() == 1);
                AbstractC2240a.g(xVar.g(0) == 0);
                int iD = l0Var.d(xVar.m());
                AbstractC2240a.g(!zArr3[iD]);
                this.f3804G++;
                zArr3[iD] = true;
                b0VarArr[i14] = new d(iD);
                zArr2[i14] = true;
                if (!z10) {
                    a0 a0Var = this.f3831t[iD];
                    z10 = (a0Var.D() == 0 || a0Var.Z(j10, true)) ? false : true;
                }
            }
        }
        if (this.f3804G == 0) {
            this.f3808R = false;
            this.f3803F = false;
            if (this.f3823l.j()) {
                a0[] a0VarArr = this.f3831t;
                int length = a0VarArr.length;
                while (i11 < length) {
                    a0VarArr[i11].r();
                    i11++;
                }
                this.f3823l.f();
            } else {
                this.f3810T = false;
                a0[] a0VarArr2 = this.f3831t;
                int length2 = a0VarArr2.length;
                while (i11 < length2) {
                    a0VarArr2[i11].V();
                    i11++;
                }
            }
        } else if (z10) {
            j10 = k(j10);
            while (i11 < b0VarArr.length) {
                if (b0VarArr[i11] != null) {
                    zArr2[i11] = true;
                }
                i11++;
            }
        }
        this.f3802E = true;
        return j10;
    }

    @Override // O0.l.f
    public void p() {
        for (a0 a0Var : this.f3831t) {
            a0Var.T();
        }
        this.f3824m.release();
    }

    @Override // J0.C
    public void q() throws IOException {
        V();
        if (this.f3810T && !this.f3834w) {
            throw p152l0.C.a("Loading finished before preparation is complete.", null);
        }
    }

    @Override // S0.r
    public void r() {
        this.f3833v = true;
        this.f3828q.post(this.f3826o);
    }

    @Override // J0.C
    public void s(C.a aVar, long j10) {
        this.f3829r = aVar;
        this.f3825n.e();
        h0();
    }

    @Override // J0.C
    public l0 t() {
        K();
        return this.f3837z.f3857a;
    }

    @Override // J0.C
    public void u(long j10, boolean z10) {
        if (this.f3836y) {
            return;
        }
        K();
        if (Q()) {
            return;
        }
        boolean[] zArr = this.f3837z.f3859c;
        int length = this.f3831t.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f3831t[i10].q(j10, z10, zArr[i10]);
        }
    }

    @Override // J0.C, J0.c0
    public void h(long j10) {
    }
}
