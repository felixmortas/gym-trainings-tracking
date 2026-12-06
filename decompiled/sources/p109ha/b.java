package p109ha;

import java.util.ServiceLoader;

/* JADX INFO: loaded from: classes2.dex */
class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ClassLoader f29436a;

    b(ClassLoader classLoader) {
        this.f29436a = classLoader;
    }

    @Override // p109ha.a
    public Iterable a(Class cls) {
        return ServiceLoader.load(cls, this.f29436a);
    }

    public String toString() {
        return "ServiceLoaderComponentLoader{classLoader=" + this.f29436a + "}";
    }
}
