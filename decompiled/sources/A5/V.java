package A5;

import android.content.Context;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class V implements p274u5.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider f522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider f523b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider f524c;

    public V(Provider provider, Provider provider2, Provider provider3) {
        this.f522a = provider;
        this.f523b = provider2;
        this.f524c = provider3;
    }

    public static V a(Provider provider, Provider provider2, Provider provider3) {
        return new V(provider, provider2, provider3);
    }

    public static U c(Context context, String str, int i10) {
        return new U(context, str, i10);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public U get() {
        return c((Context) this.f522a.get(), (String) this.f523b.get(), ((Integer) this.f524c.get()).intValue());
    }
}
