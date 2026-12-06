package C0;

import J0.B;
import J0.C0807y;
import J0.K;
import O0.l;
import O0.n;
import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import com.facebook.react.uimanager.ViewDefaults;
import com.google.common.collect.C;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p191o0.AbstractC2240a;
import p191o0.N;
import p230r0.u;

/* JADX INFO: loaded from: classes.dex */
public final class c implements k, l.b {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final k.a f930p = new k.a() { // from class: C0.b
        @Override // C0.k.a
        public final k a(B0.d dVar, O0.k kVar, j jVar) {
            return new c(dVar, kVar, jVar);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B0.d f931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j f932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final O0.k f933c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashMap f934d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final CopyOnWriteArrayList f935e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final double f936f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private K.a f937g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private l f938h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Handler f939i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private k.e f940j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private g f941k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Uri f942l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private f f943m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f944n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f945o;

    private class b implements k.b {
        private b() {
        }

        @Override // C0.k.b
        public boolean b(Uri uri, O0.k.c cVar, boolean z10) {
            C0020c c0020c;
            if (c.this.f943m == null) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                List list = ((g) N.i(c.this.f941k)).f1007e;
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    C0020c c0020c2 = (C0020c) c.this.f934d.get(((g.b) list.get(i11)).f1020a);
                    if (c0020c2 != null && jElapsedRealtime < c0020c2.f954h) {
                        i10++;
                    }
                }
                O0.k.b bVarA = c.this.f933c.a(new O0.k.a(1, 0, c.this.f941k.f1007e.size(), i10), cVar);
                if (bVarA != null && bVarA.f5331a == 2 && (c0020c = (C0020c) c.this.f934d.get(uri)) != null) {
                    c0020c.h(bVarA.f5332b);
                }
            }
            return false;
        }

