package p326y5;

import A5.InterfaceC0687d;
import C5.a;
import android.content.Context;
import javax.inject.Provider;
import p274u5.b;
import p274u5.d;
import p339z5.f;
import p339z5.x;

/* JADX INFO: loaded from: classes2.dex */
public final class i implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider f38904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider f38905b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider f38906c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Provider f38907d;

    public i(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        this.f38904a = provider;
        this.f38905b = provider2;
        this.f38906c = provider3;
        this.f38907d = provider4;
    }

    public static i a(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        return new i(provider, provider2, provider3, provider4);
    }

    public static x c(Context context, InterfaceC0687d interfaceC0687d, f fVar, a aVar) {
        return (x) d.c(h.a(context, interfaceC0687d, fVar, aVar), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x get() {
        return c((Context) this.f38904a.get(), (InterfaceC0687d) this.f38905b.get(), (f) this.f38906c.get(), (a) this.f38907d.get());
    }
}
