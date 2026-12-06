package L0;

import A0.t;
import A0.u;
import J0.B;
import J0.C0807y;
import J0.K;
import J0.a0;
import J0.b0;
import J0.c0;
import androidx.media3.exoplayer.W;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p152l0.C2212t;
import p191o0.AbstractC2240a;
import p191o0.N;
import p191o0.q;
import p282v0.A;
import p282v0.F;

/* JADX INFO: loaded from: classes.dex */
public class h implements b0, c0, O0.l.b, O0.l.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f4377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C2212t[] f4378c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean[] f4379d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final i f4380e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c0.a f4381f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final K.a f4382g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final O0.k f4383h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final O0.l f4384i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final g f4385j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final ArrayList f4386k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final List f4387l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final a0 f4388m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final a0[] f4389n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final c f4390o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private e f4391p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private C2212t f4392q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private b f4393r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f4394s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f4395t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f4396u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private L0.a f4397v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    boolean f4398w;

    public interface b {
        void c(h hVar);
    }

    public h(int i10, int[] iArr, C2212t[] c2212tArr, i iVar, c0.a aVar, O0.b bVar, long j10, u uVar, t.a aVar2, O0.k kVar, K.a aVar3) {
        this.f4376a = i10;
        int i11 = 0;
        iArr = iArr == null ? new int[0] : iArr;
        this.f4377b = iArr;
        this.f4378c = c2212tArr == null ? new C2212t[0] : c2212tArr;
        this.f4380e = iVar;
        this.f4381f = aVar;
        this.f4382g = aVar3;
        this.f4383h = kVar;
        this.f4384i = new O0.l("ChunkSampleStream");
        this.f4385j = new g();
        ArrayList arrayList = new ArrayList();
        this.f4386k = arrayList;
        this.f4387l = Collections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.f4389n = new a0[length];
        this.f4379d = new boolean[length];
        int i12 = length + 1;
        int[] iArr2 = new int[i12];
        a0[] a0VarArr = new a0[i12];
        a0 a0VarK = a0.k(bVar, uVar, aVar2);
        this.f4388m = a0VarK;
        iArr2[0] = i10;
        a0VarArr[0] = a0VarK;
        while (i11 < length) {
            a0 a0VarL = a0.l(bVar);
            this.f4389n[i11] = a0VarL;
            int i13 = i11 + 1;
            a0VarArr[i13] = a0VarL;
            iArr2[i13] = this.f4377b[i11];
            i11 = i13;
        }
        this.f4390o = new c(iArr2, a0VarArr);
        this.f4394s = j10;
        this.f4395t = j10;
    }

    private void B(int i10) {
        int iMin = Math.min(O(i10, 0), this.f4396u);
        if (iMin > 0) {
            N.f1(this.f4386k, 0, iMin);
            this.f4396u -= iMin;
        }
    }

    private void C(int i10) {
        AbstractC2240a.g(!this.f4384i.j());
        int size = this.f4386k.size();
        while (true) {
            if (i10 >= size) {
                i10 = -1;
                break;
            } else if (!G(i10)) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 == -1) {
            return;
        }
        long j10 = F().f4372h;
        L0.a aVarD = D(i10);
        if (this.f4386k.isEmpty()) {
            this.f4394s = this.f4395t;
        }
        this.f4398w = false;
        this.f4382g.w(this.f4376a, aVarD.f4371g, j10);
    }

    private L0.a D(int i10) {
        L0.a aVar = (L0.a) this.f4386k.get(i10);
        ArrayList arrayList = this.f4386k;
        N.f1(arrayList, i10, arrayList.size());
        this.f4396u = Math.max(this.f4396u, this.f4386k.size());
        int i11 = 0;
        this.f4388m.u(aVar.h(0));
        while (true) {
            a0[] a0VarArr = this.f4389n;
            if (i11 >= a0VarArr.length) {
                return aVar;
            }
            a0 a0Var = a0VarArr[i11];
            i11++;
            a0Var.u(aVar.h(i11));
        }
    }

    private L0.a F() {
        ArrayList arrayList = this.f4386k;
        return (L0.a) arrayList.get(arrayList.size() - 1);
    }

    private boolean G(int i10) {
        int iD;
        L0.a aVar = (L0.a) this.f4386k.get(i10);
        if (this.f4388m.D() > aVar.h(0)) {
            return true;
        }
        int i11 = 0;
        do {
            a0[] a0VarArr = this.f4389n;
            if (i11 >= a0VarArr.length) {
                return false;
            }
            iD = a0VarArr[i11].D();
            i11++;
        } while (iD <= aVar.h(i11));
        return true;
    }

    private boolean H(e eVar) {
        return eVar instanceof L0.a;
    }

    private void J() {
        int iO = O(this.f4388m.D(), this.f4396u - 1);
        while (true) {
            int i10 = this.f4396u;
            if (i10 > iO) {
                return;
            }
            this.f4396u = i10 + 1;
            K(i10);
        }
    }

    private void K(int i10) {
        L0.a aVar = (L0.a) this.f4386k.get(i10);
        C2212t c2212t = aVar.f4368d;
        if (!c2212t.equals(this.f4392q)) {
            this.f4382g.h(this.f4376a, c2212t, aVar.f4369e, aVar.f4370f, aVar.f4371g);
        }
        this.f4392q = c2212t;
    }

    private int O(int i10, int i11) {
        do {
            i11++;
            if (i11 >= this.f4386k.size()) {
                return this.f4386k.size() - 1;
            }
        } while (((L0.a) this.f4386k.get(i11)).h(0) <= i10);
        return i11 - 1;
    }

    private void R() {
        this.f4388m.V();
        for (a0 a0Var : this.f4389n) {
            a0Var.V();
        }
    }

    public i E() {
        return this.f4380e;
    }

    boolean I() {
        return this.f4394s != -9223372036854775807L;
    }

    @Override // O0.l.b
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public void i(e eVar, long j10, long j11, boolean z10) {
        this.f4391p = null;
        this.f4397v = null;
        C0807y c0807y = new C0807y(eVar.f4365a, eVar.f4366b, eVar.e(), eVar.d(), j10, j11, eVar.a());
        this.f4383h.c(eVar.f4365a);
        this.f4382g.k(c0807y, eVar.f4367c, this.f4376a, eVar.f4368d, eVar.f4369e, eVar.f4370f, eVar.f4371g, eVar.f4372h);
        if (z10) {
            return;
        }
        if (I()) {
            R();
        } else if (H(eVar)) {
            D(this.f4386k.size() - 1);
            if (this.f4386k.isEmpty()) {
                this.f4394s = this.f4395t;
            }
        }
        this.f4381f.b(this);
    }

    @Override // O0.l.b
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public void m(e eVar, long j10, long j11) {
        this.f4391p = null;
        this.f4380e.e(eVar);
        C0807y c0807y = new C0807y(eVar.f4365a, eVar.f4366b, eVar.e(), eVar.d(), j10, j11, eVar.a());
        this.f4383h.c(eVar.f4365a);
        this.f4382g.n(c0807y, eVar.f4367c, this.f4376a, eVar.f4368d, eVar.f4369e, eVar.f4370f, eVar.f4371g, eVar.f4372h);
        this.f4381f.b(this);
    }

    @Override // O0.l.b
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public O0.l.c o(e eVar, long j10, long j11, IOException iOException, int i10) {
        O0.l.c cVarH;
        long jA = eVar.a();
        boolean zH = H(eVar);
        int size = this.f4386k.size() - 1;
        boolean z10 = (jA != 0 && zH && G(size)) ? false : true;
        C0807y c0807y = new C0807y(eVar.f4365a, eVar.f4366b, eVar.e(), eVar.d(), j10, j11, jA);
        O0.k.c cVar = new O0.k.c(c0807y, new B(eVar.f4367c, this.f4376a, eVar.f4368d, eVar.f4369e, eVar.f4370f, N.A1(eVar.f4371g), N.A1(eVar.f4372h)), iOException, i10);
        if (!this.f4380e.j(eVar, z10, cVar, this.f4383h)) {
            cVarH = null;
        } else if (z10) {
            cVarH = O0.l.f5339f;
            if (zH) {
                AbstractC2240a.g(D(size) == eVar);
                if (this.f4386k.isEmpty()) {
                    this.f4394s = this.f4395t;
                }
            }
        } else {
            q.h("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
            cVarH = null;
        }
        if (cVarH == null) {
            long jD = this.f4383h.d(cVar);
            cVarH = jD != -9223372036854775807L ? O0.l.h(false, jD) : O0.l.f5340g;
        }
        boolean zC = cVarH.c();
        this.f4382g.p(c0807y, eVar.f4367c, this.f4376a, eVar.f4368d, eVar.f4369e, eVar.f4370f, eVar.f4371g, eVar.f4372h, iOException, !zC);
        if (!zC) {
            this.f4391p = null;
            this.f4383h.c(eVar.f4365a);
            this.f4381f.b(this);
        }
        return cVarH;
    }

    public void P() {
        Q(null);
    }

    public void Q(b bVar) {
        this.f4393r = bVar;
        this.f4388m.R();
        for (a0 a0Var : this.f4389n) {
            a0Var.R();
        }
        this.f4384i.m(this);
    }

    public void S(long j10) throws Throwable {
        L0.a aVar;
        boolean Z10;
        this.f4395t = j10;
        if (I()) {
            this.f4394s = j10;
            return;
        }
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (i11 < this.f4386k.size()) {
                aVar = (L0.a) this.f4386k.get(i11);
                long j11 = aVar.f4371g;
                if (j11 == j10 && aVar.f4336k == -9223372036854775807L) {
                    break;
                } else if (j11 <= j10) {
                    i11++;
                }
            }
            aVar = null;
            break;
        }
        if (aVar != null) {
            Z10 = this.f4388m.Y(aVar.h(0));
        } else {
            Z10 = this.f4388m.Z(j10, j10 < d());
        }
        if (Z10) {
            this.f4396u = O(this.f4388m.D(), 0);
            a0[] a0VarArr = this.f4389n;
            int length = a0VarArr.length;
            while (i10 < length) {
                a0VarArr[i10].Z(j10, true);
                i10++;
            }
            return;
        }
        this.f4394s = j10;
        this.f4398w = false;
        this.f4386k.clear();
        this.f4396u = 0;
        if (!this.f4384i.j()) {
            this.f4384i.g();
            R();
            return;
        }
        this.f4388m.r();
        a0[] a0VarArr2 = this.f4389n;
        int length2 = a0VarArr2.length;
        while (i10 < length2) {
            a0VarArr2[i10].r();
            i10++;
        }
        this.f4384i.f();
    }

    public a T(long j10, int i10) throws Throwable {
        for (int i11 = 0; i11 < this.f4389n.length; i11++) {
            if (this.f4377b[i11] == i10) {
                AbstractC2240a.g(!this.f4379d[i11]);
                this.f4379d[i11] = true;
                this.f4389n[i11].Z(j10, true);
                return new a(this, this.f4389n[i11], i11);
            }
        }
        throw new IllegalStateException();
    }

    @Override // J0.c0
    public boolean a(W w10) {
        List list;
        long j10;
        if (this.f4398w || this.f4384i.j() || this.f4384i.i()) {
            return false;
        }
        boolean zI = I();
        if (zI) {
            list = Collections.EMPTY_LIST;
            j10 = this.f4394s;
        } else {
            list = this.f4387l;
            j10 = F().f4372h;
        }
        this.f4380e.b(w10, j10, list, this.f4385j);
        g gVar = this.f4385j;
        boolean z10 = gVar.f4375b;
        e eVar = gVar.f4374a;
        gVar.a();
        if (z10) {
            this.f4394s = -9223372036854775807L;
            this.f4398w = true;
            return true;
        }
        if (eVar == null) {
            return false;
        }
        this.f4391p = eVar;
        if (H(eVar)) {
            L0.a aVar = (L0.a) eVar;
            if (zI) {
                long j11 = aVar.f4371g;
                long j12 = this.f4394s;
                if (j11 != j12) {
                    this.f4388m.b0(j12);
                    for (a0 a0Var : this.f4389n) {
                        a0Var.b0(this.f4394s);
                    }
                }
                this.f4394s = -9223372036854775807L;
            }
            aVar.j(this.f4390o);
            this.f4386k.add(aVar);
        } else if (eVar instanceof l) {
            ((l) eVar).f(this.f4390o);
        }
        this.f4382g.t(new C0807y(eVar.f4365a, eVar.f4366b, this.f4384i.n(eVar, this, this.f4383h.b(eVar.f4367c))), eVar.f4367c, this.f4376a, eVar.f4368d, eVar.f4369e, eVar.f4370f, eVar.f4371g, eVar.f4372h);
        return true;
    }

    @Override // J0.b0
    public boolean b() {
        return !I() && this.f4388m.L(this.f4398w);
    }

    @Override // J0.b0
    public void c() throws IOException {
        this.f4384i.c();
        this.f4388m.N();
        if (this.f4384i.j()) {
            return;
        }
        this.f4380e.c();
    }

    @Override // J0.c0
    public long d() {
        if (I()) {
            return this.f4394s;
        }
        if (this.f4398w) {
            return Long.MIN_VALUE;
        }
        return F().f4372h;
    }

    @Override // J0.c0
    public boolean e() {
        return this.f4384i.j();
    }

    @Override // J0.c0
    public long f() {
        if (this.f4398w) {
            return Long.MIN_VALUE;
        }
        if (I()) {
            return this.f4394s;
        }
        long jMax = this.f4395t;
        L0.a aVarF = F();
        if (!aVarF.g()) {
            if (this.f4386k.size() > 1) {
                ArrayList arrayList = this.f4386k;
                aVarF = (L0.a) arrayList.get(arrayList.size() - 2);
            } else {
                aVarF = null;
            }
        }
        if (aVarF != null) {
            jMax = Math.max(jMax, aVarF.f4372h);
        }
        return Math.max(jMax, this.f4388m.A());
    }

    public long g(long j10, F f10) {
        return this.f4380e.g(j10, f10);
    }

    @Override // J0.c0
    public void h(long j10) {
        if (this.f4384i.i() || I()) {
            return;
        }
        if (!this.f4384i.j()) {
            int i10 = this.f4380e.i(j10, this.f4387l);
            if (i10 < this.f4386k.size()) {
                C(i10);
                return;
            }
            return;
        }
        e eVar = (e) AbstractC2240a.e(this.f4391p);
        if (!(H(eVar) && G(this.f4386k.size() - 1)) && this.f4380e.h(j10, eVar, this.f4387l)) {
            this.f4384i.f();
            if (H(eVar)) {
                this.f4397v = (L0.a) eVar;
            }
        }
    }

    @Override // J0.b0
    public int j(A a10, p269u0.f fVar, int i10) {
        if (I()) {
            return -3;
        }
        L0.a aVar = this.f4397v;
        if (aVar != null && aVar.h(0) <= this.f4388m.D()) {
            return -3;
        }
        J();
        return this.f4388m.S(a10, fVar, i10, this.f4398w);
    }

    @Override // O0.l.f
    public void p() {
        this.f4388m.T();
        for (a0 a0Var : this.f4389n) {
            a0Var.T();
        }
        this.f4380e.release();
        b bVar = this.f4393r;
        if (bVar != null) {
            bVar.c(this);
        }
    }

    @Override // J0.b0
    public int r(long j10) throws Throwable {
        if (I()) {
            return 0;
        }
        int iF = this.f4388m.F(j10, this.f4398w);
        L0.a aVar = this.f4397v;
        if (aVar != null) {
            iF = Math.min(iF, aVar.h(0) - this.f4388m.D());
        }
        this.f4388m.e0(iF);
        J();
        return iF;
    }

    public void u(long j10, boolean z10) {
        if (I()) {
            return;
        }
        int iY = this.f4388m.y();
        this.f4388m.q(j10, z10, true);
        int iY2 = this.f4388m.y();
        if (iY2 > iY) {
            long jZ = this.f4388m.z();
            int i10 = 0;
            while (true) {
                a0[] a0VarArr = this.f4389n;
                if (i10 >= a0VarArr.length) {
                    break;
                }
                a0VarArr[i10].q(jZ, z10, this.f4379d[i10]);
                i10++;
            }
        }
        B(iY2);
    }

    public final class a implements b0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final h f4399a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a0 f4400b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f4401c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f4402d;

        public a(h hVar, a0 a0Var, int i10) {
            this.f4399a = hVar;
            this.f4400b = a0Var;
            this.f4401c = i10;
        }

        private void a() {
            if (this.f4402d) {
                return;
            }
            h.this.f4382g.h(h.this.f4377b[this.f4401c], h.this.f4378c[this.f4401c], 0, null, h.this.f4395t);
            this.f4402d = true;
        }

        @Override // J0.b0
        public boolean b() {
            return !h.this.I() && this.f4400b.L(h.this.f4398w);
        }

        public void d() {
            AbstractC2240a.g(h.this.f4379d[this.f4401c]);
            h.this.f4379d[this.f4401c] = false;
        }

        @Override // J0.b0
        public int j(A a10, p269u0.f fVar, int i10) {
            if (h.this.I()) {
                return -3;
            }
            if (h.this.f4397v != null && h.this.f4397v.h(this.f4401c + 1) <= this.f4400b.D()) {
                return -3;
            }
            a();
            return this.f4400b.S(a10, fVar, i10, h.this.f4398w);
        }

        @Override // J0.b0
        public int r(long j10) throws Throwable {
            if (h.this.I()) {
                return 0;
            }
            int iF = this.f4400b.F(j10, h.this.f4398w);
            if (h.this.f4397v != null) {
                iF = Math.min(iF, h.this.f4397v.h(this.f4401c + 1) - this.f4400b.D());
            }
            this.f4400b.e0(iF);
            if (iF > 0) {
                a();
            }
            return iF;
        }

        @Override // J0.b0
        public void c() {
        }
    }
}
