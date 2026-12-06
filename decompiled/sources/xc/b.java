package xc;

import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2399p;
import yc.k;
import yc.l;
import yc.m;
import yc.n;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f38319f = new a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final boolean f38320g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f38321d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final yc.j f38322e;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final j a() {
            if (b()) {
                return new b();
            }
            return null;
        }

        public final boolean b() {
            return b.f38320g;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: xc.b$b, reason: collision with other inner class name */
    public static final class C0662b implements Ac.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final X509TrustManager f38323a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Method f38324b;

        public C0662b(X509TrustManager trustManager, Method findByIssuerAndSignatureMethod) {
            q.g(trustManager, "trustManager");
            q.g(findByIssuerAndSignatureMethod, "findByIssuerAndSignatureMethod");
            this.f38323a = trustManager;
            this.f38324b = findByIssuerAndSignatureMethod;
        }

        @Override // Ac.e
        public X509Certificate a(X509Certificate cert) {
            q.g(cert, "cert");
            try {
                Object objInvoke = this.f38324b.invoke(this.f38323a, cert);
                q.e(objInvoke, "null cannot be cast to non-null type java.security.cert.TrustAnchor");
                return ((TrustAnchor) objInvoke).getTrustedCert();
            } catch (IllegalAccessException e10) {
                throw new AssertionError("unable to get issues and signature", e10);
            } catch (InvocationTargetException unused) {
                return null;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0662b)) {
                return false;
            }
            C0662b c0662b = (C0662b) obj;
            return q.b(this.f38323a, c0662b.f38323a) && q.b(this.f38324b, c0662b.f38324b);
        }

        public int hashCode() {
            return (this.f38323a.hashCode() * 31) + this.f38324b.hashCode();
        }

        public String toString() {
            return "CustomTrustRootIndex(trustManager=" + this.f38323a + ", findByIssuerAndSignatureMethod=" + this.f38324b + ')';
        }
    }

    static {
        boolean z10 = false;
        if (j.f38346a.h() && Build.VERSION.SDK_INT < 30) {
            z10 = true;
        }
        f38320g = z10;
    }

    public b() {
        List listO = AbstractC2399p.o(n.a.b(n.f38943j, null, 1, null), new l(yc.h.f38925f.d()), new l(k.f38939a.a()), new l(yc.i.f38933a.a()));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listO) {
            if (((m) obj).a()) {
                arrayList.add(obj);
            }
        }
        this.f38321d = arrayList;
        this.f38322e = yc.j.f38935d.a();
    }

    @Override // xc.j
    public Ac.c c(X509TrustManager trustManager) {
        q.g(trustManager, "trustManager");
        yc.d dVarA = yc.d.f38918d.a(trustManager);
        return dVarA != null ? dVarA : super.c(trustManager);
    }

    @Override // xc.j
    public Ac.e d(X509TrustManager trustManager) {
        q.g(trustManager, "trustManager");
        try {
            Method method = trustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            method.setAccessible(true);
            q.f(method, "method");
            return new C0662b(trustManager, method);
        } catch (NoSuchMethodException unused) {
            return super.d(trustManager);
        }
    }

    @Override // xc.j
    public void e(SSLSocket sslSocket, String str, List protocols) {
        Object next;
        q.g(sslSocket, "sslSocket");
        q.g(protocols, "protocols");
        Iterator it = this.f38321d.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((m) next).b(sslSocket));
        m mVar = (m) next;
        if (mVar != null) {
            mVar.d(sslSocket, str, protocols);
        }
    }

    @Override // xc.j
    public void f(Socket socket, InetSocketAddress address, int i10) throws IOException {
        q.g(socket, "socket");
        q.g(address, "address");
        try {
            socket.connect(address, i10);
        } catch (ClassCastException e10) {
            if (Build.VERSION.SDK_INT != 26) {
                throw e10;
            }
            throw new IOException("Exception in connect", e10);
        }
    }

    @Override // xc.j
    public String h(SSLSocket sslSocket) {
        Object next;
        q.g(sslSocket, "sslSocket");
        Iterator it = this.f38321d.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((m) next).b(sslSocket));
        m mVar = (m) next;
        if (mVar != null) {
            return mVar.c(sslSocket);
        }
        return null;
    }

    @Override // xc.j
    public Object i(String closer) {
        q.g(closer, "closer");
        return this.f38322e.a(closer);
    }

    @Override // xc.j
    public boolean j(String hostname) {
        q.g(hostname, "hostname");
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(hostname);
    }

    @Override // xc.j
    public void m(String message, Object obj) {
        q.g(message, "message");
        if (this.f38322e.b(obj)) {
            return;
        }
        j.l(this, message, 5, null, 4, null);
    }
}
