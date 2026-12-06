package Y1;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f9692b;

    public m(String workSpecId, int i10) {
        kotlin.jvm.internal.q.g(workSpecId, "workSpecId");
        this.f9691a = workSpecId;
        this.f9692b = i10;
    }

    public final int a() {
        return this.f9692b;
    }

    public final String b() {
        return this.f9691a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return kotlin.jvm.internal.q.b(this.f9691a, mVar.f9691a) && this.f9692b == mVar.f9692b;
    }

    public int hashCode() {
        return (this.f9691a.hashCode() * 31) + Integer.hashCode(this.f9692b);
    }

    public String toString() {
        return "WorkGenerationalId(workSpecId=" + this.f9691a + ", generation=" + this.f9692b + ')';
    }
}
