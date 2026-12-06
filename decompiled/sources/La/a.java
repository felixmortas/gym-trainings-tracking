package La;

import java.util.concurrent.ExecutorService;
import java.util.function.Supplier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes2.dex */
final class a extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f4552b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f4553c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f4554d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f4555e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Supplier f4556f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Za.f f4557g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final SSLContext f4558h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final X509TrustManager f4559i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ExecutorService f4560j;

    a(String str, Ja.a aVar, boolean z10, String str2, long j10, long j11, Supplier supplier, Za.e eVar, Za.f fVar, SSLContext sSLContext, X509TrustManager x509TrustManager, ExecutorService executorService) {
        if (str == null) {
            throw new NullPointerException("Null endpoint");
        }
        this.f4551a = str;
        this.f4552b = z10;
        if (str2 == null) {
            throw new NullPointerException("Null contentType");
        }
        this.f4553c = str2;
        this.f4554d = j10;
        this.f4555e = j11;
        if (supplier == null) {
            throw new NullPointerException("Null headersSupplier");
        }
        this.f4556f = supplier;
        this.f4557g = fVar;
        this.f4558h = sSLContext;
        this.f4559i = x509TrustManager;
        this.f4560j = executorService;
    }

    @Override // La.p
    public Ja.a b() {
        return null;
    }

    @Override // La.p
    public long c() {
        return this.f4555e;
    }

    @Override // La.p
    public String d() {
        return this.f4553c;
    }

    @Override // La.p
    public String e() {
        return this.f4551a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p) {
            p pVar = (p) obj;
            if (this.f4551a.equals(pVar.e())) {
                pVar.b();
                if (this.f4552b == pVar.g() && this.f4553c.equals(pVar.d()) && this.f4554d == pVar.l() && this.f4555e == pVar.c() && this.f4556f.equals(pVar.h())) {
                    pVar.i();
                    Za.f fVar = this.f4557g;
                    if (fVar != null ? fVar.equals(pVar.j()) : pVar.j() == null) {
                        SSLContext sSLContext = this.f4558h;
                        if (sSLContext != null ? sSLContext.equals(pVar.k()) : pVar.k() == null) {
                            X509TrustManager x509TrustManager = this.f4559i;
                            if (x509TrustManager != null ? x509TrustManager.equals(pVar.m()) : pVar.m() == null) {
                                ExecutorService executorService = this.f4560j;
                                if (executorService != null ? executorService.equals(pVar.f()) : pVar.f() == null) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // La.p
    public ExecutorService f() {
        return this.f4560j;
    }

    @Override // La.p
    public boolean g() {
        return this.f4552b;
    }

    @Override // La.p
    public Supplier h() {
        return this.f4556f;
    }

    public int hashCode() {
        int iHashCode = (((((this.f4551a.hashCode() ^ 1000003) * (-721379959)) ^ (this.f4552b ? 1231 : 1237)) * 1000003) ^ this.f4553c.hashCode()) * 1000003;
        long j10 = this.f4554d;
        int i10 = (iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f4555e;
        int iHashCode2 = (((i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ this.f4556f.hashCode()) * (-721379959);
        Za.f fVar = this.f4557g;
        int iHashCode3 = (iHashCode2 ^ (fVar == null ? 0 : fVar.hashCode())) * 1000003;
        SSLContext sSLContext = this.f4558h;
        int iHashCode4 = (iHashCode3 ^ (sSLContext == null ? 0 : sSLContext.hashCode())) * 1000003;
        X509TrustManager x509TrustManager = this.f4559i;
        int iHashCode5 = (iHashCode4 ^ (x509TrustManager == null ? 0 : x509TrustManager.hashCode())) * 1000003;
        ExecutorService executorService = this.f4560j;
        return iHashCode5 ^ (executorService != null ? executorService.hashCode() : 0);
    }

    @Override // La.p
    public Za.e i() {
        return null;
    }

    @Override // La.p
    public Za.f j() {
        return this.f4557g;
    }

    @Override // La.p
    public SSLContext k() {
        return this.f4558h;
    }

    @Override // La.p
    public long l() {
        return this.f4554d;
    }

    @Override // La.p
    public X509TrustManager m() {
        return this.f4559i;
    }

    public String toString() {
        return "HttpSenderConfig{endpoint=" + this.f4551a + ", compressor=" + ((Object) null) + ", exportAsJson=" + this.f4552b + ", contentType=" + this.f4553c + ", timeoutNanos=" + this.f4554d + ", connectTimeoutNanos=" + this.f4555e + ", headersSupplier=" + this.f4556f + ", proxyOptions=" + ((Object) null) + ", retryPolicy=" + this.f4557g + ", sslContext=" + this.f4558h + ", trustManager=" + this.f4559i + ", executorService=" + this.f4560j + "}";
    }
}
