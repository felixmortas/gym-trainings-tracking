package Ac;

import Cc.Z;
import Rb.m;
import java.security.cert.Certificate;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements HostnameVerifier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f588a = new d();

    private d() {
    }

    private final String b(String str) {
        if (!d(str)) {
            return str;
        }
        Locale US = Locale.US;
        q.f(US, "US");
        String lowerCase = str.toLowerCase(US);
        q.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        return lowerCase;
    }

    private final List c(X509Certificate x509Certificate, int i10) {
        Object obj;
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return AbstractC2399p.k();
            }
            ArrayList arrayList = new ArrayList();
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && q.b(list.get(0), Integer.valueOf(i10)) && (obj = list.get(1)) != null) {
                    arrayList.add((String) obj);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return AbstractC2399p.k();
        }
    }

    private final boolean d(String str) {
        return str.length() == ((int) Z.b(str, 0, 0, 3, null));
    }

    private final boolean f(String str, String str2) {
        if (str != null && str.length() != 0 && !m.I(str, ".", false, 2, null) && !m.w(str, "..", false, 2, null) && str2 != null && str2.length() != 0 && !m.I(str2, ".", false, 2, null) && !m.w(str2, "..", false, 2, null)) {
            if (!m.w(str, ".", false, 2, null)) {
                str = str + com.amazon.a.a.o.c.a.b.f17916a;
            }
            String str3 = str;
            if (!m.w(str2, ".", false, 2, null)) {
                str2 = str2 + com.amazon.a.a.o.c.a.b.f17916a;
            }
            String strB = b(str2);
            if (!m.N(strB, "*", false, 2, null)) {
                return q.b(str3, strB);
            }
            if (!m.I(strB, "*.", false, 2, null) || m.Y(strB, '*', 1, false, 4, null) != -1 || str3.length() < strB.length() || q.b("*.", strB)) {
                return false;
            }
            String strSubstring = strB.substring(1);
            q.f(strSubstring, "this as java.lang.String).substring(startIndex)");
            if (!m.w(str3, strSubstring, false, 2, null)) {
                return false;
            }
            int length = str3.length() - strSubstring.length();
            return length <= 0 || m.e0(str3, com.amazon.a.a.o.c.a.b.f17916a, length + (-1), false, 4, null) == -1;
        }
        return false;
    }

    private final boolean g(String str, X509Certificate x509Certificate) {
        String strB = b(str);
        List listC = c(x509Certificate, 2);
        if (listC != null && listC.isEmpty()) {
            return false;
        }
        Iterator it = listC.iterator();
        while (it.hasNext()) {
            if (f588a.f(strB, (String) it.next())) {
                return true;
            }
        }
        return false;
    }

    private final boolean h(String str, X509Certificate x509Certificate) {
        String strE = oc.a.e(str);
        List listC = c(x509Certificate, 7);
        if (listC != null && listC.isEmpty()) {
            return false;
        }
        Iterator it = listC.iterator();
        while (it.hasNext()) {
            if (q.b(strE, oc.a.e((String) it.next()))) {
                return true;
            }
        }
        return false;
    }

    public final List a(X509Certificate certificate) {
        q.g(certificate, "certificate");
        return AbstractC2399p.q0(c(certificate, 7), c(certificate, 2));
    }

    public final boolean e(String host, X509Certificate certificate) {
        q.g(host, "host");
        q.g(certificate, "certificate");
        return oc.e.i(host) ? h(host, certificate) : g(host, certificate);
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String host, SSLSession session) {
        q.g(host, "host");
        q.g(session, "session");
        if (!d(host)) {
            return false;
        }
        try {
            Certificate certificate = session.getPeerCertificates()[0];
            q.e(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            return e(host, (X509Certificate) certificate);
        } catch (SSLException unused) {
            return false;
        }
    }
}
