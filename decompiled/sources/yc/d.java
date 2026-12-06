package yc;

import android.net.http.X509TrustManagerExtensions;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends Ac.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f38918d = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final X509TrustManager f38919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final X509TrustManagerExtensions f38920c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final d a(X509TrustManager trustManager) {
            X509TrustManagerExtensions x509TrustManagerExtensions;
            q.g(trustManager, "trustManager");
            try {
                x509TrustManagerExtensions = new X509TrustManagerExtensions(trustManager);
            } catch (IllegalArgumentException unused) {
                x509TrustManagerExtensions = null;
            }
            if (x509TrustManagerExtensions != null) {
                return new d(trustManager, x509TrustManagerExtensions);
            }
            return null;
        }

        private a() {
        }
    }

    public d(X509TrustManager trustManager, X509TrustManagerExtensions x509TrustManagerExtensions) {
        q.g(trustManager, "trustManager");
        q.g(x509TrustManagerExtensions, "x509TrustManagerExtensions");
        this.f38919b = trustManager;
        this.f38920c = x509TrustManagerExtensions;
    }

    @Override // Ac.c
    public List a(List chain, String hostname) throws SSLPeerUnverifiedException {
        q.g(chain, "chain");
        q.g(hostname, "hostname");
        try {
            List<X509Certificate> listCheckServerTrusted = this.f38920c.checkServerTrusted((X509Certificate[]) chain.toArray(new X509Certificate[0]), CipherStorageKeystoreRsaEcb.ALGORITHM_RSA, hostname);
            q.f(listCheckServerTrusted, "x509TrustManagerExtensio…ficates, \"RSA\", hostname)");
            return listCheckServerTrusted;
        } catch (CertificateException e10) {
            SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e10.getMessage());
            sSLPeerUnverifiedException.initCause(e10);
            throw sSLPeerUnverifiedException;
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof d) && ((d) obj).f38919b == this.f38919b;
    }

    public int hashCode() {
        return System.identityHashCode(this.f38919b);
    }
}
