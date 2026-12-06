package S2;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private volatile Object f6898a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f6899b;

        a(b bVar) {
            this.f6899b = bVar;
        }

        @Override // S2.f.b
        public Object get() {
            if (this.f6898a == null) {
                synchronized (this) {
                    try {
                        if (this.f6898a == null) {
                            this.f6898a = k.d(this.f6899b.get());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return this.f6898a;
        }
    }

    public interface b {
        Object get();
    }

    public static b a(b bVar) {
        return new a(bVar);
    }
}
