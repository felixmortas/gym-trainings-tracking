package yc;

import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.bouncycastle.jsse.BCSSLParameters;
import org.bouncycastle.jsse.BCSSLSocket;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f38933a = new b(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final l.a f38934b = new a();

    public static final class a implements l.a {
        a() {
        }

        @Override // yc.l.a
        public boolean b(SSLSocket sslSocket) {
            q.g(sslSocket, "sslSocket");
            xc.c.f38325e.b();
            return false;
        }

        @Override // yc.l.a
        public m c(SSLSocket sslSocket) {
            q.g(sslSocket, "sslSocket");
            return new i();
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final l.a a() {
            return i.f38934b;
        }

        private b() {
        }
    }

    @Override // yc.m
    public boolean a() {
        return xc.c.f38325e.b();
    }

    @Override // yc.m
    public boolean b(SSLSocket sslSocket) {
        q.g(sslSocket, "sslSocket");
        return false;
    }

    @Override // yc.m
    public String c(SSLSocket sslSocket) {
        q.g(sslSocket, "sslSocket");
        String applicationProtocol = ((BCSSLSocket) sslSocket).getApplicationProtocol();
        if (applicationProtocol == null ? true : q.b(applicationProtocol, "")) {
            return null;
        }
        return applicationProtocol;
    }

    @Override // yc.m
    public void d(SSLSocket sslSocket, String str, List protocols) {
        q.g(sslSocket, "sslSocket");
        q.g(protocols, "protocols");
        if (b(sslSocket)) {
            BCSSLSocket bCSSLSocket = (BCSSLSocket) sslSocket;
            BCSSLParameters parameters = bCSSLSocket.getParameters();
            parameters.setApplicationProtocols((String[]) xc.j.f38346a.b(protocols).toArray(new String[0]));
            bCSSLSocket.setParameters(parameters);
        }
    }
}
