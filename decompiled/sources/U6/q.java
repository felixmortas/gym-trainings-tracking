package U6;

/* JADX INFO: loaded from: classes2.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final D f8460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f8461b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f8462c;

    private q(Class cls, int i10, int i11) {
        this(D.b(cls), i10, i11);
    }

    private static String a(int i10) {
        if (i10 == 0) {
            return "direct";
        }
        if (i10 == 1) {
            return "provider";
        }
        if (i10 == 2) {
            return "deferred";
        }
        throw new AssertionError("Unsupported injection: " + i10);
    }

    public static q g(Class cls) {
        return new q(cls, 0, 0);
    }

    public static q h(D d10) {
        return new q(d10, 0, 1);
    }

    public static q i(Class cls) {
        return new q(cls, 0, 1);
    }

    public static q j(D d10) {
        return new q(d10, 1, 0);
    }

    public static q k(Class cls) {
        return new q(cls, 1, 0);
    }

    public static q l(Class cls) {
        return new q(cls, 1, 1);
    }

    public static q m(Class cls) {
        return new q(cls, 2, 0);
    }

    public D b() {
        return this.f8460a;
    }

    public boolean c() {
        return this.f8462c == 2;
    }

    public boolean d() {
        return this.f8462c == 0;
    }

    public boolean e() {
        return this.f8461b == 1;
    }

    public boolean equals(Object obj) {
        if (obj instanceof q) {
            q qVar = (q) obj;
            if (this.f8460a.equals(qVar.f8460a) && this.f8461b == qVar.f8461b && this.f8462c == qVar.f8462c) {
                return true;
            }
        }
        return false;
    }

    public boolean f() {
        return this.f8461b == 2;
    }

    public int hashCode() {
        return ((((this.f8460a.hashCode() ^ 1000003) * 1000003) ^ this.f8461b) * 1000003) ^ this.f8462c;
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("Dependency{anInterface=");
        sb2.append(this.f8460a);
        sb2.append(", type=");
        int i10 = this.f8461b;
        if (i10 == 1) {
            str = "required";
        } else {
            str = i10 == 0 ? "optional" : "set";
        }
        sb2.append(str);
        sb2.append(", injection=");
        sb2.append(a(this.f8462c));
        sb2.append("}");
        return sb2.toString();
    }

    private q(D d10, int i10, int i11) {
        this.f8460a = (D) C.c(d10, "Null dependency anInterface.");
        this.f8461b = i10;
        this.f8462c = i11;
    }
}
