package nc;

import java.io.Closeable;
import java.util.List;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes3.dex */
public final class D implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B f32655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final A f32656b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f32657c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f32658d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final s f32659e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final t f32660f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final E f32661g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final D f32662h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final D f32663i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final D f32664j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f32665k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f32666l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final sc.c f32667m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private C2234d f32668n;

    public D(B request, A protocol, String message, int i10, s sVar, t headers, E e10, D d10, D d11, D d12, long j10, long j11, sc.c cVar) {
        kotlin.jvm.internal.q.g(request, "request");
        kotlin.jvm.internal.q.g(protocol, "protocol");
        kotlin.jvm.internal.q.g(message, "message");
        kotlin.jvm.internal.q.g(headers, "headers");
        this.f32655a = request;
        this.f32656b = protocol;
        this.f32657c = message;
        this.f32658d = i10;
        this.f32659e = sVar;
        this.f32660f = headers;
        this.f32661g = e10;
        this.f32662h = d10;
        this.f32663i = d11;
        this.f32664j = d12;
        this.f32665k = j10;
        this.f32666l = j11;
        this.f32667m = cVar;
    }

    public static /* synthetic */ String V(D d10, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        return d10.M(str, str2);
    }

    public final String M(String name, String str) {
        kotlin.jvm.internal.q.g(name, "name");
        String strB = this.f32660f.b(name);
        return strB == null ? str : strB;
    }

    public final t X() {
        return this.f32660f;
    }

    public final String Y() {
        return this.f32657c;
    }

    public final E a() {
        return this.f32661g;
    }

    public final D a0() {
        return this.f32662h;
    }

    public final C2234d b() {
        C2234d c2234d = this.f32668n;
        if (c2234d != null) {
            return c2234d;
        }
        C2234d c2234dB = C2234d.f32747n.b(this.f32660f);
        this.f32668n = c2234dB;
        return c2234dB;
    }

    public final a b0() {
        return new a(this);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        E e10 = this.f32661g;
        if (e10 == null) {
            throw new IllegalStateException("response is not eligible for a body and must not be closed");
        }
        e10.close();
    }

    public final D d() {
        return this.f32663i;
    }

    public final D d0() {
        return this.f32664j;
    }

    public final A f0() {
        return this.f32656b;
    }

    public final List i() {
        String str;
        t tVar = this.f32660f;
        int i10 = this.f32658d;
        if (i10 == 401) {
            str = "WWW-Authenticate";
        } else {
            if (i10 != 407) {
                return AbstractC2399p.k();
            }
            str = "Proxy-Authenticate";
        }
        return tc.e.a(tVar, str);
    }

    public final long i0() {
        return this.f32666l;
    }

    public final boolean isSuccessful() {
        int i10 = this.f32658d;
        return 200 <= i10 && i10 < 300;
    }

    public final int j() {
        return this.f32658d;
    }

    public final B j0() {
        return this.f32655a;
    }

    public final sc.c k() {
        return this.f32667m;
    }

    public final s o() {
        return this.f32659e;
    }

    public final long q0() {
        return this.f32665k;
    }

    public String toString() {
        return "Response{protocol=" + this.f32656b + ", code=" + this.f32658d + ", message=" + this.f32657c + ", url=" + this.f32655a.l() + '}';
    }

    public final String v(String name) {
        kotlin.jvm.internal.q.g(name, "name");
        return V(this, name, null, 2, null);
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private B f32669a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private A f32670b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f32671c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f32672d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private s f32673e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private t.a f32674f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private E f32675g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private D f32676h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private D f32677i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private D f32678j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f32679k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f32680l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private sc.c f32681m;

        public a() {
            this.f32671c = -1;
            this.f32674f = new t.a();
        }

        private final void e(D d10) {
            if (d10 != null && d10.a() != null) {
                throw new IllegalArgumentException("priorResponse.body != null");
            }
        }

        private final void f(String str, D d10) {
            if (d10 != null) {
                if (d10.a() != null) {
                    throw new IllegalArgumentException((str + ".body != null").toString());
                }
                if (d10.a0() != null) {
                    throw new IllegalArgumentException((str + ".networkResponse != null").toString());
                }
                if (d10.d() != null) {
                    throw new IllegalArgumentException((str + ".cacheResponse != null").toString());
                }
                if (d10.d0() == null) {
                    return;
                }
                throw new IllegalArgumentException((str + ".priorResponse != null").toString());
            }
        }

        public a a(String name, String value) {
            kotlin.jvm.internal.q.g(name, "name");
            kotlin.jvm.internal.q.g(value, "value");
            this.f32674f.a(name, value);
            return this;
        }

        public a b(E e10) {
            this.f32675g = e10;
            return this;
        }

        public D c() {
            int i10 = this.f32671c;
            if (i10 < 0) {
                throw new IllegalStateException(("code < 0: " + this.f32671c).toString());
            }
            B b10 = this.f32669a;
            if (b10 == null) {
                throw new IllegalStateException("request == null");
            }
            A a10 = this.f32670b;
            if (a10 == null) {
                throw new IllegalStateException("protocol == null");
            }
            String str = this.f32672d;
            if (str != null) {
                return new D(b10, a10, str, i10, this.f32673e, this.f32674f.e(), this.f32675g, this.f32676h, this.f32677i, this.f32678j, this.f32679k, this.f32680l, this.f32681m);
            }
            throw new IllegalStateException("message == null");
        }

        public a d(D d10) {
            f("cacheResponse", d10);
            this.f32677i = d10;
            return this;
        }

        public a g(int i10) {
            this.f32671c = i10;
            return this;
        }

        public final int h() {
            return this.f32671c;
        }

        public a i(s sVar) {
            this.f32673e = sVar;
            return this;
        }

        public a j(String name, String value) {
            kotlin.jvm.internal.q.g(name, "name");
            kotlin.jvm.internal.q.g(value, "value");
            this.f32674f.i(name, value);
            return this;
        }

        public a k(t headers) {
            kotlin.jvm.internal.q.g(headers, "headers");
            this.f32674f = headers.f();
            return this;
        }

        public final void l(sc.c deferredTrailers) {
            kotlin.jvm.internal.q.g(deferredTrailers, "deferredTrailers");
            this.f32681m = deferredTrailers;
        }

        public a m(String message) {
            kotlin.jvm.internal.q.g(message, "message");
            this.f32672d = message;
            return this;
        }

        public a n(D d10) {
            f("networkResponse", d10);
            this.f32676h = d10;
            return this;
        }

        public a o(D d10) {
            e(d10);
            this.f32678j = d10;
            return this;
        }

        public a p(A protocol) {
            kotlin.jvm.internal.q.g(protocol, "protocol");
            this.f32670b = protocol;
            return this;
        }

        public a q(long j10) {
            this.f32680l = j10;
            return this;
        }

        public a r(B request) {
            kotlin.jvm.internal.q.g(request, "request");
            this.f32669a = request;
            return this;
        }

        public a s(long j10) {
            this.f32679k = j10;
            return this;
        }

        public a(D response) {
            kotlin.jvm.internal.q.g(response, "response");
            this.f32671c = -1;
            this.f32669a = response.j0();
            this.f32670b = response.f0();
            this.f32671c = response.j();
            this.f32672d = response.Y();
            this.f32673e = response.o();
            this.f32674f = response.X().f();
            this.f32675g = response.a();
            this.f32676h = response.a0();
            this.f32677i = response.d();
            this.f32678j = response.d0();
            this.f32679k = response.q0();
            this.f32680l = response.i0();
            this.f32681m = response.k();
        }
    }
}
