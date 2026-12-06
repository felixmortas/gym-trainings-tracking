package A5;

/* JADX INFO: renamed from: A5.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0690g implements p274u5.b {

    /* JADX INFO: renamed from: A5.g$a */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final C0690g f539a = new C0690g();
    }

    public static C0690g a() {
        return a.f539a;
    }

    public static String b() {
        return (String) p274u5.d.c(AbstractC0689f.a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public String get() {
        return b();
    }
}
