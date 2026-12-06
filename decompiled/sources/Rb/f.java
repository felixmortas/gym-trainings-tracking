package Rb;

/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f6542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Ob.g f6543b;

    public f(String value, Ob.g range) {
        kotlin.jvm.internal.q.g(value, "value");
        kotlin.jvm.internal.q.g(range, "range");
        this.f6542a = value;
        this.f6543b = range;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return kotlin.jvm.internal.q.b(this.f6542a, fVar.f6542a) && kotlin.jvm.internal.q.b(this.f6543b, fVar.f6543b);
    }

    public int hashCode() {
        return (this.f6542a.hashCode() * 31) + this.f6543b.hashCode();
    }

    public String toString() {
        return "MatchGroup(value=" + this.f6542a + ", range=" + this.f6543b + ')';
    }
}
