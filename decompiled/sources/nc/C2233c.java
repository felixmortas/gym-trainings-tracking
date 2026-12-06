package nc;

import Cc.AbstractC0722m;
import Cc.AbstractC0723n;
import Cc.C0714e;
import Cc.C0717h;
import Cc.InterfaceC0715f;
import Cc.InterfaceC0716g;
import Cc.V;
import Cc.X;
import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.N;
import p306wb.AbstractC2399p;
import p306wb.U;

/* JADX INFO: renamed from: nc.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2233c implements Closeable, Flushable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b f32715g = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final qc.d f32716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f32717b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f32718c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f32719d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f32720e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f32721f;

    /* JADX INFO: renamed from: nc.c$a */
    private static final class a extends E {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final qc.d.C0616d f32722a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f32723b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f32724c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final InterfaceC0716g f32725d;

        /* JADX INFO: renamed from: nc.c$a$a, reason: collision with other inner class name */
        public static final class C0594a extends AbstractC0723n {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ a f32726a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0594a(X x10, a aVar) {
                super(x10);
                this.f32726a = aVar;
            }

            @Override // Cc.AbstractC0723n, Cc.X, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                this.f32726a.b().close();
                super.close();
            }
        }

        public a(qc.d.C0616d snapshot, String str, String str2) {
            kotlin.jvm.internal.q.g(snapshot, "snapshot");
            this.f32722a = snapshot;
            this.f32723b = str;
            this.f32724c = str2;
            this.f32725d = Cc.H.d(new C0594a(snapshot.b(1), this));
        }

        public final qc.d.C0616d b() {
            return this.f32722a;
        }

        @Override // nc.E
        public long contentLength() {
            String str = this.f32724c;
            if (str != null) {
                return oc.e.X(str, -1L);
            }
            return -1L;
        }

        @Override // nc.E
        public x contentType() {
            String str = this.f32723b;
            if (str != null) {
                return x.f32992e.b(str);
            }
            return null;
        }

        @Override // nc.E
        public InterfaceC0716g source() {
            return this.f32725d;
        }
    }

    /* JADX INFO: renamed from: nc.c$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Set d(t tVar) {
            int size = tVar.size();
            TreeSet treeSet = null;
            for (int i10 = 0; i10 < size; i10++) {
                if (Rb.m.x("Vary", tVar.c(i10), true)) {
                    String strI = tVar.i(i10);
                    if (treeSet == null) {
                        treeSet = new TreeSet(Rb.m.y(N.f30998a));
                    }
                    Iterator it = Rb.m.y0(strI, new char[]{','}, false, 0, 6, null).iterator();
                    while (it.hasNext()) {
                        treeSet.add(Rb.m.U0((String) it.next()).toString());
                    }
                }
            }
            return treeSet == null ? U.e() : treeSet;
        }

        private final t e(t tVar, t tVar2) {
            Set setD = d(tVar2);
            if (setD.isEmpty()) {
                return oc.e.f33503b;
            }
            t.a aVar = new t.a();
            int size = tVar.size();
            for (int i10 = 0; i10 < size; i10++) {
                String strC = tVar.c(i10);
                if (setD.contains(strC)) {
                    aVar.a(strC, tVar.i(i10));
                }
            }
            return aVar.e();
        }

        public final boolean a(D d10) {
            kotlin.jvm.internal.q.g(d10, "<this>");
            return d(d10.X()).contains("*");
        }

        public final String b(u url) {
            kotlin.jvm.internal.q.g(url, "url");
            return C0717h.f1452d.d(url.toString()).z().p();
        }

        public final int c(InterfaceC0716g source) throws IOException {
            kotlin.jvm.internal.q.g(source, "source");
            try {
                long jI0 = source.I0();
                String strZ = source.Z();
                if (jI0 >= 0 && jI0 <= 2147483647L && strZ.length() <= 0) {
                    return (int) jI0;
                }
                throw new IOException("expected an int but was \"" + jI0 + strZ + '\"');
            } catch (NumberFormatException e10) {
                throw new IOException(e10.getMessage());
            }
        }

        public final t f(D d10) {
            kotlin.jvm.internal.q.g(d10, "<this>");
            D dA0 = d10.a0();
            kotlin.jvm.internal.q.d(dA0);
            return e(dA0.j0().f(), d10.X());
        }

        public final boolean g(D cachedResponse, t cachedRequest, B newRequest) {
            kotlin.jvm.internal.q.g(cachedResponse, "cachedResponse");
            kotlin.jvm.internal.q.g(cachedRequest, "cachedRequest");
            kotlin.jvm.internal.q.g(newRequest, "newRequest");
            Set<String> setD = d(cachedResponse.X());
            if (setD != null && setD.isEmpty()) {
                return true;
            }
            for (String str : setD) {
                if (!kotlin.jvm.internal.q.b(cachedRequest.l(str), newRequest.e(str))) {
                    return false;
                }
            }
            return true;
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: nc.c$d */
    private final class d implements qc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final qc.d.b f32740a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final V f32741b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final V f32742c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f32743d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ C2233c f32744e;

        /* JADX INFO: renamed from: nc.c$d$a */
        public static final class a extends AbstractC0722m {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ C2233c f32745b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ d f32746c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(C2233c c2233c, d dVar, V v10) {
                super(v10);
                this.f32745b = c2233c;
                this.f32746c = dVar;
            }

            @Override // Cc.AbstractC0722m, Cc.V, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                C2233c c2233c = this.f32745b;
                d dVar = this.f32746c;
                synchronized (c2233c) {
                    if (dVar.d()) {
                        return;
                    }
                    dVar.e(true);
                    c2233c.v(c2233c.i() + 1);
                    super.close();
                    this.f32746c.f32740a.b();
                }
            }
        }

        public d(C2233c c2233c, qc.d.b editor) {
            kotlin.jvm.internal.q.g(editor, "editor");
            this.f32744e = c2233c;
            this.f32740a = editor;
            V vF = editor.f(1);
            this.f32741b = vF;
            this.f32742c = new a(c2233c, this, vF);
        }

        @Override // qc.b
        public void a() {
            C2233c c2233c = this.f32744e;
            synchronized (c2233c) {
                if (this.f32743d) {
                    return;
                }
                this.f32743d = true;
                c2233c.o(c2233c.d() + 1);
                oc.e.m(this.f32741b);
                try {
                    this.f32740a.a();
                } catch (IOException unused) {
                }
            }
        }

        @Override // qc.b
        public V b() {
            return this.f32742c;
        }

        public final boolean d() {
            return this.f32743d;
        }

        public final void e(boolean z10) {
            this.f32743d = z10;
        }
    }

    public C2233c(File directory, long j10, wc.a fileSystem) {
        kotlin.jvm.internal.q.g(directory, "directory");
        kotlin.jvm.internal.q.g(fileSystem, "fileSystem");
        this.f32716a = new qc.d(fileSystem, directory, 201105, 2, j10, rc.e.f35391i);
    }

    private final void a(qc.d.b bVar) {
        if (bVar != null) {
            try {
                bVar.a();
            } catch (IOException unused) {
            }
        }
    }

    public final synchronized void M() {
        this.f32720e++;
    }

    public final synchronized void V(qc.c cacheStrategy) {
        try {
            kotlin.jvm.internal.q.g(cacheStrategy, "cacheStrategy");
            this.f32721f++;
            if (cacheStrategy.b() != null) {
                this.f32719d++;
            } else if (cacheStrategy.a() != null) {
                this.f32720e++;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void X(D cached, D network) {
        qc.d.b bVarA;
        kotlin.jvm.internal.q.g(cached, "cached");
        kotlin.jvm.internal.q.g(network, "network");
        C0595c c0595c = new C0595c(network);
        E eA = cached.a();
        kotlin.jvm.internal.q.e(eA, "null cannot be cast to non-null type okhttp3.Cache.CacheResponseBody");
        try {
            bVarA = ((a) eA).b().a();
            if (bVarA == null) {
                return;
            }
            try {
                c0595c.f(bVarA);
                bVarA.b();
            } catch (IOException unused) {
                a(bVarA);
            }
        } catch (IOException unused2) {
            bVarA = null;
        }
    }

    public final D b(B request) {
        kotlin.jvm.internal.q.g(request, "request");
        try {
            qc.d.C0616d c0616dA0 = this.f32716a.a0(f32715g.b(request.l()));
            if (c0616dA0 == null) {
                return null;
            }
            try {
                C0595c c0595c = new C0595c(c0616dA0.b(0));
                D d10 = c0595c.d(c0616dA0);
                if (c0595c.b(request, d10)) {
                    return d10;
                }
                E eA = d10.a();
                if (eA != null) {
                    oc.e.m(eA);
                }
                return null;
            } catch (IOException unused) {
                oc.e.m(c0616dA0);
                return null;
            }
        } catch (IOException unused2) {
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f32716a.close();
    }

    public final int d() {
        return this.f32718c;
    }

    @Override // java.io.Flushable
    public void flush() {
        this.f32716a.flush();
    }

    public final int i() {
        return this.f32717b;
    }

    public final qc.b j(D response) {
        qc.d.b bVarY;
        kotlin.jvm.internal.q.g(response, "response");
        String strH = response.j0().h();
        if (tc.f.f36051a.a(response.j0().h())) {
            try {
                k(response.j0());
            } catch (IOException unused) {
            }
            return null;
        }
        if (!kotlin.jvm.internal.q.b(strH, "GET")) {
            return null;
        }
        b bVar = f32715g;
        if (bVar.a(response)) {
            return null;
        }
        C0595c c0595c = new C0595c(response);
        try {
            bVarY = qc.d.Y(this.f32716a, bVar.b(response.j0().l()), 0L, 2, null);
            if (bVarY == null) {
                return null;
            }
            try {
                c0595c.f(bVarY);
                return new d(this, bVarY);
            } catch (IOException unused2) {
                a(bVarY);
                return null;
            }
        } catch (IOException unused3) {
            bVarY = null;
        }
    }

    public final void k(B request) {
        kotlin.jvm.internal.q.g(request, "request");
        this.f32716a.g1(f32715g.b(request.l()));
    }

    public final void o(int i10) {
        this.f32718c = i10;
    }

    public final void v(int i10) {
        this.f32717b = i10;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2233c(File directory, long j10) {
        this(directory, j10, wc.a.f37517b);
        kotlin.jvm.internal.q.g(directory, "directory");
    }

    /* JADX INFO: renamed from: nc.c$c, reason: collision with other inner class name */
    private static final class C0595c {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final a f32727k = new a(null);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f32728l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final String f32729m;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final u f32730a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final t f32731b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f32732c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final A f32733d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f32734e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String f32735f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final t f32736g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final s f32737h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final long f32738i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final long f32739j;

        /* JADX INFO: renamed from: nc.c$c$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private a() {
            }
        }

        static {
            StringBuilder sb2 = new StringBuilder();
            xc.j.a aVar = xc.j.f38346a;
            sb2.append(aVar.g().g());
            sb2.append("-Sent-Millis");
            f32728l = sb2.toString();
            f32729m = aVar.g().g() + "-Received-Millis";
        }

        public C0595c(X rawSource) throws IOException {
            kotlin.jvm.internal.q.g(rawSource, "rawSource");
            try {
                InterfaceC0716g interfaceC0716gD = Cc.H.d(rawSource);
                String strZ = interfaceC0716gD.Z();
                u uVarF = u.f32970k.f(strZ);
                if (uVarF == null) {
                    IOException iOException = new IOException("Cache corruption for " + strZ);
                    xc.j.f38346a.g().k("cache corruption", 5, iOException);
                    throw iOException;
                }
                this.f32730a = uVarF;
                this.f32732c = interfaceC0716gD.Z();
                t.a aVar = new t.a();
                int iC = C2233c.f32715g.c(interfaceC0716gD);
                for (int i10 = 0; i10 < iC; i10++) {
                    aVar.b(interfaceC0716gD.Z());
                }
                this.f32731b = aVar.e();
                tc.k kVarA = tc.k.f36067d.a(interfaceC0716gD.Z());
                this.f32733d = kVarA.f36068a;
                this.f32734e = kVarA.f36069b;
                this.f32735f = kVarA.f36070c;
                t.a aVar2 = new t.a();
                int iC2 = C2233c.f32715g.c(interfaceC0716gD);
                for (int i11 = 0; i11 < iC2; i11++) {
                    aVar2.b(interfaceC0716gD.Z());
                }
                String str = f32728l;
                String strF = aVar2.f(str);
                String str2 = f32729m;
                String strF2 = aVar2.f(str2);
                aVar2.h(str);
                aVar2.h(str2);
                this.f32738i = strF != null ? Long.parseLong(strF) : 0L;
                this.f32739j = strF2 != null ? Long.parseLong(strF2) : 0L;
                this.f32736g = aVar2.e();
                if (a()) {
                    String strZ2 = interfaceC0716gD.Z();
                    if (strZ2.length() > 0) {
                        throw new IOException("expected \"\" but was \"" + strZ2 + '\"');
                    }
                    this.f32737h = s.f32959e.b(!interfaceC0716gD.F0() ? G.f32692b.a(interfaceC0716gD.Z()) : G.SSL_3_0, C2239i.f32835b.b(interfaceC0716gD.Z()), c(interfaceC0716gD), c(interfaceC0716gD));
                } else {
                    this.f32737h = null;
                }
                p293vb.H h10 = p293vb.H.f36859a;
                Gb.c.a(rawSource, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Gb.c.a(rawSource, th);
                    throw th2;
                }
            }
        }

        private final boolean a() {
            return kotlin.jvm.internal.q.b(this.f32730a.r(), "https");
        }

        private final List c(InterfaceC0716g interfaceC0716g) throws IOException {
            int iC = C2233c.f32715g.c(interfaceC0716g);
            if (iC == -1) {
                return AbstractC2399p.k();
            }
            try {
                CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                ArrayList arrayList = new ArrayList(iC);
                for (int i10 = 0; i10 < iC; i10++) {
                    String strZ = interfaceC0716g.Z();
                    C0714e c0714e = new C0714e();
                    C0717h c0717hA = C0717h.f1452d.a(strZ);
                    if (c0717hA == null) {
                        throw new IOException("Corrupt certificate in cache entry");
                    }
                    c0714e.H(c0717hA);
                    arrayList.add(certificateFactory.generateCertificate(c0714e.m1()));
                }
                return arrayList;
            } catch (CertificateException e10) {
                throw new IOException(e10.getMessage());
            }
        }

        private final void e(InterfaceC0715f interfaceC0715f, List list) throws IOException {
            try {
                interfaceC0715f.m0(list.size()).G0(10);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    byte[] bytes = ((Certificate) it.next()).getEncoded();
                    C0717h.a aVar = C0717h.f1452d;
                    kotlin.jvm.internal.q.f(bytes, "bytes");
                    interfaceC0715f.N(C0717h.a.g(aVar, bytes, 0, 0, 3, null).a()).G0(10);
                }
            } catch (CertificateEncodingException e10) {
                throw new IOException(e10.getMessage());
            }
        }

        public final boolean b(B request, D response) {
            kotlin.jvm.internal.q.g(request, "request");
            kotlin.jvm.internal.q.g(response, "response");
            return kotlin.jvm.internal.q.b(this.f32730a, request.l()) && kotlin.jvm.internal.q.b(this.f32732c, request.h()) && C2233c.f32715g.g(response, this.f32731b, request);
        }

        public final D d(qc.d.C0616d snapshot) {
            kotlin.jvm.internal.q.g(snapshot, "snapshot");
            String strB = this.f32736g.b("Content-Type");
            String strB2 = this.f32736g.b("Content-Length");
            return new D.a().r(new B.a().n(this.f32730a).g(this.f32732c, null).f(this.f32731b).b()).p(this.f32733d).g(this.f32734e).m(this.f32735f).k(this.f32736g).b(new a(snapshot, strB, strB2)).i(this.f32737h).s(this.f32738i).q(this.f32739j).c();
        }

        public final void f(qc.d.b editor) throws IOException {
            kotlin.jvm.internal.q.g(editor, "editor");
            InterfaceC0715f interfaceC0715fC = Cc.H.c(editor.f(0));
            try {
                interfaceC0715fC.N(this.f32730a.toString()).G0(10);
                interfaceC0715fC.N(this.f32732c).G0(10);
                interfaceC0715fC.m0(this.f32731b.size()).G0(10);
                int size = this.f32731b.size();
                for (int i10 = 0; i10 < size; i10++) {
                    interfaceC0715fC.N(this.f32731b.c(i10)).N(": ").N(this.f32731b.i(i10)).G0(10);
                }
                interfaceC0715fC.N(new tc.k(this.f32733d, this.f32734e, this.f32735f).toString()).G0(10);
                interfaceC0715fC.m0(this.f32736g.size() + 2).G0(10);
                int size2 = this.f32736g.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    interfaceC0715fC.N(this.f32736g.c(i11)).N(": ").N(this.f32736g.i(i11)).G0(10);
                }
                interfaceC0715fC.N(f32728l).N(": ").m0(this.f32738i).G0(10);
                interfaceC0715fC.N(f32729m).N(": ").m0(this.f32739j).G0(10);
                if (a()) {
                    interfaceC0715fC.G0(10);
                    s sVar = this.f32737h;
                    kotlin.jvm.internal.q.d(sVar);
                    interfaceC0715fC.N(sVar.a().c()).G0(10);
                    e(interfaceC0715fC, this.f32737h.d());
                    e(interfaceC0715fC, this.f32737h.c());
                    interfaceC0715fC.N(this.f32737h.e().b()).G0(10);
                }
                p293vb.H h10 = p293vb.H.f36859a;
                Gb.c.a(interfaceC0715fC, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Gb.c.a(interfaceC0715fC, th);
                    throw th2;
                }
            }
        }

        public C0595c(D response) {
            kotlin.jvm.internal.q.g(response, "response");
            this.f32730a = response.j0().l();
            this.f32731b = C2233c.f32715g.f(response);
            this.f32732c = response.j0().h();
            this.f32733d = response.f0();
            this.f32734e = response.j();
            this.f32735f = response.Y();
            this.f32736g = response.X();
            this.f32737h = response.o();
            this.f32738i = response.q0();
            this.f32739j = response.i0();
        }
    }
}
