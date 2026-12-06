package p274u5;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c f36172b = new c(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f36173a;

    private c(Object obj) {
        this.f36173a = obj;
    }

    public static b a(Object obj) {
        return new c(d.c(obj, "instance cannot be null"));
    }

    @Override // javax.inject.Provider
    public Object get() {
        return this.f36173a;
    }
}
