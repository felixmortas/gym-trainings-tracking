package p248s5;

import C5.a;
import javax.inject.Provider;
import p274u5.b;
import p326y5.e;
import p339z5.r;

/* JADX INFO: loaded from: classes2.dex */
public final class v implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider f35658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider f35659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider f35660c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Provider f35661d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Provider f35662e;

    public v(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        this.f35658a = provider;
        this.f35659b = provider2;
        this.f35660c = provider3;
        this.f35661d = provider4;
        this.f35662e = provider5;
    }

    public static v a(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        return new v(provider, provider2, provider3, provider4, provider5);
    }

    public static t c(a aVar, a aVar2, e eVar, r rVar, p339z5.v vVar) {
        return new t(aVar, aVar2, eVar, rVar, vVar);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public t get() {
        return c((a) this.f35658a.get(), (a) this.f35659b.get(), (e) this.f35660c.get(), (r) this.f35661d.get(), (p339z5.v) this.f35662e.get());
    }
}
