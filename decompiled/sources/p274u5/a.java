package p274u5;

import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements Provider {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f36169c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Provider f36170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f36171b = f36169c;

    private a(Provider provider) {
        this.f36170a = provider;
    }

    public static Provider a(Provider provider) {
        d.b(provider);
        return provider instanceof a ? provider : new a(provider);
    }

    public static Object b(Object obj, Object obj2) {
        if (obj == f36169c || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    @Override // javax.inject.Provider
    public Object get() {
        Object obj;
        Object obj2 = this.f36171b;
        Object obj3 = f36169c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f36171b;
                if (obj == obj3) {
                    obj = this.f36170a.get();
                    this.f36171b = b(this.f36171b, obj);
                    this.f36170a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
