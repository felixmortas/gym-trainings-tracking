package A5;

/* JADX INFO: renamed from: A5.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0693j implements p274u5.b {

    /* JADX INFO: renamed from: A5.j$a */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final C0693j f542a = new C0693j();
    }

    public static C0693j a() {
        return a.f542a;
    }

    public static AbstractC0688e c() {
        return (AbstractC0688e) p274u5.d.c(AbstractC0689f.d(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AbstractC0688e get() {
        return c();
    }
}
