package nc;

import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes3.dex */
public final class s {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f32959e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final G f32960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C2239i f32961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f32962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lazy f32963d;

    public static final class a {

        /* JADX INFO: renamed from: nc.s$a$a, reason: collision with other inner class name */
        static final class C0598a extends kotlin.jvm.internal.r implements Function0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ List f32964a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0598a(List list) {
                super(0);
                this.f32964a = list;
            }

            @Override // kotlin.jvm.functions.Function0
            public final List invoke() {
                return this.f32964a;
            }
        }

        static final class b extends kotlin.jvm.internal.r implements Function0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ List f32965a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(List list) {
                super(0);
                this.f32965a = list;
            }

            @Override // kotlin.jvm.functions.Function0
            public final List invoke() {
                return this.f32965a;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final List c(Certificate[] certificateArr) {
            return certificateArr != null ? oc.e.w(Arrays.copyOf(certificateArr, certificateArr.length)) : AbstractC2399p.k();
        }

        public final s a(SSLSession sSLSession) throws IOException {
            List listK;
            kotlin.jvm.internal.q.g(sSLSession, "<this>");
            String cipherSuite = sSLSession.getCipherSuite();
            if (cipherSuite == null) {
                throw new IllegalStateException("cipherSuite == null");
            }
            if (kotlin.jvm.internal.q.b(cipherSuite, "TLS_NULL_WITH_NULL_NULL") ? true : kotlin.jvm.internal.q.b(cipherSuite, "SSL_NULL_WITH_NULL_NULL")) {
                throw new IOException("cipherSuite == " + cipherSuite);
            }
            C2239i c2239iB = C2239i.f32835b.b(cipherSuite);
            String protocol = sSLSession.getProtocol();
            if (protocol == null) {
                throw new IllegalStateException("tlsVersion == null");
            }
            if (kotlin.jvm.internal.q.b("NONE", protocol)) {
                throw new IOException("tlsVersion == NONE");
            }
            G gA = G.f32692b.a(protocol);
            try {
                listK = c(sSLSession.getPeerCertificates());
            } catch (SSLPeerUnverifiedException unused) {
                listK = AbstractC2399p.k();
            }
            return new s(gA, c2239iB, c(sSLSession.getLocalCertificates()), new b(listK));
        }

        public final s b(G tlsVersion, C2239i cipherSuite, List peerCertificates, List localCertificates) {
            kotlin.jvm.internal.q.g(tlsVersion, "tlsVersion");
            kotlin.jvm.internal.q.g(cipherSuite, "cipherSuite");
            kotlin.jvm.internal.q.g(peerCertificates, "peerCertificates");
            kotlin.jvm.internal.q.g(localCertificates, "localCertificates");
            return new s(tlsVersion, cipherSuite, oc.e.V(localCertificates), new C0598a(oc.e.V(peerCertificates)));
        }

        private a() {
        }
    }

    static final class b extends kotlin.jvm.internal.r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0 f32966a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Function0 function0) {
            super(0);
            this.f32966a = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final List invoke() {
            try {
                return (List) this.f32966a.invoke();
            } catch (SSLPeerUnverifiedException unused) {
                return AbstractC2399p.k();
            }
        }
    }

    public s(G tlsVersion, C2239i cipherSuite, List localCertificates, Function0 peerCertificatesFn) {
        kotlin.jvm.internal.q.g(tlsVersion, "tlsVersion");
        kotlin.jvm.internal.q.g(cipherSuite, "cipherSuite");
        kotlin.jvm.internal.q.g(localCertificates, "localCertificates");
        kotlin.jvm.internal.q.g(peerCertificatesFn, "peerCertificatesFn");
        this.f32960a = tlsVersion;
        this.f32961b = cipherSuite;
        this.f32962c = localCertificates;
        this.f32963d = p293vb.k.a(new b(peerCertificatesFn));
    }

    private final String b(Certificate certificate) {
        if (certificate instanceof X509Certificate) {
            return ((X509Certificate) certificate).getSubjectDN().toString();
        }
        String type = certificate.getType();
        kotlin.jvm.internal.q.f(type, "type");
        return type;
    }

    public final C2239i a() {
        return this.f32961b;
    }

    public final List c() {
        return this.f32962c;
    }

    public final List d() {
        return (List) this.f32963d.getValue();
    }

    public final G e() {
        return this.f32960a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return sVar.f32960a == this.f32960a && kotlin.jvm.internal.q.b(sVar.f32961b, this.f32961b) && kotlin.jvm.internal.q.b(sVar.d(), d()) && kotlin.jvm.internal.q.b(sVar.f32962c, this.f32962c);
    }

    public int hashCode() {
        return ((((((527 + this.f32960a.hashCode()) * 31) + this.f32961b.hashCode()) * 31) + d().hashCode()) * 31) + this.f32962c.hashCode();
    }

    public String toString() {
        List listD = d();
        ArrayList arrayList = new ArrayList(AbstractC2399p.u(listD, 10));
        Iterator it = listD.iterator();
        while (it.hasNext()) {
            arrayList.add(b((Certificate) it.next()));
        }
        String string = arrayList.toString();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Handshake{tlsVersion=");
        sb2.append(this.f32960a);
        sb2.append(" cipherSuite=");
        sb2.append(this.f32961b);
        sb2.append(" peerCertificates=");
        sb2.append(string);
        sb2.append(" localCertificates=");
        List list = this.f32962c;
        ArrayList arrayList2 = new ArrayList(AbstractC2399p.u(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(b((Certificate) it2.next()));
        }
        sb2.append(arrayList2);
        sb2.append('}');
        return sb2.toString();
    }
}
