package Tb;

/* JADX INFO: loaded from: classes3.dex */
public abstract class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f7705a = Yb.G.f("kotlinx.coroutines.main.delay", false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final T f7706b = b();

    public static final T a() {
        return f7706b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final T b() {
        if (!f7705a) {
            return O.f7701i;
        }
        G0 g0C = Y.c();
        return (Yb.v.c(g0C) || !(g0C instanceof T)) ? O.f7701i : (T) g0C;
    }
}
