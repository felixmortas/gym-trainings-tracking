package p224q7;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static final boolean f34763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static final StackTraceElement[] f34764b;

    static {
        f34763a = System.getProperty("surefire.test.class.path") != null;
        f34764b = new StackTraceElement[0];
    }

    f() {
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        return null;
    }
}
