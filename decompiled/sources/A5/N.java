package A5;

import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class N implements p274u5.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider f507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider f508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider f509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Provider f510d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Provider f511e;

    public N(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        this.f507a = provider;
        this.f508b = provider2;
        this.f509c = provider3;
        this.f510d = provider4;
        this.f511e = provider5;
    }

    public static N a(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        return new N(provider, provider2, provider3, provider4, provider5);
    }

    public static M c(C5.a aVar, C5.a aVar2, Object obj, Object obj2, Provider provider) {
        return new M(aVar, aVar2, (AbstractC0688e) obj, (U) obj2, provider);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public M get() {
        return c((C5.a) this.f507a.get(), (C5.a) this.f508b.get(), this.f509c.get(), this.f510d.get(), this.f511e);
    }
}
