package S2;

/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Class f6908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Class f6909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Class f6910c;

    public j() {
    }

    public void a(Class cls, Class cls2, Class cls3) {
        this.f6908a = cls;
        this.f6909b = cls2;
        this.f6910c = cls3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        j jVar = (j) obj;
        return this.f6908a.equals(jVar.f6908a) && this.f6909b.equals(jVar.f6909b) && l.e(this.f6910c, jVar.f6910c);
    }

    public int hashCode() {
        int iHashCode = ((this.f6908a.hashCode() * 31) + this.f6909b.hashCode()) * 31;
        Class cls = this.f6910c;
        return iHashCode + (cls != null ? cls.hashCode() : 0);
    }

    public String toString() {
        return "MultiClassKey{first=" + this.f6908a + ", second=" + this.f6909b + '}';
    }

    public j(Class cls, Class cls2, Class cls3) {
        a(cls, cls2, cls3);
    }
}
