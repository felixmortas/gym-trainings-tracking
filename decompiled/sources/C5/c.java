package C5;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements p274u5.b {

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final c f1329a = new c();
    }

    public static c a() {
        return a.f1329a;
    }

    public static C5.a b() {
        return (C5.a) p274u5.d.c(b.a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public C5.a get() {
        return b();
    }
}
