package p261t5;

import C5.a;
import android.content.Context;
import javax.inject.Provider;
import p274u5.b;

/* JADX INFO: loaded from: classes2.dex */
public final class j implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider f35956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider f35957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider f35958c;

    public j(Provider provider, Provider provider2, Provider provider3) {
        this.f35956a = provider;
        this.f35957b = provider2;
        this.f35958c = provider3;
    }

    public static j a(Provider provider, Provider provider2, Provider provider3) {
        return new j(provider, provider2, provider3);
    }

    public static i c(Context context, a aVar, a aVar2) {
        return new i(context, aVar, aVar2);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        return c((Context) this.f35956a.get(), (a) this.f35957b.get(), (a) this.f35958c.get());
    }
}
