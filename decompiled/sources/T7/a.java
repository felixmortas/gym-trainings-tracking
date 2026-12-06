package T7;

import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements S7.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.onesignal.user.internal.properties.b f7644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f7645b;

    public a(com.onesignal.user.internal.properties.b _propertiesModelStore) {
        q.g(_propertiesModelStore, "_propertiesModelStore");
        this.f7644a = _propertiesModelStore;
        this.f7645b = new b();
    }

    @Override // S7.a
    public void b(String value) {
        q.g(value, "value");
        ((com.onesignal.user.internal.properties.a) this.f7644a.a()).Y0(value);
    }

    @Override // S7.a
    public String c() {
        String language = ((com.onesignal.user.internal.properties.a) this.f7644a.a()).getLanguage();
        return language == null ? this.f7645b.a() : language;
    }
}
