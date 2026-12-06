package p306wb;

import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f37486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f37487b;

    public F(int i10, Object obj) {
        this.f37486a = i10;
        this.f37487b = obj;
    }

    public final int a() {
        return this.f37486a;
    }

    public final Object b() {
        return this.f37487b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof F)) {
            return false;
        }
        F f10 = (F) obj;
        return this.f37486a == f10.f37486a && q.b(this.f37487b, f10.f37487b);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f37486a) * 31;
        Object obj = this.f37487b;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public String toString() {
        return "IndexedValue(index=" + this.f37486a + ", value=" + this.f37487b + ')';
    }
}
