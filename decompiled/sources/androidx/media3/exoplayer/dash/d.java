package androidx.media3.exoplayer.dash;

import J0.C0785b;
import L0.l;
import L0.n;
import L0.o;
import N0.x;
import O0.k;
import O0.m;
import S0.C0875g;
import android.os.SystemClock;
import android.util.Pair;
import androidx.media3.exoplayer.W;
import com.google.common.collect.AbstractC1770z;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p152l0.B;
import p152l0.C2212t;
import p191o0.AbstractC2240a;
import p191o0.J;
import p191o0.N;
import p205p1.s;
import p230r0.C;
import p230r0.g;
import p230r0.u;
import p282v0.F;
import p295w0.x1;
import p321y0.h;
import p334z0.i;
import p334z0.j;

/* JADX INFO: loaded from: classes.dex */
public class d implements androidx.media3.exoplayer.dash.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f14602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p321y0.b f14603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int[] f14604c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f14605d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final g f14606e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f14607f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f14608g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final f.c f14609h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final O0.e f14610i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final b[] f14611j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private x f14612k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private p334z0.c f14613l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f14614m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private IOException f14615n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f14616o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f14617p = -9223372036854775807L;

    public static final class a implements androidx.media3.exoplayer.dash.a.InterfaceC0268a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final g.a f14618a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f14619b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final L0.f.a f14620c;

        public a(g.a aVar) {
            this(aVar, 1);
        }

        @Override // androidx.media3.exoplayer.dash.a.InterfaceC0268a
        public C2212t c(C2212t c2212t) {
            return this.f14620c.c(c2212t);
        }

        @Override // androidx.media3.exoplayer.dash.a.InterfaceC0268a
        public androidx.media3.exoplayer.dash.a d(m mVar, p334z0.c cVar, p321y0.b bVar, int i10, int[] iArr, x xVar, int i11, long j10, boolean z10, List list, f.c cVar2, C c10, x1 x1Var, O0.e eVar) {
            g gVarA = this.f14618a.a();
            if (c10 != null) {
                gVarA.m(c10);
            }
            return new d(this.f14620c, mVar, cVar, bVar, i10, iArr, xVar, i11, gVarA, j10, this.f14619b, z10, list, cVar2, x1Var, eVar);
        }

        @Override // androidx.media3.exoplayer.dash.a.InterfaceC0268a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public a b(boolean z10) {
            this.f14620c.b(z10);
            return this;
        }

        @Override // androidx.media3.exoplayer.dash.a.InterfaceC0268a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public a a(s.a aVar) {
            this.f14620c.a(aVar);
            return this;
        }

        public a(g.a aVar, int i10) {
            this(L0.d.f4345j, aVar, i10);
        }

        public a(L0.f.a aVar, g.a aVar2, int i10) {
            this.f14620c = aVar;
            this.f14618a = aVar2;
            this.f14619b = i10;
        }
    }

    protected static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final L0.f f14621a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final j f14622b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final p334z0.b f14623c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final p321y0.f f14624d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final long f14625e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f14626f;

        b(long j10, j jVar, p334z0.b bVar, L0.f fVar, long j11, p321y0.f fVar2) {
            this.f14625e = j10;
            this.f14622b = jVar;
            this.f14623c = bVar;
            this.f14626f = j11;
            this.f14621a = fVar;
            this.f14624d = fVar2;
        }

        b b(long j10, j jVar) throws C0785b {
            long jF;
            long jF2;
            p321y0.f fVarL = this.f14622b.l();
            p321y0.f fVarL2 = jVar.l();
            if (fVarL == null) {
                return new b(j10, jVar, this.f14623c, this.f14621a, this.f14626f, fVarL);
            }
            if (!fVarL.h()) {
                return new b(j10, jVar, this.f14623c, this.f14621a, this.f14626f, fVarL2);
            }
            long jG = fVarL.g(j10);
            if (jG == 0) {
                return new b(j10, jVar, this.f14623c, this.f14621a, this.f14626f, fVarL2);
            }
            AbstractC2240a.i(fVarL2);
            long jI = fVarL.i();
            long jC = fVarL.c(jI);
            long j11 = jG + jI;
            long j12 = j11 - 1;
            long jC2 = fVarL.c(j12) + fVarL.a(j12, j10);
            long jI2 = fVarL2.i();
            long jC3 = fVarL2.c(jI2);
            long j13 = this.f14626f;
            if (jC2 != jC3) {
                if (jC2 < jC3) {
                    throw new C0785b();
                }
                if (jC3 < jC) {
                    jF2 = j13 - (fVarL2.f(jC, j10) - jI);
                } else {
                    jF = fVarL.f(jC3, j10) - jI2;
                }
                return new b(j10, jVar, this.f14623c, this.f14621a, jF2, fVarL2);
            }
            jF = j11 - jI2;
            jF2 = j13 + jF;
            return new b(j10, jVar, this.f14623c, this.f14621a, jF2, fVarL2);
        }

        b c(p321y0.f fVar) {
            return new b(this.f14625e, this.f14622b, this.f14623c, this.f14621a, this.f14626f, fVar);
        }

        b d(p334z0.b bVar) {
            return new b(this.f14625e, this.f14622b, bVar, this.f14621a, this.f14626f, this.f14624d);
        }

        public long e(long j10) {
            return ((p321y0.f) AbstractC2240a.i(this.f14624d)).b(this.f14625e, j10) + this.f14626f;
        }

        public long f() {
            return ((p321y0.f) AbstractC2240a.i(this.f14624d)).i() + this.f14626f;
        }

        public long g(long j10) {
            return (e(j10) + ((p321y0.f) AbstractC2240a.i(this.f14624d)).j(this.f14625e, j10)) - 1;
        }

        public long h() {
            return ((p321y0.f) AbstractC2240a.i(this.f14624d)).g(this.f14625e);
        }

        public long i(long j10) {
            return k(j10) + ((p321y0.f) AbstractC2240a.i(this.f14624d)).a(j10 - this.f14626f, this.f14625e);
        }

        public long j(long j10) {
            return ((p321y0.f) AbstractC2240a.i(this.f14624d)).f(j10, this.f14625e) + this.f14626f;
        }

        public long k(long j10) {
            return ((p321y0.f) AbstractC2240a.i(this.f14624d)).c(j10 - this.f14626f);
        }

        public i l(long j10) {
            return ((p321y0.f) AbstractC2240a.i(this.f14624d)).e(j10 - this.f14626f);
        }

        public boolean m(long j10, long j11) {
            return ((p321y0.f) AbstractC2240a.i(this.f14624d)).h() || j11 == -9223372036854775807L || i(j10) <= j11;
        }
    }

    protected static final class c extends L0.b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final b f14627e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f14628f;

        public c(b bVar, long j10, long j11, long j12) {
            super(j10, j11);
            this.f14627e = bVar;
            this.f14628f = j12;
        }

        @Override // L0.n
        public long a() {
            c();
            return this.f14627e.k(d());
        }

        @Override // L0.n
        public long b() {
            c();
            return this.f14627e.i(d());
        }
    }

    public d(L0.f.a aVar, m mVar, p334z0.c cVar, p321y0.b bVar, int i10, int[] iArr, x xVar, int i11, g gVar, long j10, int i12, boolean z10, List list, f.c cVar2, x1 x1Var, O0.e eVar) {
        this.f14602a = mVar;
        this.f14613l = cVar;
        this.f14603b = bVar;
        this.f14604c = iArr;
        this.f14612k = xVar;
        int i13 = i11;
        this.f14605d = i13;
        this.f14606e = gVar;
        this.f14614m = i10;
        this.f14607f = j10;
        this.f14608g = i12;
        f.c cVar3 = cVar2;
        this.f14609h = cVar3;
        this.f14610i = eVar;
        long jG = cVar.g(i10);
        ArrayList arrayListO = o();
        this.f14611j = new b[xVar.length()];
        int i14 = 0;
        while (i14 < this.f14611j.length) {
            j jVar = (j) arrayListO.get(xVar.g(i14));
            p334z0.b bVarJ = bVar.j(jVar.f39020c);
            b[] bVarArr = this.f14611j;
            p334z0.b bVar2 = bVarJ == null ? (p334z0.b) jVar.f39020c.get(0) : bVarJ;
            L0.f fVarD = aVar.d(i13, jVar.f39019b, z10, list, cVar3, x1Var);
            long j11 = jG;
            int i15 = i14;
            bVarArr[i15] = new b(j11, jVar, bVar2, fVarD, 0L, jVar.l());
            i14 = i15 + 1;
            i13 = i11;
            jG = j11;
            cVar3 = cVar2;
        }
    }

    private k.a k(x xVar, List list) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int length = xVar.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            if (xVar.b(i11, jElapsedRealtime)) {
                i10++;
            }
        }
        int iF = p321y0.b.f(list);
        return new k.a(iF, iF - this.f14603b.g(list), length, i10);
    }

    private long l(long j10, long j11) {
        if (!this.f14613l.f38972d || this.f14611j[0].h() == 0) {
            return -9223372036854775807L;
        }
        return Math.max(0L, Math.min(n(j10), this.f14611j[0].i(this.f14611j[0].g(j10))) - j11);
    }

    private Pair m(long j10, i iVar, b bVar) {
        long j11 = j10 + 1;
        if (j11 >= bVar.h()) {
            return null;
        }
        i iVarL = bVar.l(j11);
        String strA = J.a(iVar.b(bVar.f14623c.f38965a), iVarL.b(bVar.f14623c.f38965a));
        String str = iVarL.f39014a + "-";
        if (iVarL.f39015b != -1) {
            str = str + (iVarL.f39014a + iVarL.f39015b);
        }
        return new Pair(strA, str);
    }

    private long n(long j10) {
        p334z0.c cVar = this.f14613l;
        long j11 = cVar.f38969a;
        if (j11 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return j10 - N.U0(j11 + cVar.d(this.f14614m).f39005b);
    }

    private ArrayList o() {
        List list = this.f14613l.d(this.f14614m).f39006c;
        ArrayList arrayList = new ArrayList();
        for (int i10 : this.f14604c) {
            arrayList.addAll(((p334z0.a) list.get(i10)).f38961c);
        }
        return arrayList;
    }

    private long p(b bVar, L0.m mVar, long j10, long j11, long j12) {
        return mVar != null ? mVar.f() : N.q(bVar.j(j10), j11, j12);
    }

    private b s(int i10) {
        b bVar = this.f14611j[i10];
        p334z0.b bVarJ = this.f14603b.j(bVar.f14622b.f39020c);
        if (bVarJ == null || bVarJ.equals(bVar.f14623c)) {
            return bVar;
        }
        b bVarD = bVar.d(bVarJ);
        this.f14611j[i10] = bVarD;
        return bVarD;
    }

    @Override // androidx.media3.exoplayer.dash.a
    public void a(x xVar) {
        this.f14612k = xVar;
    }

    @Override // L0.i
    public void b(W w10, long j10, List list, L0.g gVar) {
        n[] nVarArr;
        int i10;
        boolean z10;
        int i11;
        d dVar;
        L0.m mVar;
        long j11;
        d dVar2 = this;
        if (dVar2.f14615n != null) {
            return;
        }
        long j12 = w10.f14416a;
        long j13 = j10 - j12;
        long jU0 = N.U0(dVar2.f14613l.f38969a) + N.U0(dVar2.f14613l.d(dVar2.f14614m).f39005b) + j10;
        f.c cVar = dVar2.f14609h;
        if (cVar == null || !cVar.h(jU0)) {
            long jU1 = N.U0(N.k0(dVar2.f14607f));
            long jN = dVar2.n(jU1);
            boolean z11 = true;
            L0.m mVar2 = list.isEmpty() ? null : (L0.m) list.get(list.size() - 1);
            int length = dVar2.f14612k.length();
            n[] nVarArr2 = new n[length];
            int i12 = 0;
            while (i12 < length) {
                b bVar = dVar2.f14611j[i12];
                if (bVar.f14624d == null) {
                    nVarArr2[i12] = n.f4417a;
                    dVar = dVar2;
                    mVar = mVar2;
                    z10 = z11;
                    i11 = length;
                    nVarArr = nVarArr2;
                    i10 = i12;
                } else {
                    nVarArr = nVarArr2;
                    long jE = bVar.e(jU1);
                    boolean z12 = z11;
                    L0.m mVar3 = mVar2;
                    long jG = bVar.g(jU1);
                    i10 = i12;
                    z10 = z12;
                    i11 = length;
                    long jP = dVar2.p(bVar, mVar3, j10, jE, jG);
                    dVar = dVar2;
                    mVar = mVar3;
                    if (jP < jE) {
                        nVarArr[i10] = n.f4417a;
                    } else {
                        long j14 = jN;
                        j11 = j14;
                        nVarArr[i10] = new c(dVar.s(i10), jP, jG, j14);
                    }
                    i12 = i10 + 1;
                    dVar2 = dVar;
                    length = i11;
                    nVarArr2 = nVarArr;
                    z11 = z10;
                    mVar2 = mVar;
                    jN = j11;
                }
                j11 = jN;
                i12 = i10 + 1;
                dVar2 = dVar;
                length = i11;
                nVarArr2 = nVarArr;
                z11 = z10;
                mVar2 = mVar;
                jN = j11;
            }
            d dVar3 = dVar2;
            L0.m mVar4 = mVar2;
            boolean z13 = z11;
            long j15 = jN;
            dVar3.f14612k.e(j12, j13, dVar3.l(jU1, j12), list, nVarArr2);
            int iD = dVar3.f14612k.d();
            O0.f.C0109f c0109f = dVar3.f14610i == null ? null : new O0.f.C0109f(dVar3.f14610i, dVar3.f14612k, Math.max(0L, j13), w10.f14417b, "d", dVar3.f14613l.f38972d, w10.b(dVar3.f14617p), list.isEmpty());
            dVar3.f14617p = SystemClock.elapsedRealtime();
            b bVarS = dVar3.s(iD);
            L0.f fVar = bVarS.f14621a;
            if (fVar != null) {
                j jVar = bVarS.f14622b;
                i iVarN = fVar.e() == null ? jVar.n() : null;
                i iVarM = bVarS.f14624d == null ? jVar.m() : null;
                if (iVarN != null || iVarM != null) {
                    gVar.f4374a = dVar3.q(bVarS, dVar3.f14606e, dVar3.f14612k.q(), dVar3.f14612k.r(), dVar3.f14612k.j(), iVarN, iVarM, c0109f);
                    return;
                }
            }
            long j16 = bVarS.f14625e;
            p334z0.c cVar2 = dVar3.f14613l;
            boolean z14 = (cVar2.f38972d && dVar3.f14614m == cVar2.e() + (-1)) ? z13 : false;
            boolean z15 = (z14 && j16 == -9223372036854775807L) ? false : z13;
            if (bVarS.h() == 0) {
                gVar.f4375b = z15;
                return;
            }
            long jE2 = bVarS.e(jU1);
            long jG2 = bVarS.g(jU1);
            if (z14) {
                long jI = bVarS.i(jG2);
                z15 &= jI + (jI - bVarS.k(jG2)) >= j16 ? z13 : false;
            }
            boolean z16 = z15;
            long jP2 = dVar3.p(bVarS, mVar4, j10, jE2, jG2);
            if (jP2 < jE2) {
                dVar3.f14615n = new C0785b();
                return;
            }
            if (jP2 > jG2 || (dVar3.f14616o && jP2 >= jG2)) {
                gVar.f4375b = z16;
                return;
            }
            if (z16 && bVarS.k(jP2) >= j16) {
                gVar.f4375b = z13;
                return;
            }
            int iMin = (int) Math.min(dVar3.f14608g, (jG2 - jP2) + 1);
            if (j16 != -9223372036854775807L) {
                while (iMin > 1 && bVarS.k((((long) iMin) + jP2) - 1) >= j16) {
                    iMin--;
                }
            }
            gVar.f4374a = dVar3.r(bVarS, dVar3.f14606e, dVar3.f14605d, dVar3.f14612k.q(), dVar3.f14612k.r(), dVar3.f14612k.j(), jP2, iMin, list.isEmpty() ? j10 : -9223372036854775807L, j15, c0109f);
        }
    }

    @Override // L0.i
    public void c() throws IOException {
        IOException iOException = this.f14615n;
        if (iOException != null) {
            throw iOException;
        }
        this.f14602a.c();
    }

    @Override // androidx.media3.exoplayer.dash.a
    public void d(p334z0.c cVar, int i10) {
        try {
            this.f14613l = cVar;
            this.f14614m = i10;
            long jG = cVar.g(i10);
            ArrayList arrayListO = o();
            for (int i11 = 0; i11 < this.f14611j.length; i11++) {
                j jVar = (j) arrayListO.get(this.f14612k.g(i11));
                b[] bVarArr = this.f14611j;
                bVarArr[i11] = bVarArr[i11].b(jG, jVar);
            }
        } catch (C0785b e10) {
            this.f14615n = e10;
        }
    }

    @Override // L0.i
    public void e(L0.e eVar) {
        C0875g c0875gD;
        if (eVar instanceof l) {
            int iC = this.f14612k.c(((l) eVar).f4368d);
            b bVar = this.f14611j[iC];
            if (bVar.f14624d == null && (c0875gD = ((L0.f) AbstractC2240a.i(bVar.f14621a)).d()) != null) {
                this.f14611j[iC] = bVar.c(new h(c0875gD, bVar.f14622b.f39021d));
            }
        }
        f.c cVar = this.f14609h;
        if (cVar != null) {
            cVar.i(eVar);
        }
    }

    @Override // L0.i
    public long g(long j10, F f10) {
        for (b bVar : this.f14611j) {
            if (bVar.f14624d != null) {
                long jH = bVar.h();
                if (jH != 0) {
                    long j11 = bVar.j(j10);
                    long jK = bVar.k(j11);
                    return f10.a(j10, jK, (jK >= j10 || (jH != -1 && j11 >= (bVar.f() + jH) - 1)) ? jK : bVar.k(j11 + 1));
                }
            }
        }
        return j10;
    }

    @Override // L0.i
    public boolean h(long j10, L0.e eVar, List list) {
        if (this.f14615n != null) {
            return false;
        }
        return this.f14612k.s(j10, eVar, list);
    }

    @Override // L0.i
    public int i(long j10, List list) {
        return (this.f14615n != null || this.f14612k.length() < 2) ? list.size() : this.f14612k.o(j10, list);
    }

    @Override // L0.i
    public boolean j(L0.e eVar, boolean z10, k.c cVar, k kVar) {
        k.b bVarA;
        if (!z10) {
            return false;
        }
        f.c cVar2 = this.f14609h;
        if (cVar2 != null && cVar2.j(eVar)) {
            return true;
        }
        if (!this.f14613l.f38972d && (eVar instanceof L0.m)) {
            IOException iOException = cVar.f5335c;
            if ((iOException instanceof u) && ((u) iOException).f35000d == 404) {
                b bVar = this.f14611j[this.f14612k.c(eVar.f4368d)];
                long jH = bVar.h();
                if (jH != -1 && jH != 0) {
                    if (((L0.m) eVar).f() > (bVar.f() + jH) - 1) {
                        this.f14616o = true;
                        return true;
                    }
                }
            }
        }
        b bVar2 = this.f14611j[this.f14612k.c(eVar.f4368d)];
        p334z0.b bVarJ = this.f14603b.j(bVar2.f14622b.f39020c);
        if (bVarJ != null && !bVar2.f14623c.equals(bVarJ)) {
            return true;
        }
        k.a aVarK = k(this.f14612k, bVar2.f14622b.f39020c);
        if ((aVarK.a(2) || aVarK.a(1)) && (bVarA = kVar.a(aVarK, cVar)) != null && aVarK.a(bVarA.f5331a)) {
            int i10 = bVarA.f5331a;
            if (i10 == 2) {
                x xVar = this.f14612k;
                return xVar.h(xVar.c(eVar.f4368d), bVarA.f5332b);
            }
            if (i10 == 1) {
                this.f14603b.e(bVar2.f14623c, bVarA.f5332b);
                return true;
            }
        }
        return false;
    }

    protected L0.e q(b bVar, g gVar, C2212t c2212t, int i10, Object obj, i iVar, i iVar2, O0.f.C0109f c0109f) {
        j jVar = bVar.f14622b;
        if (iVar != null) {
            i iVarA = iVar.a(iVar2, bVar.f14623c.f38965a);
            if (iVarA != null) {
                iVar = iVarA;
            }
        } else {
            iVar = (i) AbstractC2240a.e(iVar2);
        }
        p230r0.k kVarA = p321y0.g.a(jVar, bVar.f14623c.f38965a, iVar, 0, AbstractC1770z.j());
        if (c0109f != null) {
            kVarA = c0109f.g("i").a().a(kVarA);
        }
        return new l(gVar, kVarA, c2212t, i10, obj, bVar.f14621a);
    }

    protected L0.e r(b bVar, g gVar, int i10, C2212t c2212t, int i11, Object obj, long j10, int i12, long j11, long j12, O0.f.C0109f c0109f) {
        j jVar = bVar.f14622b;
        long jK = bVar.k(j10);
        i iVarL = bVar.l(j10);
        if (bVar.f14621a == null) {
            long jI = bVar.i(j10);
            p230r0.k kVarA = p321y0.g.a(jVar, bVar.f14623c.f38965a, iVarL, bVar.m(j10, j12) ? 0 : 8, AbstractC1770z.j());
            if (c0109f != null) {
                c0109f.d(jI - jK).g(O0.f.C0109f.c(this.f14612k));
                Pair pairM = m(j10, iVarL, bVar);
                if (pairM != null) {
                    c0109f.e((String) pairM.first).f((String) pairM.second);
                }
                kVarA = c0109f.a().a(kVarA);
            }
            return new o(gVar, kVarA, c2212t, i11, obj, jK, jI, j10, i10, c2212t);
        }
        int i13 = 1;
        int i14 = 1;
        while (i13 < i12) {
            i iVarA = iVarL.a(bVar.l(((long) i13) + j10), bVar.f14623c.f38965a);
            if (iVarA == null) {
                break;
            }
            i14++;
            i13++;
            iVarL = iVarA;
        }
        long j13 = (((long) i14) + j10) - 1;
        int i15 = i14;
        long jI2 = bVar.i(j13);
        long j14 = bVar.f14625e;
        if (j14 == -9223372036854775807L || j14 > jI2) {
            j14 = -9223372036854775807L;
        }
        p230r0.k kVarA2 = p321y0.g.a(jVar, bVar.f14623c.f38965a, iVarL, bVar.m(j13, j12) ? 0 : 8, AbstractC1770z.j());
        if (c0109f != null) {
            c0109f.d(jI2 - jK).g(O0.f.C0109f.c(this.f14612k));
            Pair pairM2 = m(j10, iVarL, bVar);
            if (pairM2 != null) {
                c0109f.e((String) pairM2.first).f((String) pairM2.second);
            }
            kVarA2 = c0109f.a().a(kVarA2);
        }
        p230r0.k kVar = kVarA2;
        long j15 = -jVar.f39021d;
        if (B.p(c2212t.f31420n)) {
            j15 += jK;
        }
        return new L0.j(gVar, kVar, c2212t, i11, obj, jK, jI2, j11, j14, j10, i15, j15, bVar.f14621a);
    }

    @Override // L0.i
    public void release() {
        for (b bVar : this.f14611j) {
            L0.f fVar = bVar.f14621a;
            if (fVar != null) {
                fVar.release();
            }
        }
    }
}
