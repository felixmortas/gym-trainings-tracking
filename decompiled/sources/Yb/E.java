package Yb;

/* JADX INFO: loaded from: classes3.dex */
public abstract class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final StackTraceElement f9893a = new p000a.a().a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f9894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f9895c;

    static {
        Object objB;
        Object objB2;
        try {
            vb.r.a aVar = p293vb.r.f36884b;
            objB = p293vb.r.b(kotlin.coroutines.jvm.internal.a.class.getCanonicalName());
        } catch (Throwable th) {
            vb.r.a aVar2 = p293vb.r.f36884b;
            objB = p293vb.r.b(p293vb.s.a(th));
        }
        if (p293vb.r.e(objB) != null) {
            objB = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        f9894b = (String) objB;
        try {
            objB2 = p293vb.r.b(E.class.getCanonicalName());
        } catch (Throwable th2) {
            vb.r.a aVar3 = p293vb.r.f36884b;
            objB2 = p293vb.r.b(p293vb.s.a(th2));
        }
        if (p293vb.r.e(objB2) != null) {
            objB2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
        f9895c = (String) objB2;
    }

    public static final Throwable a(Throwable th) {
        return th;
    }
}
