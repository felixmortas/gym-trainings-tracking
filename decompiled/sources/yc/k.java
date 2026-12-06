package yc;

import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.conscrypt.Conscrypt;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f38939a = new b(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final l.a f38940b = new a();

    public static final class a implements l.a {
        a() {
        }

        @Override // yc.l.a
        public boolean b(SSLSocket sslSocket) {
            q.g(sslSocket, "sslSocket");
            return xc.d.f38328e.c() && Conscrypt.isConscrypt(sslSocket);
        }

        @Override // yc.l.a
        public m c(SSLSocket sslSocket) {
            q.g(sslSocket, "sslSocket");
            return new k();
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final l.a a() {
            return k.f38940b;
        }

        private b() {
        }
    }

    @Override // yc.m
    public boolean a() {
        return xc.d.f38328e.c();
    }

    @Override // yc.m
    public boolean b(SSLSocket sslSocket) {
        q.g(sslSocket, "sslSocket");
        return Conscrypt.isConscrypt(sslSocket);
    }

    @Override // yc.m
    public String c(SSLSocket sslSocket) {
        q.g(sslSocket, "sslSocket");
        if (b(sslSocket)) {
            return Conscrypt.getApplicationProtocol(sslSocket);
        }
        return null;
    }

    @Override // yc.m
    public void d(SSLSocket sslSocket, String str, List protocols) {
        q.g(sslSocket, "sslSocket");
        q.g(protocols, "protocols");
        if (b(sslSocket)) {
            Conscrypt.setUseSessionTickets(sslSocket, true);
            Conscrypt.setApplicationProtocols(sslSocket, (String[]) xc.j.f38346a.b(protocols).toArray(new String[0]));
        }
    }
}
