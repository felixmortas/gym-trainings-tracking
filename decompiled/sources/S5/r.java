package S5;

/* JADX INFO: loaded from: classes2.dex */
public final class r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static r f7208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final C0906s f7209c = new C0906s(0, false, false, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private C0906s f7210a;

    private r() {
    }

    public static synchronized r b() {
        try {
            if (f7208b == null) {
                f7208b = new r();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f7208b;
    }

    public C0906s a() {
        return this.f7210a;
    }

    public final synchronized void c(C0906s c0906s) {
        try {
            if (c0906s == null) {
                this.f7210a = f7209c;
                return;
            }
            C0906s c0906s2 = this.f7210a;
            if (c0906s2 == null || c0906s2.w() < c0906s.w()) {
                this.f7210a = c0906s;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
