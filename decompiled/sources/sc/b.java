package sc;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.q;
import nc.l;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f35713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f35714b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f35715c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f35716d;

    public b(List connectionSpecs) {
        q.g(connectionSpecs, "connectionSpecs");
        this.f35713a = connectionSpecs;
    }

    private final boolean c(SSLSocket sSLSocket) {
        int size = this.f35713a.size();
        for (int i10 = this.f35714b; i10 < size; i10++) {
            if (((l) this.f35713a.get(i10)).e(sSLSocket)) {
                return true;
            }
        }
        return false;
    }

    public final l a(SSLSocket sslSocket) throws UnknownServiceException {
        l lVar;
        q.g(sslSocket, "sslSocket");
        int i10 = this.f35714b;
        int size = this.f35713a.size();
        while (true) {
            if (i10 >= size) {
                lVar = null;
                break;
            }
            lVar = (l) this.f35713a.get(i10);
            if (lVar.e(sslSocket)) {
                this.f35714b = i10 + 1;
                break;
            }
            i10++;
        }
        if (lVar != null) {
            this.f35715c = c(sslSocket);
            lVar.c(sslSocket, this.f35716d);
            return lVar;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Unable to find acceptable protocols. isFallback=");
        sb2.append(this.f35716d);
        sb2.append(", modes=");
        sb2.append(this.f35713a);
        sb2.append(", supported protocols=");
        String[] enabledProtocols = sslSocket.getEnabledProtocols();
        q.d(enabledProtocols);
        String string = Arrays.toString(enabledProtocols);
        q.f(string, "toString(this)");
        sb2.append(string);
        throw new UnknownServiceException(sb2.toString());
    }

    public final boolean b(IOException e10) {
        q.g(e10, "e");
        this.f35716d = true;
        if (!this.f35715c || (e10 instanceof ProtocolException) || (e10 instanceof InterruptedIOException)) {
            return false;
        }
        return (((e10 instanceof SSLHandshakeException) && (e10.getCause() instanceof CertificateException)) || (e10 instanceof SSLPeerUnverifiedException) || !(e10 instanceof SSLException)) ? false : true;
    }
}
