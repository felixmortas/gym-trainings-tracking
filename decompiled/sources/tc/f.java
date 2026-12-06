package tc;

import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f36051a = new f();

    private f() {
    }

    public static final boolean b(String method) {
        q.g(method, "method");
        return (q.b(method, "GET") || q.b(method, "HEAD")) ? false : true;
    }

    public static final boolean e(String method) {
        q.g(method, "method");
        return q.b(method, "POST") || q.b(method, "PUT") || q.b(method, "PATCH") || q.b(method, "PROPPATCH") || q.b(method, "REPORT");
    }

    public final boolean a(String method) {
        q.g(method, "method");
        return q.b(method, "POST") || q.b(method, "PATCH") || q.b(method, "PUT") || q.b(method, "DELETE") || q.b(method, "MOVE");
    }

    public final boolean c(String method) {
        q.g(method, "method");
        return !q.b(method, "PROPFIND");
    }

    public final boolean d(String method) {
        q.g(method, "method");
        return q.b(method, "PROPFIND");
    }
}
