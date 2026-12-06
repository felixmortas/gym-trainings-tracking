package S8;

import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f7253a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f7254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f7255c;

    static {
        String canonicalName = c.class.getCanonicalName();
        q.e(canonicalName, "null cannot be cast to non-null type kotlin.String");
        f7254b = canonicalName;
        String canonicalName2 = g.class.getCanonicalName();
        q.e(canonicalName2, "null cannot be cast to non-null type kotlin.String");
        f7255c = canonicalName2;
    }

    private d() {
    }

    public final String a() {
        return f7254b;
    }

    public final String b() {
        return f7255c;
    }
}
