package La;

import java.util.concurrent.ExecutorService;
import java.util.function.Supplier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes2.dex */
public abstract class p {
    public static p a(String str, Ja.a aVar, boolean z10, String str2, long j10, long j11, Supplier supplier, Za.e eVar, Za.f fVar, SSLContext sSLContext, X509TrustManager x509TrustManager, ExecutorService executorService) {
        return new a(str, aVar, z10, str2, j10, j11, supplier, eVar, fVar, sSLContext, x509TrustManager, executorService);
    }

    public abstract Ja.a b();

    public abstract long c();

    public abstract String d();

    public abstract String e();

    public abstract ExecutorService f();

    public abstract boolean g();

    public abstract Supplier h();

    public abstract Za.e i();

    public abstract Za.f j();

    public abstract SSLContext k();

    public abstract long l();

    public abstract X509TrustManager m();
}