        @Override // C0.k.b
        public void c() {
            c.this.f935e.remove(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C0.c$c, reason: collision with other inner class name */
    final class C0020c implements l.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Uri f947a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final l f948b = new l("DefaultHlsPlaylistTracker:MediaPlaylist");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final p230r0.g f949c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private f f950d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f951e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f952f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f953g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f954h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f955i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private IOException f956j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f957k;

        public C0020c(Uri uri) {
            this.f947a = uri;
            this.f949c = c.this.f931a.a(4);
        }

        public static /* synthetic */ void a(C0020c c0020c, Uri uri) {
            c0020c.f955i = false;
            c0020c.q(uri);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean h(long j10) {
            this.f954h = SystemClock.elapsedRealtime() + j10;
            return this.f947a.equals(c.this.f942l) && !c.this.N();
        }

        private Uri j() {
            f fVar = this.f950d;
            if (fVar != null) {
                f.C0021f c0021f = fVar.f981v;
                if (c0021f.f1000a != -9223372036854775807L || c0021f.f1004e) {
                    Uri.Builder builderBuildUpon = this.f947a.buildUpon();
                    f fVar2 = this.f950d;
                    if (fVar2.f981v.f1004e) {
                        builderBuildUpon.appendQueryParameter("_HLS_msn", String.valueOf(fVar2.f970k + ((long) fVar2.f977r.size())));
                        f fVar3 = this.f950d;
                        if (fVar3.f973n != -9223372036854775807L) {
                            List list = fVar3.f978s;
                            int size = list.size();
                            if (!list.isEmpty() && ((f.b) C.d(list)).f983m) {
                                size--;
                            }
                            builderBuildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                        }
                    }
                    f.C0021f c0021f2 = this.f950d.f981v;
                    if (c0021f2.f1000a != -9223372036854775807L) {
                        builderBuildUpon.appendQueryParameter("_HLS_skip", c0021f2.f1001b ? "v2" : "YES");
                    }
                    return builderBuildUpon.build();
                }
            }
            return this.f947a;
        }

        private void q(Uri uri) {
            n nVar = new n(this.f949c, uri, 4, c.this.f932b.a(c.this.f941k, this.f950d));
            c.this.f937g.s(new C0807y(nVar.f5357a, nVar.f5358b, this.f948b.n(nVar, this, c.this.f933c.b(nVar.f5359c))), nVar.f5359c);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void r(final Uri uri) {
            this.f954h = 0L;
            if (this.f955i || this.f948b.j() || this.f948b.i()) {
                return;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jElapsedRealtime >= this.f953g) {
                q(uri);
            } else {
                this.f955i = true;
                c.this.f939i.postDelayed(new Runnable() { // from class: C0.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        c.C0020c.a(this.f959a, uri);
                    }
                }, this.f953g - jElapsedRealtime);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void w(f fVar, C0807y c0807y) {
            boolean z10;
            long j10;
            f fVar2 = this.f950d;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.f951e = jElapsedRealtime;
            f fVarH = c.this.H(fVar2, fVar);
            this.f950d = fVarH;
            IOException dVar = null;
            if (fVarH != fVar2) {
                this.f956j = null;
                this.f952f = jElapsedRealtime;
                c.this.T(this.f947a, fVarH);
            } else if (!fVarH.f974o) {
                long size = fVar.f970k + ((long) fVar.f977r.size());
                f fVar3 = this.f950d;
                if (size < fVar3.f970k) {
                    dVar = new k.c(this.f947a);
                    z10 = true;
                } else {
                    z10 = false;
                    if (jElapsedRealtime - this.f952f > N.A1(fVar3.f972m) * c.this.f936f) {
                        dVar = new k.d(this.f947a);
                    }
                }
                if (dVar != null) {
                    this.f956j = dVar;
                    c.this.P(this.f947a, new O0.k.c(c0807y, new B(4), dVar, 1), z10);
                }
            }
            f fVar4 = this.f950d;
            if (fVar4.f981v.f1004e) {
                j10 = 0;
            } else {
                j10 = fVar4 != fVar2 ? fVar4.f972m : fVar4.f972m / 2;
            }
            this.f953g = (jElapsedRealtime + N.A1(j10)) - c0807y.f4109f;
            if (this.f950d.f974o) {
                return;
            }
            if (this.f947a.equals(c.this.f942l) || this.f957k) {
                r(j());
            }
        }

        public f k() {
            return this.f950d;
        }

        public boolean l() {
            return this.f957k;
        }

        public boolean n() {
            int i10;
            if (this.f950d == null) {
                return false;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long jMax = Math.max(30000L, N.A1(this.f950d.f980u));
            f fVar = this.f950d;
            return fVar.f974o || (i10 = fVar.f963d) == 2 || i10 == 1 || this.f951e + jMax > jElapsedRealtime;
        }

        public void p(boolean z10) {
            r(z10 ? j() : this.f947a);
        }

        public void s() throws IOException {
            this.f948b.c();
            IOException iOException = this.f956j;
            if (iOException != null) {
                throw iOException;
            }
        }

        @Override // O0.l.b
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public void i(n nVar, long j10, long j11, boolean z10) {
            C0807y c0807y = new C0807y(nVar.f5357a, nVar.f5358b, nVar.e(), nVar.c(), j10, j11, nVar.a());
            c.this.f933c.c(nVar.f5357a);
            c.this.f937g.j(c0807y, 4);
        }

        @Override // O0.l.b
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public void m(n nVar, long j10, long j11) {
            h hVar = (h) nVar.d();
            C0807y c0807y = new C0807y(nVar.f5357a, nVar.f5358b, nVar.e(), nVar.c(), j10, j11, nVar.a());
            if (hVar instanceof f) {
                w((f) hVar, c0807y);
                c.this.f937g.m(c0807y, 4);
            } else {
                this.f956j = p152l0.C.c("Loaded playlist has unexpected type.", null);
                c.this.f937g.q(c0807y, 4, this.f956j, true);
            }
            c.this.f933c.c(nVar.f5357a);
        }

        @Override // O0.l.b
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public l.c o(n nVar, long j10, long j11, IOException iOException, int i10) {
            l.c cVarH;
            C0807y c0807y = new C0807y(nVar.f5357a, nVar.f5358b, nVar.e(), nVar.c(), j10, j11, nVar.a());
            boolean z10 = iOException instanceof i.a;
            if ((nVar.e().getQueryParameter("_HLS_msn") != null) || z10) {
                int i11 = iOException instanceof u ? ((u) iOException).f35000d : ViewDefaults.NUMBER_OF_LINES;
                if (z10 || i11 == 400 || i11 == 503) {
                    this.f953g = SystemClock.elapsedRealtime();
                    p(false);
                    ((K.a) N.i(c.this.f937g)).q(c0807y, nVar.f5359c, iOException, true);
                    return l.f5339f;
                }
            }
            O0.k.c cVar = new O0.k.c(c0807y, new B(nVar.f5359c), iOException, i10);
            if (c.this.P(this.f947a, cVar, false)) {
                long jD = c.this.f933c.d(cVar);
                cVarH = jD != -9223372036854775807L ? l.h(false, jD) : l.f5340g;
            } else {
                cVarH = l.f5339f;
            }
            boolean zC = cVarH.c();
            c.this.f937g.q(c0807y, nVar.f5359c, iOException, !zC);
            if (!zC) {
                c.this.f933c.c(nVar.f5357a);
            }
            return cVarH;
        }

        public void x() {
            this.f948b.l();
        }

        public void y(boolean z10) {
            this.f957k = z10;
        }
    }

    public c(B0.d dVar, O0.k kVar, j jVar) {
        this(dVar, kVar, jVar, 3.5d);
    }

    private void F(List list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Uri uri = (Uri) list.get(i10);
            this.f934d.put(uri, new C0020c(uri));
        }
    }

    private static f.d G(f fVar, f fVar2) {
        int i10 = (int) (fVar2.f970k - fVar.f970k);
        List list = fVar.f977r;
        if (i10 < list.size()) {
            return (f.d) list.get(i10);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public f H(f fVar, f fVar2) {
        if (fVar2.f(fVar)) {
            return fVar2.c(J(fVar, fVar2), I(fVar, fVar2));
        }
        return fVar2.f974o ? fVar.d() : fVar;
    }

    private int I(f fVar, f fVar2) {
        f.d dVarG;
        if (fVar2.f968i) {
            return fVar2.f969j;
        }
        f fVar3 = this.f943m;
        return (fVar == null || (dVarG = G(fVar, fVar2)) == null) ? fVar3 != null ? fVar3.f969j : 0 : (fVar.f969j + dVarG.f992d) - ((f.d) fVar2.f977r.get(0)).f992d;
    }

    private long J(f fVar, f fVar2) {
        if (fVar2.f975p) {
            return fVar2.f967h;
        }
        f fVar3 = this.f943m;
        long j10 = fVar3 != null ? fVar3.f967h : 0L;
        if (fVar != null) {
            int size = fVar.f977r.size();
            f.d dVarG = G(fVar, fVar2);
            if (dVarG != null) {
                return fVar.f967h + dVarG.f993e;
            }
            if (size == fVar2.f970k - fVar.f970k) {
                return fVar.e();
            }
        }
        return j10;
    }

    private Uri K(Uri uri) {
        f.c cVar;
        f fVar = this.f943m;
        if (fVar == null || !fVar.f981v.f1004e || (cVar = (f.c) fVar.f979t.get(uri)) == null) {
            return uri;
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.appendQueryParameter("_HLS_msn", String.valueOf(cVar.f985b));
        int i10 = cVar.f986c;
        if (i10 != -1) {
            builderBuildUpon.appendQueryParameter("_HLS_part", String.valueOf(i10));
        }
        return builderBuildUpon.build();
    }

    private boolean L(Uri uri) {
        List list = this.f941k.f1007e;
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (uri.equals(((g.b) list.get(i10)).f1020a)) {
                return true;
            }
        }
        return false;
    }

    private void M(Uri uri) {
        C0020c c0020c = (C0020c) this.f934d.get(uri);
        f fVarK = c0020c.k();
        if (c0020c.l()) {
            return;
        }
        c0020c.y(true);
        if (fVarK == null || fVarK.f974o) {
            return;
        }
        c0020c.p(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean N() {
        List list = this.f941k.f1007e;
        int size = list.size();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        for (int i10 = 0; i10 < size; i10++) {
            C0020c c0020c = (C0020c) AbstractC2240a.e((C0020c) this.f934d.get(((g.b) list.get(i10)).f1020a));
            if (jElapsedRealtime > c0020c.f954h) {
                Uri uri = c0020c.f947a;
                this.f942l = uri;
                c0020c.r(K(uri));
                return true;
            }
        }
        return false;
    }

    private void O(Uri uri) {
        if (uri.equals(this.f942l) || !L(uri)) {
            return;
        }
        f fVar = this.f943m;
        if (fVar == null || !fVar.f974o) {
            this.f942l = uri;
            C0020c c0020c = (C0020c) this.f934d.get(uri);
            f fVar2 = c0020c.f950d;
            if (fVar2 == null || !fVar2.f974o) {
                c0020c.r(K(uri));
            } else {
                this.f943m = fVar2;
                this.f940j.a(fVar2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean P(Uri uri, O0.k.c cVar, boolean z10) {
        Iterator it = this.f935e.iterator();
        boolean z11 = false;
        while (it.hasNext()) {
            z11 |= !((k.b) it.next()).b(uri, cVar, z10);
        }
        return z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T(Uri uri, f fVar) {
        if (uri.equals(this.f942l)) {
            if (this.f943m == null) {
                this.f944n = !fVar.f974o;
                this.f945o = fVar.f967h;
            }
            this.f943m = fVar;
            this.f940j.a(fVar);
        }
        Iterator it = this.f935e.iterator();
        while (it.hasNext()) {
            ((k.b) it.next()).c();
        }
    }

    @Override // O0.l.b
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public void i(n nVar, long j10, long j11, boolean z10) {
        C0807y c0807y = new C0807y(nVar.f5357a, nVar.f5358b, nVar.e(), nVar.c(), j10, j11, nVar.a());
        this.f933c.c(nVar.f5357a);
        this.f937g.j(c0807y, 4);
    }

    @Override // O0.l.b
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public void m(n nVar, long j10, long j11) {
        h hVar = (h) nVar.d();
        boolean z10 = hVar instanceof f;
        g gVarE = z10 ? g.e(hVar.f1026a) : (g) hVar;
        this.f941k = gVarE;
        this.f942l = ((g.b) gVarE.f1007e.get(0)).f1020a;
        this.f935e.add(new b());
        F(gVarE.f1006d);
        C0807y c0807y = new C0807y(nVar.f5357a, nVar.f5358b, nVar.e(), nVar.c(), j10, j11, nVar.a());
        C0020c c0020c = (C0020c) this.f934d.get(this.f942l);
        if (z10) {
            c0020c.w((f) hVar, c0807y);
        } else {
            c0020c.p(false);
        }
        this.f933c.c(nVar.f5357a);
        this.f937g.m(c0807y, 4);
    }

    @Override // O0.l.b
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public l.c o(n nVar, long j10, long j11, IOException iOException, int i10) {
        C0807y c0807y = new C0807y(nVar.f5357a, nVar.f5358b, nVar.e(), nVar.c(), j10, j11, nVar.a());
        long jD = this.f933c.d(new O0.k.c(c0807y, new B(nVar.f5359c), iOException, i10));
        boolean z10 = jD == -9223372036854775807L;
        this.f937g.q(c0807y, nVar.f5359c, iOException, z10);
        if (z10) {
            this.f933c.c(nVar.f5357a);
        }
        return z10 ? l.f5340g : l.h(false, jD);
    }

    @Override // C0.k
    public void a(Uri uri) {
        C0020c c0020c = (C0020c) this.f934d.get(uri);
        if (c0020c != null) {
            c0020c.y(false);
        }
    }

    @Override // C0.k
    public void b(Uri uri) throws IOException {
        ((C0020c) this.f934d.get(uri)).s();
    }

    @Override // C0.k
    public void c(k.b bVar) {
        AbstractC2240a.e(bVar);
        this.f935e.add(bVar);
    }

    @Override // C0.k
    public long d() {
        return this.f945o;
    }

    @Override // C0.k
    public g e() {
        return this.f941k;
    }

    @Override // C0.k
    public void f(Uri uri) {
        ((C0020c) this.f934d.get(uri)).p(true);
    }

    @Override // C0.k
    public void g(k.b bVar) {
        this.f935e.remove(bVar);
    }

    @Override // C0.k
    public boolean h(Uri uri) {
        return ((C0020c) this.f934d.get(uri)).n();
    }

    @Override // C0.k
    public boolean j() {
        return this.f944n;
    }

    @Override // C0.k
    public boolean k(Uri uri, long j10) {
        C0020c c0020c = (C0020c) this.f934d.get(uri);
        if (c0020c != null) {
            return !c0020c.h(j10);
        }
        return false;
    }

    @Override // C0.k
    public void l() throws IOException {
        l lVar = this.f938h;
        if (lVar != null) {
            lVar.c();
        }
        Uri uri = this.f942l;
        if (uri != null) {
            b(uri);
        }
    }

    @Override // C0.k
    public void n(Uri uri, K.a aVar, k.e eVar) {
        this.f939i = N.A();
        this.f937g = aVar;
        this.f940j = eVar;
        n nVar = new n(this.f931a.a(4), uri, 4, this.f932b.b());
        AbstractC2240a.g(this.f938h == null);
        l lVar = new l("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        this.f938h = lVar;
        aVar.s(new C0807y(nVar.f5357a, nVar.f5358b, lVar.n(nVar, this, this.f933c.b(nVar.f5359c))), nVar.f5359c);
    }

    @Override // C0.k
    public f p(Uri uri, boolean z10) {
        f fVarK = ((C0020c) this.f934d.get(uri)).k();
        if (fVarK != null && z10) {
            O(uri);
            M(uri);
        }
        return fVarK;
    }

    @Override // C0.k
    public void stop() {
        this.f942l = null;
        this.f943m = null;
        this.f941k = null;
        this.f945o = -9223372036854775807L;
        this.f938h.l();
        this.f938h = null;
        Iterator it = this.f934d.values().iterator();
        while (it.hasNext()) {
            ((C0020c) it.next()).x();
        }
        this.f939i.removeCallbacksAndMessages(null);
        this.f939i = null;
        this.f934d.clear();
    }

    public c(B0.d dVar, O0.k kVar, j jVar, double d10) {
        this.f931a = dVar;
        this.f932b = jVar;
        this.f933c = kVar;
        this.f936f = d10;
        this.f935e = new CopyOnWriteArrayList();
        this.f934d = new HashMap();
        this.f945o = -9223372036854775807L;
    }
}
