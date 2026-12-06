package nc;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final sc.g f32904a;

    public k(sc.g delegate) {
        kotlin.jvm.internal.q.g(delegate, "delegate");
        this.f32904a = delegate;
    }

    public final void a() {
        this.f32904a.d();
    }

    public final sc.g b() {
        return this.f32904a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public k(int i10, long j10, TimeUnit timeUnit) {
        this(new sc.g(rc.e.f35391i, i10, j10, timeUnit));
        kotlin.jvm.internal.q.g(timeUnit, "timeUnit");
    }

    public k() {
        this(5, 5L, TimeUnit.MINUTES);
    }
}
