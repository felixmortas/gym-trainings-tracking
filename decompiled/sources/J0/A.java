package J0;

import android.util.Pair;
import p152l0.C2195b;
import p191o0.AbstractC2240a;

/* JADX INFO: loaded from: classes.dex */
public final class A extends n0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f3709m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final l0.K.c f3710n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final l0.K.b f3711o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private a f3712p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private C0808z f3713q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f3714r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f3715s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f3716t;

    private static final class a extends AbstractC0805w {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final Object f3717h = new Object();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Object f3718f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final Object f3719g;

        private a(p152l0.K k10, Object obj, Object obj2) {
            super(k10);
            this.f3718f = obj;
            this.f3719g = obj2;
        }

        public static a u(p152l0.x xVar) {
            return new a(new b(xVar), l0.K.c.f31094q, f3717h);
        }

        public static a v(p152l0.K k10, Object obj, Object obj2) {
            return new a(k10, obj, obj2);
        }

        @Override // J0.AbstractC0805w, p152l0.K
        public int b(Object obj) {
            Object obj2;
            p152l0.K k10 = this.f4097e;
            if (f3717h.equals(obj) && (obj2 = this.f3719g) != null) {
                obj = obj2;
            }
            return k10.b(obj);
        }

        @Override // J0.AbstractC0805w, p152l0.K
        public l0.K.b g(int i10, l0.K.b bVar, boolean z10) {
            this.f4097e.g(i10, bVar, z10);
            if (p191o0.N.c(bVar.f31082b, this.f3719g) && z10) {
                bVar.f31082b = f3717h;
            }
            return bVar;
        }

        @Override // J0.AbstractC0805w, p152l0.K
        public Object m(int i10) {
            Object objM = this.f4097e.m(i10);
            return p191o0.N.c(objM, this.f3719g) ? f3717h : objM;
        }

        @Override // J0.AbstractC0805w, p152l0.K
        public l0.K.c o(int i10, l0.K.c cVar, long j10) {
            this.f4097e.o(i10, cVar, j10);
            if (p191o0.N.c(cVar.f31104a, this.f3718f)) {
                cVar.f31104a = l0.K.c.f31094q;
            }
            return cVar;
        }

        public a t(p152l0.K k10) {
            return new a(k10, this.f3718f, this.f3719g);
        }
    }

    public static final class b extends p152l0.K {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final p152l0.x f3720e;

        public b(p152l0.x xVar) {
            this.f3720e = xVar;
        }

        @Override // p152l0.K
        public int b(Object obj) {
            return obj == a.f3717h ? 0 : -1;
        }

        @Override // p152l0.K
        public l0.K.b g(int i10, l0.K.b bVar, boolean z10) {
            bVar.u(z10 ? 0 : null, z10 ? a.f3717h : null, 0, -9223372036854775807L, 0L, C2195b.f31258g, true);
            return bVar;
        }

        @Override // p152l0.K
        public int i() {
            return 1;
        }

        @Override // p152l0.K
        public Object m(int i10) {
            return a.f3717h;
        }

        @Override // p152l0.K
        public l0.K.c o(int i10, l0.K.c cVar, long j10) {
            cVar.g(l0.K.c.f31094q, this.f3720e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, false, true, null, 0L, -9223372036854775807L, 0, 0, 0L);
            cVar.f31114k = true;
            return cVar;
        }

        @Override // p152l0.K
        public int p() {
            return 1;
        }
    }

    public A(D d10, boolean z10) {
        super(d10);
        this.f3709m = z10 && d10.s();
        this.f3710n = new l0.K.c();
        this.f3711o = new l0.K.b();
        p152l0.K kT = d10.t();
        if (kT == null) {
            this.f3712p = a.u(d10.e());
        } else {
            this.f3712p = a.v(kT, null, null);
            this.f3716t = true;
        }
    }

    private Object W(Object obj) {
        return (this.f3712p.f3719g == null || !this.f3712p.f3719g.equals(obj)) ? obj : a.f3717h;
    }

    private Object X(Object obj) {
        return (this.f3712p.f3719g == null || !obj.equals(a.f3717h)) ? obj : this.f3712p.f3719g;
    }

    private boolean Z(long j10) {
        C0808z c0808z = this.f3713q;
        int iB = this.f3712p.b(c0808z.f4111a.f3729a);
        if (iB == -1) {
            return false;
        }
        long j11 = this.f3712p.f(iB, this.f3711o).f31084d;
        if (j11 != -9223372036854775807L && j10 >= j11) {
            j10 = Math.max(0L, j11 - 1);
        }
        c0808z.w(j10);
        return true;
    }

    @Override // J0.AbstractC0791h, J0.AbstractC0784a
    public void E() {
        this.f3715s = false;
        this.f3714r = false;
        super.E();
    }

    @Override // J0.n0
    protected D.b L(D.b bVar) {
        return bVar.a(W(bVar.f3729a));
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0074  */
    /* JADX WARN: Code duplicated, block: B:32:0x00be  */
    /* JADX WARN: Code duplicated, block: B:34:? A[RETURN, SYNTHETIC] */
    @Override // J0.n0
    protected void S(p152l0.K k10) {
        long j10;
        D.b bVarA;
        if (this.f3715s) {
            this.f3712p = this.f3712p.t(k10);
            C0808z c0808z = this.f3713q;
            if (c0808z != null) {
                Z(c0808z.j());
            }
        } else {
            if (!k10.q()) {
                k10.n(0, this.f3710n);
                long jC = this.f3710n.c();
                Object obj = this.f3710n.f31104a;
                C0808z c0808z2 = this.f3713q;
                if (c0808z2 != null) {
                    long jP = c0808z2.p();
                    this.f3712p.h(this.f3713q.f4111a.f3729a, this.f3711o);
                    long jO = this.f3711o.o() + jP;
                    if (jO != this.f3712p.n(0, this.f3710n).c()) {
                        j10 = jO;
                    } else {
                        j10 = jC;
                    }
                } else {
                    j10 = jC;
                }
                Pair pairJ = k10.j(this.f3710n, this.f3711o, 0, j10);
                Object obj2 = pairJ.first;
                long jLongValue = ((Long) pairJ.second).longValue();
                this.f3712p = this.f3716t ? this.f3712p.t(k10) : a.v(k10, obj, obj2);
                C0808z c0808z3 = this.f3713q;
                if (c0808z3 != null && Z(jLongValue)) {
                    D.b bVar = c0808z3.f4111a;
                    bVarA = bVar.a(X(bVar.f3729a));
                }
                this.f3716t = true;
                this.f3715s = true;
                D(this.f3712p);
                if (bVarA != null) {
                    ((C0808z) AbstractC2240a.e(this.f3713q)).c(bVarA);
                }
            }
            this.f3712p = this.f3716t ? this.f3712p.t(k10) : a.v(k10, l0.K.c.f31094q, a.f3717h);
        }
        bVarA = null;
        this.f3716t = true;
        this.f3715s = true;
        D(this.f3712p);
        if (bVarA != null) {
            ((C0808z) AbstractC2240a.e(this.f3713q)).c(bVarA);
        }
    }

    @Override // J0.n0
    public void U() {
        if (this.f3709m) {
            return;
        }
        this.f3714r = true;
        T();
    }

    @Override // J0.D
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public C0808z n(D.b bVar, O0.b bVar2, long j10) {
        C0808z c0808z = new C0808z(bVar, bVar2, j10);
        c0808z.y(this.f4056k);
        if (this.f3715s) {
            c0808z.c(bVar.a(X(bVar.f3729a)));
            return c0808z;
        }
        this.f3713q = c0808z;
        if (!this.f3714r) {
            this.f3714r = true;
            T();
        }
        return c0808z;
    }

    public p152l0.K Y() {
        return this.f3712p;
    }

    @Override // J0.D
    public void d(C c10) {
        ((C0808z) c10).x();
        if (c10 == this.f3713q) {
            this.f3713q = null;
        }
    }

    @Override // J0.n0, J0.D
    public void p(p152l0.x xVar) {
        if (this.f3716t) {
            this.f3712p = this.f3712p.t(new j0(this.f3712p.f4097e, xVar));
        } else {
            this.f3712p = a.u(xVar);
        }
        this.f4056k.p(xVar);
    }

    @Override // J0.AbstractC0791h, J0.D
    public void r() {
    }
}
