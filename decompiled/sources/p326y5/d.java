package p326y5;

import A5.InterfaceC0687d;
import java.util.concurrent.Executor;
import javax.inject.Provider;
import p261t5.e;
import p274u5.b;
import p339z5.x;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider f38898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider f38899b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider f38900c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Provider f38901d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Provider f38902e;

    public d(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        this.f38898a = provider;
        this.f38899b = provider2;
        this.f38900c = provider3;
        this.f38901d = provider4;
        this.f38902e = provider5;
    }

    public static d a(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        return new d(provider, provider2, provider3, provider4, provider5);
    }

    public static c c(Executor executor, e eVar, x xVar, InterfaceC0687d interfaceC0687d, B5.b bVar) {
        return new c(executor, eVar, xVar, interfaceC0687d, bVar);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((Executor) this.f38898a.get(), (e) this.f38899b.get(), (x) this.f38900c.get(), (InterfaceC0687d) this.f38901d.get(), (B5.b) this.f38902e.get());
    }
}
