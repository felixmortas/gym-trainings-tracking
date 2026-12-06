package p324y3;

/* JADX INFO: loaded from: classes.dex */
public class e implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static e f38865a;

    public static synchronized e b() {
        try {
            if (f38865a == null) {
                f38865a = new e();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f38865a;
    }

    @Override // p324y3.d
    public void a(c cVar) {
    }
}
