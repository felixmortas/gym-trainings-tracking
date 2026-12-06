package xc;

import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2399p;
import yc.k;
import yc.l;
import yc.m;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends j {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0661a f38316e = new C0661a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final boolean f38317f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f38318d;

    /* JADX INFO: renamed from: xc.a$a, reason: collision with other inner class name */
    public static final class C0661a {
        public /* synthetic */ C0661a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final j a() {
            if (b()) {
                return new a();
            }
            return null;
        }

        public final boolean b() {
            return a.f38317f;
        }

        private C0661a() {
        }
    }

    static {
        f38317f = j.f38346a.h() && Build.VERSION.SDK_INT >= 29;
    }

    public a() {
        List listO = AbstractC2399p.o(yc.c.f38917a.a(), new l(yc.h.f38925f.d()), new l(k.f38939a.a()), new l(yc.i.f38933a.a()));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listO) {
            if (((m) obj).a()) {
                arrayList.add(obj);
            }
        }
        this.f38318d = arrayList;
    }

    @Override // xc.j
    public Ac.c c(X509TrustManager trustManager) {
        q.g(trustManager, "trustManager");
        yc.d dVarA = yc.d.f38918d.a(trustManager);
        return dVarA != null ? dVarA : super.c(trustManager);
    }

    @Override // xc.j
    public void e(SSLSocket sslSocket, String str, List protocols) {
        Object next;
        q.g(sslSocket, "sslSocket");
        q.g(protocols, "protocols");
        Iterator it = this.f38318d.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((m) next).b(sslSocket));
        m mVar = (m) next;
        if (mVar != null) {
            mVar.d(sslSocket, str, protocols);
        }
    }

    @Override // xc.j
    public String h(SSLSocket sslSocket) {
        Object next;
        q.g(sslSocket, "sslSocket");
        Iterator it = this.f38318d.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((m) next).b(sslSocket));
        m mVar = (m) next;
        if (mVar != null) {
            return mVar.c(sslSocket);
        }
        return null;
    }

    @Override // xc.j
    public boolean j(String hostname) {
        q.g(hostname, "hostname");
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(hostname);
    }
}
