package p326y5;

import C5.a;
import javax.inject.Provider;
import p274u5.b;
import p274u5.d;
import p339z5.f;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider f38903a;

    public g(Provider provider) {
        this.f38903a = provider;
    }

    public static f a(a aVar) {
        return (f) d.c(f.a(aVar), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static g b(Provider provider) {
        return new g(provider);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public f get() {
        return a((a) this.f38903a.get());
    }
}
