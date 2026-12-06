package P6;

import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f5808b = new d(new P6.e.a());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f5809c = new d(new P6.e.C0126e());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d f5810d = new d(new P6.e.g());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d f5811e = new d(new P6.e.f());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final d f5812f = new d(new P6.e.b());

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final d f5813g = new d(new P6.e.d());

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final d f5814h = new d(new P6.e.c());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f5815a;

    private static class b implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final P6.e f5816a;

        @Override // P6.d.e
        public Object a(String str) {
            Iterator it = d.b("GmsCore_OpenSSL", "AndroidOpenSSL").iterator();
            Exception exc = null;
            while (it.hasNext()) {
                try {
                    return this.f5816a.a(str, (Provider) it.next());
                } catch (Exception e10) {
                    if (exc == null) {
                        exc = e10;
                    }
                }
            }
            return this.f5816a.a(str, null);
        }

        private b(P6.e eVar) {
            this.f5816a = eVar;
        }
    }

    private static class c implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final P6.e f5817a;

        @Override // P6.d.e
        public Object a(String str) {
            return this.f5817a.a(str, null);
        }

        private c(P6.e eVar) {
            this.f5817a = eVar;
        }
    }

    /* JADX INFO: renamed from: P6.d$d, reason: collision with other inner class name */
    private static class C0125d implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final P6.e f5818a;

        @Override // P6.d.e
        public Object a(String str) throws GeneralSecurityException {
            Iterator it = d.b("GmsCore_OpenSSL", "AndroidOpenSSL", "Conscrypt").iterator();
            Exception exc = null;
            while (it.hasNext()) {
                try {
                    return this.f5818a.a(str, (Provider) it.next());
                } catch (Exception e10) {
                    if (exc == null) {
                        exc = e10;
                    }
                }
            }
            throw new GeneralSecurityException("No good Provider found.", exc);
        }

        private C0125d(P6.e eVar) {
            this.f5818a = eVar;
        }
    }

    private interface e {
        Object a(String str);
    }

    public d(P6.e eVar) {
        if (O6.b.c()) {
            this.f5815a = new C0125d(eVar);
        } else if (h.a()) {
            this.f5815a = new b(eVar);
        } else {
            this.f5815a = new c(eVar);
        }
    }

    public static List b(String... strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            Provider provider = Security.getProvider(str);
            if (provider != null) {
                arrayList.add(provider);
            }
        }
        return arrayList;
    }

    public Object a(String str) {
        return this.f5815a.a(str);
    }
}
