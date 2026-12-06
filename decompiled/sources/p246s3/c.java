package p246s3;

/* JADX INFO: loaded from: classes.dex */
public class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static c f35573a;

    private c() {
    }

    public static synchronized c b() {
        try {
            if (f35573a == null) {
                f35573a = new c();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f35573a;
    }

    @Override // p246s3.b
    public void a(a aVar) {
    }
}
