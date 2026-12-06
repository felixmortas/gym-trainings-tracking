package nc;

import Cc.C0717h;
import com.revenuecat.purchases.common.Constants;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p306wb.AbstractC2399p;

/* JADX INFO: renamed from: nc.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2237g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f32771c = new b(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C2237g f32772d = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f32773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Ac.c f32774b;

    /* JADX INFO: renamed from: nc.g$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f32775a = new ArrayList();

        /* JADX WARN: Multi-variable type inference failed */
        public final C2237g a() {
            return new C2237g(AbstractC2399p.J0(this.f32775a), null, 2, 0 == true ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: nc.g$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a(Certificate certificate) {
            kotlin.jvm.internal.q.g(certificate, "certificate");
            if (!(certificate instanceof X509Certificate)) {
                throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
            }
            return "sha256/" + b((X509Certificate) certificate).a();
        }

        public final C0717h b(X509Certificate x509Certificate) {
            kotlin.jvm.internal.q.g(x509Certificate, "<this>");
            C0717h.a aVar = C0717h.f1452d;
            byte[] encoded = x509Certificate.getPublicKey().getEncoded();
            kotlin.jvm.internal.q.f(encoded, "publicKey.encoded");
            return C0717h.a.g(aVar, encoded, 0, 0, 3, null).G();
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: nc.g$c */
    static final class c extends kotlin.jvm.internal.r implements Function0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f32777b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f32778c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(List list, String str) {
            super(0);
            this.f32777b = list;
            this.f32778c = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final List invoke() {
            List<Certificate> listA;
            Ac.c cVarD = C2237g.this.d();
            if (cVarD == null || (listA = cVarD.a(this.f32777b, this.f32778c)) == null) {
                listA = this.f32777b;
            }
            ArrayList arrayList = new ArrayList(AbstractC2399p.u(listA, 10));
            for (Certificate certificate : listA) {
                kotlin.jvm.internal.q.e(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                arrayList.add((X509Certificate) certificate);
            }
            return arrayList;
        }
    }

    public C2237g(Set pins, Ac.c cVar) {
        kotlin.jvm.internal.q.g(pins, "pins");
        this.f32773a = pins;
        this.f32774b = cVar;
    }

    public final void a(String hostname, List peerCertificates) {
        kotlin.jvm.internal.q.g(hostname, "hostname");
        kotlin.jvm.internal.q.g(peerCertificates, "peerCertificates");
        b(hostname, new c(peerCertificates, hostname));
    }

    public final void b(String hostname, Function0 cleanedPeerCertificatesFn) throws SSLPeerUnverifiedException {
        kotlin.jvm.internal.q.g(hostname, "hostname");
        kotlin.jvm.internal.q.g(cleanedPeerCertificatesFn, "cleanedPeerCertificatesFn");
        List listC = c(hostname);
        if (listC.isEmpty()) {
            return;
        }
        List<X509Certificate> list = (List) cleanedPeerCertificatesFn.invoke();
        for (X509Certificate x509Certificate : list) {
            Iterator it = listC.iterator();
            if (it.hasNext()) {
                android.support.v4.media.session.b.a(it.next());
                throw null;
            }
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Certificate pinning failure!");
        sb2.append("\n  Peer certificate chain:");
        for (X509Certificate x509Certificate2 : list) {
            sb2.append("\n    ");
            sb2.append(f32771c.a(x509Certificate2));
            sb2.append(": ");
            sb2.append(x509Certificate2.getSubjectDN().getName());
        }
        sb2.append("\n  Pinned certificates for ");
        sb2.append(hostname);
        sb2.append(Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR);
        Iterator it2 = listC.iterator();
        while (it2.hasNext()) {
            android.support.v4.media.session.b.a(it2.next());
            sb2.append("\n    ");
            sb2.append((Object) null);
        }
        String string = sb2.toString();
        kotlin.jvm.internal.q.f(string, "StringBuilder().apply(builderAction).toString()");
        throw new SSLPeerUnverifiedException(string);
    }

    public final List c(String hostname) {
        kotlin.jvm.internal.q.g(hostname, "hostname");
        Set set = this.f32773a;
        List listK = AbstractC2399p.k();
        Iterator it = set.iterator();
        if (!it.hasNext()) {
            return listK;
        }
        android.support.v4.media.session.b.a(it.next());
        throw null;
    }

    public final Ac.c d() {
        return this.f32774b;
    }

    public final C2237g e(Ac.c certificateChainCleaner) {
        kotlin.jvm.internal.q.g(certificateChainCleaner, "certificateChainCleaner");
        return kotlin.jvm.internal.q.b(this.f32774b, certificateChainCleaner) ? this : new C2237g(this.f32773a, certificateChainCleaner);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C2237g)) {
            return false;
        }
        C2237g c2237g = (C2237g) obj;
        return kotlin.jvm.internal.q.b(c2237g.f32773a, this.f32773a) && kotlin.jvm.internal.q.b(c2237g.f32774b, this.f32774b);
    }

    public int hashCode() {
        int iHashCode = (1517 + this.f32773a.hashCode()) * 41;
        Ac.c cVar = this.f32774b;
        return iHashCode + (cVar != null ? cVar.hashCode() : 0);
    }

    public /* synthetic */ C2237g(Set set, Ac.c cVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(set, (i10 & 2) != 0 ? null : cVar);
    }
}
