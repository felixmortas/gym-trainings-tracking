package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1162p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AbstractC1160n f13399a = new C1161o();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AbstractC1160n f13400b = c();

    static AbstractC1160n a() {
        AbstractC1160n abstractC1160n = f13400b;
        if (abstractC1160n != null) {
            return abstractC1160n;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    static AbstractC1160n b() {
        return f13399a;
    }

    private static AbstractC1160n c() {
        try {
            return (AbstractC1160n) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
