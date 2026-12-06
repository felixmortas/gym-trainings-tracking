package nc;

import io.sentry.ProfilingTraceData;
import io.sentry.metrics.MetricsBatchProcessor;
import java.net.Proxy;
import java.net.ProxySelector;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes3.dex */
public class z implements Cloneable, InterfaceC2235e.a {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final b f33019E = new b(null);

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final List f33020F = oc.e.w(A.HTTP_2, A.HTTP_1_1);

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final List f33021G = oc.e.w(l.f32909i, l.f32911k);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final int f33022A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final int f33023B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final long f33024C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final sc.h f33025D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f33026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f33027b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f33028c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f33029d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final r.c f33030e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f33031f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final InterfaceC2232b f33032g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f33033h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f33034i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final n f33035j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final C2233c f33036k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final q f33037l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Proxy f33038m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final ProxySelector f33039n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final InterfaceC2232b f33040o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final SocketFactory f33041p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final SSLSocketFactory f33042q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final X509TrustManager f33043r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final List f33044s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final List f33045t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final HostnameVerifier f33046u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final C2237g f33047v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Ac.c f33048w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final int f33049x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final int f33050y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final int f33051z;

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List a() {
            return z.f33021G;
        }

        public final List b() {
            return z.f33020F;
        }

        private b() {
        }
    }

    public z(a builder) throws NoSuchAlgorithmException, KeyStoreException {
        ProxySelector proxySelectorK;
        kotlin.jvm.internal.q.g(builder, "builder");
        this.f33026a = builder.x();
        this.f33027b = builder.u();
        this.f33028c = oc.e.V(builder.D());
        this.f33029d = oc.e.V(builder.F());
        this.f33030e = builder.z();
        this.f33031f = builder.M();
        this.f33032g = builder.o();
        this.f33033h = builder.A();
        this.f33034i = builder.B();
        this.f33035j = builder.w();
        this.f33036k = builder.p();
        this.f33037l = builder.y();
        this.f33038m = builder.I();
        if (builder.I() != null) {
            proxySelectorK = zc.a.f39244a;
        } else {
            proxySelectorK = builder.K();
            proxySelectorK = proxySelectorK == null ? ProxySelector.getDefault() : proxySelectorK;
            if (proxySelectorK == null) {
                proxySelectorK = zc.a.f39244a;
            }
        }
        this.f33039n = proxySelectorK;
        this.f33040o = builder.J();
        this.f33041p = builder.O();
        List listV = builder.v();
        this.f33044s = listV;
        this.f33045t = builder.H();
        this.f33046u = builder.C();
        this.f33049x = builder.q();
        this.f33050y = builder.t();
        this.f33051z = builder.L();
        this.f33022A = builder.Q();
        this.f33023B = builder.G();
        this.f33024C = builder.E();
        sc.h hVarN = builder.N();
        this.f33025D = hVarN == null ? new sc.h() : hVarN;
        if (listV == null || !listV.isEmpty()) {
            Iterator it = listV.iterator();
            while (it.hasNext()) {
                if (((l) it.next()).f()) {
                    if (builder.P() != null) {
                        this.f33042q = builder.P();
                        Ac.c cVarR = builder.r();
                        kotlin.jvm.internal.q.d(cVarR);
                        this.f33048w = cVarR;
                        X509TrustManager x509TrustManagerR = builder.R();
                        kotlin.jvm.internal.q.d(x509TrustManagerR);
                        this.f33043r = x509TrustManagerR;
                        C2237g c2237gS = builder.s();
                        kotlin.jvm.internal.q.d(cVarR);
                        this.f33047v = c2237gS.e(cVarR);
                    } else {
                        xc.j.a aVar = xc.j.f38346a;
                        X509TrustManager x509TrustManagerP = aVar.g().p();
                        this.f33043r = x509TrustManagerP;
                        xc.j jVarG = aVar.g();
                        kotlin.jvm.internal.q.d(x509TrustManagerP);
                        this.f33042q = jVarG.o(x509TrustManagerP);
                        Ac.c.a aVar2 = Ac.c.f587a;
                        kotlin.jvm.internal.q.d(x509TrustManagerP);
                        Ac.c cVarA = aVar2.a(x509TrustManagerP);
                        this.f33048w = cVarA;
                        C2237g c2237gS2 = builder.s();
                        kotlin.jvm.internal.q.d(cVarA);
                        this.f33047v = c2237gS2.e(cVarA);
                    }
                }
            }
            this.f33042q = null;
            this.f33048w = null;
            this.f33043r = null;
            this.f33047v = C2237g.f32772d;
        } else {
            this.f33042q = null;
            this.f33048w = null;
            this.f33043r = null;
            this.f33047v = C2237g.f32772d;
        }
        K();
    }

    private final void K() {
        List list = this.f33028c;
        kotlin.jvm.internal.q.e(list, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        if (list.contains(null)) {
            throw new IllegalStateException(("Null interceptor: " + this.f33028c).toString());
        }
        List list2 = this.f33029d;
        kotlin.jvm.internal.q.e(list2, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        if (list2.contains(null)) {
            throw new IllegalStateException(("Null network interceptor: " + this.f33029d).toString());
        }
        List list3 = this.f33044s;
        if (list3 == null || !list3.isEmpty()) {
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                if (((l) it.next()).f()) {
                    if (this.f33042q == null) {
                        throw new IllegalStateException("sslSocketFactory == null");
                    }
                    if (this.f33048w == null) {
                        throw new IllegalStateException("certificateChainCleaner == null");
                    }
                    if (this.f33043r == null) {
                        throw new IllegalStateException("x509TrustManager == null");
                    }
                    return;
                }
            }
        }
        if (this.f33042q != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (this.f33048w != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (this.f33043r != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (!kotlin.jvm.internal.q.b(this.f33047v, C2237g.f32772d)) {
            throw new IllegalStateException("Check failed.");
        }
    }

    public H A(B request, I listener) {
        kotlin.jvm.internal.q.g(request, "request");
        kotlin.jvm.internal.q.g(listener, "listener");
        Bc.d dVar = new Bc.d(rc.e.f35391i, request, listener, new Random(), this.f33023B, null, this.f33024C);
        dVar.o(this);
        return dVar;
    }

    public final int B() {
        return this.f33023B;
    }

    public final List C() {
        return this.f33045t;
    }

    public final Proxy D() {
        return this.f33038m;
    }

    public final InterfaceC2232b E() {
        return this.f33040o;
    }

    public final ProxySelector F() {
        return this.f33039n;
    }

    public final int G() {
        return this.f33051z;
    }

    public final boolean H() {
        return this.f33031f;
    }

    public final SocketFactory I() {
        return this.f33041p;
    }

    public final SSLSocketFactory J() {
        SSLSocketFactory sSLSocketFactory = this.f33042q;
        if (sSLSocketFactory != null) {
            return sSLSocketFactory;
        }
        throw new IllegalStateException("CLEARTEXT-only client");
    }

    public final int L() {
        return this.f33022A;
    }

    public final X509TrustManager M() {
        return this.f33043r;
    }

    @Override // nc.InterfaceC2235e.a
    public InterfaceC2235e a(B request) {
        kotlin.jvm.internal.q.g(request, "request");
        return new sc.e(this, request, false);
    }

    public Object clone() {
        return super.clone();
    }

    public final InterfaceC2232b f() {
        return this.f33032g;
    }

    public final C2233c g() {
        return this.f33036k;
    }

    public final int h() {
        return this.f33049x;
    }

    public final Ac.c j() {
        return this.f33048w;
    }

    public final C2237g k() {
        return this.f33047v;
    }

    public final int l() {
        return this.f33050y;
    }

    public final k m() {
        return this.f33027b;
    }

    public final List n() {
        return this.f33044s;
    }

    public final n o() {
        return this.f33035j;
    }

    public final p p() {
        return this.f33026a;
    }

    public final q q() {
        return this.f33037l;
    }

    public final r.c r() {
        return this.f33030e;
    }

    public final boolean s() {
        return this.f33033h;
    }

    public final boolean t() {
        return this.f33034i;
    }

    public final sc.h u() {
        return this.f33025D;
    }

    public final HostnameVerifier v() {
        return this.f33046u;
    }

    public final List w() {
        return this.f33028c;
    }

    public final long x() {
        return this.f33024C;
    }

    public final List y() {
        return this.f33029d;
    }

    public a z() {
        return new a(this);
    }

    public static final class a {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private int f33052A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private int f33053B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        private long f33054C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        private sc.h f33055D;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private p f33056a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private k f33057b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f33058c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List f33059d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private r.c f33060e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f33061f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private InterfaceC2232b f33062g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f33063h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f33064i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private n f33065j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private C2233c f33066k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private q f33067l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private Proxy f33068m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private ProxySelector f33069n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private InterfaceC2232b f33070o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private SocketFactory f33071p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private SSLSocketFactory f33072q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private X509TrustManager f33073r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private List f33074s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private List f33075t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private HostnameVerifier f33076u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private C2237g f33077v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private Ac.c f33078w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private int f33079x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private int f33080y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private int f33081z;

        public a() {
            this.f33056a = new p();
            this.f33057b = new k();
            this.f33058c = new ArrayList();
            this.f33059d = new ArrayList();
            this.f33060e = oc.e.g(r.f32958b);
            this.f33061f = true;
            InterfaceC2232b interfaceC2232b = InterfaceC2232b.f32712b;
            this.f33062g = interfaceC2232b;
            this.f33063h = true;
            this.f33064i = true;
            this.f33065j = n.f32944b;
            this.f33067l = q.f32955b;
            this.f33070o = interfaceC2232b;
            SocketFactory socketFactory = SocketFactory.getDefault();
            kotlin.jvm.internal.q.f(socketFactory, "getDefault()");
            this.f33071p = socketFactory;
            b bVar = z.f33019E;
            this.f33074s = bVar.a();
            this.f33075t = bVar.b();
            this.f33076u = Ac.d.f588a;
            this.f33077v = C2237g.f32772d;
            this.f33080y = MetricsBatchProcessor.MAX_QUEUE_SIZE;
            this.f33081z = MetricsBatchProcessor.MAX_QUEUE_SIZE;
            this.f33052A = MetricsBatchProcessor.MAX_QUEUE_SIZE;
            this.f33054C = 1024L;
        }

        public final boolean A() {
            return this.f33063h;
        }

        public final boolean B() {
            return this.f33064i;
        }

        public final HostnameVerifier C() {
            return this.f33076u;
        }

        public final List D() {
            return this.f33058c;
        }

        public final long E() {
            return this.f33054C;
        }

        public final List F() {
            return this.f33059d;
        }

        public final int G() {
            return this.f33053B;
        }

        public final List H() {
            return this.f33075t;
        }

        public final Proxy I() {
            return this.f33068m;
        }

        public final InterfaceC2232b J() {
            return this.f33070o;
        }

        public final ProxySelector K() {
            return this.f33069n;
        }

        public final int L() {
            return this.f33081z;
        }

        public final boolean M() {
            return this.f33061f;
        }

        public final sc.h N() {
            return this.f33055D;
        }

        public final SocketFactory O() {
            return this.f33071p;
        }

        public final SSLSocketFactory P() {
            return this.f33072q;
        }

        public final int Q() {
            return this.f33052A;
        }

        public final X509TrustManager R() {
            return this.f33073r;
        }

        public final a S(List protocols) {
            kotlin.jvm.internal.q.g(protocols, "protocols");
            List listH0 = AbstractC2399p.H0(protocols);
            A a10 = A.H2_PRIOR_KNOWLEDGE;
            if (!listH0.contains(a10) && !listH0.contains(A.HTTP_1_1)) {
                throw new IllegalArgumentException(("protocols must contain h2_prior_knowledge or http/1.1: " + listH0).toString());
            }
            if (listH0.contains(a10) && listH0.size() > 1) {
                throw new IllegalArgumentException(("protocols containing h2_prior_knowledge cannot use other protocols: " + listH0).toString());
            }
            if (listH0.contains(A.HTTP_1_0)) {
                throw new IllegalArgumentException(("protocols must not contain http/1.0: " + listH0).toString());
            }
            kotlin.jvm.internal.q.e(listH0, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Protocol?>");
            if (listH0.contains(null)) {
                throw new IllegalArgumentException("protocols must not contain null");
            }
            listH0.remove(A.SPDY_3);
            if (!kotlin.jvm.internal.q.b(listH0, this.f33075t)) {
                this.f33055D = null;
            }
            List listUnmodifiableList = Collections.unmodifiableList(listH0);
            kotlin.jvm.internal.q.f(listUnmodifiableList, "unmodifiableList(protocolsCopy)");
            this.f33075t = listUnmodifiableList;
            return this;
        }

        public final a T(long j10, TimeUnit unit) {
            kotlin.jvm.internal.q.g(unit, "unit");
            this.f33081z = oc.e.k(ProfilingTraceData.TRUNCATION_REASON_TIMEOUT, j10, unit);
            return this;
        }

        public final a U(boolean z10) {
            this.f33061f = z10;
            return this;
        }

        public final a V(SSLSocketFactory sslSocketFactory, X509TrustManager trustManager) {
            kotlin.jvm.internal.q.g(sslSocketFactory, "sslSocketFactory");
            kotlin.jvm.internal.q.g(trustManager, "trustManager");
            if (!kotlin.jvm.internal.q.b(sslSocketFactory, this.f33072q) || !kotlin.jvm.internal.q.b(trustManager, this.f33073r)) {
                this.f33055D = null;
            }
            this.f33072q = sslSocketFactory;
            this.f33078w = Ac.c.f587a.a(trustManager);
            this.f33073r = trustManager;
            return this;
        }

        public final a W(long j10, TimeUnit unit) {
            kotlin.jvm.internal.q.g(unit, "unit");
            this.f33052A = oc.e.k(ProfilingTraceData.TRUNCATION_REASON_TIMEOUT, j10, unit);
            return this;
        }

        public final a a(v interceptor) {
            kotlin.jvm.internal.q.g(interceptor, "interceptor");
            this.f33058c.add(interceptor);
            return this;
        }

        public final a b(v interceptor) {
            kotlin.jvm.internal.q.g(interceptor, "interceptor");
            this.f33059d.add(interceptor);
            return this;
        }

        public final z c() {
            return new z(this);
        }

        public final a d(C2233c c2233c) {
            this.f33066k = c2233c;
            return this;
        }

        public final a e(long j10, TimeUnit unit) {
            kotlin.jvm.internal.q.g(unit, "unit");
            this.f33079x = oc.e.k(ProfilingTraceData.TRUNCATION_REASON_TIMEOUT, j10, unit);
            return this;
        }

        public final a f(Duration duration) {
            kotlin.jvm.internal.q.g(duration, "duration");
            e(duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        public final a g(long j10, TimeUnit unit) {
            kotlin.jvm.internal.q.g(unit, "unit");
            this.f33080y = oc.e.k(ProfilingTraceData.TRUNCATION_REASON_TIMEOUT, j10, unit);
            return this;
        }

        public final a h(Duration duration) {
            kotlin.jvm.internal.q.g(duration, "duration");
            g(duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        public final a i(List connectionSpecs) {
            kotlin.jvm.internal.q.g(connectionSpecs, "connectionSpecs");
            if (!kotlin.jvm.internal.q.b(connectionSpecs, this.f33074s)) {
                this.f33055D = null;
            }
            this.f33074s = oc.e.V(connectionSpecs);
            return this;
        }

        public final a j(n cookieJar) {
            kotlin.jvm.internal.q.g(cookieJar, "cookieJar");
            this.f33065j = cookieJar;
            return this;
        }

        public final a k(p dispatcher) {
            kotlin.jvm.internal.q.g(dispatcher, "dispatcher");
            this.f33056a = dispatcher;
            return this;
        }

        public final a l(r eventListener) {
            kotlin.jvm.internal.q.g(eventListener, "eventListener");
            this.f33060e = oc.e.g(eventListener);
            return this;
        }

        public final a m(boolean z10) {
            this.f33063h = z10;
            return this;
        }

        public final a n(boolean z10) {
            this.f33064i = z10;
            return this;
        }

        public final InterfaceC2232b o() {
            return this.f33062g;
        }

        public final C2233c p() {
            return this.f33066k;
        }

        public final int q() {
            return this.f33079x;
        }

        public final Ac.c r() {
            return this.f33078w;
        }

        public final C2237g s() {
            return this.f33077v;
        }

        public final int t() {
            return this.f33080y;
        }

        public final k u() {
            return this.f33057b;
        }

        public final List v() {
            return this.f33074s;
        }

        public final n w() {
            return this.f33065j;
        }

        public final p x() {
            return this.f33056a;
        }

        public final q y() {
            return this.f33067l;
        }

        public final r.c z() {
            return this.f33060e;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(z okHttpClient) {
            this();
            kotlin.jvm.internal.q.g(okHttpClient, "okHttpClient");
            this.f33056a = okHttpClient.p();
            this.f33057b = okHttpClient.m();
            AbstractC2399p.y(this.f33058c, okHttpClient.w());
            AbstractC2399p.y(this.f33059d, okHttpClient.y());
            this.f33060e = okHttpClient.r();
            this.f33061f = okHttpClient.H();
            this.f33062g = okHttpClient.f();
            this.f33063h = okHttpClient.s();
            this.f33064i = okHttpClient.t();
            this.f33065j = okHttpClient.o();
            this.f33066k = okHttpClient.g();
            this.f33067l = okHttpClient.q();
            this.f33068m = okHttpClient.D();
            this.f33069n = okHttpClient.F();
            this.f33070o = okHttpClient.E();
            this.f33071p = okHttpClient.I();
            this.f33072q = okHttpClient.f33042q;
            this.f33073r = okHttpClient.M();
            this.f33074s = okHttpClient.n();
            this.f33075t = okHttpClient.C();
            this.f33076u = okHttpClient.v();
            this.f33077v = okHttpClient.k();
            this.f33078w = okHttpClient.j();
            this.f33079x = okHttpClient.h();
            this.f33080y = okHttpClient.l();
            this.f33081z = okHttpClient.G();
            this.f33052A = okHttpClient.L();
            this.f33053B = okHttpClient.B();
            this.f33054C = okHttpClient.x();
            this.f33055D = okHttpClient.u();
        }
    }

    public z() {
        this(new a());
    }
}
