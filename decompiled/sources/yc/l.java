package yc;

import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f38941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private m f38942b;

    public interface a {
        boolean b(SSLSocket sSLSocket);

        m c(SSLSocket sSLSocket);
    }

    public l(a socketAdapterFactory) {
        q.g(socketAdapterFactory, "socketAdapterFactory");
        this.f38941a = socketAdapterFactory;
    }

    private final synchronized m e(SSLSocket sSLSocket) {
        try {
            if (this.f38942b == null && this.f38941a.b(sSLSocket)) {
                this.f38942b = this.f38941a.c(sSLSocket);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f38942b;
    }

    @Override // yc.m
    public boolean a() {
        return true;
    }

    @Override // yc.m
    public boolean b(SSLSocket sslSocket) {
        q.g(sslSocket, "sslSocket");
        return this.f38941a.b(sslSocket);
    }

    @Override // yc.m
    public String c(SSLSocket sslSocket) {
        q.g(sslSocket, "sslSocket");
        m mVarE = e(sslSocket);
        if (mVarE != null) {
            return mVarE.c(sslSocket);
        }
        return null;
    }

    @Override // yc.m
    public void d(SSLSocket sslSocket, String str, List protocols) {
        q.g(sslSocket, "sslSocket");
        q.g(protocols, "protocols");
        m mVarE = e(sslSocket);
        if (mVarE != null) {
            mVarE.d(sslSocket, str, protocols);
        }
    }
}
