package L;

import androidx.core.util.Pools$SimplePool;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public class f extends Pools$SimplePool {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f4333c;

    public f(int i10) {
        super(i10);
        this.f4333c = new Object();
    }

    @Override // androidx.core.util.Pools$SimplePool, L.e
    public Object acquire() {
        Object objAcquire;
        synchronized (this.f4333c) {
            objAcquire = super.acquire();
        }
        return objAcquire;
    }

    @Override // androidx.core.util.Pools$SimplePool, L.e
    public boolean release(Object instance) {
        boolean zRelease;
        q.g(instance, "instance");
        synchronized (this.f4333c) {
            zRelease = super.release(instance);
        }
        return zRelease;
    }
}
