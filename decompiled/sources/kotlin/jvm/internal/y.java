package kotlin.jvm.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class y implements InterfaceC2185g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f31017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f31018b;

    public y(Class jClass, String moduleName) {
        q.g(jClass, "jClass");
        q.g(moduleName, "moduleName");
        this.f31017a = jClass;
        this.f31018b = moduleName;
    }

    @Override // kotlin.jvm.internal.InterfaceC2185g
    public Class b() {
        return this.f31017a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof y) && q.b(b(), ((y) obj).b());
    }

    public int hashCode() {
        return b().hashCode();
    }

    public String toString() {
        return b().toString() + " (Kotlin reflection is not available)";
    }
}
