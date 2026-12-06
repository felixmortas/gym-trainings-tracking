package tc;

import java.net.Proxy;
import kotlin.jvm.internal.q;
import nc.B;
import nc.u;

/* JADX INFO: loaded from: classes3.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f36064a = new i();

    private i() {
    }

    private final boolean b(B b10, Proxy.Type type) {
        return !b10.g() && type == Proxy.Type.HTTP;
    }

    public final String a(B request, Proxy.Type proxyType) {
        q.g(request, "request");
        q.g(proxyType, "proxyType");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(request.h());
        sb2.append(' ');
        i iVar = f36064a;
        if (iVar.b(request, proxyType)) {
            sb2.append(request.l());
        } else {
            sb2.append(iVar.c(request.l()));
        }
        sb2.append(" HTTP/1.1");
        String string = sb2.toString();
        q.f(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public final String c(u url) {
        q.g(url, "url");
        String strD = url.d();
        String strF = url.f();
        if (strF == null) {
            return strD;
        }
        return strD + '?' + strF;
    }
}
