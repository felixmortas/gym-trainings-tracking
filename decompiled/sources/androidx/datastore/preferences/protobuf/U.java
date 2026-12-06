package androidx.datastore.preferences.protobuf;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes.dex */
final class U {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final U f13225c = new U();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentMap f13227b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Z f13226a = new B();

    private U() {
    }

    public static U a() {
        return f13225c;
    }

    public Y b(Class cls, Y y10) {
        AbstractC1166u.b(cls, "messageType");
        AbstractC1166u.b(y10, com.amazon.device.simplesignin.a.a.a.f18363E);
        return (Y) this.f13227b.putIfAbsent(cls, y10);
    }

    public Y c(Class cls) {
        Y yB;
        AbstractC1166u.b(cls, "messageType");
        Y yA = (Y) this.f13227b.get(cls);
        return (yA != null || (yB = b(cls, (yA = this.f13226a.a(cls)))) == null) ? yA : yB;
    }

    public Y d(Object obj) {
        return c(obj.getClass());
    }
}
