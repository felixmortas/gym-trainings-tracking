package nc;

import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: renamed from: nc.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2231a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q f32700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SocketFactory f32701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SSLSocketFactory f32702c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HostnameVerifier f32703d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C2237g f32704e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final InterfaceC2232b f32705f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Proxy f32706g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ProxySelector f32707h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final u f32708i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List f32709j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final List f32710k;

    public C2231a(String uriHost, int i10, q dns, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, C2237g c2237g, InterfaceC2232b proxyAuthenticator, Proxy proxy, List protocols, List connectionSpecs, ProxySelector proxySelector) {
        kotlin.jvm.internal.q.g(uriHost, "uriHost");
        kotlin.jvm.internal.q.g(dns, "dns");
        kotlin.jvm.internal.q.g(socketFactory, "socketFactory");
        kotlin.jvm.internal.q.g(proxyAuthenticator, "proxyAuthenticator");
        kotlin.jvm.internal.q.g(protocols, "protocols");
        kotlin.jvm.internal.q.g(connectionSpecs, "connectionSpecs");
        kotlin.jvm.internal.q.g(proxySelector, "proxySelector");
        this.f32700a = dns;
        this.f32701b = socketFactory;
        this.f32702c = sSLSocketFactory;
        this.f32703d = hostnameVerifier;
        this.f32704e = c2237g;
        this.f32705f = proxyAuthenticator;
        this.f32706g = proxy;
        this.f32707h = proxySelector;
        this.f32708i = new u.a().o(sSLSocketFactory != null ? "https" : "http").e(uriHost).k(i10).a();
        this.f32709j = oc.e.V(protocols);
        this.f32710k = oc.e.V(connectionSpecs);
    }

    public final C2237g a() {
        return this.f32704e;
    }

    public final List b() {
        return this.f32710k;
    }

    public final q c() {
        return this.f32700a;
    }

    public final boolean d(C2231a that) {
        kotlin.jvm.internal.q.g(that, "that");
        return kotlin.jvm.internal.q.b(this.f32700a, that.f32700a) && kotlin.jvm.internal.q.b(this.f32705f, that.f32705f) && kotlin.jvm.internal.q.b(this.f32709j, that.f32709j) && kotlin.jvm.internal.q.b(this.f32710k, that.f32710k) && kotlin.jvm.internal.q.b(this.f32707h, that.f32707h) && kotlin.jvm.internal.q.b(this.f32706g, that.f32706g) && kotlin.jvm.internal.q.b(this.f32702c, that.f32702c) && kotlin.jvm.internal.q.b(this.f32703d, that.f32703d) && kotlin.jvm.internal.q.b(this.f32704e, that.f32704e) && this.f32708i.n() == that.f32708i.n();
    }

    public final HostnameVerifier e() {
        return this.f32703d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C2231a)) {
            return false;
        }
        C2231a c2231a = (C2231a) obj;
        return kotlin.jvm.internal.q.b(this.f32708i, c2231a.f32708i) && d(c2231a);
    }

    public final List f() {
        return this.f32709j;
    }

    public final Proxy g() {
        return this.f32706g;
    }

    public final InterfaceC2232b h() {
        return this.f32705f;
    }

    public int hashCode() {
        return ((((((((((((((((((527 + this.f32708i.hashCode()) * 31) + this.f32700a.hashCode()) * 31) + this.f32705f.hashCode()) * 31) + this.f32709j.hashCode()) * 31) + this.f32710k.hashCode()) * 31) + this.f32707h.hashCode()) * 31) + Objects.hashCode(this.f32706g)) * 31) + Objects.hashCode(this.f32702c)) * 31) + Objects.hashCode(this.f32703d)) * 31) + Objects.hashCode(this.f32704e);
    }

    public final ProxySelector i() {
        return this.f32707h;
    }

    public final SocketFactory j() {
        return this.f32701b;
    }

    public final SSLSocketFactory k() {
        return this.f32702c;
    }

    public final u l() {
        return this.f32708i;
    }

    public String toString() {
        StringBuilder sb2;
        Object obj;
        StringBuilder sb3 = new StringBuilder();
        sb3.append("Address{");
        sb3.append(this.f32708i.i());
        sb3.append(':');
        sb3.append(this.f32708i.n());
        sb3.append(", ");
        if (this.f32706g != null) {
            sb2 = new StringBuilder();
            sb2.append("proxy=");
            obj = this.f32706g;
        } else {
            sb2 = new StringBuilder();
            sb2.append("proxySelector=");
            obj = this.f32707h;
        }
        sb2.append(obj);
        sb3.append(sb2.toString());
        sb3.append('}');
        return sb3.toString();
    }
}
