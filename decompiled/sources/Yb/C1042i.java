package Yb;

/* JADX INFO: renamed from: Yb.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C1042i extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient Ab.g f9919a;

    public C1042i(Ab.g gVar) {
        this.f9919a = gVar;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public String getLocalizedMessage() {
        return this.f9919a.toString();
    }
}
