package p000a;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f10136a = "_COROUTINE";

    /* JADX INFO: Access modifiers changed from: private */
    public static final StackTraceElement b(Throwable th, String str) {
        StackTraceElement stackTraceElement = th.getStackTrace()[0];
        return new StackTraceElement(f10136a + com.amazon.a.a.o.c.a.b.f17916a + str, "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
    }
}
