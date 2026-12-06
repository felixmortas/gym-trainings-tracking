package p261t5;

import android.content.Context;
import javax.inject.Provider;
import p274u5.b;

/* JADX INFO: loaded from: classes2.dex */
public final class l implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider f35964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider f35965b;

    public l(Provider provider, Provider provider2) {
        this.f35964a = provider;
        this.f35965b = provider2;
    }

    public static l a(Provider provider, Provider provider2) {
        return new l(provider, provider2);
    }

    public static k c(Context context, Object obj) {
        return new k(context, (i) obj);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public k get() {
        return c((Context) this.f35964a.get(), this.f35965b.get());
    }
}
