package A5;

import android.content.Context;
import javax.inject.Provider;

/* JADX INFO: renamed from: A5.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0691h implements p274u5.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider f540a;

    public C0691h(Provider provider) {
        this.f540a = provider;
    }

    public static C0691h a(Provider provider) {
        return new C0691h(provider);
    }

    public static String c(Context context) {
        return (String) p274u5.d.c(AbstractC0689f.b(context), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return c((Context) this.f540a.get());
    }
}
