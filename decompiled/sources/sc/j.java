package sc;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import nc.C2231a;
import nc.F;
import nc.InterfaceC2235e;
import nc.r;
import nc.u;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes3.dex */
public final class j {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f35802i = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2231a f35803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f35804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC2235e f35805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final r f35806d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List f35807e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f35808f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List f35809g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f35810h;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a(InetSocketAddress inetSocketAddress) {
            q.g(inetSocketAddress, "<this>");
            InetAddress address = inetSocketAddress.getAddress();
            if (address == null) {
                String hostName = inetSocketAddress.getHostName();
                q.f(hostName, "hostName");
                return hostName;
            }
            String hostAddress = address.getHostAddress();
            q.f(hostAddress, "address.hostAddress");
            return hostAddress;
        }

        private a() {
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f35811a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f35812b;

        public b(List routes) {
            q.g(routes, "routes");
            this.f35811a = routes;
        }

        public final List a() {
            return this.f35811a;
        }

        public final boolean b() {
            return this.f35812b < this.f35811a.size();
        }

        public final F c() {
            if (!b()) {
                throw new NoSuchElementException();
            }
            List list = this.f35811a;
            int i10 = this.f35812b;
            this.f35812b = i10 + 1;
            return (F) list.get(i10);
        }
    }

    public j(C2231a address, h routeDatabase, InterfaceC2235e call, r eventListener) {
        q.g(address, "address");
        q.g(routeDatabase, "routeDatabase");
        q.g(call, "call");
        q.g(eventListener, "eventListener");
        this.f35803a = address;
        this.f35804b = routeDatabase;
        this.f35805c = call;
        this.f35806d = eventListener;
        this.f35807e = AbstractC2399p.k();
        this.f35809g = AbstractC2399p.k();
        this.f35810h = new ArrayList();
        f(address.l(), address.g());
    }

    private final boolean b() {
        return this.f35808f < this.f35807e.size();
    }

    private final Proxy d() throws SocketException, UnknownHostException {
        if (b()) {
            List list = this.f35807e;
            int i10 = this.f35808f;
            this.f35808f = i10 + 1;
            Proxy proxy = (Proxy) list.get(i10);
            e(proxy);
            return proxy;
        }
        throw new SocketException("No route to " + this.f35803a.l().i() + "; exhausted proxy configurations: " + this.f35807e);
    }

    private final void e(Proxy proxy) throws SocketException, UnknownHostException {
        String strI;
        int iN;
        List listA;
        ArrayList arrayList = new ArrayList();
        this.f35809g = arrayList;
        if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
            strI = this.f35803a.l().i();
            iN = this.f35803a.l().n();
        } else {
            SocketAddress proxyAddress = proxy.address();
            if (!(proxyAddress instanceof InetSocketAddress)) {
                throw new IllegalArgumentException(("Proxy.address() is not an InetSocketAddress: " + proxyAddress.getClass()).toString());
            }
            a aVar = f35802i;
            q.f(proxyAddress, "proxyAddress");
            InetSocketAddress inetSocketAddress = (InetSocketAddress) proxyAddress;
            strI = aVar.a(inetSocketAddress);
            iN = inetSocketAddress.getPort();
        }
        if (1 > iN || iN >= 65536) {
            throw new SocketException("No route to " + strI + ':' + iN + "; port is out of range");
        }
        if (proxy.type() == Proxy.Type.SOCKS) {
            arrayList.add(InetSocketAddress.createUnresolved(strI, iN));
            return;
        }
        if (oc.e.i(strI)) {
            listA = AbstractC2399p.e(InetAddress.getByName(strI));
        } else {
            this.f35806d.n(this.f35805c, strI);
            listA = this.f35803a.c().a(strI);
            if (listA.isEmpty()) {
                throw new UnknownHostException(this.f35803a.c() + " returned no addresses for " + strI);
            }
            this.f35806d.m(this.f35805c, strI, listA);
        }
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            arrayList.add(new InetSocketAddress((InetAddress) it.next(), iN));
        }
    }

    private final void f(u uVar, Proxy proxy) {
        this.f35806d.p(this.f35805c, uVar);
        List listG = g(proxy, uVar, this);
        this.f35807e = listG;
        this.f35808f = 0;
        this.f35806d.o(this.f35805c, uVar, listG);
    }

    private static final List g(Proxy proxy, u uVar, j jVar) {
        if (proxy != null) {
            return AbstractC2399p.e(proxy);
        }
        URI uriS = uVar.s();
        if (uriS.getHost() == null) {
            return oc.e.w(Proxy.NO_PROXY);
        }
        List<Proxy> proxiesOrNull = jVar.f35803a.i().select(uriS);
        if (proxiesOrNull == null || proxiesOrNull.isEmpty()) {
            return oc.e.w(Proxy.NO_PROXY);
        }
        q.f(proxiesOrNull, "proxiesOrNull");
        return oc.e.V(proxiesOrNull);
    }

    public final boolean a() {
        return b() || !this.f35810h.isEmpty();
    }

    public final b c() {
        if (!a()) {
            throw new NoSuchElementException();
        }
        ArrayList arrayList = new ArrayList();
        while (b()) {
            Proxy proxyD = d();
            Iterator it = this.f35809g.iterator();
            while (it.hasNext()) {
                F f10 = new F(this.f35803a, proxyD, (InetSocketAddress) it.next());
                if (this.f35804b.c(f10)) {
                    this.f35810h.add(f10);
                } else {
                    arrayList.add(f10);
                }
            }
            if (!arrayList.isEmpty()) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            AbstractC2399p.y(arrayList, this.f35810h);
            this.f35810h.clear();
        }
        return new b(arrayList);
    }
}
