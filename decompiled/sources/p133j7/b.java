package p133j7;

/* JADX INFO: loaded from: classes2.dex */
public class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static b f30535a;

    private b() {
    }

    public static b b() {
        if (f30535a == null) {
            f30535a = new b();
        }
        return f30535a;
    }

    @Override // p133j7.a
    public long a() {
        return System.currentTimeMillis();
    }
}
