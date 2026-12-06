package Tb;

/* JADX INFO: loaded from: classes3.dex */
public final class T0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final T0 f7707a = new T0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ThreadLocal f7708b = Yb.K.a(new Yb.F("ThreadLocalEventLoop"));

    private T0() {
    }

    public final AbstractC0925e0 a() {
        return (AbstractC0925e0) f7708b.get();
    }

    public final AbstractC0925e0 b() {
        ThreadLocal threadLocal = f7708b;
        AbstractC0925e0 abstractC0925e0 = (AbstractC0925e0) threadLocal.get();
        if (abstractC0925e0 != null) {
            return abstractC0925e0;
        }
        AbstractC0925e0 abstractC0925e0A = AbstractC0931h0.a();
        threadLocal.set(abstractC0925e0A);
        return abstractC0925e0A;
    }

    public final void c() {
        f7708b.set(null);
    }

    public final void d(AbstractC0925e0 abstractC0925e0) {
        f7708b.set(abstractC0925e0);
    }
}
