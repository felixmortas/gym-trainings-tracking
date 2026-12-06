package p293vb;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public final class q implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f36882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f36883b;

    public q(Object obj, Object obj2) {
        this.f36882a = obj;
        this.f36883b = obj2;
    }

    public final Object a() {
        return this.f36882a;
    }

    public final Object b() {
        return this.f36883b;
    }

    public final Object c() {
        return this.f36882a;
    }

    public final Object d() {
        return this.f36883b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return kotlin.jvm.internal.q.b(this.f36882a, qVar.f36882a) && kotlin.jvm.internal.q.b(this.f36883b, qVar.f36883b);
    }

    public int hashCode() {
        Object obj = this.f36882a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f36883b;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public String toString() {
        return '(' + this.f36882a + ", " + this.f36883b + ')';
    }
}
