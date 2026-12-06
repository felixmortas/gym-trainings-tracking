package androidx.media3.exoplayer.dash;

import A0.C0680l;
import A0.u;
import A0.w;
import J0.AbstractC0784a;
import J0.B;
import J0.C0794k;
import J0.C0807y;
import J0.D;
import J0.InterfaceC0793j;
import J0.K;
import J0.L;
import O0.j;
import O0.k;
import O0.l;
import O0.m;
import O0.n;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import com.revenuecat.purchases.common.networking.HTTPTimeoutManager;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.RoundingMode;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p152l0.x;
import p152l0.y;
import p191o0.AbstractC2240a;
import p191o0.N;
import p191o0.q;
import p205p1.s;
import p230r0.C;
import p334z0.o;

/* JADX INFO: loaded from: classes.dex */
public final class DashMediaSource extends AbstractC0784a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private p230r0.g f14505A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private l f14506B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private C f14507C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private IOException f14508D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private Handler f14509E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private x.g f14510F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private Uri f14511G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private Uri f14512H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private p334z0.c f14513I;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private boolean f14514Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private long f14515R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private long f14516S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private long f14517T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private int f14518U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private long f14519V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private int f14520W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private x f14521X;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f14522h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final r0.g.a f14523i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final androidx.media3.exoplayer.dash.a.InterfaceC0268a f14524j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final InterfaceC0793j f14525k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final O0.e f14526l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final u f14527m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final k f14528n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final p321y0.b f14529o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final long f14530p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final long f14531q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final K.a f14532r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final n.a f14533s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final e f14534t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Object f14535u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final SparseArray f14536v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Runnable f14537w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Runnable f14538x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final androidx.media3.exoplayer.dash.f.b f14539y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final m f14540z;

    public static final class Factory implements L {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final /* synthetic */ int f14541l = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final androidx.media3.exoplayer.dash.a.InterfaceC0268a f14542c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final r0.g.a f14543d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private O0.e.a f14544e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private w f14545f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private InterfaceC0793j f14546g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private k f14547h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f14548i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f14549j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private n.a f14550k;

        public Factory(r0.g.a aVar) {
            this(new androidx.media3.exoplayer.dash.d.a(aVar), aVar);
        }

        @Override // J0.D.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public DashMediaSource c(x xVar) {
            AbstractC2240a.e(xVar.f31494b);
            n.a dVar = this.f14550k;
            if (dVar == null) {
                dVar = new p334z0.d();
            }
            List list = xVar.f31494b.f31591e;
            n.a bVar = !list.isEmpty() ? new G0.b(dVar, list) : dVar;
            O0.e.a aVar = this.f14544e;
            return new DashMediaSource(xVar, null, this.f14543d, bVar, this.f14542c, this.f14546g, aVar == null ? null : aVar.a(xVar), this.f14545f.a(xVar), this.f14547h, this.f14548i, this.f14549j, null);
        }

        @Override // J0.D.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Factory b(boolean z10) {
            this.f14542c.b(z10);
            return this;
        }

        @Override // J0.D.a
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Factory e(O0.e.a aVar) {
            this.f14544e = (O0.e.a) AbstractC2240a.e(aVar);
            return this;
        }

        @Override // J0.D.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Factory f(w wVar) {
            this.f14545f = (w) AbstractC2240a.f(wVar, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // J0.D.a
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Factory d(k kVar) {
            this.f14547h = (k) AbstractC2240a.f(kVar, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // J0.D.a
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public Factory a(s.a aVar) {
            this.f14542c.a((s.a) AbstractC2240a.e(aVar));
            return this;
        }

        public Factory(androidx.media3.exoplayer.dash.a.InterfaceC0268a interfaceC0268a, r0.g.a aVar) {
            this.f14542c = (androidx.media3.exoplayer.dash.a.InterfaceC0268a) AbstractC2240a.e(interfaceC0268a);
            this.f14543d = aVar;
            this.f14545f = new C0680l();
            this.f14547h = new j();
            this.f14548i = 30000L;
            this.f14549j = 5000000L;
            this.f14546g = new C0794k();
            b(true);
        }
    }

    class a implements P0.b.InterfaceC0118b {
        a() {
        }

        @Override // P0.b.InterfaceC0118b
        public void a() {
            DashMediaSource.this.a0(P0.b.h());
        }

        @Override // P0.b.InterfaceC0118b
        public void b(IOException iOException) {
            DashMediaSource.this.Z(iOException);
        }
    }

    private static final class b extends p152l0.K {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final long f14552e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f14553f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final long f14554g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final int f14555h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final long f14556i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final long f14557j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final long f14558k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final p334z0.c f14559l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final x f14560m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final x.g f14561n;

        public b(long j10, long j11, long j12, int i10, long j13, long j14, long j15, p334z0.c cVar, x xVar, x.g gVar) {
            AbstractC2240a.g(cVar.f38972d == (gVar != null));
            this.f14552e = j10;
            this.f14553f = j11;
            this.f14554g = j12;
            this.f14555h = i10;
            this.f14556i = j13;
            this.f14557j = j14;
            this.f14558k = j15;
            this.f14559l = cVar;
            this.f14560m = xVar;
            this.f14561n = gVar;
        }

        private long s(long j10) {
            p321y0.f fVarL;
            long j11 = this.f14558k;
            if (!t(this.f14559l)) {
                return j11;
            }
            if (j10 > 0) {
                j11 += j10;
                if (j11 > this.f14557j) {
                    return -9223372036854775807L;
                }
            }
            long j12 = this.f14556i + j11;
            long jG = this.f14559l.g(0);
            int i10 = 0;
            while (i10 < this.f14559l.e() - 1 && j12 >= jG) {
                j12 -= jG;
                i10++;
                jG = this.f14559l.g(i10);
            }
            p334z0.g gVarD = this.f14559l.d(i10);
            int iA = gVarD.a(2);
            return (iA == -1 || (fVarL = ((p334z0.j) ((p334z0.a) gVarD.f39006c.get(iA)).f38961c.get(0)).l()) == null || fVarL.g(jG) == 0) ? j11 : (j11 + fVarL.c(fVarL.f(j12, jG))) - j12;
        }

        private static boolean t(p334z0.c cVar) {
            return cVar.f38972d && cVar.f38973e != -9223372036854775807L && cVar.f38970b == -9223372036854775807L;
        }

        @Override // p152l0.K
        public int b(Object obj) {
            int iIntValue;
            if ((obj instanceof Integer) && (iIntValue = ((Integer) obj).intValue() - this.f14555h) >= 0 && iIntValue < i()) {
                return iIntValue;
            }
            return -1;
        }

        @Override // p152l0.K
        public l0.K.b g(int i10, l0.K.b bVar, boolean z10) {
            AbstractC2240a.c(i10, 0, i());
            return bVar.t(z10 ? this.f14559l.d(i10).f39004a : null, z10 ? Integer.valueOf(this.f14555h + i10) : null, 0, this.f14559l.g(i10), N.U0(this.f14559l.d(i10).f39005b - this.f14559l.d(0).f39005b) - this.f14556i);
        }

        @Override // p152l0.K
        public int i() {
            return this.f14559l.e();
        }

        @Override // p152l0.K
        public Object m(int i10) {
            AbstractC2240a.c(i10, 0, i());
            return Integer.valueOf(this.f14555h + i10);
        }

        @Override // p152l0.K
        public l0.K.c o(int i10, l0.K.c cVar, long j10) {
            AbstractC2240a.c(i10, 0, 1);
            long jS = s(j10);
            Object obj = l0.K.c.f31094q;
            x xVar = this.f14560m;
            p334z0.c cVar2 = this.f14559l;
            return cVar.g(obj, xVar, cVar2, this.f14552e, this.f14553f, this.f14554g, true, t(cVar2), this.f14561n, jS, this.f14557j, 0, i() - 1, this.f14556i);
        }

        @Override // p152l0.K
        public int p() {
            return 1;
        }
    }

    private final class c implements androidx.media3.exoplayer.dash.f.b {
        private c() {
        }

        @Override // androidx.media3.exoplayer.dash.f.b
        public void a(long j10) {
            DashMediaSource.this.S(j10);
        }

        @Override // androidx.media3.exoplayer.dash.f.b
        public void b() {
            DashMediaSource.this.T();
        }

        /* synthetic */ c(DashMediaSource dashMediaSource, a aVar) {
            this();
        }
    }

    static final class d implements n.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Pattern f14563a = Pattern.compile("(.+?)(Z|((\\+|-|−)(\\d\\d)(:?(\\d\\d))?))");

        d() {
        }

        @Override // O0.n.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Long a(Uri uri, InputStream inputStream) throws IOException {
            String line = new BufferedReader(new InputStreamReader(inputStream, K6.d.f4284c)).readLine();
            try {
                Matcher matcher = f14563a.matcher(line);
                if (!matcher.matches()) {
                    throw p152l0.C.c("Couldn't parse timestamp: " + line, null);
                }
                String strGroup = matcher.group(1);
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                long time = simpleDateFormat.parse(strGroup).getTime();
                if (!"Z".equals(matcher.group(2))) {
                    long j10 = "+".equals(matcher.group(4)) ? 1L : -1L;
                    long j11 = Long.parseLong(matcher.group(5));
                    String strGroup2 = matcher.group(7);
                    time -= j10 * (((j11 * 60) + (TextUtils.isEmpty(strGroup2) ? 0L : Long.parseLong(strGroup2))) * 60000);
                }
                return Long.valueOf(time);
            } catch (ParseException e10) {
                throw p152l0.C.c(null, e10);
            }
        }
    }

    private final class e implements l.b {
        private e() {
        }

        @Override // O0.l.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void i(n nVar, long j10, long j11, boolean z10) {
            DashMediaSource.this.U(nVar, j10, j11);
        }

        @Override // O0.l.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void m(n nVar, long j10, long j11) {
            DashMediaSource.this.V(nVar, j10, j11);
        }

        @Override // O0.l.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public l.c o(n nVar, long j10, long j11, IOException iOException, int i10) {
            return DashMediaSource.this.W(nVar, j10, j11, iOException, i10);
        }

        /* synthetic */ e(DashMediaSource dashMediaSource, a aVar) {
            this();
        }
    }

    final class f implements m {
        f() {
        }

        private void a() throws IOException {
            if (DashMediaSource.this.f14508D != null) {
                throw DashMediaSource.this.f14508D;
            }
        }

        @Override // O0.m
        public void c() throws IOException {
            DashMediaSource.this.f14506B.c();
            a();
        }
    }

    private final class g implements l.b {
        private g() {
        }

        @Override // O0.l.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void i(n nVar, long j10, long j11, boolean z10) {
            DashMediaSource.this.U(nVar, j10, j11);
        }

        @Override // O0.l.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void m(n nVar, long j10, long j11) {
            DashMediaSource.this.X(nVar, j10, j11);
        }

        @Override // O0.l.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public l.c o(n nVar, long j10, long j11, IOException iOException, int i10) {
            return DashMediaSource.this.Y(nVar, j10, j11, iOException);
        }

        /* synthetic */ g(DashMediaSource dashMediaSource, a aVar) {
            this();
        }
    }

    private static final class h implements n.a {
        private h() {
        }

        @Override // O0.n.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Long a(Uri uri, InputStream inputStream) {
            return Long.valueOf(N.b1(new BufferedReader(new InputStreamReader(inputStream)).readLine()));
        }

        /* synthetic */ h(a aVar) {
            this();
        }
    }

    static {
        y.a("media3.exoplayer.dash");
    }

    /* synthetic */ DashMediaSource(x xVar, p334z0.c cVar, r0.g.a aVar, n.a aVar2, androidx.media3.exoplayer.dash.a.InterfaceC0268a interfaceC0268a, InterfaceC0793j interfaceC0793j, O0.e eVar, u uVar, k kVar, long j10, long j11, a aVar3) {
        this(xVar, cVar, aVar, aVar2, interfaceC0268a, interfaceC0793j, eVar, uVar, kVar, j10, j11);
    }

    private static long L(p334z0.g gVar, long j10, long j11) {
        long jU0 = N.U0(gVar.f39005b);
        boolean zP = P(gVar);
        long jMin = Long.MAX_VALUE;
        for (int i10 = 0; i10 < gVar.f39006c.size(); i10++) {
            p334z0.a aVar = (p334z0.a) gVar.f39006c.get(i10);
            List list = aVar.f38961c;
            int i11 = aVar.f38960b;
            boolean z10 = (i11 == 1 || i11 == 2) ? false : true;
            if ((!zP || !z10) && !list.isEmpty()) {
                p321y0.f fVarL = ((p334z0.j) list.get(0)).l();
                if (fVarL == null) {
                    return jU0 + j10;
                }
                long j12 = fVarL.j(j10, j11);
                if (j12 == 0) {
                    return jU0;
                }
                long jB = (fVarL.b(j10, j11) + j12) - 1;
                jMin = Math.min(jMin, fVarL.a(jB, j10) + fVarL.c(jB) + jU0);
            }
        }
        return jMin;
    }

    private static long M(p334z0.g gVar, long j10, long j11) {
        long jU0 = N.U0(gVar.f39005b);
        boolean zP = P(gVar);
        long jMax = jU0;
        for (int i10 = 0; i10 < gVar.f39006c.size(); i10++) {
            p334z0.a aVar = (p334z0.a) gVar.f39006c.get(i10);
            List list = aVar.f38961c;
            int i11 = aVar.f38960b;
            boolean z10 = (i11 == 1 || i11 == 2) ? false : true;
            if ((!zP || !z10) && !list.isEmpty()) {
                p321y0.f fVarL = ((p334z0.j) list.get(0)).l();
                if (fVarL == null || fVarL.j(j10, j11) == 0) {
                    return jU0;
                }
                jMax = Math.max(jMax, fVarL.c(fVarL.b(j10, j11)) + jU0);
            }
        }
        return jMax;
    }

    private static long N(p334z0.c cVar, long j10) {
        p321y0.f fVarL;
        int iE = cVar.e() - 1;
        p334z0.g gVarD = cVar.d(iE);
        long jU0 = N.U0(gVarD.f39005b);
        long jG = cVar.g(iE);
        long jU1 = N.U0(j10);
        long jU2 = N.U0(cVar.f38969a);
        long jU3 = N.U0(HTTPTimeoutManager.SUPPORTED_FALLBACK_TIMEOUT_MS);
        for (int i10 = 0; i10 < gVarD.f39006c.size(); i10++) {
            List list = ((p334z0.a) gVarD.f39006c.get(i10)).f38961c;
            if (!list.isEmpty() && (fVarL = ((p334z0.j) list.get(0)).l()) != null) {
                long jD = ((jU2 + jU0) + fVarL.d(jG, jU1)) - jU1;
                if (jD < jU3 - 100000 || (jD > jU3 && jD < jU3 + 100000)) {
                    jU3 = jD;
                }
            }
        }
        return M6.e.b(jU3, 1000L, RoundingMode.CEILING);
    }

    private long O() {
        return Math.min((this.f14518U - 1) * 1000, 5000);
    }

    private static boolean P(p334z0.g gVar) {
        for (int i10 = 0; i10 < gVar.f39006c.size(); i10++) {
            int i11 = ((p334z0.a) gVar.f39006c.get(i10)).f38960b;
            if (i11 == 1 || i11 == 2) {
                return true;
            }
        }
        return false;
    }

    private static boolean Q(p334z0.g gVar) {
        for (int i10 = 0; i10 < gVar.f39006c.size(); i10++) {
            p321y0.f fVarL = ((p334z0.j) ((p334z0.a) gVar.f39006c.get(i10)).f38961c.get(0)).l();
            if (fVarL == null || fVarL.h()) {
                return true;
            }
        }
        return false;
    }

    private void R() {
        P0.b.j(this.f14506B, new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z(IOException iOException) {
        q.d("DashMediaSource", "Failed to resolve time offset.", iOException);
        this.f14517T = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        b0(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0(long j10) {
        this.f14517T = j10;
        b0(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b0(boolean z10) {
        long j10;
        long j11;
        long j12;
        for (int i10 = 0; i10 < this.f14536v.size(); i10++) {
            int iKeyAt = this.f14536v.keyAt(i10);
            if (iKeyAt >= this.f14520W) {
                ((androidx.media3.exoplayer.dash.c) this.f14536v.valueAt(i10)).O(this.f14513I, iKeyAt - this.f14520W);
            }
        }
        p334z0.g gVarD = this.f14513I.d(0);
        int iE = this.f14513I.e() - 1;
        p334z0.g gVarD2 = this.f14513I.d(iE);
        long jG = this.f14513I.g(iE);
        long jU0 = N.U0(N.k0(this.f14517T));
        long jM = M(gVarD, this.f14513I.g(0), jU0);
        long jL = L(gVarD2, jG, jU0);
        boolean z11 = this.f14513I.f38972d && !Q(gVarD2);
        if (z11) {
            long j13 = this.f14513I.f38974f;
            if (j13 != -9223372036854775807L) {
                jM = Math.max(jM, jL - N.U0(j13));
            }
        }
        long j14 = jL - jM;
        p334z0.c cVar = this.f14513I;
        if (cVar.f38972d) {
            AbstractC2240a.g(cVar.f38969a != -9223372036854775807L);
            long jU1 = (jU0 - N.U0(this.f14513I.f38969a)) - jM;
            i0(jU1, j14);
            long jA1 = this.f14513I.f38969a + N.A1(jM);
            long jU2 = jU1 - N.U0(this.f14510F.f31569a);
            j10 = 0;
            long jMin = Math.min(this.f14531q, j14 / 2);
            j11 = jA1;
            j12 = jU2 < jMin ? jMin : jU2;
        } else {
            j10 = 0;
            j11 = -9223372036854775807L;
            j12 = 0;
        }
        long jU3 = jM - N.U0(gVarD.f39005b);
        p334z0.c cVar2 = this.f14513I;
        D(new b(cVar2.f38969a, j11, this.f14517T, this.f14520W, jU3, j14, j12, cVar2, e(), this.f14513I.f38972d ? this.f14510F : null));
        if (this.f14522h) {
            return;
        }
        this.f14509E.removeCallbacks(this.f14538x);
        if (z11) {
            this.f14509E.postDelayed(this.f14538x, N(this.f14513I, N.k0(this.f14517T)));
        }
        if (this.f14514Q) {
            h0();
            return;
        }
        if (z10) {
            p334z0.c cVar3 = this.f14513I;
            if (cVar3.f38972d) {
                long j15 = cVar3.f38973e;
                if (j15 != -9223372036854775807L) {
                    if (j15 == j10) {
                        j15 = HTTPTimeoutManager.SUPPORTED_FALLBACK_TIMEOUT_MS;
                    }
                    f0(Math.max(j10, (this.f14515R + j15) - SystemClock.elapsedRealtime()));
                }
            }
        }
    }

    private void c0(o oVar) {
        String str = oVar.f39058a;
        if (N.c(str, "urn:mpeg:dash:utc:direct:2014") || N.c(str, "urn:mpeg:dash:utc:direct:2012")) {
            d0(oVar);
            return;
        }
        if (N.c(str, "urn:mpeg:dash:utc:http-iso:2014") || N.c(str, "urn:mpeg:dash:utc:http-iso:2012")) {
            e0(oVar, new d());
            return;
        }
        if (N.c(str, "urn:mpeg:dash:utc:http-xsdate:2014") || N.c(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
            e0(oVar, new h(null));
        } else if (N.c(str, "urn:mpeg:dash:utc:ntp:2014") || N.c(str, "urn:mpeg:dash:utc:ntp:2012")) {
            R();
        } else {
            Z(new IOException("Unsupported UTC timing scheme"));
        }
    }

    private void d0(o oVar) {
        try {
            a0(N.b1(oVar.f39059b) - this.f14516S);
        } catch (p152l0.C e10) {
            Z(e10);
        }
    }

    private void e0(o oVar, n.a aVar) {
        g0(new n(this.f14505A, Uri.parse(oVar.f39059b), 5, aVar), new g(this, null), 1);
    }

    private void f0(long j10) {
        this.f14509E.postDelayed(this.f14537w, j10);
    }

    private void g0(n nVar, l.b bVar, int i10) {
        this.f14532r.s(new C0807y(nVar.f5357a, nVar.f5358b, this.f14506B.n(nVar, bVar, i10)), nVar.f5359c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h0() {
        Uri uri;
        this.f14509E.removeCallbacks(this.f14537w);
        if (this.f14506B.i()) {
            return;
        }
        if (this.f14506B.j()) {
            this.f14514Q = true;
            return;
        }
        synchronized (this.f14535u) {
            uri = this.f14511G;
        }
        this.f14514Q = false;
        g0(new n(this.f14505A, uri, 4, this.f14533s), this.f14534t, this.f14528n.b(4));
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003b  */
    /* JADX WARN: Code duplicated, block: B:19:0x0048  */
    /* JADX WARN: Code duplicated, block: B:22:0x0054  */
    /* JADX WARN: Code duplicated, block: B:24:0x005a  */
    /* JADX WARN: Code duplicated, block: B:26:0x0060  */
    /* JADX WARN: Code duplicated, block: B:28:0x0066  */
    /* JADX WARN: Code duplicated, block: B:31:0x006f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0072  */
    /* JADX WARN: Code duplicated, block: B:36:0x007d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0083  */
    /* JADX WARN: Code duplicated, block: B:40:0x0089  */
    /* JADX WARN: Code duplicated, block: B:41:0x008b  */
    /* JADX WARN: Code duplicated, block: B:44:0x0092  */
    /* JADX WARN: Code duplicated, block: B:47:0x0098  */
    /* JADX WARN: Code duplicated, block: B:50:0x009d  */
    /* JADX WARN: Code duplicated, block: B:54:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00dc  */
    private void i0(long j10, long j11) {
        long j12;
        long jMin;
        long jA1;
        long j13;
        long jQ;
        long j14;
        p334z0.l lVar;
        long j15;
        long j16;
        long j17;
        long jQ2;
        float f10;
        float f11;
        p334z0.l lVar2;
        p334z0.l lVar3;
        p334z0.l lVar4;
        p334z0.c cVar;
        p334z0.l lVar5;
        long j18;
        x.g gVar = e().f31496d;
        long jA2 = N.A1(j10);
        long j19 = gVar.f31571c;
        if (j19 == -9223372036854775807L) {
            p334z0.l lVar6 = this.f14513I.f38978j;
            if (lVar6 != null) {
                long j20 = lVar6.f39051c;
                if (j20 != -9223372036854775807L) {
                    jMin = Math.min(jA2, j20);
                }
                jA1 = N.A1(j10 - j11);
                if (jA1 < 0 && j12 > 0) {
                    jA1 = 0;
                }
                j13 = this.f14513I.f38971c;
                if (j13 != -9223372036854775807L) {
                    jA1 = Math.min(jA1 + j13, jA2);
                }
                jQ = jA1;
                j14 = gVar.f31570b;
                if (j14 != -9223372036854775807L) {
                    jQ = N.q(j14, jQ, jA2);
                } else {
                    lVar = this.f14513I.f38978j;
                    if (lVar != null) {
                        j15 = lVar.f39050b;
                        if (j15 != -9223372036854775807L) {
                            jQ = N.q(j15, jQ, jA2);
                        }
                    }
                }
                j16 = jQ;
                if (j16 > j12) {
                    j17 = j16;
                } else {
                    j17 = j12;
                }
                jQ2 = this.f14510F.f31569a;
                if (jQ2 == -9223372036854775807L) {
                    cVar = this.f14513I;
                    lVar5 = cVar.f38978j;
                    if (lVar5 != null) {
                        j18 = lVar5.f39049a;
                        if (j18 != -9223372036854775807L) {
                            jQ2 = j18;
                        } else {
                            jQ2 = cVar.f38975g;
                            if (jQ2 == -9223372036854775807L) {
                                jQ2 = this.f14530p;
                            }
                        }
                    } else {
                        jQ2 = cVar.f38975g;
                        if (jQ2 == -9223372036854775807L) {
                            jQ2 = this.f14530p;
                        }
                    }
                }
                if (jQ2 < j16) {
                    jQ2 = j16;
                }
                if (jQ2 > j17) {
                    jQ2 = N.q(N.A1(j10 - Math.min(this.f14531q, j11 / 2)), j16, j17);
                }
                long j21 = j17;
                f10 = gVar.f31572d;
                if (f10 == -3.4028235E38f) {
                    lVar4 = this.f14513I.f38978j;
                    if (lVar4 != null) {
                        f10 = lVar4.f39052d;
                    } else {
                        f10 = -3.4028235E38f;
                    }
                }
                f11 = gVar.f31573e;
                if (f11 == -3.4028235E38f) {
                    lVar3 = this.f14513I.f38978j;
                    if (lVar3 != null) {
                        f11 = lVar3.f39053e;
                    } else {
                        f11 = -3.4028235E38f;
                    }
                }
                if (f10 == -3.4028235E38f && f11 == -3.4028235E38f && ((lVar2 = this.f14513I.f38978j) == null || lVar2.f39049a == -9223372036854775807L)) {
                    f10 = 1.0f;
                    f11 = 1.0f;
                }
                this.f14510F = new x.g.a().k(jQ2).i(j16).g(j21).j(f10).h(f11).f();
            }
            j12 = jA2;
            jA1 = N.A1(j10 - j11);
            if (jA1 < 0) {
                jA1 = 0;
            }
            j13 = this.f14513I.f38971c;
            if (j13 != -9223372036854775807L) {
                jA1 = Math.min(jA1 + j13, jA2);
            }
            jQ = jA1;
            j14 = gVar.f31570b;
            if (j14 != -9223372036854775807L) {
                jQ = N.q(j14, jQ, jA2);
            } else {
                lVar = this.f14513I.f38978j;
                if (lVar != null) {
                    j15 = lVar.f39050b;
                    if (j15 != -9223372036854775807L) {
                        jQ = N.q(j15, jQ, jA2);
                    }
                }
            }
            j16 = jQ;
            if (j16 > j12) {
                j17 = j16;
            } else {
                j17 = j12;
            }
            jQ2 = this.f14510F.f31569a;
            if (jQ2 == -9223372036854775807L) {
                cVar = this.f14513I;
                lVar5 = cVar.f38978j;
                if (lVar5 != null) {
                    j18 = lVar5.f39049a;
                    if (j18 != -9223372036854775807L) {
                        jQ2 = j18;
                    } else {
                        jQ2 = cVar.f38975g;
                        if (jQ2 == -9223372036854775807L) {
                            jQ2 = this.f14530p;
                        }
                    }
                } else {
                    jQ2 = cVar.f38975g;
                    if (jQ2 == -9223372036854775807L) {
                        jQ2 = this.f14530p;
                    }
                }
            }
            if (jQ2 < j16) {
                jQ2 = j16;
            }
            if (jQ2 > j17) {
                jQ2 = N.q(N.A1(j10 - Math.min(this.f14531q, j11 / 2)), j16, j17);
            }
            long j22 = j17;
            f10 = gVar.f31572d;
            if (f10 == -3.4028235E38f) {
                lVar4 = this.f14513I.f38978j;
                if (lVar4 != null) {
                    f10 = lVar4.f39052d;
                } else {
                    f10 = -3.4028235E38f;
                }
            }
            f11 = gVar.f31573e;
            if (f11 == -3.4028235E38f) {
                lVar3 = this.f14513I.f38978j;
                if (lVar3 != null) {
                    f11 = lVar3.f39053e;
                } else {
                    f11 = -3.4028235E38f;
                }
            }
            if (f10 == -3.4028235E38f) {
                f10 = 1.0f;
                f11 = 1.0f;
            }
            this.f14510F = new x.g.a().k(jQ2).i(j16).g(j22).j(f10).h(f11).f();
        }
        jMin = Math.min(jA2, j19);
        j12 = jMin;
        jA1 = N.A1(j10 - j11);
        if (jA1 < 0) {
            jA1 = 0;
        }
        j13 = this.f14513I.f38971c;
        if (j13 != -9223372036854775807L) {
            jA1 = Math.min(jA1 + j13, jA2);
        }
        jQ = jA1;
        j14 = gVar.f31570b;
        if (j14 != -9223372036854775807L) {
            jQ = N.q(j14, jQ, jA2);
        } else {
            lVar = this.f14513I.f38978j;
            if (lVar != null) {
                j15 = lVar.f39050b;
                if (j15 != -9223372036854775807L) {
                    jQ = N.q(j15, jQ, jA2);
                }
            }
        }
        j16 = jQ;
        if (j16 > j12) {
            j17 = j16;
        } else {
            j17 = j12;
        }
        jQ2 = this.f14510F.f31569a;
        if (jQ2 == -9223372036854775807L) {
            cVar = this.f14513I;
            lVar5 = cVar.f38978j;
            if (lVar5 != null) {
                j18 = lVar5.f39049a;
                if (j18 != -9223372036854775807L) {
                    jQ2 = j18;
                } else {
                    jQ2 = cVar.f38975g;
                    if (jQ2 == -9223372036854775807L) {
                        jQ2 = this.f14530p;
                    }
                }
            } else {
                jQ2 = cVar.f38975g;
                if (jQ2 == -9223372036854775807L) {
                    jQ2 = this.f14530p;
                }
            }
        }
        if (jQ2 < j16) {
            jQ2 = j16;
        }
        if (jQ2 > j17) {
            jQ2 = N.q(N.A1(j10 - Math.min(this.f14531q, j11 / 2)), j16, j17);
        }
        long j23 = j17;
        f10 = gVar.f31572d;
        if (f10 == -3.4028235E38f) {
            lVar4 = this.f14513I.f38978j;
            if (lVar4 != null) {
                f10 = lVar4.f39052d;
            } else {
                f10 = -3.4028235E38f;
            }
        }
        f11 = gVar.f31573e;
        if (f11 == -3.4028235E38f) {
            lVar3 = this.f14513I.f38978j;
            if (lVar3 != null) {
                f11 = lVar3.f39053e;
            } else {
                f11 = -3.4028235E38f;
            }
        }
        if (f10 == -3.4028235E38f) {
            f10 = 1.0f;
            f11 = 1.0f;
        }
        this.f14510F = new x.g.a().k(jQ2).i(j16).g(j23).j(f10).h(f11).f();
    }

    @Override // J0.AbstractC0784a
    protected void C(C c10) {
        this.f14507C = c10;
        this.f14527m.d(Looper.myLooper(), A());
        this.f14527m.a();
        if (this.f14522h) {
            b0(false);
            return;
        }
        this.f14505A = this.f14523i.a();
        this.f14506B = new l("DashMediaSource");
        this.f14509E = N.A();
        h0();
    }

    @Override // J0.AbstractC0784a
    protected void E() {
        this.f14514Q = false;
        this.f14505A = null;
        l lVar = this.f14506B;
        if (lVar != null) {
            lVar.l();
            this.f14506B = null;
        }
        this.f14515R = 0L;
        this.f14516S = 0L;
        this.f14511G = this.f14512H;
        this.f14508D = null;
        Handler handler = this.f14509E;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f14509E = null;
        }
        this.f14517T = -9223372036854775807L;
        this.f14518U = 0;
        this.f14519V = -9223372036854775807L;
        this.f14536v.clear();
        this.f14529o.i();
        this.f14527m.release();
    }

    void S(long j10) {
        long j11 = this.f14519V;
        if (j11 == -9223372036854775807L || j11 < j10) {
            this.f14519V = j10;
        }
    }

    void T() {
        this.f14509E.removeCallbacks(this.f14538x);
        h0();
    }

    void U(n nVar, long j10, long j11) {
        C0807y c0807y = new C0807y(nVar.f5357a, nVar.f5358b, nVar.e(), nVar.c(), j10, j11, nVar.a());
        this.f14528n.c(nVar.f5357a);
        this.f14532r.j(c0807y, nVar.f5359c);
    }

    void V(n nVar, long j10, long j11) {
        C0807y c0807y = new C0807y(nVar.f5357a, nVar.f5358b, nVar.e(), nVar.c(), j10, j11, nVar.a());
        this.f14528n.c(nVar.f5357a);
        this.f14532r.m(c0807y, nVar.f5359c);
        p334z0.c cVar = (p334z0.c) nVar.d();
        p334z0.c cVar2 = this.f14513I;
        int iE = cVar2 == null ? 0 : cVar2.e();
        long j12 = cVar.d(0).f39005b;
        int i10 = 0;
        while (i10 < iE && this.f14513I.d(i10).f39005b < j12) {
            i10++;
        }
        if (cVar.f38972d) {
            if (iE - i10 > cVar.e()) {
                q.h("DashMediaSource", "Loaded out of sync manifest");
            } else {
                long j13 = this.f14519V;
                if (j13 == -9223372036854775807L || cVar.f38976h * 1000 > j13) {
                    this.f14518U = 0;
                } else {
                    q.h("DashMediaSource", "Loaded stale dynamic manifest: " + cVar.f38976h + ", " + this.f14519V);
                }
            }
            int i11 = this.f14518U;
            this.f14518U = i11 + 1;
            if (i11 < this.f14528n.b(nVar.f5359c)) {
                f0(O());
                return;
            } else {
                this.f14508D = new p321y0.c();
                return;
            }
        }
        this.f14513I = cVar;
        this.f14514Q = cVar.f38972d & this.f14514Q;
        this.f14515R = j10 - j11;
        this.f14516S = j10;
        this.f14520W += i10;
        synchronized (this.f14535u) {
            try {
                if (nVar.f5358b.f34931a == this.f14511G) {
                    Uri uriE = this.f14513I.f38979k;
                    if (uriE == null) {
                        uriE = nVar.e();
                    }
                    this.f14511G = uriE;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        p334z0.c cVar3 = this.f14513I;
        if (!cVar3.f38972d || this.f14517T != -9223372036854775807L) {
            b0(true);
            return;
        }
        o oVar = cVar3.f38977i;
        if (oVar != null) {
            c0(oVar);
        } else {
            R();
        }
    }

    l.c W(n nVar, long j10, long j11, IOException iOException, int i10) {
        C0807y c0807y = new C0807y(nVar.f5357a, nVar.f5358b, nVar.e(), nVar.c(), j10, j11, nVar.a());
        long jD = this.f14528n.d(new k.c(c0807y, new B(nVar.f5359c), iOException, i10));
        l.c cVarH = jD == -9223372036854775807L ? l.f5340g : l.h(false, jD);
        boolean zC = cVarH.c();
        this.f14532r.q(c0807y, nVar.f5359c, iOException, !zC);
        if (!zC) {
            this.f14528n.c(nVar.f5357a);
        }
        return cVarH;
    }

    void X(n nVar, long j10, long j11) {
        C0807y c0807y = new C0807y(nVar.f5357a, nVar.f5358b, nVar.e(), nVar.c(), j10, j11, nVar.a());
        this.f14528n.c(nVar.f5357a);
        this.f14532r.m(c0807y, nVar.f5359c);
        a0(((Long) nVar.d()).longValue() - j10);
    }

    l.c Y(n nVar, long j10, long j11, IOException iOException) {
        this.f14532r.q(new C0807y(nVar.f5357a, nVar.f5358b, nVar.e(), nVar.c(), j10, j11, nVar.a()), nVar.f5359c, iOException, true);
        this.f14528n.c(nVar.f5357a);
        Z(iOException);
        return l.f5339f;
    }

    @Override // J0.D
    public void d(J0.C c10) {
        androidx.media3.exoplayer.dash.c cVar = (androidx.media3.exoplayer.dash.c) c10;
        cVar.K();
        this.f14536v.remove(cVar.f14569a);
    }

    @Override // J0.D
    public synchronized x e() {
        return this.f14521X;
    }

    @Override // J0.D
    public J0.C n(D.b bVar, O0.b bVar2, long j10) {
        int iIntValue = ((Integer) bVar.f3729a).intValue() - this.f14520W;
        K.a aVarX = x(bVar);
        androidx.media3.exoplayer.dash.c cVar = new androidx.media3.exoplayer.dash.c(this.f14520W + iIntValue, this.f14513I, this.f14529o, iIntValue, this.f14524j, this.f14507C, this.f14526l, this.f14527m, v(bVar), this.f14528n, aVarX, this.f14517T, this.f14540z, bVar2, this.f14525k, this.f14539y, A());
        this.f14536v.put(cVar.f14569a, cVar);
        return cVar;
    }

    @Override // J0.D
    public synchronized void p(x xVar) {
        this.f14521X = xVar;
    }

    @Override // J0.D
    public void r() {
        this.f14540z.c();
    }

    private DashMediaSource(x xVar, p334z0.c cVar, r0.g.a aVar, n.a aVar2, androidx.media3.exoplayer.dash.a.InterfaceC0268a interfaceC0268a, InterfaceC0793j interfaceC0793j, O0.e eVar, u uVar, k kVar, long j10, long j11) {
        this.f14521X = xVar;
        this.f14510F = xVar.f31496d;
        this.f14511G = ((x.h) AbstractC2240a.e(xVar.f31494b)).f31587a;
        this.f14512H = xVar.f31494b.f31587a;
        this.f14513I = cVar;
        this.f14523i = aVar;
        this.f14533s = aVar2;
        this.f14524j = interfaceC0268a;
        this.f14526l = eVar;
        this.f14527m = uVar;
        this.f14528n = kVar;
        this.f14530p = j10;
        this.f14531q = j11;
        this.f14525k = interfaceC0793j;
        this.f14529o = new p321y0.b();
        boolean z10 = cVar != null;
        this.f14522h = z10;
        a aVar3 = null;
        this.f14532r = x(null);
        this.f14535u = new Object();
        this.f14536v = new SparseArray();
        this.f14539y = new c(this, aVar3);
        this.f14519V = -9223372036854775807L;
        this.f14517T = -9223372036854775807L;
        if (!z10) {
            this.f14534t = new e(this, aVar3);
            this.f14540z = new f();
            this.f14537w = new Runnable() { // from class: y0.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f38428a.h0();
                }
            };
            this.f14538x = new Runnable() { // from class: y0.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.f38429a.b0(false);
                }
            };
            return;
        }
        AbstractC2240a.g(true ^ cVar.f38972d);
        this.f14534t = null;
        this.f14537w = null;
        this.f14538x = null;
        this.f14540z = new m.a();
    }
}
