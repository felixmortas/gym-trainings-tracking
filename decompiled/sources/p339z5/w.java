package p339z5;

import A5.InterfaceC0687d;
import java.util.concurrent.Executor;
import javax.inject.Provider;
import p274u5.b;

/* JADX INFO: loaded from: classes2.dex */
public final class w implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider f39202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider f39203b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider f39204c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Provider f39205d;

    public w(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        this.f39202a = provider;
        this.f39203b = provider2;
        this.f39204c = provider3;
        this.f39205d = provider4;
    }

    public static w a(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        return new w(provider, provider2, provider3, provider4);
    }

    public static v c(Executor executor, InterfaceC0687d interfaceC0687d, x xVar, B5.b bVar) {
        return new v(executor, interfaceC0687d, xVar, bVar);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public v get() {
        return c((Executor) this.f39202a.get(), (InterfaceC0687d) this.f39203b.get(), (x) this.f39204c.get(), (B5.b) this.f39205d.get());
    }
}
