package nc;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p306wb.AbstractC2399p;
import p306wb.L;

/* JADX INFO: loaded from: classes3.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u f32636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f32637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t f32638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C f32639d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f32640e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private C2234d f32641f;

    public B(u url, String method, t headers, C c10, Map tags) {
        kotlin.jvm.internal.q.g(url, "url");
        kotlin.jvm.internal.q.g(method, "method");
        kotlin.jvm.internal.q.g(headers, "headers");
        kotlin.jvm.internal.q.g(tags, "tags");
        this.f32636a = url;
        this.f32637b = method;
        this.f32638c = headers;
        this.f32639d = c10;
        this.f32640e = tags;
    }

    public final C a() {
        return this.f32639d;
    }

    public final C2234d b() {
        C2234d c2234d = this.f32641f;
        if (c2234d != null) {
            return c2234d;
        }
        C2234d c2234dB = C2234d.f32747n.b(this.f32638c);
        this.f32641f = c2234dB;
        return c2234dB;
    }

    public final Map c() {
        return this.f32640e;
    }

    public final String d(String name) {
        kotlin.jvm.internal.q.g(name, "name");
        return this.f32638c.b(name);
    }

    public final List e(String name) {
        kotlin.jvm.internal.q.g(name, "name");
        return this.f32638c.l(name);
    }

    public final t f() {
        return this.f32638c;
    }

    public final boolean g() {
        return this.f32636a.j();
    }

    public final String h() {
        return this.f32637b;
    }

    public final a i() {
        return new a(this);
    }

    public final Object j() {
        return k(Object.class);
    }

    public final Object k(Class type) {
        kotlin.jvm.internal.q.g(type, "type");
        return type.cast(this.f32640e.get(type));
    }

    public final u l() {
        return this.f32636a;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Request{method=");
        sb2.append(this.f32637b);
        sb2.append(", url=");
        sb2.append(this.f32636a);
        if (this.f32638c.size() != 0) {
            sb2.append(", headers=[");
            int i10 = 0;
            for (Object obj : this.f32638c) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    AbstractC2399p.t();
                }
                p293vb.q qVar = (p293vb.q) obj;
                String str = (String) qVar.a();
                String str2 = (String) qVar.b();
                if (i10 > 0) {
                    sb2.append(", ");
                }
                sb2.append(str);
                sb2.append(':');
                sb2.append(str2);
                i10 = i11;
            }
            sb2.append(']');
        }
        if (!this.f32640e.isEmpty()) {
            sb2.append(", tags=");
            sb2.append(this.f32640e);
        }
        sb2.append('}');
        String string = sb2.toString();
        kotlin.jvm.internal.q.f(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private u f32642a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f32643b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private t.a f32644c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private C f32645d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Map f32646e;

        public a() {
            this.f32646e = new LinkedHashMap();
            this.f32643b = "GET";
            this.f32644c = new t.a();
        }

        public a a(String name, String value) {
            kotlin.jvm.internal.q.g(name, "name");
            kotlin.jvm.internal.q.g(value, "value");
            this.f32644c.a(name, value);
            return this;
        }

        public B b() {
            u uVar = this.f32642a;
            if (uVar != null) {
                return new B(uVar, this.f32643b, this.f32644c.e(), this.f32645d, oc.e.W(this.f32646e));
            }
            throw new IllegalStateException("url == null");
        }

        public a c(C2234d cacheControl) {
            kotlin.jvm.internal.q.g(cacheControl, "cacheControl");
            String string = cacheControl.toString();
            return string.length() == 0 ? j("Cache-Control") : e("Cache-Control", string);
        }

        public a d() {
            return g("GET", null);
        }

        public a e(String name, String value) {
            kotlin.jvm.internal.q.g(name, "name");
            kotlin.jvm.internal.q.g(value, "value");
            this.f32644c.i(name, value);
            return this;
        }

        public a f(t headers) {
            kotlin.jvm.internal.q.g(headers, "headers");
            this.f32644c = headers.f();
            return this;
        }

        public a g(String method, C c10) {
            kotlin.jvm.internal.q.g(method, "method");
            if (method.length() <= 0) {
                throw new IllegalArgumentException("method.isEmpty() == true");
            }
            if (c10 == null) {
                if (tc.f.e(method)) {
                    throw new IllegalArgumentException(("method " + method + " must have a request body.").toString());
                }
            } else if (!tc.f.b(method)) {
                throw new IllegalArgumentException(("method " + method + " must not have a request body.").toString());
            }
            this.f32643b = method;
            this.f32645d = c10;
            return this;
        }

        public a h(C body) {
            kotlin.jvm.internal.q.g(body, "body");
            return g("POST", body);
        }

        public a i(C body) {
            kotlin.jvm.internal.q.g(body, "body");
            return g("PUT", body);
        }

        public a j(String name) {
            kotlin.jvm.internal.q.g(name, "name");
            this.f32644c.h(name);
            return this;
        }

        public a k(Class type, Object obj) {
            kotlin.jvm.internal.q.g(type, "type");
            if (obj == null) {
                this.f32646e.remove(type);
                return this;
            }
            if (this.f32646e.isEmpty()) {
                this.f32646e = new LinkedHashMap();
            }
            Map map = this.f32646e;
            Object objCast = type.cast(obj);
            kotlin.jvm.internal.q.d(objCast);
            map.put(type, objCast);
            return this;
        }

        public a l(Object obj) {
            return k(Object.class, obj);
        }

        public a m(String url) {
            kotlin.jvm.internal.q.g(url, "url");
            if (Rb.m.G(url, "ws:", true)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("http:");
                String strSubstring = url.substring(3);
                kotlin.jvm.internal.q.f(strSubstring, "this as java.lang.String).substring(startIndex)");
                sb2.append(strSubstring);
                url = sb2.toString();
            } else if (Rb.m.G(url, "wss:", true)) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append("https:");
                String strSubstring2 = url.substring(4);
                kotlin.jvm.internal.q.f(strSubstring2, "this as java.lang.String).substring(startIndex)");
                sb3.append(strSubstring2);
                url = sb3.toString();
            }
            return n(u.f32970k.d(url));
        }

        public a n(u url) {
            kotlin.jvm.internal.q.g(url, "url");
            this.f32642a = url;
            return this;
        }

        public a(B request) {
            Map mapZ;
            kotlin.jvm.internal.q.g(request, "request");
            this.f32646e = new LinkedHashMap();
            this.f32642a = request.l();
            this.f32643b = request.h();
            this.f32645d = request.a();
            if (request.c().isEmpty()) {
                mapZ = new LinkedHashMap();
            } else {
                mapZ = L.z(request.c());
            }
            this.f32646e = mapZ;
            this.f32644c = request.f().f();
        }
    }
}
