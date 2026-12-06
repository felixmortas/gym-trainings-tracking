package androidx.media3.exoplayer.smoothstreaming;

import J0.C0785b;
import L0.f;
import L0.j;
import L0.n;
import N0.x;
import O0.e;
import O0.m;
import android.net.Uri;
import android.os.SystemClock;
import androidx.media3.exoplayer.W;
import com.google.common.collect.AbstractC1768x;
import java.io.IOException;
import java.util.List;
import p152l0.C2212t;
import p166m1.t;
import p191o0.AbstractC2240a;
import p191o0.J;
import p205p1.h;
import p205p1.s;
import p230r0.C;
import p230r0.g;
import p230r0.k;
import p282v0.F;

/* JADX INFO: loaded from: classes.dex */
public class a implements androidx.media3.exoplayer.smoothstreaming.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f15054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f15055b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f[] f15056c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g f15057d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e f15058e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private x f15059f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private I0.a f15060g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f15061h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private IOException f15062i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f15063j = -9223372036854775807L;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.smoothstreaming.a$a, reason: collision with other inner class name */
    public static final class C0270a implements androidx.media3.exoplayer.smoothstreaming.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final g.a f15064a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private s.a f15065b = new h();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f15066c;

        public C0270a(g.a aVar) {
            this.f15064a = aVar;
        }

        @Override // androidx.media3.exoplayer.smoothstreaming.b.a
        public C2212t c(C2212t c2212t) {
            String str;
            if (!this.f15066c || !this.f15065b.a(c2212t)) {
                return c2212t;
            }
            C2212t.b bVarS = c2212t.a().o0("application/x-media3-cues").S(this.f15065b.b(c2212t));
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

        @Override // androidx.media3.exoplayer.smoothstreaming.b.a
        public androidx.media3.exoplayer.smoothstreaming.b d(m mVar, I0.a aVar, int i10, x xVar, C c10, e eVar) {
            g gVarA = this.f15064a.a();
            if (c10 != null) {
                gVarA.m(c10);
            }
            return new a(mVar, aVar, i10, xVar, gVarA, eVar, this.f15065b, this.f15066c);
        }

        @Override // androidx.media3.exoplayer.smoothstreaming.b.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public C0270a b(boolean z10) {
            this.f15066c = z10;
            return this;
        }

        @Override // androidx.media3.exoplayer.smoothstreaming.b.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public C0270a a(s.a aVar) {
            this.f15065b = aVar;
            return this;
        }
    }

    private static final class b extends L0.b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final I0.a.b f15067e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f15068f;

        public b(I0.a.b bVar, int i10, int i11) {
            super(i11, bVar.f3544k - 1);
            this.f15067e = bVar;
            this.f15068f = i10;
        }

        @Override // L0.n
        public long a() {
            c();
            return this.f15067e.e((int) d());
        }

        @Override // L0.n
        public long b() {
            return a() + this.f15067e.c((int) d());
        }
    }

    public a(m mVar, I0.a aVar, int i10, x xVar, g gVar, e eVar, s.a aVar2, boolean z10) {
        this.f15054a = mVar;
        this.f15060g = aVar;
        this.f15055b = i10;
        this.f15059f = xVar;
        this.f15057d = gVar;
        this.f15058e = eVar;
        I0.a.b bVar = aVar.f3528f[i10];
        this.f15056c = new f[xVar.length()];
        for (int i11 = 0; i11 < this.f15056c.length; i11++) {
            int iG = xVar.g(i11);
            C2212t c2212t = bVar.f3543j[iG];
            t[] tVarArr = c2212t.f31424r != null ? ((I0.a.C0076a) AbstractC2240a.e(aVar.f3527e)).f3533c : null;
            int i12 = bVar.f3534a;
            this.f15056c[i11] = new L0.d(new p166m1.h(aVar2, !z10 ? 35 : 3, null, new p166m1.s(iG, i12, bVar.f3536c, -9223372036854775807L, aVar.f3529g, c2212t, 0, tVarArr, i12 == 2 ? 4 : 0, null, null), AbstractC1768x.w(), null), bVar.f3534a, c2212t);
        }
    }

    private static L0.m k(C2212t c2212t, g gVar, Uri uri, int i10, long j10, long j11, long j12, int i11, Object obj, f fVar, O0.f.C0109f c0109f) {
        k kVarA = new k.b().i(uri).a();
        if (c0109f != null) {
            kVarA = c0109f.a().a(kVarA);
        }
        return new j(gVar, kVarA, c2212t, i11, obj, j10, j11, j12, -9223372036854775807L, i10, 1, j10, fVar);
    }

    private long l(long j10) {
        I0.a aVar = this.f15060g;
        if (!aVar.f3526d) {
            return -9223372036854775807L;
        }
        I0.a.b bVar = aVar.f3528f[this.f15055b];
        int i10 = bVar.f3544k - 1;
        return (bVar.e(i10) + bVar.c(i10)) - j10;
    }

    @Override // androidx.media3.exoplayer.smoothstreaming.b
    public void a(x xVar) {
        this.f15059f = xVar;
    }

    @Override // L0.i
    public final void b(W w10, long j10, List list, L0.g gVar) {
        List list2;
        int iF;
        O0.f.C0109f c0109fG;
        if (this.f15062i != null) {
            return;
        }
        I0.a aVar = this.f15060g;
        I0.a.b bVar = aVar.f3528f[this.f15055b];
        if (bVar.f3544k == 0) {
            gVar.f4375b = !aVar.f3526d;
            return;
        }
        if (list.isEmpty()) {
            iF = bVar.d(j10);
            list2 = list;
        } else {
            list2 = list;
            iF = (int) (((L0.m) list2.get(list.size() - 1)).f() - ((long) this.f15061h));
            if (iF < 0) {
                this.f15062i = new C0785b();
                return;
            }
        }
        if (iF >= bVar.f3544k) {
            gVar.f4375b = !this.f15060g.f3526d;
            return;
        }
        long j11 = w10.f14416a;
        long j12 = j10 - j11;
        long jL = l(j11);
        int length = this.f15059f.length();
        n[] nVarArr = new n[length];
        int i10 = 0;
        while (i10 < length) {
            int i11 = i10;
            nVarArr[i11] = new b(bVar, this.f15059f.g(i10), iF);
            i10 = i11 + 1;
        }
        this.f15059f.e(j11, j12, jL, list2, nVarArr);
        long jE = bVar.e(iF);
        long jC = jE + bVar.c(iF);
        long j13 = list.isEmpty() ? j10 : -9223372036854775807L;
        int i12 = iF + this.f15061h;
        int iD = this.f15059f.d();
        f fVar = this.f15056c[iD];
        int iG = this.f15059f.g(iD);
        Uri uriA = bVar.a(iG, iF);
        if (this.f15058e != null) {
            c0109fG = new O0.f.C0109f(this.f15058e, this.f15059f, Math.max(0L, j12), w10.f14417b, "s", this.f15060g.f3526d, w10.b(this.f15063j), list.isEmpty()).d(jC - jE).g(O0.f.C0109f.c(this.f15059f));
            int i13 = iF + 1;
            if (i13 < bVar.f3544k) {
                c0109fG.e(J.a(uriA, bVar.a(iG, i13)));
            }
        } else {
            c0109fG = null;
        }
        O0.f.C0109f c0109f = c0109fG;
        this.f15063j = SystemClock.elapsedRealtime();
        gVar.f4374a = k(this.f15059f.q(), this.f15057d, uriA, i12, jE, jC, j13, this.f15059f.r(), this.f15059f.j(), fVar, c0109f);
    }

    @Override // L0.i
    public void c() throws IOException {
        IOException iOException = this.f15062i;
        if (iOException != null) {
            throw iOException;
        }
        this.f15054a.c();
    }

    @Override // androidx.media3.exoplayer.smoothstreaming.b
    public void f(I0.a aVar) {
        I0.a.b[] bVarArr = this.f15060g.f3528f;
        int i10 = this.f15055b;
        I0.a.b bVar = bVarArr[i10];
        int i11 = bVar.f3544k;
        I0.a.b bVar2 = aVar.f3528f[i10];
        if (i11 == 0 || bVar2.f3544k == 0) {
            this.f15061h += i11;
        } else {
            int i12 = i11 - 1;
            long jE = bVar.e(i12) + bVar.c(i12);
            long jE2 = bVar2.e(0);
            if (jE <= jE2) {
                this.f15061h += i11;
            } else {
                this.f15061h += bVar.d(jE2);
            }
        }
        this.f15060g = aVar;
    }

    @Override // L0.i
    public long g(long j10, F f10) {
        I0.a.b bVar = this.f15060g.f3528f[this.f15055b];
        int iD = bVar.d(j10);
        long jE = bVar.e(iD);
        return f10.a(j10, jE, (jE >= j10 || iD >= bVar.f3544k + (-1)) ? jE : bVar.e(iD + 1));
    }

    @Override // L0.i
    public boolean h(long j10, L0.e eVar, List list) {
        if (this.f15062i != null) {
            return false;
        }
        return this.f15059f.s(j10, eVar, list);
    }

    @Override // L0.i
    public int i(long j10, List list) {
        return (this.f15062i != null || this.f15059f.length() < 2) ? list.size() : this.f15059f.o(j10, list);
    }

    @Override // L0.i
    public boolean j(L0.e eVar, boolean z10, O0.k.c cVar, O0.k kVar) {
        O0.k.b bVarA = kVar.a(N0.C.c(this.f15059f), cVar);
        if (!z10 || bVarA == null || bVarA.f5331a != 2) {
            return false;
        }
        x xVar = this.f15059f;
        return xVar.h(xVar.c(eVar.f4368d), bVarA.f5332b);
    }

    @Override // L0.i
    public void release() {
        for (f fVar : this.f15056c) {
            fVar.release();
        }
    }

    @Override // L0.i
    public void e(L0.e eVar) {
    }
}
