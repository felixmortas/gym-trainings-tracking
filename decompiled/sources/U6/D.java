package U6;

/* JADX INFO: loaded from: classes2.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f8403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class f8404b;

    private @interface a {
    }

    public D(Class cls, Class cls2) {
        this.f8403a = cls;
        this.f8404b = cls2;
    }

    public static D a(Class cls, Class cls2) {
        return new D(cls, cls2);
    }

    public static D b(Class cls) {
        return new D(a.class, cls);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || D.class != obj.getClass()) {
            return false;
        }
        D d10 = (D) obj;
        if (this.f8404b.equals(d10.f8404b)) {
            return this.f8403a.equals(d10.f8403a);
        }
        return false;
    }

    public int hashCode() {
        return (this.f8404b.hashCode() * 31) + this.f8403a.hashCode();
    }

    public String toString() {
        if (this.f8403a == a.class) {
            return this.f8404b.getName();
        }
        return "@" + this.f8403a.getName() + " " + this.f8404b.getName();
    }
}
