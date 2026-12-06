package p299w4;

import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f37444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f37445b;

    public a(String name, boolean z10) {
        q.g(name, "name");
        this.f37444a = name;
        this.f37445b = z10;
    }

    public final String a() {
        return this.f37444a;
    }

    public final boolean b() {
        return this.f37445b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return q.b(this.f37444a, aVar.f37444a) && this.f37445b == aVar.f37445b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public int hashCode() {
        int iHashCode = this.f37444a.hashCode() * 31;
        boolean z10 = this.f37445b;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        return iHashCode + r10;
    }

    public String toString() {
        return "GateKeeper(name=" + this.f37444a + ", value=" + this.f37445b + ')';
    }
}
