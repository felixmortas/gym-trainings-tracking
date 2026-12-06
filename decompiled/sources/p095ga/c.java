package p095ga;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class c extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f28683a;

    c(List list) {
        if (list == null) {
            throw new NullPointerException("Null entries");
        }
        this.f28683a = list;
    }

    @Override // p095ga.a
    List c() {
        return this.f28683a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            return this.f28683a.equals(((a) obj).c());
        }
        return false;
    }

    public int hashCode() {
        return this.f28683a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "ArrayBasedTraceState{entries=" + this.f28683a + "}";
    }
}
