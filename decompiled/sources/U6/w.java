package U6;

/* JADX INFO: loaded from: classes2.dex */
public class w implements p078f7.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f8468c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Object f8469a = f8468c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile p078f7.b f8470b;

    public w(p078f7.b bVar) {
        this.f8470b = bVar;
    }

    @Override // p078f7.b
    public Object get() {
        Object obj;
        Object obj2 = this.f8469a;
        Object obj3 = f8468c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f8469a;
                if (obj == obj3) {
                    obj = this.f8470b.get();
                    this.f8469a = obj;
                    this.f8470b = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
