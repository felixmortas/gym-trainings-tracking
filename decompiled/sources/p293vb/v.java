package p293vb;

import java.io.Serializable;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public final class v implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f36895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f36896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f36897c;

    public v(Object obj, Object obj2, Object obj3) {
        this.f36895a = obj;
        this.f36896b = obj2;
        this.f36897c = obj3;
    }

    public final Object a() {
        return this.f36895a;
    }

    public final Object b() {
        return this.f36896b;
    }

    public final Object c() {
        return this.f36897c;
    }

    public final Object d() {
        return this.f36896b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return q.b(this.f36895a, vVar.f36895a) && q.b(this.f36896b, vVar.f36896b) && q.b(this.f36897c, vVar.f36897c);
    }

    public int hashCode() {
        Object obj = this.f36895a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f36896b;
        int iHashCode2 = (iHashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.f36897c;
        return iHashCode2 + (obj3 != null ? obj3.hashCode() : 0);
    }

    public String toString() {
        return '(' + this.f36895a + ", " + this.f36896b + ", " + this.f36897c + ')';
    }
}
