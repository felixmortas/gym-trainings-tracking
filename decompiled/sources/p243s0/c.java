package p243s0;

import android.net.Uri;
import java.io.File;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.Map;
import p152l0.H;
import p191o0.AbstractC2240a;
import p191o0.N;
import p230r0.B;
import p230r0.C;
import p230r0.f;
import p230r0.g;
import p230r0.h;
import p230r0.k;
import p230r0.p;
import p230r0.y;

/* JADX INFO: loaded from: classes.dex */
public final class c implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p243s0.a f35461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f35462b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f35463c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g f35464d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final h f35465e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f35466f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f35467g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f35468h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Uri f35469i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private k f35470j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private k f35471k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private g f35472l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f35473m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f35474n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f35475o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private i f35476p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f35477q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f35478r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f35479s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f35480t;

    public interface b {
    }

    /* JADX INFO: renamed from: s0.c$c, reason: collision with other inner class name */
    public static final class C0625c implements g.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private p243s0.a f35481a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private f.a f35483c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f35485e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private g.a f35486f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f35487g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f35488h;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private g.a f35482b = new p.b();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private h f35484d = h.f35494a;

        private c c(g gVar, int i10, int i11) {
            f fVarA;
            p243s0.a aVar = (p243s0.a) AbstractC2240a.e(this.f35481a);
            if (this.f35485e || gVar == null) {
                fVarA = null;
            } else {
                f.a aVar2 = this.f35483c;
                fVarA = aVar2 != null ? aVar2.a() : new p243s0.b.C0624b().b(aVar).a();
            }
            return new c(aVar, gVar, this.f35482b.a(), fVarA, this.f35484d, i10, null, i11, null);
        }

        @Override // r0.g.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public c a() {
            g.a aVar = this.f35486f;
            return c(aVar != null ? aVar.a() : null, this.f35488h, this.f35487g);
        }

        public C0625c d(p243s0.a aVar) {
            this.f35481a = aVar;
            return this;
        }

        public C0625c e(g.a aVar) {
            this.f35486f = aVar;
            return this;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void o() {
        g gVar = this.f35472l;
        if (gVar == null) {
            return;
        }
        try {
            gVar.close();
        } finally {
            this.f35471k = null;
            this.f35472l = null;
            i iVar = this.f35476p;
            if (iVar != null) {
                this.f35461a.b(iVar);
                this.f35476p = null;
            }
        }
    }

    private static Uri p(p243s0.a aVar, String str, Uri uri) {
        Uri uriC = l.c(aVar.c(str));
        return uriC != null ? uriC : uri;
    }

    private void q(Throwable th) {
        if (s() || (th instanceof p243s0.a.C0623a)) {
            this.f35477q = true;
        }
    }

    private boolean r() {
        return this.f35472l == this.f35464d;
    }

    private boolean s() {
        return this.f35472l == this.f35462b;
    }

    private boolean t() {
        return !s();
    }

    private boolean u() {
        return this.f35472l == this.f35463c;
    }

    private void x(k kVar, boolean z10) throws InterruptedIOException {
        i iVarG;
        long jMin;
        k kVarA;
        g gVar;
        String str = (String) N.i(kVar.f34939i);
        if (this.f35478r) {
            iVarG = null;
        } else if (this.f35466f) {
            try {
                iVarG = this.f35461a.g(str, this.f35474n, this.f35475o);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                throw new InterruptedIOException();
            }
        } else {
            iVarG = this.f35461a.d(str, this.f35474n, this.f35475o);
        }
        if (iVarG == null) {
            gVar = this.f35464d;
            kVarA = kVar.a().h(this.f35474n).g(this.f35475o).a();
        } else if (iVarG.f35498d) {
            Uri uriFromFile = Uri.fromFile((File) N.i(iVarG.f35499e));
            long j10 = iVarG.f35496b;
            long j11 = this.f35474n - j10;
            long jMin2 = iVarG.f35497c - j11;
            long j12 = this.f35475o;
            if (j12 != -1) {
                jMin2 = Math.min(jMin2, j12);
            }
            kVarA = kVar.a().i(uriFromFile).k(j10).h(j11).g(jMin2).a();
            gVar = this.f35462b;
        } else {
            if (iVarG.c()) {
                jMin = this.f35475o;
            } else {
                jMin = iVarG.f35497c;
                long j13 = this.f35475o;
                if (j13 != -1) {
                    jMin = Math.min(jMin, j13);
                }
            }
            kVarA = kVar.a().h(this.f35474n).g(jMin).a();
            gVar = this.f35463c;
            if (gVar == null) {
                gVar = this.f35464d;
                this.f35461a.b(iVarG);
                iVarG = null;
            }
        }
        this.f35480t = (this.f35478r || gVar != this.f35464d) ? Long.MAX_VALUE : this.f35474n + 102400;
        if (z10) {
            AbstractC2240a.g(r());
            if (gVar == this.f35464d) {
                return;
            }
            try {
                o();
            } catch (Throwable th) {
                if (((i) N.i(iVarG)).b()) {
                    this.f35461a.b(iVarG);
                }
                throw th;
            }
        }
        if (iVarG != null && iVarG.b()) {
            this.f35476p = iVarG;
        }
        this.f35472l = gVar;
        this.f35471k = kVarA;
        this.f35473m = 0L;
        long jA = gVar.a(kVarA);
        m mVar = new m();
        if (kVarA.f34938h == -1 && jA != -1) {
            this.f35475o = jA;
            m.g(mVar, this.f35474n + jA);
        }
        if (t()) {
            Uri uriL = gVar.l();
            this.f35469i = uriL;
            m.h(mVar, kVar.f34931a.equals(uriL) ? null : this.f35469i);
        }
        if (u()) {
            this.f35461a.e(str, mVar);
        }
    }

    private void y(String str) {
        this.f35475o = 0L;
        if (u()) {
            m mVar = new m();
            m.g(mVar, this.f35474n);
            this.f35461a.e(str, mVar);
        }
    }

    private int z(k kVar) {
        if (this.f35467g && this.f35477q) {
            return 0;
        }
        return (this.f35468h && kVar.f34938h == -1) ? 1 : -1;
    }

    @Override // p230r0.g
    public long a(k kVar) {
        try {
            String strA = this.f35465e.a(kVar);
            k kVarA = kVar.a().f(strA).a();
            this.f35470j = kVarA;
            this.f35469i = p(this.f35461a, strA, kVarA.f34931a);
            this.f35474n = kVar.f34937g;
            int iZ = z(kVar);
            boolean z10 = iZ != -1;
            this.f35478r = z10;
            if (z10) {
                w(iZ);
            }
            if (this.f35478r) {
                this.f35475o = -1L;
            } else {
                long jB = l.b(this.f35461a.c(strA));
                this.f35475o = jB;
                if (jB != -1) {
                    long j10 = jB - kVar.f34937g;
                    this.f35475o = j10;
                    if (j10 < 0) {
                        throw new h(2008);
                    }
                }
            }
            long jMin = kVar.f34938h;
            if (jMin != -1) {
                long j11 = this.f35475o;
                if (j11 != -1) {
                    jMin = Math.min(j11, jMin);
                }
                this.f35475o = jMin;
            }
            long j12 = this.f35475o;
            if (j12 > 0 || j12 == -1) {
                x(kVarA, false);
            }
            long j13 = kVar.f34938h;
            return j13 != -1 ? j13 : this.f35475o;
        } catch (Throwable th) {
            q(th);
            throw th;
        }
    }

    @Override // p230r0.g
    public void close() {
        this.f35470j = null;
        this.f35469i = null;
        this.f35474n = 0L;
        v();
        try {
            o();
        } catch (Throwable th) {
            q(th);
            throw th;
        }
    }

    @Override // p230r0.g
    public Map d() {
        return t() ? this.f35464d.d() : Collections.EMPTY_MAP;
    }

    @Override // p230r0.g
    public Uri l() {
        return this.f35469i;
    }

    @Override // p230r0.g
    public void m(C c10) {
        AbstractC2240a.e(c10);
        this.f35462b.m(c10);
        this.f35464d.m(c10);
    }

    @Override // p152l0.InterfaceC2204k
    public int read(byte[] bArr, int i10, int i11) {
        if (i11 == 0) {
            return 0;
        }
        if (this.f35475o == 0) {
            return -1;
        }
        k kVar = (k) AbstractC2240a.e(this.f35470j);
        k kVar2 = (k) AbstractC2240a.e(this.f35471k);
        try {
            if (this.f35474n >= this.f35480t) {
                x(kVar, true);
            }
            int i12 = ((g) AbstractC2240a.e(this.f35472l)).read(bArr, i10, i11);
            if (i12 == -1) {
                if (t()) {
                    long j10 = kVar2.f34938h;
                    if (j10 == -1 || this.f35473m < j10) {
                        y((String) N.i(kVar.f34939i));
                        return i12;
                    }
                }
                long j11 = this.f35475o;
                if (j11 <= 0) {
                    if (j11 == -1) {
                    }
                }
                o();
                x(kVar, false);
                return read(bArr, i10, i11);
            }
            if (s()) {
                this.f35479s += (long) i12;
            }
            long j12 = i12;
            this.f35474n += j12;
            this.f35473m += j12;
            long j13 = this.f35475o;
            if (j13 != -1) {
                this.f35475o = j13 - j12;
                return i12;
            }
            return i12;
        } catch (Throwable th) {
            q(th);
            throw th;
        }
    }

    private c(p243s0.a aVar, g gVar, g gVar2, f fVar, h hVar, int i10, H h10, int i11, b bVar) {
        this.f35461a = aVar;
        this.f35462b = gVar2;
        this.f35465e = hVar == null ? h.f35494a : hVar;
        this.f35466f = (i10 & 1) != 0;
        this.f35467g = (i10 & 2) != 0;
        this.f35468h = (i10 & 4) != 0;
        if (gVar != null) {
            this.f35464d = gVar;
            this.f35463c = fVar != null ? new B(gVar, fVar) : null;
        } else {
            this.f35464d = y.f35008a;
            this.f35463c = null;
        }
    }

    private void v() {
    }

    private void w(int i10) {
    }
}
