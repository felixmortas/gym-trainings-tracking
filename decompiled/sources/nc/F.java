package nc;

import java.net.InetSocketAddress;
import java.net.Proxy;

/* JADX INFO: loaded from: classes3.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2231a f32689a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Proxy f32690b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InetSocketAddress f32691c;

    public F(C2231a address, Proxy proxy, InetSocketAddress socketAddress) {
        kotlin.jvm.internal.q.g(address, "address");
        kotlin.jvm.internal.q.g(proxy, "proxy");
        kotlin.jvm.internal.q.g(socketAddress, "socketAddress");
        this.f32689a = address;
        this.f32690b = proxy;
        this.f32691c = socketAddress;
    }

    public final C2231a a() {
        return this.f32689a;
    }

    public final Proxy b() {
        return this.f32690b;
    }

    public final boolean c() {
        return this.f32689a.k() != null && this.f32690b.type() == Proxy.Type.HTTP;
    }

    public final InetSocketAddress d() {
        return this.f32691c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof F)) {
            return false;
        }
        F f10 = (F) obj;
        return kotlin.jvm.internal.q.b(f10.f32689a, this.f32689a) && kotlin.jvm.internal.q.b(f10.f32690b, this.f32690b) && kotlin.jvm.internal.q.b(f10.f32691c, this.f32691c);
    }

    public int hashCode() {
        return ((((527 + this.f32689a.hashCode()) * 31) + this.f32690b.hashCode()) * 31) + this.f32691c.hashCode();
    }

    public String toString() {
        return "Route{" + this.f32691c + '}';
    }
}
