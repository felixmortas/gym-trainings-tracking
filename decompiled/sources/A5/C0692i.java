package A5;

/* JADX INFO: renamed from: A5.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0692i implements p274u5.b {

    /* JADX INFO: renamed from: A5.i$a */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final C0692i f541a = new C0692i();
    }

    public static C0692i a() {
        return a.f541a;
    }

    public static int c() {
        return AbstractC0689f.c();
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer get() {
        return Integer.valueOf(c());
    }
}
