package androidx.media3.exoplayer.hls;

import J0.C0785b;
import L0.n;
import N0.AbstractC0821c;
import N0.x;
import android.net.Uri;
import android.os.SystemClock;
import android.util.Pair;
import androidx.media3.exoplayer.W;
import com.google.common.collect.AbstractC1768x;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p152l0.B;
import p152l0.C2212t;
import p152l0.L;
import p191o0.AbstractC2240a;
import p191o0.J;
import p191o0.N;
import p230r0.C;
import p282v0.F;
import p295w0.x1;

/* JADX INFO: loaded from: classes.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B0.e f14759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p230r0.g f14760b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p230r0.g f14761c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final B0.j f14762d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Uri[] f14763e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final C2212t[] f14764f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final C0.k f14765g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final L f14766h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List f14767i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final x1 f14769k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final O0.e f14770l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final long f14771m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f14772n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private IOException f14774p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Uri f14775q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f14776r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private x f14777s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f14779u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f14780v = -9223372036854775807L;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final androidx.media3.exoplayer.hls.b f14768j = new androidx.media3.exoplayer.hls.b(4);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private byte[] f14773o = N.f33114f;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f14778t = -9223372036854775807L;

    private static final class a extends L0.k {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private byte[] f14781l;

        public a(p230r0.g gVar, p230r0.k kVar, C2212t c2212t, int i10, Object obj, byte[] bArr) {
            super(gVar, kVar, 3, c2212t, i10, obj, bArr);
        }

        @Override // L0.k
        protected void f(byte[] bArr, int i10) {
            this.f14781l = Arrays.copyOf(bArr, i10);
        }

        public byte[] i() {
            return this.f14781l;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public L0.e f14782a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f14783b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Uri f14784c;

        public b() {
            a();
        }

        public void a() {
            this.f14782a = null;
            this.f14783b = false;
            this.f14784c = null;
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.hls.c$c, reason: collision with other inner class name */
    static final class C0269c extends L0.b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final List f14785e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f14786f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final String f14787g;

        public C0269c(String str, long j10, List list) {
            super(0L, list.size() - 1);
            this.f14787g = str;
            this.f14786f = j10;
            this.f14785e = list;
        }

        @Override // L0.n
        public long a() {
            c();
            return this.f14786f + ((C0.f.e) this.f14785e.get((int) d())).f993e;
        }

        @Override // L0.n
        public long b() {
            c();
            C0.f.e eVar = (C0.f.e) this.f14785e.get((int) d());
            return this.f14786f + eVar.f993e + eVar.f991c;
        }
    }

    private static final class d extends AbstractC0821c {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f14788h;

        public d(L l10, int[] iArr) {
            super(l10, iArr);
            this.f14788h = c(l10.a(iArr[0]));
        }

        @Override // N0.x
        public int d() {
            return this.f14788h;
        }

        @Override // N0.x
        public void e(long j10, long j11, long j12, List list, n[] nVarArr) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (b(this.f14788h, jElapsedRealtime)) {
                for (int i10 = this.f4981b - 1; i10 >= 0; i10--) {
                    if (!b(i10, jElapsedRealtime)) {
                        this.f14788h = i10;
                        return;
                    }
                }
                throw new IllegalStateException();
            }
        }

        @Override // N0.x
        public Object j() {
            return null;
        }

        @Override // N0.x
        public int r() {
            return 0;
        }
    }

    static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C0.f.e f14789a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f14790b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f14791c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f14792d;

        public e(C0.f.e eVar, long j10, int i10) {
            this.f14789a = eVar;
            this.f14790b = j10;
            this.f14791c = i10;
            this.f14792d = (eVar instanceof C0.f.b) && ((C0.f.b) eVar).f983m;
        }
    }

    public c(B0.e eVar, C0.k kVar, Uri[] uriArr, C2212t[] c2212tArr, B0.d dVar, C c10, B0.j jVar, long j10, List list, x1 x1Var, O0.e eVar2) {
        this.f14759a = eVar;
        this.f14765g = kVar;
        this.f14763e = uriArr;
        this.f14764f = c2212tArr;
        this.f14762d = jVar;
        this.f14771m = j10;
        this.f14767i = list;
        this.f14769k = x1Var;
        this.f14770l = eVar2;
        p230r0.g gVarA = dVar.a(1);
        this.f14760b = gVarA;
        if (c10 != null) {
            gVarA.m(c10);
        }
        this.f14761c = dVar.a(3);
        this.f14766h = new L(c2212tArr);
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < uriArr.length; i10++) {
            if ((c2212tArr[i10].f31412f & 16384) == 0) {
                arrayList.add(Integer.valueOf(i10));
            }
        }
        this.f14777s = new d(this.f14766h, com.google.common.primitives.f.m(arrayList));
    }

    private void b() {
        this.f14765g.a(this.f14763e[this.f14777s.p()]);
    }

    private static Uri e(C0.f fVar, C0.f.e eVar) {
        String str;
        if (eVar == null || (str = eVar.f995g) == null) {
            return null;
        }
        return J.f(fVar.f1026a, str);
    }

    private boolean f() {
        C2212t c2212tA = this.f14766h.a(this.f14777s.d());
        return (B.c(c2212tA.f31416j) == null || B.n(c2212tA.f31416j) == null) ? false : true;
    }

    private Pair h(androidx.media3.exoplayer.hls.e eVar, boolean z10, C0.f fVar, long j10, long j11) {
        int i10 = -1;
        if (eVar != null && !z10) {
            if (!eVar.g()) {
                return new Pair(Long.valueOf(eVar.f4416j), Integer.valueOf(eVar.f14813o));
            }
            Long lValueOf = Long.valueOf(eVar.f14813o == -1 ? eVar.f() : eVar.f4416j);
            int i11 = eVar.f14813o;
            return new Pair(lValueOf, Integer.valueOf(i11 != -1 ? i11 + 1 : -1));
        }
        long j12 = fVar.f980u + j10;
        if (eVar != null && !this.f14776r) {
            j11 = eVar.f4371g;
        }
        if (!fVar.f974o && j11 >= j12) {
            return new Pair(Long.valueOf(fVar.f970k + ((long) fVar.f977r.size())), -1);
        }
        long j13 = j11 - j10;
        int iE = N.e(fVar.f977r, Long.valueOf(j13), true, !this.f14765g.j() || eVar == null);
        long j14 = ((long) iE) + fVar.f970k;
        if (iE >= 0) {
            C0.f.d dVar = (C0.f.d) fVar.f977r.get(iE);
            List list = j13 < dVar.f993e + dVar.f991c ? dVar.f988m : fVar.f978s;
            for (int i12 = 0; i12 < list.size(); i12++) {
                C0.f.b bVar = (C0.f.b) list.get(i12);
                if (j13 < bVar.f993e + bVar.f991c) {
                    if (!bVar.f982l) {
                        break;
                    }
                    j14 += list == fVar.f978s ? 1L : 0L;
                    i10 = i12;
                    break;
                }
            }
        }
        return new Pair(Long.valueOf(j14), Integer.valueOf(i10));
    }

    private static e i(C0.f fVar, long j10, int i10) {
        int i11 = (int) (j10 - fVar.f970k);
        if (i11 == fVar.f977r.size()) {
            if (i10 == -1) {
                i10 = 0;
            }
            if (i10 < fVar.f978s.size()) {
                return new e((C0.f.e) fVar.f978s.get(i10), j10, i10);
            }
            return null;
        }
        C0.f.d dVar = (C0.f.d) fVar.f977r.get(i11);
        if (i10 == -1) {
            return new e(dVar, j10, -1);
        }
        if (i10 < dVar.f988m.size()) {
            return new e((C0.f.e) dVar.f988m.get(i10), j10, i10);
        }
        int i12 = i11 + 1;
        if (i12 < fVar.f977r.size()) {
            return new e((C0.f.e) fVar.f977r.get(i12), j10 + 1, -1);
        }
        if (fVar.f978s.isEmpty()) {
            return null;
        }
        return new e((C0.f.e) fVar.f978s.get(0), j10 + 1, 0);
    }

    static List k(C0.f fVar, long j10, int i10) {
        int i11 = (int) (j10 - fVar.f970k);
        if (i11 < 0 || fVar.f977r.size() < i11) {
            return AbstractC1768x.w();
        }
        ArrayList arrayList = new ArrayList();
        if (i11 < fVar.f977r.size()) {
            if (i10 != -1) {
                C0.f.d dVar = (C0.f.d) fVar.f977r.get(i11);
                if (i10 == 0) {
                    arrayList.add(dVar);
                } else if (i10 < dVar.f988m.size()) {
                    List list = dVar.f988m;
                    arrayList.addAll(list.subList(i10, list.size()));
                }
                i11++;
            }
            List list2 = fVar.f977r;
            arrayList.addAll(list2.subList(i11, list2.size()));
            i10 = 0;
        }
        if (fVar.f973n != -9223372036854775807L) {
            int i12 = i10 != -1 ? i10 : 0;
            if (i12 < fVar.f978s.size()) {
                List list3 = fVar.f978s;
                arrayList.addAll(list3.subList(i12, list3.size()));
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    private L0.e o(Uri uri, int i10, boolean z10, O0.f.C0109f c0109f) {
        if (uri == null) {
            return null;
        }
        byte[] bArrC = this.f14768j.c(uri);
        if (bArrC != null) {
            this.f14768j.b(uri, bArrC);
            return null;
        }
        p230r0.k kVarA = new r0.k.b().i(uri).b(1).a();
        if (c0109f != null) {
            if (z10) {
                c0109f.g("i");
            }
            kVarA = c0109f.a().a(kVarA);
        }
        return new a(this.f14761c, kVarA, this.f14764f[i10], this.f14777s.r(), this.f14777s.j(), this.f14773o);
    }

    private long v(long j10) {
        long j11 = this.f14778t;
        if (j11 != -9223372036854775807L) {
            return j11 - j10;
        }
        return -9223372036854775807L;
    }

    private void z(C0.f fVar) {
        this.f14778t = fVar.f974o ? -9223372036854775807L : fVar.e() - this.f14765g.d();
    }

    public n[] a(androidx.media3.exoplayer.hls.e eVar, long j10) {
        int iB = eVar == null ? -1 : this.f14766h.b(eVar.f4368d);
        int length = this.f14777s.length();
        n[] nVarArr = new n[length];
        for (int i10 = 0; i10 < length; i10++) {
            int iG = this.f14777s.g(i10);
            Uri uri = this.f14763e[iG];
            if (this.f14765g.h(uri)) {
                C0.f fVarP = this.f14765g.p(uri, false);
                AbstractC2240a.e(fVarP);
                long jD = fVarP.f967h - this.f14765g.d();
                Pair pairH = h(eVar, iG != iB, fVarP, jD, j10);
                nVarArr[i10] = new C0269c(fVarP.f1026a, jD, k(fVarP, ((Long) pairH.first).longValue(), ((Integer) pairH.second).intValue()));
            } else {
                nVarArr[i10] = n.f4417a;
            }
        }
        return nVarArr;
    }

    public long c(long j10, F f10) {
        int iD = this.f14777s.d();
        Uri[] uriArr = this.f14763e;
        C0.f fVarP = (iD >= uriArr.length || iD == -1) ? null : this.f14765g.p(uriArr[this.f14777s.p()], true);
        if (fVarP == null || fVarP.f977r.isEmpty() || !fVarP.f1028c) {
            return j10;
        }
        long jD = fVarP.f967h - this.f14765g.d();
        long j11 = j10 - jD;
        int iE = N.e(fVarP.f977r, Long.valueOf(j11), true, true);
        long j12 = ((C0.f.d) fVarP.f977r.get(iE)).f993e;
        return f10.a(j11, j12, iE != fVarP.f977r.size() - 1 ? ((C0.f.d) fVarP.f977r.get(iE + 1)).f993e : j12) + jD;
    }

    public int d(androidx.media3.exoplayer.hls.e eVar) {
        if (eVar.f14813o == -1) {
            return 1;
        }
        C0.f fVar = (C0.f) AbstractC2240a.e(this.f14765g.p(this.f14763e[this.f14766h.b(eVar.f4368d)], false));
        int i10 = (int) (eVar.f4416j - fVar.f970k);
        if (i10 < 0) {
            return 1;
        }
        List list = i10 < fVar.f977r.size() ? ((C0.f.d) fVar.f977r.get(i10)).f988m : fVar.f978s;
        if (eVar.f14813o >= list.size()) {
            return 2;
        }
        C0.f.b bVar = (C0.f.b) list.get(eVar.f14813o);
        if (bVar.f983m) {
            return 0;
        }
        return N.c(Uri.parse(J.e(fVar.f1026a, bVar.f989a)), eVar.f4366b.f34931a) ? 1 : 2;
    }

    public void g(W w10, long j10, List list, boolean z10, b bVar) {
        androidx.media3.exoplayer.hls.e eVar;
        long j11;
        O0.f.C0109f c0109fG;
        androidx.media3.exoplayer.hls.e eVar2 = list.isEmpty() ? null : (androidx.media3.exoplayer.hls.e) com.google.common.collect.C.d(list);
        int iB = eVar2 == null ? -1 : this.f14766h.b(eVar2.f4368d);
        long j12 = w10.f14416a;
        long jMax = j10 - j12;
        long jV = v(j12);
        if (eVar2 != null && !this.f14776r) {
            long jC = eVar2.c();
            jMax = Math.max(0L, jMax - jC);
            if (jV != -9223372036854775807L) {
                jV = Math.max(0L, jV - jC);
            }
        }
        long j13 = jMax;
        this.f14777s.e(j12, j13, jV, list, a(eVar2, j10));
        int iP = this.f14777s.p();
        boolean z11 = iB != iP;
        Uri uri = this.f14763e[iP];
        if (!this.f14765g.h(uri)) {
            bVar.f14784c = uri;
            this.f14779u &= uri.equals(this.f14775q);
            this.f14775q = uri;
            return;
        }
        C0.f fVarP = this.f14765g.p(uri, true);
        AbstractC2240a.e(fVarP);
        this.f14776r = fVarP.f1028c;
        z(fVarP);
        C0.f fVarP2 = fVarP;
        Uri uri2 = uri;
        long jD = fVarP.f967h - this.f14765g.d();
        Pair pairH = h(eVar2, z11, fVarP2, jD, j10);
        long jLongValue = ((Long) pairH.first).longValue();
        int iIntValue = ((Integer) pairH.second).intValue();
        androidx.media3.exoplayer.hls.e eVar3 = eVar2;
        boolean z12 = z11;
        if (jLongValue >= fVarP2.f970k || eVar3 == null || !z12) {
            eVar = eVar3;
        } else {
            uri2 = this.f14763e[iB];
            fVarP2 = this.f14765g.p(uri2, true);
            AbstractC2240a.e(fVarP2);
            jD = fVarP2.f967h - this.f14765g.d();
            eVar = eVar3;
            Pair pairH2 = h(eVar, false, fVarP2, jD, j10);
            jLongValue = ((Long) pairH2.first).longValue();
            iIntValue = ((Integer) pairH2.second).intValue();
            iP = iB;
        }
        int i10 = iIntValue;
        long j14 = jD;
        C0.f fVar = fVarP2;
        Uri uri3 = uri2;
        if (iP != iB && iB != -1) {
            this.f14765g.a(this.f14763e[iB]);
        }
        if (jLongValue < fVar.f970k) {
            this.f14774p = new C0785b();
            return;
        }
        e eVarI = i(fVar, jLongValue, i10);
        if (eVarI != null) {
            j11 = 1;
        } else if (!fVar.f974o) {
            bVar.f14784c = uri3;
            this.f14779u &= uri3.equals(this.f14775q);
            this.f14775q = uri3;
            return;
        } else if (z10 || fVar.f977r.isEmpty()) {
            bVar.f14783b = true;
            return;
        } else {
            j11 = 1;
            eVarI = new e((C0.f.e) com.google.common.collect.C.d(fVar.f977r), (fVar.f970k + ((long) fVar.f977r.size())) - 1, -1);
        }
        e eVar4 = eVarI;
        this.f14779u = false;
        this.f14775q = null;
        if (this.f14770l != null) {
            c0109fG = new O0.f.C0109f(this.f14770l, this.f14777s, Math.max(0L, j13), w10.f14417b, "h", !fVar.f974o, w10.b(this.f14780v), list.isEmpty()).g(f() ? "av" : O0.f.C0109f.c(this.f14777s));
            int i11 = eVar4.f14791c;
            e eVarI2 = i(fVar, i11 == -1 ? eVar4.f14790b + j11 : eVar4.f14790b, i11 == -1 ? -1 : i11 + 1);
            if (eVarI2 != null) {
                c0109fG.e(J.a(J.f(fVar.f1026a, eVar4.f14789a.f989a), J.f(fVar.f1026a, eVarI2.f14789a.f989a)));
                String string = eVarI2.f14789a.f997i + "-";
                if (eVarI2.f14789a.f998j != -1) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(string);
                    C0.f.e eVar5 = eVarI2.f14789a;
                    sb2.append(eVar5.f997i + eVar5.f998j);
                    string = sb2.toString();
                }
                c0109fG.f(string);
            }
        } else {
            c0109fG = null;
        }
        this.f14780v = SystemClock.elapsedRealtime();
        Uri uriE = e(fVar, eVar4.f14789a.f990b);
        L0.e eVarO = o(uriE, iP, true, c0109fG);
        bVar.f14782a = eVarO;
        if (eVarO != null) {
            return;
        }
        Uri uriE2 = e(fVar, eVar4.f14789a);
        L0.e eVarO2 = o(uriE2, iP, false, c0109fG);
        bVar.f14782a = eVarO2;
        if (eVarO2 != null) {
            return;
        }
        boolean zV = androidx.media3.exoplayer.hls.e.v(eVar, uri3, fVar, eVar4, j14);
        if (zV && eVar4.f14792d) {
            return;
        }
        bVar.f14782a = androidx.media3.exoplayer.hls.e.i(this.f14759a, this.f14760b, this.f14764f[iP], j14, fVar, eVar4, uri3, this.f14767i, this.f14777s.r(), this.f14777s.j(), this.f14772n, this.f14762d, this.f14771m, eVar, this.f14768j.a(uriE2), this.f14768j.a(uriE), zV, this.f14769k, c0109fG);
    }

    public int j(long j10, List list) {
        return (this.f14774p != null || this.f14777s.length() < 2) ? list.size() : this.f14777s.o(j10, list);
    }

    public L l() {
        return this.f14766h;
    }

    public x m() {
        return this.f14777s;
    }

    public boolean n() {
        return this.f14776r;
    }

    public boolean p(L0.e eVar, long j10) {
        x xVar = this.f14777s;
        return xVar.h(xVar.l(this.f14766h.b(eVar.f4368d)), j10);
    }

    public void q() throws IOException {
        IOException iOException = this.f14774p;
        if (iOException != null) {
            throw iOException;
        }
        Uri uri = this.f14775q;
        if (uri == null || !this.f14779u) {
            return;
        }
        this.f14765g.b(uri);
    }

    public boolean r(Uri uri) {
        return N.s(this.f14763e, uri);
    }

    public void s(L0.e eVar) {
        if (eVar instanceof a) {
            a aVar = (a) eVar;
            this.f14773o = aVar.g();
            this.f14768j.b(aVar.f4366b.f34931a, (byte[]) AbstractC2240a.e(aVar.i()));
        }
    }

    public boolean t(Uri uri, long j10) {
        int iL;
        int i10 = 0;
        while (true) {
            Uri[] uriArr = this.f14763e;
            if (i10 >= uriArr.length) {
                i10 = -1;
                break;
            }
            if (uriArr[i10].equals(uri)) {
                break;
            }
            i10++;
        }
        if (i10 == -1 || (iL = this.f14777s.l(i10)) == -1) {
            return true;
        }
        this.f14779u |= uri.equals(this.f14775q);
        return j10 == -9223372036854775807L || (this.f14777s.h(iL, j10) && this.f14765g.k(uri, j10));
    }

    public void u() {
        b();
        this.f14774p = null;
    }

    public void w(boolean z10) {
        this.f14772n = z10;
    }

    public void x(x xVar) {
        b();
        this.f14777s = xVar;
    }

    public boolean y(long j10, L0.e eVar, List list) {
        if (this.f14774p != null) {
            return false;
        }
        return this.f14777s.s(j10, eVar, list);
    }
}
