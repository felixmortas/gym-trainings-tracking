package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
abstract class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final O f13220a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final O f13221b = new P();

    static O a() {
        return f13220a;
    }

    static O b() {
        return f13221b;
    }

    private static O c() {
        try {
            return (O) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
