package K6;

/* JADX INFO: loaded from: classes2.dex */
abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final k f4297a = b();

    private static final class b implements k {
        private b() {
        }
    }

    static String a(String str) {
        if (c(str)) {
            return null;
        }
        return str;
    }

    private static k b() {
        return new b();
    }

    static boolean c(String str) {
        return str == null || str.isEmpty();
    }
}
