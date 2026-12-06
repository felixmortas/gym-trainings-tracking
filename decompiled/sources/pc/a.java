package pc;

import Rb.m;
import java.net.Authenticator;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.SocketAddress;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import nc.B;
import nc.C2231a;
import nc.C2238h;
import nc.D;
import nc.F;
import nc.InterfaceC2232b;
import nc.o;
import nc.q;
import nc.u;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements InterfaceC2232b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final q f34584d;

    /* JADX INFO: renamed from: pc.a$a, reason: collision with other inner class name */
    public /* synthetic */ class C0608a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f34585a;

        static {
            int[] iArr = new int[Proxy.Type.values().length];
            try {
                iArr[Proxy.Type.DIRECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f34585a = iArr;
        }
    }

    public a(q defaultDns) {
        kotlin.jvm.internal.q.g(defaultDns, "defaultDns");
        this.f34584d = defaultDns;
    }

    private final InetAddress b(Proxy proxy, u uVar, q qVar) {
        Proxy.Type type = proxy.type();
        if ((type == null ? -1 : C0608a.f34585a[type.ordinal()]) == 1) {
            return (InetAddress) AbstractC2399p.c0(qVar.a(uVar.i()));
        }
        SocketAddress socketAddressAddress = proxy.address();
        kotlin.jvm.internal.q.e(socketAddressAddress, "null cannot be cast to non-null type java.net.InetSocketAddress");
        InetAddress address = ((InetSocketAddress) socketAddressAddress).getAddress();
        kotlin.jvm.internal.q.f(address, "address() as InetSocketAddress).address");
        return address;
    }

    @Override // nc.InterfaceC2232b
    public B a(F f10, D response) {
        Proxy proxy;
        q qVarC;
        PasswordAuthentication passwordAuthenticationRequestPasswordAuthentication;
        C2231a c2231aA;
        kotlin.jvm.internal.q.g(response, "response");
        List<C2238h> listI = response.i();
        B bJ0 = response.j0();
        u uVarL = bJ0.l();
        boolean z10 = response.j() == 407;
        if (f10 == null || (proxy = f10.b()) == null) {
            proxy = Proxy.NO_PROXY;
        }
        for (C2238h c2238h : listI) {
            if (m.x("Basic", c2238h.c(), true)) {
                if (f10 == null || (c2231aA = f10.a()) == null || (qVarC = c2231aA.c()) == null) {
                    qVarC = this.f34584d;
                }
                if (z10) {
                    SocketAddress socketAddressAddress = proxy.address();
                    kotlin.jvm.internal.q.e(socketAddressAddress, "null cannot be cast to non-null type java.net.InetSocketAddress");
                    InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                    String hostName = inetSocketAddress.getHostName();
                    kotlin.jvm.internal.q.f(proxy, "proxy");
                    passwordAuthenticationRequestPasswordAuthentication = Authenticator.requestPasswordAuthentication(hostName, b(proxy, uVarL, qVarC), inetSocketAddress.getPort(), uVarL.r(), c2238h.b(), c2238h.c(), uVarL.t(), Authenticator.RequestorType.PROXY);
                } else {
                    String strI = uVarL.i();
                    kotlin.jvm.internal.q.f(proxy, "proxy");
                    passwordAuthenticationRequestPasswordAuthentication = Authenticator.requestPasswordAuthentication(strI, b(proxy, uVarL, qVarC), uVarL.n(), uVarL.r(), c2238h.b(), c2238h.c(), uVarL.t(), Authenticator.RequestorType.SERVER);
                }
                if (passwordAuthenticationRequestPasswordAuthentication != null) {
                    String str = z10 ? "Proxy-Authorization" : "Authorization";
                    String userName = passwordAuthenticationRequestPasswordAuthentication.getUserName();
                    kotlin.jvm.internal.q.f(userName, "auth.userName");
                    char[] password = passwordAuthenticationRequestPasswordAuthentication.getPassword();
                    kotlin.jvm.internal.q.f(password, "auth.password");
                    return bJ0.i().e(str, o.a(userName, new String(password), c2238h.a())).b();
                }
            }
        }
        return null;
    }

    public /* synthetic */ a(q qVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? q.f32955b : qVar);
    }
}
