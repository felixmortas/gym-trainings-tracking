package L0;

import S0.C0875g;
import S0.C0881m;
import S0.I;
import S0.InterfaceC0884p;
import S0.InterfaceC0885q;
import S0.J;
import S0.O;
import S0.r;
import android.util.SparseArray;
import java.util.List;
import java.util.Objects;
import p152l0.C2212t;
import p152l0.InterfaceC2204k;
import p191o0.AbstractC2240a;
import p191o0.B;
import p191o0.N;
import p205p1.s;
import p205p1.t;
import p295w0.x1;

/* JADX INFO: loaded from: classes.dex */
public final class d implements r, f {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final b f4345j = new b();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final I f4346k = new I();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0884p f4347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f4348b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C2212t f4349c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SparseArray f4350d = new SparseArray();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f4351e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private f.b f4352f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f4353g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private J f4354h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private C2212t[] f4355i;

    private static final class a implements O {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f4356a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f4357b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final C2212t f4358c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final C0881m f4359d = new C0881m();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public C2212t f4360e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private O f4361f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f4362g;

        public a(int i10, int i11, C2212t c2212t) {
            this.f4356a = i10;
            this.f4357b = i11;
            this.f4358c = c2212t;
        }

        @Override // S0.O
        public void a(long j10, int i10, int i11, int i12, O.a aVar) {
            long j11 = this.f4362g;
            if (j11 != -9223372036854775807L && j10 >= j11) {
                this.f4361f = this.f4359d;
            }
            ((O) N.i(this.f4361f)).a(j10, i10, i11, i12, aVar);
        }

        @Override // S0.O
        public int b(InterfaceC2204k interfaceC2204k, int i10, boolean z10, int i11) {
            return ((O) N.i(this.f4361f)).f(interfaceC2204k, i10, z10);
        }

        @Override // S0.O
        public void d(C2212t c2212t) {
            C2212t c2212t2 = this.f4358c;
            if (c2212t2 != null) {
                c2212t = c2212t.h(c2212t2);
            }
            this.f4360e = c2212t;
            ((O) N.i(this.f4361f)).d(this.f4360e);
        }

        @Override // S0.O
        public void e(B b10, int i10, int i11) {
            ((O) N.i(this.f4361f)).c(b10, i10);
        }

        public void g(f.b bVar, long j10) {
            if (bVar == null) {
                this.f4361f = this.f4359d;
                return;
            }
            this.f4362g = j10;
            O oB = bVar.b(this.f4356a, this.f4357b);
            this.f4361f = oB;
            C2212t c2212t = this.f4360e;
            if (c2212t != null) {
                oB.d(c2212t);
            }
        }
    }

    public static final class b implements f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private s.a f4363a = new p205p1.h();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f4364b;

        @Override // L0.f.a
        public C2212t c(C2212t c2212t) {
            String str;
            if (!this.f4364b || !this.f4363a.a(c2212t)) {
                return c2212t;
            }
            C2212t.b bVarS = c2212t.a().o0("application/x-media3-cues").S(this.f4363a.b(c2212t));
            StringBuilder sb2 = new StringBuilder();
            sb2.append(c2212t.f31420n);
            if (c2212t.f31416j != null) {
                str = " " + c2212t.f31416j;
            } else {
                str = "";
            }
            sb2.append(str);
            return bVarS.O(sb2.toString()).s0(Long.MAX_VALUE).K();
        }

        @Override // L0.f.a
        public f d(int i10, C2212t c2212t, boolean z10, List list, O o10, x1 x1Var) {
            InterfaceC0884p hVar;
            String str = c2212t.f31419m;
            if (!p152l0.B.r(str)) {
                if (p152l0.B.q(str)) {
                    hVar = new p140k1.e(this.f4363a, this.f4364b ? 1 : 3);
                } else if (Objects.equals(str, "image/jpeg")) {
                    hVar = new p002a1.a(1);
                } else if (Objects.equals(str, "image/png")) {
                    hVar = new p192o1.a();
                } else {
                    int i11 = z10 ? 4 : 0;
                    if (!this.f4364b) {
                        i11 |= 32;
                    }
                    hVar = new p166m1.h(this.f4363a, i11, null, null, list, o10);
                }
            } else {
                if (!this.f4364b) {
                    return null;
                }
                hVar = new p205p1.o(this.f4363a.c(c2212t), c2212t);
            }
            if (this.f4364b && !p152l0.B.r(str) && !(hVar.f() instanceof p166m1.h) && !(hVar.f() instanceof p140k1.e)) {
                hVar = new t(hVar, this.f4363a);
            }
            return new d(hVar, i10, c2212t);
        }

        @Override // L0.f.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public b b(boolean z10) {
            this.f4364b = z10;
            return this;
        }

        @Override // L0.f.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public b a(s.a aVar) {
            this.f4363a = (s.a) AbstractC2240a.e(aVar);
            return this;
        }
    }

    public d(InterfaceC0884p interfaceC0884p, int i10, C2212t c2212t) {
        this.f4347a = interfaceC0884p;
        this.f4348b = i10;
        this.f4349c = c2212t;
    }

    @Override // L0.f
    public boolean a(InterfaceC0885q interfaceC0885q) {
        int iD = this.f4347a.d(interfaceC0885q, f4346k);
        AbstractC2240a.g(iD != 1);
        return iD == 0;
    }

    @Override // S0.r
    public O b(int i10, int i11) {
        a aVar = (a) this.f4350d.get(i10);
        if (aVar == null) {
            AbstractC2240a.g(this.f4355i == null);
            aVar = new a(i10, i11, i11 == this.f4348b ? this.f4349c : null);
            aVar.g(this.f4352f, this.f4353g);
            this.f4350d.put(i10, aVar);
        }
        return aVar;
    }

    @Override // L0.f
    public void c(f.b bVar, long j10, long j11) {
        this.f4352f = bVar;
        this.f4353g = j11;
        if (!this.f4351e) {
            this.f4347a.b(this);
            if (j10 != -9223372036854775807L) {
                this.f4347a.a(0L, j10);
            }
            this.f4351e = true;
            return;
        }
        InterfaceC0884p interfaceC0884p = this.f4347a;
        if (j10 == -9223372036854775807L) {
            j10 = 0;
        }
        interfaceC0884p.a(0L, j10);
        for (int i10 = 0; i10 < this.f4350d.size(); i10++) {
            ((a) this.f4350d.valueAt(i10)).g(bVar, j11);
        }
    }

    @Override // L0.f
    public C0875g d() {
        J j10 = this.f4354h;
        if (j10 instanceof C0875g) {
            return (C0875g) j10;
        }
        return null;
    }

    @Override // L0.f
    public C2212t[] e() {
        return this.f4355i;
    }

    @Override // S0.r
    public void j(J j10) {
        this.f4354h = j10;
    }

    @Override // S0.r
    public void r() {
        C2212t[] c2212tArr = new C2212t[this.f4350d.size()];
        for (int i10 = 0; i10 < this.f4350d.size(); i10++) {
            c2212tArr[i10] = (C2212t) AbstractC2240a.i(((a) this.f4350d.valueAt(i10)).f4360e);
        }
        this.f4355i = c2212tArr;
    }

    @Override // L0.f
    public void release() {
        this.f4347a.release();
    }
}
