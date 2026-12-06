package p194o3;

/* JADX INFO: loaded from: classes.dex */
public class g implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static g f33344a;

    private g() {
    }

    public static synchronized g b() {
        try {
            if (f33344a == null) {
                f33344a = new g();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f33344a;
    }

    @Override // p194o3.a
    public void a(a.EnumC0603a enumC0603a, Class cls, String str, Throwable th) {
    }
}
