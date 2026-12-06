package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1150d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f13262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class f13263b = a("libcore.io.Memory");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f13264c;

    static {
        f13264c = (f13262a || a("org.robolectric.Robolectric") == null) ? false : true;
    }

    private static Class a(String str) {
        try {
            return Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    static Class b() {
        return f13263b;
    }

    static boolean c() {
        if (f13262a) {
            return true;
        }
        return (f13263b == null || f13264c) ? false : true;
    }
}
