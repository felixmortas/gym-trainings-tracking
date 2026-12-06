package p080f9;

import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f28078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f28079b;

    public f(g previous, g current) {
        q.g(previous, "previous");
        q.g(current, "current");
        this.f28078a = previous;
        this.f28079b = current;
    }

    public final g a() {
        return this.f28079b;
    }

    public final g b() {
        return this.f28078a;
    }
}
