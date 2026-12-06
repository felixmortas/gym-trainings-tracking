package sc;

import Cc.H;
import Cc.InterfaceC0715f;
import Cc.InterfaceC0716g;
import Cc.Y;
import Rb.m;
import java.io.IOException;
import java.net.ConnectException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.UnknownServiceException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import nc.A;
import nc.B;
import nc.C2231a;
import nc.C2237g;
import nc.D;
import nc.F;
import nc.InterfaceC2235e;
import nc.l;
import nc.s;
import nc.u;
import nc.z;
import p306wb.AbstractC2399p;
import vc.n;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends vc.f.c implements nc.j {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final a f35768t = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f35769c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final F f35770d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Socket f35771e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Socket f35772f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private s f35773g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private A f35774h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private vc.f f35775i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private InterfaceC0716g f35776j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private InterfaceC0715f f35777k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f35778l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f35779m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f35780n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f35781o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f35782p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f35783q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final List f35784r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f35785s;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f35786a;

        static {
            int[] iArr = new int[Proxy.Type.values().length];
            try {
                iArr[Proxy.Type.DIRECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Proxy.Type.HTTP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f35786a = iArr;
        }
    }

    static final class c extends r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C2237g f35787a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ s f35788b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2231a f35789c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(C2237g c2237g, s sVar, C2231a c2231a) {
            super(0);
            this.f35787a = c2237g;
            this.f35788b = sVar;
            this.f35789c = c2231a;
        }

        @Override // kotlin.jvm.functions.Function0
        public final List invoke() {
            Ac.c cVarD = this.f35787a.d();
            q.d(cVarD);
            return cVarD.a(this.f35788b.d(), this.f35789c.l().i());
        }
    }

    static final class d extends r implements Function0 {
        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final List invoke() {
            s sVar = f.this.f35773g;
            q.d(sVar);
            List<Certificate> listD = sVar.d();
            ArrayList arrayList = new ArrayList(AbstractC2399p.u(listD, 10));
            for (Certificate certificate : listD) {
                q.e(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                arrayList.add((X509Certificate) certificate);
            }
            return arrayList;
        }
    }

    public static final class e extends Bc.d.AbstractC0018d {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ sc.c f35791d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(InterfaceC0716g interfaceC0716g, InterfaceC0715f interfaceC0715f, sc.c cVar) {
            super(true, interfaceC0716g, interfaceC0715f);
            this.f35791d = cVar;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f35791d.a(-1L, true, true, null);
        }
    }

    public f(g connectionPool, F route) {
        q.g(connectionPool, "connectionPool");
        q.g(route, "route");
        this.f35769c = connectionPool;
        this.f35770d = route;
        this.f35783q = 1;
        this.f35784r = new ArrayList();
        this.f35785s = Long.MAX_VALUE;
    }

    private final boolean B(List list) {
        if (list != null && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            F f10 = (F) it.next();
            Proxy.Type type = f10.b().type();
            Proxy.Type type2 = Proxy.Type.DIRECT;
            if (type == type2 && this.f35770d.b().type() == type2 && q.b(this.f35770d.d(), f10.d())) {
                return true;
            }
        }
        return false;
    }

    private final void F(int i10) throws SocketException {
        Socket socket = this.f35772f;
        q.d(socket);
        InterfaceC0716g interfaceC0716g = this.f35776j;
        q.d(interfaceC0716g);
        InterfaceC0715f interfaceC0715f = this.f35777k;
        q.d(interfaceC0715f);
        socket.setSoTimeout(0);
        vc.f fVarA = new vc.f.a(true, rc.e.f35391i).q(socket, this.f35770d.a().l().i(), interfaceC0716g, interfaceC0715f).k(this).l(i10).a();
        this.f35775i = fVarA;
        this.f35783q = vc.f.f36958C.a().d();
        vc.f.H1(fVarA, false, null, 3, null);
    }

    private final boolean G(u uVar) {
        s sVar;
        if (oc.e.f33509h && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        u uVarL = this.f35770d.a().l();
        if (uVar.n() != uVarL.n()) {
            return false;
        }
        if (q.b(uVar.i(), uVarL.i())) {
            return true;
        }
        if (!this.f35779m && (sVar = this.f35773g) != null) {
            q.d(sVar);
            if (e(uVar, sVar)) {
                return true;
            }
        }
        return false;
    }

    private final boolean e(u uVar, s sVar) {
        List listD = sVar.d();
        if (!listD.isEmpty()) {
            Ac.d dVar = Ac.d.f588a;
            String strI = uVar.i();
            Object obj = listD.get(0);
            q.e(obj, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            if (dVar.e(strI, (X509Certificate) obj)) {
                return true;
            }
        }
        return false;
    }

    private final void h(int i10, int i11, InterfaceC2235e interfaceC2235e, nc.r rVar) throws IOException {
        Socket socketCreateSocket;
        Proxy proxyB = this.f35770d.b();
        C2231a c2231aA = this.f35770d.a();
        Proxy.Type type = proxyB.type();
        int i12 = type == null ? -1 : b.f35786a[type.ordinal()];
        if (i12 == 1 || i12 == 2) {
            socketCreateSocket = c2231aA.j().createSocket();
            q.d(socketCreateSocket);
        } else {
            socketCreateSocket = new Socket(proxyB);
        }
        this.f35771e = socketCreateSocket;
        rVar.j(interfaceC2235e, this.f35770d.d(), proxyB);
        socketCreateSocket.setSoTimeout(i11);
        try {
            xc.j.f38346a.g().f(socketCreateSocket, this.f35770d.d(), i10);
            try {
                this.f35776j = H.d(H.m(socketCreateSocket));
                this.f35777k = H.c(H.i(socketCreateSocket));
            } catch (NullPointerException e10) {
                if (q.b(e10.getMessage(), "throw with null exception")) {
                    throw new IOException(e10);
                }
            }
        } catch (ConnectException e11) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.f35770d.d());
            connectException.initCause(e11);
            throw connectException;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void i(sc.b bVar) throws Throwable {
        C2231a c2231aA = this.f35770d.a();
        SSLSocketFactory sSLSocketFactoryK = c2231aA.k();
        SSLSocket sSLSocket = null;
        try {
            q.d(sSLSocketFactoryK);
            Socket socketCreateSocket = sSLSocketFactoryK.createSocket(this.f35771e, c2231aA.l().i(), c2231aA.l().n(), true);
            q.e(socketCreateSocket, "null cannot be cast to non-null type javax.net.ssl.SSLSocket");
            SSLSocket sSLSocket2 = (SSLSocket) socketCreateSocket;
            try {
                l lVarA = bVar.a(sSLSocket2);
                if (lVarA.h()) {
                    xc.j.f38346a.g().e(sSLSocket2, c2231aA.l().i(), c2231aA.f());
                }
                sSLSocket2.startHandshake();
                SSLSession sslSocketSession = sSLSocket2.getSession();
                s.a aVar = s.f32959e;
                q.f(sslSocketSession, "sslSocketSession");
                s sVarA = aVar.a(sslSocketSession);
                HostnameVerifier hostnameVerifierE = c2231aA.e();
                q.d(hostnameVerifierE);
                if (hostnameVerifierE.verify(c2231aA.l().i(), sslSocketSession)) {
                    C2237g c2237gA = c2231aA.a();
                    q.d(c2237gA);
                    this.f35773g = new s(sVarA.e(), sVarA.a(), sVarA.c(), new c(c2237gA, sVarA, c2231aA));
                    c2237gA.b(c2231aA.l().i(), new d());
                    String strH = lVarA.h() ? xc.j.f38346a.g().h(sSLSocket2) : null;
                    this.f35772f = sSLSocket2;
                    this.f35776j = H.d(H.m(sSLSocket2));
                    this.f35777k = H.c(H.i(sSLSocket2));
                    this.f35774h = strH != null ? A.f32627b.a(strH) : A.HTTP_1_1;
                    xc.j.f38346a.g().b(sSLSocket2);
                    return;
                }
                List listD = sVarA.d();
                if (listD.isEmpty()) {
                    throw new SSLPeerUnverifiedException("Hostname " + c2231aA.l().i() + " not verified (no certificates)");
                }
                Object obj = listD.get(0);
                q.e(obj, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                X509Certificate x509Certificate = (X509Certificate) obj;
                throw new SSLPeerUnverifiedException(m.h("\n              |Hostname " + c2231aA.l().i() + " not verified:\n              |    certificate: " + C2237g.f32771c.a(x509Certificate) + "\n              |    DN: " + x509Certificate.getSubjectDN().getName() + "\n              |    subjectAltNames: " + Ac.d.f588a.a(x509Certificate) + "\n              ", null, 1, null));
            } catch (Throwable th) {
                th = th;
                sSLSocket = sSLSocket2;
                if (sSLSocket != null) {
                    xc.j.f38346a.g().b(sSLSocket);
                }
                if (sSLSocket != null) {
                    oc.e.n(sSLSocket);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private final void j(int i10, int i11, int i12, InterfaceC2235e interfaceC2235e, nc.r rVar) throws IOException {
        B bL = l();
        u uVarL = bL.l();
        for (int i13 = 0; i13 < 21; i13++) {
            h(i10, i11, interfaceC2235e, rVar);
            bL = k(i11, i12, bL, uVarL);
            if (bL == null) {
                return;
            }
            Socket socket = this.f35771e;
            if (socket != null) {
                oc.e.n(socket);
            }
            this.f35771e = null;
            this.f35777k = null;
            this.f35776j = null;
            rVar.h(interfaceC2235e, this.f35770d.d(), this.f35770d.b(), null);
        }
    }

    private final B k(int i10, int i11, B b10, u uVar) throws IOException {
        String str = "CONNECT " + oc.e.T(uVar, true) + " HTTP/1.1";
        while (true) {
            InterfaceC0716g interfaceC0716g = this.f35776j;
            q.d(interfaceC0716g);
            InterfaceC0715f interfaceC0715f = this.f35777k;
            q.d(interfaceC0715f);
            uc.b bVar = new uc.b(null, this, interfaceC0716g, interfaceC0715f);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            interfaceC0716g.timeout().g(i10, timeUnit);
            interfaceC0715f.timeout().g(i11, timeUnit);
            bVar.A(b10.f(), str);
            bVar.a();
            D.a aVarG = bVar.g(false);
            q.d(aVarG);
            D dC = aVarG.r(b10).c();
            bVar.z(dC);
            int iJ = dC.j();
            if (iJ == 200) {
                if (interfaceC0716g.g().F0() && interfaceC0715f.g().F0()) {
                    return null;
                }
                throw new IOException("TLS tunnel buffered too many bytes!");
            }
            if (iJ != 407) {
                throw new IOException("Unexpected response code for CONNECT: " + dC.j());
            }
            B bA = this.f35770d.a().h().a(this.f35770d, dC);
            if (bA == null) {
                throw new IOException("Failed to authenticate with proxy");
            }
            if (m.x("close", D.V(dC, "Connection", null, 2, null), true)) {
                return bA;
            }
            b10 = bA;
        }
    }

    private final B l() {
        B b10 = new B.a().n(this.f35770d.a().l()).g("CONNECT", null).e("Host", oc.e.T(this.f35770d.a().l(), true)).e("Proxy-Connection", "Keep-Alive").e("User-Agent", "okhttp/4.12.0").b();
        B bA = this.f35770d.a().h().a(this.f35770d, new D.a().r(b10).p(A.HTTP_1_1).g(407).m("Preemptive Authenticate").b(oc.e.f33504c).s(-1L).q(-1L).j("Proxy-Authenticate", "OkHttp-Preemptive").c());
        return bA == null ? b10 : bA;
    }

    private final void m(sc.b bVar, int i10, InterfaceC2235e interfaceC2235e, nc.r rVar) throws Throwable {
        if (this.f35770d.a().k() != null) {
            rVar.C(interfaceC2235e);
            i(bVar);
            rVar.B(interfaceC2235e, this.f35773g);
            if (this.f35774h == A.HTTP_2) {
                F(i10);
                return;
            }
            return;
        }
        List listF = this.f35770d.a().f();
        A a10 = A.H2_PRIOR_KNOWLEDGE;
        if (!listF.contains(a10)) {
            this.f35772f = this.f35771e;
            this.f35774h = A.HTTP_1_1;
        } else {
            this.f35772f = this.f35771e;
            this.f35774h = a10;
            F(i10);
        }
    }

    public F A() {
        return this.f35770d;
    }

    public final void C(long j10) {
        this.f35785s = j10;
    }

    public final void D(boolean z10) {
        this.f35778l = z10;
    }

    public Socket E() {
        Socket socket = this.f35772f;
        q.d(socket);
        return socket;
    }

    public final synchronized void H(sc.e call, IOException iOException) {
        try {
            q.g(call, "call");
            if (iOException instanceof n) {
                if (((n) iOException).f37105a == vc.b.REFUSED_STREAM) {
                    int i10 = this.f35782p + 1;
                    this.f35782p = i10;
                    if (i10 > 1) {
                        this.f35778l = true;
                        this.f35780n++;
                    }
                } else if (((n) iOException).f37105a != vc.b.CANCEL || !call.f0()) {
                    this.f35778l = true;
                    this.f35780n++;
                }
            } else if (!v() || (iOException instanceof vc.a)) {
                this.f35778l = true;
                if (this.f35781o == 0) {
                    if (iOException != null) {
                        g(call.l(), this.f35770d, iOException);
                    }
                    this.f35780n++;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // vc.f.c
    public synchronized void a(vc.f connection, vc.m settings) {
        q.g(connection, "connection");
        q.g(settings, "settings");
        this.f35783q = settings.d();
    }

    @Override // vc.f.c
    public void b(vc.i stream) {
        q.g(stream, "stream");
        stream.d(vc.b.REFUSED_STREAM, null);
    }

    public final void d() {
        Socket socket = this.f35771e;
        if (socket != null) {
            oc.e.n(socket);
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:53:0x0102  */
    /* JADX WARN: Code duplicated, block: B:56:0x0128  */
    /* JADX WARN: Code duplicated, block: B:57:0x012e  */
    /* JADX WARN: Code duplicated, block: B:59:0x0133  */
    /* JADX WARN: Code duplicated, block: B:61:0x0139 A[LOOP:0: B:69:0x0092->B:61:0x0139, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:77:0x013f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x013f A[SYNTHETIC] */
    public final void f(int i10, int i11, int i12, int i13, boolean z10, InterfaceC2235e interfaceC2235e, nc.r rVar) throws Throwable {
        IOException iOException;
        Socket socket;
        Socket socket2;
        InterfaceC2235e call = interfaceC2235e;
        nc.r eventListener = rVar;
        q.g(call, "call");
        q.g(eventListener, "eventListener");
        if (this.f35774h != null) {
            throw new IllegalStateException("already connected");
        }
        List listB = this.f35770d.a().b();
        sc.b bVar = new sc.b(listB);
        if (this.f35770d.a().k() == null) {
            if (!listB.contains(l.f32911k)) {
                throw new i(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String strI = this.f35770d.a().l().i();
            if (!xc.j.f38346a.g().j(strI)) {
                throw new i(new UnknownServiceException("CLEARTEXT communication to " + strI + " not permitted by network security policy"));
            }
        } else if (this.f35770d.a().f().contains(A.H2_PRIOR_KNOWLEDGE)) {
            throw new i(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
        }
        i iVar = null;
        while (true) {
            try {
                if (this.f35770d.c()) {
                    nc.r rVar2 = eventListener;
                    InterfaceC2235e interfaceC2235e2 = call;
                    try {
                        j(i10, i11, i12, interfaceC2235e2, rVar2);
                        call = interfaceC2235e2;
                        eventListener = rVar2;
                        try {
                            if (this.f35771e != null) {
                                break;
                            } else {
                                break;
                            }
                        } catch (IOException e10) {
                            e = e10;
                            iOException = e;
                            socket = this.f35772f;
                            if (socket != null) {
                                oc.e.n(socket);
                            }
                            socket2 = this.f35771e;
                            if (socket2 != null) {
                                oc.e.n(socket2);
                            }
                            this.f35772f = null;
                            this.f35771e = null;
                            this.f35776j = null;
                            this.f35777k = null;
                            this.f35773g = null;
                            this.f35774h = null;
                            this.f35775i = null;
                            this.f35783q = 1;
                            eventListener.i(call, this.f35770d.d(), this.f35770d.b(), null, iOException);
                            if (iVar == null) {
                                iVar = new i(iOException);
                            } else {
                                iVar.a(iOException);
                            }
                            if (z10) {
                                throw iVar;
                            }
                            if (bVar.b(iOException)) {
                                throw iVar;
                            }
                            call = interfaceC2235e;
                            eventListener = rVar;
                        }
                    } catch (IOException e11) {
                        e = e11;
                        call = interfaceC2235e2;
                        eventListener = rVar2;
                    }
                } else {
                    h(i10, i11, call, eventListener);
                }
                try {
                    m(bVar, i13, call, eventListener);
                    eventListener.h(call, this.f35770d.d(), this.f35770d.b(), this.f35774h);
                    break;
                } catch (IOException e12) {
                    e = e12;
                    iOException = e;
                    socket = this.f35772f;
                    if (socket != null) {
                        oc.e.n(socket);
                    }
                    socket2 = this.f35771e;
                    if (socket2 != null) {
                        oc.e.n(socket2);
                    }
                    this.f35772f = null;
                    this.f35771e = null;
                    this.f35776j = null;
                    this.f35777k = null;
                    this.f35773g = null;
                    this.f35774h = null;
                    this.f35775i = null;
                    this.f35783q = 1;
                    eventListener.i(call, this.f35770d.d(), this.f35770d.b(), null, iOException);
                    if (iVar == null) {
                        iVar = new i(iOException);
                    } else {
                        iVar.a(iOException);
                    }
                    if (z10) {
                        throw iVar;
                    }
                    if (bVar.b(iOException)) {
                        throw iVar;
                    }
                    call = interfaceC2235e;
                    eventListener = rVar;
                }
            } catch (IOException e13) {
                e = e13;
            }
            call = interfaceC2235e;
            eventListener = rVar;
        }
        if (this.f35770d.c() && this.f35771e == null) {
            throw new i(new ProtocolException("Too many tunnel connections attempted: 21"));
        }
        this.f35785s = System.nanoTime();
    }

    public final void g(z client, F failedRoute, IOException failure) {
        q.g(client, "client");
        q.g(failedRoute, "failedRoute");
        q.g(failure, "failure");
        if (failedRoute.b().type() != Proxy.Type.DIRECT) {
            C2231a c2231aA = failedRoute.a();
            c2231aA.i().connectFailed(c2231aA.l().s(), failedRoute.b().address(), failure);
        }
        client.u().b(failedRoute);
    }

    public final List n() {
        return this.f35784r;
    }

    public final long o() {
        return this.f35785s;
    }

    public final boolean p() {
        return this.f35778l;
    }

    public final int q() {
        return this.f35780n;
    }

    public s r() {
        return this.f35773g;
    }

    public final synchronized void s() {
        this.f35781o++;
    }

    public final boolean t(C2231a address, List list) {
        q.g(address, "address");
        if (oc.e.f33509h && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        if (this.f35784r.size() >= this.f35783q || this.f35778l || !this.f35770d.a().d(address)) {
            return false;
        }
        if (q.b(address.l().i(), A().a().l().i())) {
            return true;
        }
        if (this.f35775i == null || list == null || !B(list) || address.e() != Ac.d.f588a || !G(address.l())) {
            return false;
        }
        try {
            C2237g c2237gA = address.a();
            q.d(c2237gA);
            String strI = address.l().i();
            s sVarR = r();
            q.d(sVarR);
            c2237gA.a(strI, sVarR.d());
            return true;
        } catch (SSLPeerUnverifiedException unused) {
            return false;
        }
    }

    public String toString() {
        Object objA;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Connection{");
        sb2.append(this.f35770d.a().l().i());
        sb2.append(':');
        sb2.append(this.f35770d.a().l().n());
        sb2.append(", proxy=");
        sb2.append(this.f35770d.b());
        sb2.append(" hostAddress=");
        sb2.append(this.f35770d.d());
        sb2.append(" cipherSuite=");
        s sVar = this.f35773g;
        if (sVar == null || (objA = sVar.a()) == null) {
            objA = "none";
        }
        sb2.append(objA);
        sb2.append(" protocol=");
        sb2.append(this.f35774h);
        sb2.append('}');
        return sb2.toString();
    }

    public final boolean u(boolean z10) {
        long j10;
        if (oc.e.f33509h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        long jNanoTime = System.nanoTime();
        Socket socket = this.f35771e;
        q.d(socket);
        Socket socket2 = this.f35772f;
        q.d(socket2);
        InterfaceC0716g interfaceC0716g = this.f35776j;
        q.d(interfaceC0716g);
        if (socket.isClosed() || socket2.isClosed() || socket2.isInputShutdown() || socket2.isOutputShutdown()) {
            return false;
        }
        vc.f fVar = this.f35775i;
        if (fVar != null) {
            return fVar.t1(jNanoTime);
        }
        synchronized (this) {
            j10 = jNanoTime - this.f35785s;
        }
        if (j10 < 10000000000L || !z10) {
            return true;
        }
        return oc.e.G(socket2, interfaceC0716g);
    }

    public final boolean v() {
        return this.f35775i != null;
    }

    public final tc.d w(z client, tc.g chain) throws SocketException {
        q.g(client, "client");
        q.g(chain, "chain");
        Socket socket = this.f35772f;
        q.d(socket);
        InterfaceC0716g interfaceC0716g = this.f35776j;
        q.d(interfaceC0716g);
        InterfaceC0715f interfaceC0715f = this.f35777k;
        q.d(interfaceC0715f);
        vc.f fVar = this.f35775i;
        if (fVar != null) {
            return new vc.g(client, this, chain, fVar);
        }
        socket.setSoTimeout(chain.k());
        Y yTimeout = interfaceC0716g.timeout();
        long jG = chain.g();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        yTimeout.g(jG, timeUnit);
        interfaceC0715f.timeout().g(chain.j(), timeUnit);
        return new uc.b(client, this, interfaceC0716g, interfaceC0715f);
    }

    public final Bc.d.AbstractC0018d x(sc.c exchange) throws SocketException {
        q.g(exchange, "exchange");
        Socket socket = this.f35772f;
        q.d(socket);
        InterfaceC0716g interfaceC0716g = this.f35776j;
        q.d(interfaceC0716g);
        InterfaceC0715f interfaceC0715f = this.f35777k;
        q.d(interfaceC0715f);
        socket.setSoTimeout(0);
        z();
        return new e(interfaceC0716g, interfaceC0715f, exchange);
    }

    public final synchronized void y() {
        this.f35779m = true;
    }

    public final synchronized void z() {
        this.f35778l = true;
    }
}
