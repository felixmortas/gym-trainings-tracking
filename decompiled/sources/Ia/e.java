package Ia;

import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509KeyManager;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes2.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private X509KeyManager f3653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private X509TrustManager f3654b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SSLContext f3655c;

    public SSLContext a() {
        SSLContext sSLContext = this.f3655c;
        if (sSLContext != null) {
            return sSLContext;
        }
        try {
            SSLContext sSLContext2 = SSLContext.getInstance("TLS");
            X509KeyManager x509KeyManager = this.f3653a;
            KeyManager[] keyManagerArr = x509KeyManager == null ? null : new KeyManager[]{x509KeyManager};
            X509TrustManager x509TrustManager = this.f3654b;
            sSLContext2.init(keyManagerArr, x509TrustManager == null ? null : new TrustManager[]{x509TrustManager}, null);
            return sSLContext2;
        } catch (KeyManagementException | NoSuchAlgorithmException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public X509TrustManager b() {
        return this.f3654b;
    }
}
