package p152l0;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class C extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f31026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f31027b;

    protected C(String str, Throwable th, boolean z10, int i10) {
        super(str, th);
        this.f31026a = z10;
        this.f31027b = i10;
    }

    public static C a(String str, Throwable th) {
        return new C(str, th, true, 1);
    }

    public static C b(String str, Throwable th) {
        return new C(str, th, true, 0);
    }

    public static C c(String str, Throwable th) {
        return new C(str, th, true, 4);
    }

    public static C d(String str) {
        return new C(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return super.getMessage() + "{contentIsMalformed=" + this.f31026a + ", dataType=" + this.f31027b + "}";
    }
}
