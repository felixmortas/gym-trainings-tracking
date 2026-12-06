package nc;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes3.dex */
public final class l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f32905e = new b(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final C2239i[] f32906f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final C2239i[] f32907g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final l f32908h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final l f32909i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final l f32910j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final l f32911k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f32912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f32913b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String[] f32914c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String[] f32915d;

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    static {
        C2239i c2239i = C2239i.f32876o1;
        C2239i c2239i2 = C2239i.f32879p1;
        C2239i c2239i3 = C2239i.f32882q1;
        C2239i c2239i4 = C2239i.f32834a1;
        C2239i c2239i5 = C2239i.f32846e1;
        C2239i c2239i6 = C2239i.f32837b1;
        C2239i c2239i7 = C2239i.f32849f1;
        C2239i c2239i8 = C2239i.f32867l1;
        C2239i c2239i9 = C2239i.f32864k1;
        C2239i[] c2239iArr = {c2239i, c2239i2, c2239i3, c2239i4, c2239i5, c2239i6, c2239i7, c2239i8, c2239i9};
        f32906f = c2239iArr;
        C2239i[] c2239iArr2 = {c2239i, c2239i2, c2239i3, c2239i4, c2239i5, c2239i6, c2239i7, c2239i8, c2239i9, C2239i.f32804L0, C2239i.f32806M0, C2239i.f32860j0, C2239i.f32863k0, C2239i.f32795H, C2239i.f32803L, C2239i.f32865l};
        f32907g = c2239iArr2;
        a aVarC = new a(true).c((C2239i[]) Arrays.copyOf(c2239iArr, c2239iArr.length));
        G g10 = G.TLS_1_3;
        G g11 = G.TLS_1_2;
        f32908h = aVarC.f(g10, g11).d(true).a();
        f32909i = new a(true).c((C2239i[]) Arrays.copyOf(c2239iArr2, c2239iArr2.length)).f(g10, g11).d(true).a();
        f32910j = new a(true).c((C2239i[]) Arrays.copyOf(c2239iArr2, c2239iArr2.length)).f(g10, g11, G.TLS_1_1, G.TLS_1_0).d(true).a();
        f32911k = new a(false).a();
    }

    public l(boolean z10, boolean z11, String[] strArr, String[] strArr2) {
        this.f32912a = z10;
        this.f32913b = z11;
        this.f32914c = strArr;
        this.f32915d = strArr2;
    }

    private final l g(SSLSocket sSLSocket, boolean z10) {
        String[] cipherSuitesIntersection;
        String[] tlsVersionsIntersection;
        if (this.f32914c != null) {
            String[] enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
            kotlin.jvm.internal.q.f(enabledCipherSuites, "sslSocket.enabledCipherSuites");
            cipherSuitesIntersection = oc.e.E(enabledCipherSuites, this.f32914c, C2239i.f32835b.c());
        } else {
            cipherSuitesIntersection = sSLSocket.getEnabledCipherSuites();
        }
        if (this.f32915d != null) {
            String[] enabledProtocols = sSLSocket.getEnabledProtocols();
            kotlin.jvm.internal.q.f(enabledProtocols, "sslSocket.enabledProtocols");
            tlsVersionsIntersection = oc.e.E(enabledProtocols, this.f32915d, p345zb.a.b());
        } else {
            tlsVersionsIntersection = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        kotlin.jvm.internal.q.f(supportedCipherSuites, "supportedCipherSuites");
        int iX = oc.e.x(supportedCipherSuites, "TLS_FALLBACK_SCSV", C2239i.f32835b.c());
        if (z10 && iX != -1) {
            kotlin.jvm.internal.q.f(cipherSuitesIntersection, "cipherSuitesIntersection");
            String str = supportedCipherSuites[iX];
            kotlin.jvm.internal.q.f(str, "supportedCipherSuites[indexOfFallbackScsv]");
            cipherSuitesIntersection = oc.e.o(cipherSuitesIntersection, str);
        }
        a aVar = new a(this);
        kotlin.jvm.internal.q.f(cipherSuitesIntersection, "cipherSuitesIntersection");
        a aVarB = aVar.b((String[]) Arrays.copyOf(cipherSuitesIntersection, cipherSuitesIntersection.length));
        kotlin.jvm.internal.q.f(tlsVersionsIntersection, "tlsVersionsIntersection");
        return aVarB.e((String[]) Arrays.copyOf(tlsVersionsIntersection, tlsVersionsIntersection.length)).a();
    }

    public final void c(SSLSocket sslSocket, boolean z10) {
        kotlin.jvm.internal.q.g(sslSocket, "sslSocket");
        l lVarG = g(sslSocket, z10);
        if (lVarG.i() != null) {
            sslSocket.setEnabledProtocols(lVarG.f32915d);
        }
        if (lVarG.d() != null) {
            sslSocket.setEnabledCipherSuites(lVarG.f32914c);
        }
    }

    public final List d() {
        String[] strArr = this.f32914c;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(C2239i.f32835b.b(str));
        }
        return AbstractC2399p.F0(arrayList);
    }

    public final boolean e(SSLSocket socket) {
        kotlin.jvm.internal.q.g(socket, "socket");
        if (!this.f32912a) {
            return false;
        }
        String[] strArr = this.f32915d;
        if (strArr != null && !oc.e.u(strArr, socket.getEnabledProtocols(), p345zb.a.b())) {
            return false;
        }
        String[] strArr2 = this.f32914c;
        return strArr2 == null || oc.e.u(strArr2, socket.getEnabledCipherSuites(), C2239i.f32835b.c());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        boolean z10 = this.f32912a;
        l lVar = (l) obj;
        if (z10 != lVar.f32912a) {
            return false;
        }
        return !z10 || (Arrays.equals(this.f32914c, lVar.f32914c) && Arrays.equals(this.f32915d, lVar.f32915d) && this.f32913b == lVar.f32913b);
    }

    public final boolean f() {
        return this.f32912a;
    }

    public final boolean h() {
        return this.f32913b;
    }

    public int hashCode() {
        if (!this.f32912a) {
            return 17;
        }
        String[] strArr = this.f32914c;
        int iHashCode = (527 + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
        String[] strArr2 = this.f32915d;
        return ((iHashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0)) * 31) + (!this.f32913b ? 1 : 0);
    }

    public final List i() {
        String[] strArr = this.f32915d;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(G.f32692b.a(str));
        }
        return AbstractC2399p.F0(arrayList);
    }

    public String toString() {
        if (!this.f32912a) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + Objects.toString(d(), "[all enabled]") + ", tlsVersions=" + Objects.toString(i(), "[all enabled]") + ", supportsTlsExtensions=" + this.f32913b + ')';
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f32916a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String[] f32917b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String[] f32918c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f32919d;

        public a(boolean z10) {
            this.f32916a = z10;
        }

        public final l a() {
            return new l(this.f32916a, this.f32919d, this.f32917b, this.f32918c);
        }

        public final a b(String... cipherSuites) {
            kotlin.jvm.internal.q.g(cipherSuites, "cipherSuites");
            if (!this.f32916a) {
                throw new IllegalArgumentException("no cipher suites for cleartext connections");
            }
            if (cipherSuites.length == 0) {
                throw new IllegalArgumentException("At least one cipher suite is required");
            }
            this.f32917b = (String[]) cipherSuites.clone();
            return this;
        }

        public final a c(C2239i... cipherSuites) {
            kotlin.jvm.internal.q.g(cipherSuites, "cipherSuites");
            if (!this.f32916a) {
                throw new IllegalArgumentException("no cipher suites for cleartext connections");
            }
            ArrayList arrayList = new ArrayList(cipherSuites.length);
            for (C2239i c2239i : cipherSuites) {
                arrayList.add(c2239i.c());
            }
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            return b((String[]) Arrays.copyOf(strArr, strArr.length));
        }

        public final a d(boolean z10) {
            if (!this.f32916a) {
                throw new IllegalArgumentException("no TLS extensions for cleartext connections");
            }
            this.f32919d = z10;
            return this;
        }

        public final a e(String... tlsVersions) {
            kotlin.jvm.internal.q.g(tlsVersions, "tlsVersions");
            if (!this.f32916a) {
                throw new IllegalArgumentException("no TLS versions for cleartext connections");
            }
            if (tlsVersions.length == 0) {
                throw new IllegalArgumentException("At least one TLS version is required");
            }
            this.f32918c = (String[]) tlsVersions.clone();
            return this;
        }

        public final a f(G... tlsVersions) {
            kotlin.jvm.internal.q.g(tlsVersions, "tlsVersions");
            if (!this.f32916a) {
                throw new IllegalArgumentException("no TLS versions for cleartext connections");
            }
            ArrayList arrayList = new ArrayList(tlsVersions.length);
            for (G g10 : tlsVersions) {
                arrayList.add(g10.b());
            }
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            return e((String[]) Arrays.copyOf(strArr, strArr.length));
        }

        public a(l connectionSpec) {
            kotlin.jvm.internal.q.g(connectionSpec, "connectionSpec");
            this.f32916a = connectionSpec.f();
            this.f32917b = connectionSpec.f32914c;
            this.f32918c = connectionSpec.f32915d;
            this.f32919d = connectionSpec.h();
        }
    }
}
