package p050d7;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class a extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f27484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f27485b;

    a(String str, List list) {
        if (str == null) {
            throw new NullPointerException("Null userAgent");
        }
        this.f27484a = str;
        if (list == null) {
            throw new NullPointerException("Null usedDates");
        }
        this.f27485b = list;
    }

    @Override // p050d7.r
    public List b() {
        return this.f27485b;
    }

    @Override // p050d7.r
    public String c() {
        return this.f27484a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof r) {
            r rVar = (r) obj;
            if (this.f27484a.equals(rVar.c()) && this.f27485b.equals(rVar.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f27484a.hashCode() ^ 1000003) * 1000003) ^ this.f27485b.hashCode();
    }

    public String toString() {
        return "HeartBeatResult{userAgent=" + this.f27484a + ", usedDates=" + this.f27485b + "}";
    }
}
