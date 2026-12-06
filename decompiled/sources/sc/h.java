package sc;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.q;
import nc.F;

/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f35799a = new LinkedHashSet();

    public final synchronized void a(F route) {
        q.g(route, "route");
        this.f35799a.remove(route);
    }

    public final synchronized void b(F failedRoute) {
        q.g(failedRoute, "failedRoute");
        this.f35799a.add(failedRoute);
    }

    public final synchronized boolean c(F route) {
        q.g(route, "route");
        return this.f35799a.contains(route);
    }
}
