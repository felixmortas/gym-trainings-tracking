package Yb;

/* JADX INFO: loaded from: classes3.dex */
abstract /* synthetic */ class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f9897a = Runtime.getRuntime().availableProcessors();

    public static final int a() {
        return f9897a;
    }

    public static final String b(String str) {
        try {
            return System.getProperty(str);
        } catch (SecurityException unused) {
            return null;
        }
    }
}
