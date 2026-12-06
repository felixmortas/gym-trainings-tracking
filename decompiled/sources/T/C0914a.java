package T;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: T.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0914a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicInteger f7317a;

    public C0914a(int i10) {
        this.f7317a = new AtomicInteger(i10);
    }

    public final int a() {
        return this.f7317a.decrementAndGet();
    }

    public final int b() {
        return this.f7317a.get();
    }

    public final int c() {
        return this.f7317a.getAndIncrement();
    }

    public final int d() {
        return this.f7317a.incrementAndGet();
    }
}
