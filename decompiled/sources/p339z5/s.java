package p339z5;

import A5.InterfaceC0686c;
import A5.InterfaceC0687d;
import C5.a;
import android.content.Context;
import java.util.concurrent.Executor;
import javax.inject.Provider;
import p261t5.e;
import p274u5.b;

/* JADX INFO: loaded from: classes2.dex */
public final class s implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider f39187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider f39188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider f39189c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Provider f39190d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Provider f39191e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Provider f39192f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Provider f39193g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Provider f39194h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Provider f39195i;

    public s(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9) {
        this.f39187a = provider;
        this.f39188b = provider2;
        this.f39189c = provider3;
        this.f39190d = provider4;
        this.f39191e = provider5;
        this.f39192f = provider6;
        this.f39193g = provider7;
        this.f39194h = provider8;
        this.f39195i = provider9;
    }

    public static s a(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9) {
        return new s(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static r c(Context context, e eVar, InterfaceC0687d interfaceC0687d, x xVar, Executor executor, B5.b bVar, a aVar, a aVar2, InterfaceC0686c interfaceC0686c) {
        return new r(context, eVar, interfaceC0687d, xVar, executor, bVar, aVar, aVar2, interfaceC0686c);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public r get() {
        return c((Context) this.f39187a.get(), (e) this.f39188b.get(), (InterfaceC0687d) this.f39189c.get(), (x) this.f39190d.get(), (Executor) this.f39191e.get(), (B5.b) this.f39192f.get(), (a) this.f39193g.get(), (a) this.f39194h.get(), (InterfaceC0686c) this.f39195i.get());
    }
}
