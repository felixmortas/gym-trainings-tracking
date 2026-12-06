package p163lb;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class b extends p163lb.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f31908b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f31909c;

    /* JADX INFO: renamed from: lb.b$b, reason: collision with other inner class name */
    static final class C0580b extends p163lb.a.AbstractC0579a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List f31910a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List f31911b;

        C0580b() {
        }

        @Override // p163lb.a.AbstractC0579a
        public p163lb.a a() {
            return new b(this.f31910a, this.f31911b);
        }

        @Override // p163lb.a.AbstractC0579a
        p163lb.a.AbstractC0579a b(List list) {
            this.f31910a = list;
            return this;
        }
    }

    @Override // p163lb.a
    public List b() {
        return this.f31909c;
    }

    @Override // p163lb.a
    public List c() {
        return this.f31908b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p163lb.a) {
            p163lb.a aVar = (p163lb.a) obj;
            List list = this.f31908b;
            if (list != null ? list.equals(aVar.c()) : aVar.c() == null) {
                List list2 = this.f31909c;
                if (list2 != null ? list2.equals(aVar.b()) : aVar.b() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        List list = this.f31908b;
        int iHashCode = ((list == null ? 0 : list.hashCode()) ^ 1000003) * 1000003;
        List list2 = this.f31909c;
        return iHashCode ^ (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        return "Advice{explicitBucketBoundaries=" + this.f31908b + ", attributes=" + this.f31909c + "}";
    }

    private b(List list, List list2) {
        this.f31908b = list;
        this.f31909c = list2;
    }
}
