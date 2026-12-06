package p080f9;

import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f28080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f28081b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f28082c;

    public g(String id, String token, boolean z10) {
        q.g(id, "id");
        q.g(token, "token");
        this.f28080a = id;
        this.f28081b = token;
        this.f28082c = z10;
    }

    public final String a() {
        return this.f28080a;
    }

    public final boolean b() {
        return this.f28082c;
    }

    public final String c() {
        return this.f28081b;
    }
}
