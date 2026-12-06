package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
abstract class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final E f13194a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final E f13195b = new F();

    static E a() {
        return f13194a;
    }

    static E b() {
        return f13195b;
    }

    private static E c() {
        try {
            return (E) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
