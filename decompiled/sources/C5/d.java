package C5;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements p274u5.b {

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final d f1330a = new d();
    }

    public static d a() {
        return a.f1330a;
    }

    public static C5.a c() {
        return (C5.a) p274u5.d.c(b.b(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C5.a get() {
        return c();
    }
}
