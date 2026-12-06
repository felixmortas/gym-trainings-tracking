package Na;

import X9.g;
import Ya.h;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.function.Supplier;
import p012ab.A;
import p012ab.B;
import p012ab.z;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Na.b f5174a;

    /* JADX INFO: renamed from: Na.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C0106a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f5175a;

        static {
            int[] iArr = new int[h.values().length];
            f5175a = iArr;
            try {
                iArr[h.LEGACY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5175a[h.LATEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Na.b.a f5176a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f5177b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Long f5178c;

        /* synthetic */ b(Na.b.a aVar, C0106a c0106a) {
            this(aVar);
        }

        private g a() {
            Long l10 = this.f5177b;
            if (l10 != null) {
                return g.g(z.f10414g, l10);
            }
            Long l11 = this.f5178c;
            return l11 != null ? g.g(z.f10413f, l11) : g.b();
        }

        public void b(String str) {
            this.f5176a.c(str, a());
        }

        public void c(Throwable th) {
            b(th.getClass().getName());
        }

        public void d() {
            this.f5176a.d(a());
        }

        public void e(long j10) {
            if (this.f5178c != null) {
                throw new IllegalStateException("gRPC status code already set, can only set either gRPC or HTTP");
            }
            this.f5177b = Long.valueOf(j10);
        }

        private b(Na.b.a aVar) {
            this.f5176a = aVar;
        }
    }

    public a(h hVar, Supplier supplier, B b10, String str) {
        A aB = b10.e().b();
        int i10 = C0106a.f5175a[hVar.ordinal()];
        if (i10 == 1) {
            this.f5174a = c.l(b10.e()) ? new c(supplier, b10.e()) : d.f5194a;
        } else {
            if (i10 == 2) {
                this.f5174a = aB == A.PROFILE ? d.f5194a : new e(supplier, aB, b10, a(str));
                return;
            }
            throw new IllegalStateException("Unhandled case: " + hVar);
        }
    }

    static g a(String str) {
        try {
            URI uri = new URI(str);
            X9.h hVarA = g.a();
            String host = uri.getHost();
            if (host != null) {
                hVarA.b(z.f10411d, host);
            }
            int port = uri.getPort();
            if (port == -1) {
                String scheme = uri.getScheme();
                if ("https".equals(scheme)) {
                    port = 443;
                } else if ("http".equals(scheme)) {
                    port = 80;
                }
            }
            if (port != -1) {
                hVarA.e(z.f10412e, port);
            }
            return hVarA.a();
        } catch (URISyntaxException unused) {
            return g.b();
        }
    }

    public b b(int i10) {
        return new b(this.f5174a.a(i10), null);
    }
}
