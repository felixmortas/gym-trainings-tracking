package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1158l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Class f13353a = c();

    public static C1159m a() {
        C1159m c1159mB = b("getEmptyRegistry");
        return c1159mB != null ? c1159mB : C1159m.f13392d;
    }

    private static final C1159m b(String str) {
        Class cls = f13353a;
        if (cls == null) {
            return null;
        }
        try {
            return (C1159m) cls.getDeclaredMethod(str, new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    static Class c() {
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.ExtensionRegistry");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
