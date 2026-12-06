package V2;

/* JADX INFO: renamed from: V2.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1011o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1011o f8692a = new C1011o();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f8693b = C1011o.class.getName();

    private C1011o() {
    }

    public static final synchronized void a(C0997a accessTokenAppIdPair, V appEvents) {
        if (A4.a.c(C1011o.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.q.g(accessTokenAppIdPair, "accessTokenAppIdPair");
            kotlin.jvm.internal.q.g(appEvents, "appEvents");
            p102h3.h.b();
            U uA = C1003g.a();
            uA.a(accessTokenAppIdPair, appEvents.d());
            C1003g.b(uA);
        } catch (Throwable th) {
            A4.a.b(th, C1011o.class);
        }
    }

    public static final synchronized void b(C1002f eventsToPersist) {
        if (A4.a.c(C1011o.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.q.g(eventsToPersist, "eventsToPersist");
            p102h3.h.b();
            U uA = C1003g.a();
            for (C0997a c0997a : eventsToPersist.f()) {
                V vC = eventsToPersist.c(c0997a);
                if (vC == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                uA.a(c0997a, vC.d());
            }
            C1003g.b(uA);
        } catch (Throwable th) {
            A4.a.b(th, C1011o.class);
        }
    }
}
