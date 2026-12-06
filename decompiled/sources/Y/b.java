package Y;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f9614a;

    public b(boolean z10) {
        this.f9614a = new AtomicBoolean(z10);
    }

    public final boolean a() {
        return this.f9614a.get();
    }

    public final void b(boolean z10) {
        this.f9614a.set(z10);
    }
}
